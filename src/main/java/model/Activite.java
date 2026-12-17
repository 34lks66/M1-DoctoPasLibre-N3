package model;

import java.util.ArrayList;
import java.util.List;

public class Activite {

    /*----- Propriétés -----*/
    private int id;
    private double tarif;
    private boolean active;

    private Medecin medecin;
    private Specialite specialite;

    private List<Creneau> creneaux;

    /*----- Constructeur -----*/
    public Activite(int id, Medecin medecin, Specialite specialite, double tarif) {
    this.id = id;
    this.medecin = medecin;
    this.specialite = specialite;
    this.tarif = tarif;
    this.creneaux = new ArrayList<>();
    this.active = true;
    }

    /*----- Getters et setters -----*/
    public int getId() { return this.id; }
    
    public double getTarif(){ return this.tarif; }
    public void setTarif(double tarif) {
        if (tarif < 0) {
            throw new IllegalArgumentException("Le tarif ne peut pas être négatif.");
        }

        this.tarif = tarif;
    }

    /*----- Méthodes -----*/
    public Medecin getMedecin() { 
        return medecin;
    }

    public Specialite getSpecialite() {
        return specialite;
    }

    public void activer() {
        this.active = true;
    }

    public void desactiver() {
        this.active = false;
    }

    public boolean estActive() {
        return this.active;
    }

    public void ajouterCreneau(Creneau creneau) {
        this.creneaux.add(creneau);
    }

    public List<Creneau> getCreneaux() {
        return this.creneaux;
    }

    @Override
    public String toString() {
        return "Activite [id=" + id + ", tarif=" + tarif + ", active=" + active + ", specialite=" + specialite + "]";
    }
}
