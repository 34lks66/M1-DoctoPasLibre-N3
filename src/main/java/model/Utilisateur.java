package model;

import java.time.LocalDateTime;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public abstract class Utilisateur {
    /*----- Constante ----- */
    public static final String STATUT_ACTIF = "ACTIF";

    /*----- Propriétés -----*/
    private int id;
    private String nom;
    private String prenom;
    private String email;
    private String motDePasse;
    private String statut; // medecin ou patient ou moderateur
    private LocalDateTime dateCreation;

    /*----- Constructeur -----*/
    public Utilisateur(int id, String nom, String prenom, String email, String motDePasse)
    {
        this.id = id;
        this.nom = nom;
        this.prenom = prenom;
        this.email = email;
        this.motDePasse = motDePasse;
        this.statut = STATUT_ACTIF;
        this.dateCreation = LocalDateTime.now();
    }

    /*----- Getters et setters -----*/
    public int getId() { return this.id; }
    public void setId(int id) { this.id = id; }

    public String getNom() { return this.nom; }
    public void setNom(String nom) { this.nom = nom; }

    public String getPrenom() { return this.prenom; }
    public void setPrenom(String prenom) { this.prenom = prenom; }

    public String getEmail() { return this.email; }
    public void setEmail(String email) { this.email = email; }

    public void setMotDePasse(String motDePasse) { this.motDePasse = motDePasse; }

    public String getStatut() { return this.statut; }

    public LocalDateTime getDateCreation() { return this.dateCreation; }

    /*----- Méthodes -----*/
    public void modifierProfil(String nom, String prenom, String email) {
        verifierChamps(nom, prenom, email);
        this.nom = nom;
        this.prenom = prenom;
        this.email = email;
    }

    // afficher les données personnelles (sans le mot de passe)
    public void exporterDonnees() {
        String export = Stream.of(
                        "id : " + this.id,
                        "rôle : " + getRole(), // polymorphisme
                        "nom : " + this.nom,
                        "prénom : " + this.prenom,
                        "email : " + this.email,
                        "statut : " + this.statut,
                        "créé le : " + this.dateCreation)
                .collect(Collectors.joining("\n"));
        System.out.println(export);
    }

    public boolean estActif() {
        return STATUT_ACTIF.equals(this.statut);
    }

    public abstract String getRole();


    /* ------------------- Methodes ajoutées (absentes du modèle UML) ---------------- */

    public boolean verifierMotDePasse(String saisi) {
        return this.motDePasse.equals(saisi);
    } 


    /*----- Méthodes redéfinies de Object -----*/
    @Override
    public boolean equals(Object o) {
        return this == o || (o instanceof Utilisateur u && this.id == u.id);
    }


    @Override
    public int hashCode() {
        return Integer.hashCode(this.id);
    }

    @Override
    public String toString() {
        return getRole() + " : " + this.prenom + " " + this.nom;
    }

    
    private static void verifierChamps(String... champs) {
        if (Stream.of(champs).anyMatch(c -> c == null || c.isBlank())) {
            throw new IllegalArgumentException("Tous les champs sont obligatoires.");
        }
    }
}