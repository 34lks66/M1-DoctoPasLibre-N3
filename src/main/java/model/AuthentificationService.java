package model;

public class AuthentificationService {
    public Patient incrirePatient(String nom, String prenom, String email, String motDePasse) {
        Patient patient = new Patient(nom, prenom, email, motDePasse);
        return patient;
    }

    public Medecin incrireMedecin(String nom, String prenom, String email, String motDePasse) {
        Medecin medecin = new Medecin(nom, prenom, email, motDePasse);
        return medecin;
    }

    public Utilisateur seConnecter(String email, String motDePasse) {
        // Logique de connexion pour un utilisateur (Patient ou Medecin)
        // Vous pouvez ajouter ici la vérification des informations d'identification
        // et retourner l'utilisateur correspondant si les informations sont correctes.
        return null; // Remplacez par la logique réelle de connexion
    }

    public void seDeconnecter() {
        // Logique de déconnexion pour un utilisateur
        // Vous pouvez ajouter ici la logique pour déconnecter l'utilisateur actuel.
    }

    public void supprimerCompte(Utilisateur utilisateur) {
        // Logique pour supprimer le compte d'un utilisateur (Patient ou Medecin)
        // Vous pouvez ajouter ici la logique pour supprimer l'utilisateur de la base de données.
    }
}
