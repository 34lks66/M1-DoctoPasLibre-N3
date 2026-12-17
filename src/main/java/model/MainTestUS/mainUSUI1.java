package model.MainTestUS;

import model.Medecin;
import model.Patient;
import model.AuthentificationService;

/**
 * US.U.I.1 - Déconnexion
 * Je veux pouvoir me déconnecter de mon compte.
 */
public class mainUSUI1 {
    /*----- Méthode principale de test -----*/
    public static void main(String[] args) {
        AuthentificationService auth = new AuthentificationService();

        /*----- Comptes nécessaires au test -----*/
        Patient patient = auth.inscrirePatient("Dupont", "Alice", "alice@exemple.fr", "1234");
        Medecin medecin = auth.inscrireMedecin("Martin", "Paul", "paul@exemple.fr", "5678");

        System.out.println("------- Déconnexion PATIENT -------");
        auth.seConnecter("alice@exemple.fr", "1234");
        verifier("patient connecté avant", auth.getUtilisateurConnecte() == patient);
        auth.seDeconnecter();
        verifier("patient déconnecté", auth.getUtilisateurConnecte() == null);

        System.out.println("------- Déconnexion MEDECIN -------");
        auth.seConnecter("paul@exemple.fr", "5678");
        verifier("médecin connecté avant", auth.getUtilisateurConnecte() == medecin);
        auth.seDeconnecter();
        verifier("médecin déconnecté", auth.getUtilisateurConnecte() == null);

        System.out.println("------- Après la déconnexion -------");
        auth.seDeconnecter();
        verifier("déconnexion sans être connecté", auth.getUtilisateurConnecte() == null);
        verifier("le compte existe toujours",
                auth.seConnecter("alice@exemple.fr", "1234") == patient);
        auth.seDeconnecter();
        verifier("un autre utilisateur peut se connecter",
                auth.seConnecter("paul@exemple.fr", "5678") == medecin);

        auth.supprimerCompte(medecin);
        verifier("supprimer son compte déconnecte", auth.getUtilisateurConnecte() == null);

        /* ------- Test KO volontaire ------- */
        System.out.println("------- Exemples de KO (volontaires) -------");
        auth.seConnecter("alice@exemple.fr", "1234");
        auth.seDeconnecter();
        verifier("patient encore connecté après déconnexion",
                auth.getUtilisateurConnecte() == patient);
    }

    private static void verifier(String test, boolean ok)
    {
        System.out.println((ok ? "[OK] " : "[KO] ") + test);
    }
}