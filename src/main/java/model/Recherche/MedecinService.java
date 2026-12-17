package model.Recherche;

import java.util.List;

import model.Medecin;

public class MedecinService {

    /*----- Propriété -----*/
    private List<Medecin> medecins;

    /*----- Constructeur -----*/
    public MedecinService(List<Medecin> medecins) {
        this.medecins = medecins;
    }

    /*----- Méthodes -----*/
    public List<Medecin> rechercher(String mot) {
        Recherche<Medecin> recherche = new Recherche<>();
        return recherche.filtrer(medecins, medecin -> 
            medecin.getPrenom().toLowerCase().contains(mot.toLowerCase())
            || medecin.getNom().toLowerCase().contains(mot.toLowerCase())
            || medecin.getVille().toLowerCase().contains(mot.toLowerCase()));
    }
}
