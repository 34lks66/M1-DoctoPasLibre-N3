
package model;

import java.util.ArrayList;
import java.util.List;

public class Medecin extends Utilisateur {

    private String adresse;
    private String ville;
    private String codePostal;
    private String statutVerification;

    private final List<Activite> activites = new ArrayList<>();
    private final List<Justificatif> justificatifs = new ArrayList<>();

    public Medecin(int id, String nom, String prenom, String email, String motDePasse) {
        super(id, nom, prenom, email, motDePasse);
        this.statutVerification = "EN_ATTENTE";
    }

    public String getAdresse() {
        return adresse;
    }

    public String getVille() {
        return ville;
    }

    public String getCodePostal() {
        return codePostal;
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

        // Vérifier si le médecin possède déjà cette spécialité
        for (Activite activite : activites) {
            if (activite.getSpecialite().getId() == specialite.getId()
                    && activite.estActive()) {
                throw new IllegalArgumentException("Le médecin possède déjà cette spécialité.");
            }
        }

        int nouvelId = activites.size() + 1;
        Activite activite = new Activite(nouvelId, this, specialite, tarif);
        activites.add(activite);

        return activite;
    }

    // Désactiver une spécialité du médecin
    public void retirerSpecialite(int idSpecialite) {
        boolean specialiteExiste = false;
        for (Activite activite : activites) {
            if (activite.getSpecialite().getId() == idSpecialite) {
                specialiteExiste = true;
                if (activite.estActive()) {
                    activite.desactiver();
                    return;
                }
            }
        }

        if (specialiteExiste) {
            throw new IllegalArgumentException("Cette spécialité est déjà désactivée.");
        }

        throw new IllegalArgumentException("Cette spécialité n'existe pas pour ce médecin.");
    }

    public List<Activite> getActivites() {
        return new ArrayList<>(activites);
    }

    public void deposerJustificatif(Justificatif justificatif) {
        if (justificatif == null) {
            throw new IllegalArgumentException("Le justificatif ne peut pas être null.");
        }

        if (justificatifs.contains(justificatif)) {
            throw new IllegalArgumentException("Ce justificatif a déjà été déposé.");
        }

        justificatif.attribuerMedecin(this);
        justificatifs.add(justificatif);
        mettreAJourVerification();
    }

    public void mettreAJourVerification() {
        for (Justificatif justificatif : justificatifs) {
            if (justificatif.estValide()) {
                statutVerification = "VERIFIE";
                return;
            }
        }

        statutVerification = "EN_ATTENTE";
    }

    public boolean estVerifie() {
        return "VERIFIE".equalsIgnoreCase(statutVerification);
    }

    public boolean aConflit(Creneau creneau) {
        if (creneau == null) {
            throw new IllegalArgumentException("Le créneau ne peut pas être null.");
        }

        for (Activite activite : activites) {
            for (Creneau creneauExistant : activite.getCreneaux()) {
                if (creneauExistant != creneau
                        && creneauExistant.chevauche(creneau)) {
                    return true;
                }
            }
        }

        return false;
    }

    @Override
    public String getRole() {
        return "MEDECIN";
    }

    public List<Justificatif> getJustificatifs() {
        return new ArrayList<>(this.justificatifs);
    }

    @Override
    public String toString() {
        return "Medecin [ID=" + getId() + ", nom=" + getNom() + ", prenom=" + getPrenom() + ", email=" + getEmail()
                + ", role=" + getRole() + ", statutVerification=" + statutVerification + ", activites=" + activites
                + ", adresse=" + adresse + ", ville=" + ville + ", codePostal=" + codePostal + "]";
    }
}
