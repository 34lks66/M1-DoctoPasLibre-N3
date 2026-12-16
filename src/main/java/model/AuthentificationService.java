package model;

import java.util.ArrayList;
import java.util.List;
//import java.util.Objects;
//import java.util.function.Predicate;

import model.Medecin;
import model.Patient;
import model.Utilisateur;

public class AuthentificationService {
    /* --------- Propriétés ------------ */
    // stockage en mémoire des utilisateurs (patients et médecins)
    /*private final List<Utilisateur> utilisateurs = new ArrayList<>();
    private Utilisateur utilisateurConnecte;
    private int prochainId;*/

    /* --------- Constructeur ------------ */
    // peu etre utile si on veut initialiser des utilisateurs par défaut


    /* --------- Méthodes ------------ */
    // Methode de creation d'un Patient (sous-classe Utilisateur)
    public Patient incrirePatient(int id, String nom, String prenom, String email, String motDePasse) {
        Patient patient = new Patient(id,nom, prenom, email, motDePasse);
        // utilisateurs.add(patient); // Ajoute le patient à la liste des utilisateurs
        return patient;
    }

    // Methode de creation d'un Medecin (sous-classe Utilisateur)
    public Medecin incrireMedecin(int id,String nom, String prenom, String email, String motDePasse) {
        Medecin medecin = new Medecin(id, nom, prenom, email, motDePasse);
        //utilisateurs.add(medecin); // Ajoute le médecin à la liste des utilisateurs
        return medecin;
    }

    /*public Utilisateur rechercherUtilisateur(Predicate<Utilisateur> critere)
    {
        return this.utilisateurs.stream()
                .filter(critere)
                .findFirst()
                .orElse(null);
    }  */

    // Methode de connexion pour un utilisateur (Patient ou Medecin)
    public Utilisateur seConnecter(int id, String email, String motDePasse) {
        // Logique de connexion pour un utilisateur (Patient ou Medecin)
        // Vous pouvez ajouter ici la vérification des informations d'identification
        // et retourner l'utilisateur correspondant si les informations sont correctes.
        /*if (email == null || motDePasse == null) {
            return null; // Retourne null si les informations sont manquantes
        }

        for (Utilisateur u : utilisateurs) {
            // adapte selon la visibilite des getter de classe utilisateur
            if (email.equalsIgnoreCase(u.getEmail()) && motDePasse.equals(u.getMotDePasse())) {
                utilisateurConnecte = u; // Stocke l'utilisateur connecté
                return u; // Retourne l'utilisateur correspondant
            }
        }
            
        // ou 

        Utilisateur trouve = rechercherUtilisateur(u -> email.equalsIgnoreCase(u.getEmail()) && motDePasse.equals(u.getMotDePasse()));*/
        return null; // Remplacez par la logique réelle de connexion
    }

    // 
    public void seDeconnecter() {
        // Logique de déconnexion pour un utilisateur
        // Vous pouvez ajouter ici la logique pour déconnecter l'utilisateur actuel.
        /*if (this.utilisateurConnecte != null && this.utilisateurConnecte.equals(utilisateurConnecte)) {
            this.utilisateurConnecte = null; 
        }*/
    }

    public void supprimerCompte(Utilisateur utilisateur) {
        // Logique pour supprimer le compte d'un utilisateur (Patient ou Medecin)
        // Vous pouvez ajouter ici la logique pour supprimer l'utilisateur de la base de données.
        /*if (utilisateur == null)
        {
            return;
        }

        this.utilisateurs.remove(utilisateur);
        if (Objects.equals(this.utilisateurCourant, utilisateur))
        {
            this.utilisateurCourant = null;
        }*/
    }
}
