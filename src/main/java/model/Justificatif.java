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
    private final LocalDateTime dateVerification;
    private final String statut;
    private final String motifRefus;

    private final Medecin medecin;
    private final Moderateur moderateur;

    /*----- Constructeur -----*/
    public Justificatif(int id, Medecin medecin, String type, String fichier) {
        this.id = id;
        this.medecin = medecin;
        this.type = type;
        this.fichier = fichier;
        this.dateDepot = LocalDateTime.now();
        this.statut = EN_ATTENTE;
    }

    /*----- Méthodes -----*/

    /**
     * Accepte un justificatif en attente.
     */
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
     */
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

    /**
     * Vérifie si le justificatif est validé.
     */
    public boolean estValide() {
        return this.statut.equals(VALIDE);
    }
}