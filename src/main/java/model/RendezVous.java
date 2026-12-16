package model;

import java.time.LocalDateTime;

public class RendezVous {

    public static final String STATUT_CONFIRME = "CONFIRME";
    public static final String STATUT_REALISE  = "REALISE";
    public static final String STATUT_ANNULE   = "ANNULE";
    public static final String STATUT_MANQUE   = "MANQUE";

    private int id;
    private Patient patient;
    private Creneau creneau;
    private String motif;
    private double tarif;
    private String statut;
    private LocalDateTime dateReservation;
    private LocalDateTime dateAnnulation;

    public RendezVous(int id, Patient patient, Creneau creneau, String motif) {
        if (patient == null) {
            throw new IllegalArgumentException("Le patient est obligatoire.");
        }
        if (creneau == null) {
            throw new IllegalArgumentException("Le créneau est obligatoire.");
        }
        if (motif == null || motif.trim().isEmpty()) {
            throw new IllegalArgumentException("Le motif de consultation est obligatoire.");
        }

        this.id = id;
        this.patient = patient;
        this.creneau = creneau;
        this.motif = motif.trim();
        this.tarif = creneau.getActivite().getTarif();
        this.statut = STATUT_CONFIRME;
        this.dateReservation = LocalDateTime.now();
        this.dateAnnulation = null;
    }

    public void annuler() {
        if (!estConfirme()) {
            throw new IllegalStateException("Seul un rendez-vous confirmé peut être annulé.");
        }
        this.statut = STATUT_ANNULE;
        this.dateAnnulation = LocalDateTime.now();
    }

    public boolean estConfirme() {
        return STATUT_CONFIRME.equals(this.statut);
    }

    public String getStatut() {
        return this.statut;
    }

    public Medecin getMedecin() {
        return this.creneau.getActivite().getMedecin();
    }

    public Specialite getSpecialite() {
        return this.creneau.getActivite().getSpecialite();
    }

    public LocalDateTime getDebut() {
        return this.creneau.getDebut();
    }

    // Getters complémentaires utiles pour la couche DAO / Affichage
    public int getId() {
        return this.id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public Patient getPatient() {
        return this.patient;
    }

    public Creneau getCreneau() {
        return this.creneau;
    }

    public String getMotif() {
        return this.motif;
    }

    public double getTarif() {
        return this.tarif;
    }

    public LocalDateTime getDateReservation() {
        return this.dateReservation;
    }

    public LocalDateTime getDateAnnulation() {
        return this.dateAnnulation;
    }
}
