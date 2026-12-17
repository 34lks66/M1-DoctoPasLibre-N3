package model;

import java.time.LocalDateTime;

public class RendezVous {

    /* --------- Propriétés ------------ */
    public static final String RDV_CONFIRME = "CONFIRME";
    public static final String RDV_REALISE  = "REALISE";
    public static final String RDV_ANNULE   = "ANNULE";
    public static final String RDV_MANQUE   = "MANQUE";

    private int id;
    private String motif;
    private double tarif;
    private String statut;
    private LocalDateTime dateReservation;
    private LocalDateTime dateAnnulation;

    private Patient patient;
    private Creneau creneau;

    /* --------- Constructeur ------------ */
    public RendezVous(int id, Patient patient, Creneau creneau, String motif) {
        this.id = id;
        this.patient = patient;
        this.creneau = creneau;
        this.motif = motif;
        this.tarif = creneau.getActivite().getTarif();
        this.statut = RDV_CONFIRME;
        this.dateReservation = LocalDateTime.now();
        this.dateAnnulation = null;
    }

    /* --------- Getters et setters ------------ */
    public int getId() { return this.id; }

    public String getMotif() { return this.motif; }
    public void setMotif(String motif) { this.motif = motif; }

    public double getTarif() { return this.tarif; }
    public void setTarif(double tarif) { this.tarif = tarif; }

    public String getStatut() { return this.statut; }

    public LocalDateTime getDateReservation() { return this.dateReservation; }

    public LocalDateTime getDateAnnulation() { return this.dateAnnulation; }

    public Patient getPatient() { return this.patient; }

    public Creneau getCreneau() { return this.creneau; }

    /* --------- Méthodes ------------ */
    public void annuler() {
        if (!estConfirme()) {
            throw new IllegalStateException("Seul un rendez-vous confirmé peut être annulé.");
        }
        this.statut = RDV_ANNULE;
        this.dateAnnulation = LocalDateTime.now();
    }

    public boolean estConfirme() {
        return RDV_CONFIRME.equals(this.statut);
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

    @Override
    public String toString() {
        return "RendezVous [id=" + id + ", patient=" + patient + ", creneau=" + creneau + ", motif=" + motif
                + ", tarif=" + tarif + ", statut=" + statut + ", dateReservation=" + dateReservation
                + ", dateAnnulation=" + dateAnnulation + "]";
    }
}
