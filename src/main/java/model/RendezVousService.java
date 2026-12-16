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

    public RendezVous reserver(Patient patient, Creneau creneau, String motif) {
        
        if (patient == null || creneau == null) {
            throw new IllegalArgumentException("Le patient et le créneau sont obligatoires.");
        }
        if (!patient.estActive()) {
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

        RendezVous rdv = new RendezVous(1, patient, creneau, motif);

        // Mise à jour des relations en mémoire
        patient.getRendezVous().add(rdv);
        creneau.getRendezVous().add(rdv);

        return rdv;
    }

    public void annuler(RendezVous rdv) {
        if (rdv == null) {
            throw new IllegalArgumentException("Le rendez-vous à annuler est invalide.");
        }

        rdv.annuler();
    }
}