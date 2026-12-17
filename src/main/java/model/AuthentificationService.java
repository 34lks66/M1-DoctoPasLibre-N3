package model;

import java.util.ArrayList;
import java.util.List;
import java.util.function.Predicate;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class AuthentificationService {
    /* --------- Propriétés ------------ */
    // stockage en mémoire des utilisateurs (patients et médecins et modérateurs)
    private final List<Utilisateur> utilisateurs = new ArrayList<>();
    private Utilisateur utilisateurConnecte; // null si personne
    private int prochainId = 1;

    // Retourne null si un champ est vide ou si l'email est déjà utilisé
    public Patient inscrirePatient(String nom, String prenom, String email, String motDePasse) {
        if (!champsRemplis(nom, prenom, email, motDePasse))
        {
            return null;
        }
        return ajouter(new Patient(this.prochainId, nom, prenom, email, motDePasse));
    }

    // Retourne null si un champ est vide ou si l'email est déjà utilisé
    public Medecin inscrireMedecin(String nom, String prenom, String email, String motDePasse) {
        if (!champsRemplis(nom, prenom, email, motDePasse))
        {
            return null;
        }
        return ajouter(new Medecin(this.prochainId, nom, prenom, email, motDePasse));
    }

    // Retourne null si l'email ou le mot de passe est incorrect
    public Utilisateur seConnecter(String email, String motDePasse) {
        Predicate<Utilisateur> bonEmail = u -> u.getEmail().equalsIgnoreCase(email);
        Predicate<Utilisateur> bonMotDePasse = u -> u.verifierMotDePasse(motDePasse);

        this.utilisateurConnecte = rechercherUtilisateur(bonEmail.and(bonMotDePasse));
        return this.utilisateurConnecte;
    }

    public void seDeconnecter() {this.utilisateurConnecte = null;}

    public void supprimerCompte(Utilisateur utilisateur) {
        this.utilisateurs.remove(utilisateur);
        if (this.utilisateurConnecte == utilisateur)
        {
            seDeconnecter();
        }
    }

    /* ------------------- Methodes ajoutées (absentes du modèle UML) ---------------- */

    // Méthode générique : ajoute un utilisateur et le retourne avec son type réel et retourne null si l'email est déjà utilisé
    public <T extends Utilisateur> T ajouter(T utilisateur) {
        if (rechercherUtilisateur(u -> u.getEmail().equalsIgnoreCase(utilisateur.getEmail())) != null)
        {
            return null;
        }
        this.utilisateurs.add(utilisateur);
        this.prochainId++;
        return utilisateur;
    }

    // Retourne le premier utilisateur qui respecte le critère, ou null
    public Utilisateur rechercherUtilisateur(Predicate<Utilisateur> critere) {
        List<Utilisateur> trouves = this.utilisateurs.stream()
                .filter(critere)
                .collect(Collectors.toList());
        return trouves.isEmpty() ? null : trouves.get(0);
    }

    public Utilisateur getUtilisateurConnecte() {return this.utilisateurConnecte;}

    // Vérifie que les quatre champs d'une inscription sont remplis et le stream contrôle chaque texte avec allMatch
    private static boolean champsRemplis(String nom, String prenom, String email, String motDePasse) {
        return Stream.of(nom, prenom, email, motDePasse)
                .allMatch(c -> c != null && !c.isBlank());
    }

}
