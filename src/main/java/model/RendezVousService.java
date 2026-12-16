package service;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;
import model.Creneau;
import model.JournalAcces;
import model.Medecin;
import model.Patient;
import model.RendezVous;

public class RendezVousService {

    private final AtomicInteger sequenceRdv = new AtomicInteger(1);
    private final AtomicInteger sequenceLog = new AtomicInteger(1);
    private final List<JournalAcces> journaux = new ArrayList<>();

    public RendezVous reserver(Patient patient, Creneau creneau, String motif) {
        if (patient == null || creneau == null) {
            throw new IllegalArgumentException("Le patient et le créneau sont obligatoires.");
        }
        if (!patient.estActif()) {
            throw new IllegalStateException("Le compte du patient n'est pas actif.");
        }

        Medecin medecin = creneau.getActivite().getMedecin();
        if (!medecin.estActif() || !medecin.estVerifie()) {
            throw new IllegalStateException("Ce praticien n'est pas autorisé à recevoir des rendez-vous.");
        }
        if (!creneau.getActivite().estActive()) {
            throw new IllegalStateException("Cette activité médicale est désactivée.");
        }
        if (!creneau.estDisponible()) {
            throw new IllegalStateException("Ce créneau n'a plus de place disponible.");
        }
        if (patient.aConflit(creneau)) {
            throw new IllegalStateException("Le patient a déjà un rendez-vous sur ce créneau horaire.");
        }

        int idRdv = sequenceRdv.getAndIncrement();
        RendezVous rdv = new RendezVous(idRdv, patient, creneau, motif);

        // Mise à jour des relations en mémoire
        patient.getRendezVous().add(rdv);
        creneau.getRendezVous().add(rdv);

        // Traçabilité RGPD
        enregistrerLog(patient, "RESERVATION_RDV", "RENDEZ_VOUS", rdv.getId());

        return rdv;
    }

    public void annuler(RendezVous rdv) {
        if (rdv == null) {
            throw new IllegalArgumentException("Le rendez-vous à annuler est invalide.");
        }

        rdv.annuler();

        // Traçabilité RGPD
        enregistrerLog(rdv.getPatient(), "ANNULATION_RDV", "RENDEZ_VOUS", rdv.getId());
    }

    private void enregistrerLog(Patient acteur, String action, String typeCible, int idCible) {
        JournalAcces log = new JournalAcces(
                sequenceLog.getAndIncrement(),
                acteur,
                action,
                typeCible,
                idCible
        );
        journaux.add(log);
    }

    public List<JournalAcces> getJournaux() {
        return journaux;
    }
}