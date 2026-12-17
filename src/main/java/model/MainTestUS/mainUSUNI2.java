package model.MainTestUS;

import model.Medecin;
import model.Patient;
import model.AuthentificationService;

/**
 * US.U.NI.2 - Connexion
 * Je veux pouvoir me connecter au site.
 */
public class mainUSUNI2 {
    /*----- Méthode principale de test -----*/
    public static void main(String[] args) {
        AuthentificationService auth = new AuthentificationService();

        /*----- Comptes nécessaires au test -----*/
        Patient patient = auth.inscrirePatient("Dupont", "Alice", "alice@exemple.fr", "Secret1");
        Medecin medecin = auth.inscrireMedecin("Martin", "Paul", "paul@exemple.fr", "5678");
        verifier("personne n'est connecté au départ", auth.getUtilisateurConnecte() == null);

        System.out.println("------- Connexion PATIENT -------");
        verifier("patient connecté", auth.seConnecter("alice@exemple.fr", "Secret1") == patient);
        verifier("utilisateur connecté mémorisé", auth.getUtilisateurConnecte() == patient);
        auth.seDeconnecter();
        verifier("déconnexion", auth.getUtilisateurConnecte() == null);

        System.out.println("------- Connexion MEDECIN -------");
        verifier("médecin connecté", auth.seConnecter("paul@exemple.fr", "5678") == medecin);
        verifier("rôle MEDECIN reconnu",
                "MEDECIN".equals(auth.getUtilisateurConnecte().getRole()));
        auth.seDeconnecter();
        verifier("email en majuscules accepté",
                auth.seConnecter("ALICE@EXEMPLE.FR", "Secret1") == patient);
        auth.seDeconnecter();

        System.out.println("------- Connexions refusées -------");
        verifier("mauvais mot de passe", auth.seConnecter("alice@exemple.fr", "0000") == null);
        verifier("mot de passe en minuscules", auth.seConnecter("alice@exemple.fr", "secret1") == null);
        verifier("mot de passe d'un autre compte", auth.seConnecter("alice@exemple.fr", "5678") == null);
        verifier("email inconnu", auth.seConnecter("inconnu@exemple.fr", "Secret1") == null);
        verifier("champs vides", auth.seConnecter("", "") == null);
        verifier("champs absents", auth.seConnecter(null, null) == null);
        verifier("personne n'est connecté après un échec", auth.getUtilisateurConnecte() == null);

        auth.supprimerCompte(patient);
        verifier("compte supprimé", auth.seConnecter("alice@exemple.fr", "Secret1") == null);

        /* ------- Test KO volontaire ------- */
        System.out.println("------- Exemples de KO (volontaires) -------");
        verifier("connexion avec un mauvais mot de passe",
                auth.seConnecter("paul@exemple.fr", "0000") != null);
        verifier("connexion d'un compte supprimé",
                auth.seConnecter("alice@exemple.fr", "Secret1") != null);
    }

    private static void verifier(String test, boolean ok)
    {
        System.out.println((ok ? "[OK] " : "[KO] ") + test);
    }
}