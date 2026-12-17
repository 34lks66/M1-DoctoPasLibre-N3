package model;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

public class Creneau {

    /*----- Propriétés -----*/
    private int id;
    private LocalDateTime debut;
    private LocalDateTime fin;
    private int capacite;

    private Activite activite;

    private List<RendezVous> rendezVous;

    /*----- Constructeur -----*/
    public Creneau(int id, Activite activite, LocalDateTime debut, LocalDateTime fin, int capacite) {
        this.id=id;
        this.debut=debut;
        this.fin=fin;
        this.capacite=capacite;
        this.activite=activite;
        this.rendezVous=new ArrayList<>();
    }

    /*----- Getters -----*/
    public int getId() { return this.id; }

    public LocalDateTime getDebut() { return this.debut; }

    public LocalDateTime getFin() { return this.fin; }

    public int getCapacite() { return this.capacite; }

    /*----- Méthodes -----*/
    public Activite getActivite() { return this.activite; }

    public List<RendezVous> getRendezVous() { return this.rendezVous; }

    public int getPlacesRestantes() {
        int compteur=0;
        for (int i=0;i<rendezVous.size();i++){
            if (rendezVous.get(i).estConfirme()){
                compteur+=1;
            }
        }
        return this.capacite-compteur;
    }

    public boolean estDisponible() {
        return getPlacesRestantes()>0;
    }

    public boolean chevauche(Creneau autre){
        return this.debut.isBefore(autre.getFin())
                && this.fin.isAfter(autre.getDebut());
    }

    @Override
    public String toString() {
        return "Creneau [id=" + id + ", debut=" + debut + ", fin=" + fin + ", capacite=" + capacite + "]";
    }
}
