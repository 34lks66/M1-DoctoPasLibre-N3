package model;

import java.util.ArrayList;
import java.util.List;

public class Medecin extends Utilisateur {

    /*----- Propriétés -----*/
    private String adresse;
    private String ville;
    private String codePostal;
    private String statutVerification;

    // Un médecin peut exercer plusieurs activités.
    private final List<Activite> activites = new ArrayList<>();

    // Un médecin peut fournir plusieurs justificatifs.
    private final List<Justificatif> justificatifs = new ArrayList<>();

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
        this.adresse = adresse;
        this.ville = ville;
        this.codePostal = codePostal;
    }

    public void modifierAdresse(String adresse, String ville, String codePostal) {
        definirAdresse(adresse, ville, codePostal);
    }

    public Activite ajouterActivite(Specialite specialite, double tarif) {
        if (specialite == null) {
            throw new IllegalArgumentException("La spécialité ne peut pas être null.");
        }
        if (tarif < 0) {
            throw new IllegalArgumentException("Le tarif ne peut pas être négatif.");
        }

        return new Activite(1, this, specialite, tarif);  
    }

    public List<Activite> getActivites() {
        return null;
    }

    public void deposerJustificatif(Justificatif justificatif) {
        if (justificatif == null) {
            throw new IllegalArgumentException("Le justificatif ne peut pas être null.");
        }
        justificatifs.add(justificatif);
    }

    public void mettreAJourVerification() {
    }

    public boolean estVerifie() {
        return false;
    }

    public boolean aConflit(Creneau creneau) {
        if (creneau == null) {
            throw new IllegalArgumentException("Le créneau ne peut pas être null.");
        }
        return true;
    }

    @Override
    public String getRole() {
        return "MEDECIN";
    }

    public List<Justificatif> getJustificatifs() {
        return new ArrayList<>(this.justificatifs);
    }
}