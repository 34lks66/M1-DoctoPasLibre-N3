package model;

import java.time.LocalDateTime;

public class Justificatif {

    /*----- Constantes -----*/
    private static final String EN_ATTENTE = "EN_ATTENTE";
    private static final String VALIDE = "VALIDE";
    private static final String REFUSE = "REFUSE";

    /*----- Propriétés -----*/
    private final int id;
    private final String type;
    private final String fichier;
    private final LocalDateTime dateDepot;
    private String statut;
    private String motifRefus;

    private LocalDateTime dateVerification;

    private Medecin medecin;
    private Moderateur moderateur;

    /*----- Constructeur -----*/
    public Justificatif(int id, String type, String fichier) {
        this.id = id;
        this.type = type;
        this.fichier = fichier;
        this.dateDepot = LocalDateTime.now();
        this.statut = EN_ATTENTE;
    }

    /*----- Getters -----*/
    public int getId() { return this.id; }

    public String getType() { return this.type; }

    public String getFichier() { return this.fichier; }

    public String getStatut() { return this.statut; }

    /*----- Méthodes -----*/
    public void attribuerMedecin(Medecin medecin) {
        if (medecin == null) {
            throw new IllegalArgumentException("Le médecin ne peut pas être null.");
        }

        if (this.medecin != null
                && this.medecin.getId() != medecin.getId()) {
            throw new IllegalArgumentException(
                "Ce justificatif appartient déjà à un autre médecin."
            );
        }

        this.medecin = medecin;
    }

    public void accepter() {
        this.statut = VALIDE;
        this.medecin.mettreAJourVerification();
    }

    public void refuser() {
        this.statut = REFUSE;
        this.medecin.mettreAJourVerification();
    }

    /**
     * Accepte un justificatif en attente.

    public void accepter(Moderateur moderateur) {
        if (moderateur != null && this.statut.equals(EN_ATTENTE)) {
            this.moderateur = moderateur;
            this.statut = VALIDE;
            this.dateVerification = LocalDateTime.now();
            this.medecin.mettreAJourVerification();
        }
    }

    /**
     * Refuse un justificatif en précisant le motif.
    public void refuser(Moderateur moderateur, String motif) {
        if (moderateur != null && this.statut.equals(EN_ATTENTE)
                && motif != null && !motif.trim().isEmpty()) {
            this.moderateur = moderateur;
            this.statut = REFUSE;
            this.motifRefus = motif;
            this.dateVerification = LocalDateTime.now();
            this.medecin.mettreAJourVerification();
        }
    }
    */

    /**
     * Vérifie si le justificatif est validé.
     */
    public boolean estValide() {
        return this.statut.equals(VALIDE);
    }

    @Override
    public String toString() {
        return "Justificatif [id=" + id
                + ", type=" + type
                + ", fichier=" + fichier
                + ", dateDepot=" + dateDepot
                + ", statut=" + statut
                + ", medecinId=" + (medecin != null ? medecin.getId() : null)
                + "]";
    }
}