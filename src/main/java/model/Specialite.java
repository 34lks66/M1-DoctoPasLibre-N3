package model;

public class Specialite {

    /*----- Propriétés -----*/
    private final int id;
    private String nom;
    private String description;

    /*----- Constructeur -----*/
    public Specialite(int id, String nom, String description) {
        this.id = id;
        this.nom = nom;
        this.description = description;
    }

    /*----- Getters et setters -----*/
    public int getId() { return id; }

    public String getNom() { return nom; }
    public void setNom(String nom) { this.nom = nom; }

    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }

    @Override
    public String toString() {
        return "Specialite [id=" + id
                + ", nom=" + nom
                + ", description=" + description + "]";
    }
}
