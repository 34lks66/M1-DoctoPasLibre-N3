package model;

import java.util.ArrayList;
import java.util.List;

public class Patient extends Utilisateur {

    /*----- Propriétés -----*/

    private final List<RendezVous> rendezVous;

    /*----- Constructeur -----*/

    public Patient(int id, String nom, String prenom,
                   String email, String motDePasse) {
        super(id, nom, prenom, email, motDePasse);
        this.rendezVous = new ArrayList<>();
    }

    /*----- Méthodes -----*/

    /**
     * Retourne une copie de la liste des rendez-vous.
     */
    public List<RendezVous> getRendezVous() {
        return new ArrayList<>(this.rendezVous);
    }

    /**
     * Ajoute un rendez-vous à la liste du patient.
     */
    void ajouterRendezVous(RendezVous rdv) {
        if (rdv != null && !this.rendezVous.contains(rdv)) {
            this.rendezVous.add(rdv);
        }
    }

    /**
     * Vérifie si le créneau chevauche un rendez-vous confirmé.
     */
    public boolean aConflit(Creneau creneau) {
        return this.rendezVous.stream()
                .filter(rdv -> rdv.estConfirme())
                .anyMatch(rdv -> rdv.getCreneau().chevauche(creneau));
    }

    @Override
    public String getRole() {
        return "PATIENT";
    }
}