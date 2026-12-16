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
    public Creneau(int id,Activite activite,LocalDateTime debut,LocalDateTime fin,int capacite){
        this.id=id;
        this.debut=debut;
        this.fin=fin;
        this.capacite=capacite;
        this.activite=activite;
        this.rendezVous=new ArrayList<>();
    }

    /*----- Méthodes -----*/
    public Activite getActivite() {
        return this.activite;
    }

    public LocalDateTime getDebut() {
        return this.debut;
    }

    public LocalDateTime getFin() {
        return this.fin;
    }

    public List<RendezVous> getRendezVous() {
        return this.rendezVous;
    }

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
}
