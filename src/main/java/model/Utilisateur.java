package model;

import java.time.LocalDateTime;

public abstract class Utilisateur
{
    /*----- Propriétés -----*/
    private int id;
    private String nom;
    private String prenom;
    private String email;
    private String motDePasse;
    //private String statut; // medecin ou patient ou moderateur
    private LocalDateTime dateCreation;

    /*----- Constructeurs -----*/
    public Utilisateur(int id, String nom, String prenom, String email, String motDePasse)
    {
        this.id = id;
        this.nom = nom;
        this.prenom = prenom;
        this.email = email;
        this.motDePasse = motDePasse;
        //this.statut = "ACTIF";
        this.dateCreation = LocalDateTime.now();
    }

    /*----- Accesseurs et mutateurs -----*/
    public int getId() { return this.id; }
    public void setId(int id) { this.id = id; }

    public String getNom() { return this.nom; }
    public void setNom(String nom) { this.nom = nom; }

    public String getPrenom() { return this.prenom; }
    public void setPrenom(String prenom) { this.prenom = prenom; }

    public String getEmail() { return this.email; }
    public void setEmail(String email) { this.email = email; }

    public void setMotDePasse(String motDePasse) { this.motDePasse = motDePasse; }

    //public String getStatut() { return this.statut; }
    //public void setStatut(String statut) { this.statut = statut; }

    public LocalDateTime getDateCreation() { return this.dateCreation; }

    /*----- Méthodes -----*/
    /*public boolean verifierMotDePasse(String motDePasseSaisi) {
        if (this.motDePasse == null || motDePasseSaisi == null)
        {
            return false;
        }
        return this.motDePasse.equals(motDePasseSaisi);
    } */

    public void modifierProfil(String nom, String prenom, String email)
    {
        this.nom = nom;
        this.prenom = prenom;
        this.email = email;
    }

    public void exporterDonnees()
    {
        // À compléter selon le format d'export souhaité
    }

    public boolean estActif()
    {
        //return "ACTIF".equalsIgnoreCase(this.statut);
        return false; // Remplacer par la logique réelle
    }

    public abstract String getRole();
}