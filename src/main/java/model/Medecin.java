package model;

import java.util.List;

public class Medecin extends Utilisateur {

    /*----- Propriétés -----*/
    private String adresse;
    private String ville;
    private String codePostal;
    private String statutVerification;

    /*----- Constructeur -----*/
    public Medecin(String adresse, String ville, String codePostal, String statutVerification, int id, String nom, String prenom, String email, String motDePasse) {
        super(id, nom, prenom, email, motDePasse);
        
        this.adresse = adresse;
        this.ville = ville;
        this.codePostal = codePostal;
        this.statutVerification = statutVerification;
    }

    /*----- Méthodes -----*/
    public String getAdresse() {
        return adresse;
    }

    public void setAdresse(String adresse) {
        this.adresse = adresse;
    }

    public String getVille() {
        return ville;
    }

    public void setVille(String ville) {
        this.ville = ville;
    }

    public String getCodePostal() {
        return codePostal;
    }

    public void setCodePostal(String codePostal) {
        this.codePostal = codePostal;
    }

    public String getStatutVerification() {
        return statutVerification;
    }

    public void setStatutVerification(String statutVerification) {
        this.statutVerification = statutVerification;
    }

    public void definirAdresse(String adresse, String ville, String codePostal) {
    }

    public void modifierAdresse(String adresse, String ville, String codePostal) {
    }

    public Activite ajouterActivite(Specialite specialite, double tarif) {
        return null;
    }

    public List<Activite> getActivites() {
        return null;
    }

    public void deposerJustificatif(Justificatif justificatif) {
    }

    public void mettreAJourVerification() {
    }

    public boolean estVerifie() {
        return false;
    }

    public boolean aConflit(Creneau creneau) {
        return false;
    }

    @Override
    public String getRole() {
        return "MEDECIN";
    }
}