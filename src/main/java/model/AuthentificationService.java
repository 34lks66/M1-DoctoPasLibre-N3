package model;

// normalement on en a pas besoin car nous nous situons déjà dans le package model
import model.Patient; 
import model.Medecin;
import model.Utilisateur;

import java.util.ArrayList;
import java.util.List;

public class AuthentificationService {
    /* --------- Propriétés ------------ */
    // stockage en mémoire des utilisateurs (patients et médecins)
    /*private final List<Utilisateur> utilisateurs = new ArrayList<>();
    private Utilisateur utilisateurConnecte;*/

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
        }*/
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
        /*if (utilisateur != null) {
            utilisateurs.remove(utilisateur); // Supprime l'utilisateur de la liste
            if (utilisateur.equals(utilisateurConnecte)) {
                utilisateurConnecte = null; // Déconnecte l'utilisateur si c'est celui connecté
            }
        }*/
    }
}
