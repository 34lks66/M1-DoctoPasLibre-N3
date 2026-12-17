package model;

public class Moderateur extends Utilisateur {

    /*----- Constructeur -----*/
    public Moderateur(int id, String nom, String prenom, String email, String motDePasse) {
        super(id, nom, prenom, email, motDePasse);
    }

    /*----- Méthodes -----*/

    /**
     * Accepte un justificatif.
     */
    public void accepterJustificatif(Justificatif justificatif) {
        if (justificatif != null && this.estActif()) {
            //justificatif.accepter(this);
            justificatif.accepter();
        }
    }

    /**
     * Refuse un justificatif.
     */
    public void refuserJustificatif(Justificatif justificatif, String motif) {
        if (justificatif != null && this.estActif()) {
            //justificatif.refuser(this, motif);
            justificatif.refuser();
        }
    }

    @Override
    public String getRole() {
        return "MODERATEUR";
    }
}