package model.MainTestUS;

import model.Medecin;
import model.Patient;
import model.Utilisateur;
import model.AuthentificationService;

/**
 * US.U.I.2 - Configuration du compte.
 * Je veux pouvoir accéder à la configuration de mon compte.
 */
public class mainUSUI2 {
    /*----- Méthode principale de test -----*/
    public static void main(String[] args) {
        AuthentificationService auth = new AuthentificationService();

        /*----- Comptes nécessaires au test -----*/
        Patient patient = auth.inscrirePatient("Dupont", "Alice", "alice@exemple.fr", "1234");
        Medecin medecin = auth.inscrireMedecin("Martin", "Paul", "paul@exemple.fr", "5678");
        verifier("aucun compte accessible sans connexion", auth.getUtilisateurConnecte() == null);

        System.out.println("------- Consultation du compte -------");
        auth.seConnecter("alice@exemple.fr", "1234");
        Utilisateur compte = auth.getUtilisateurConnecte();
        verifier("accès à son propre compte", compte == patient);
        verifier("informations lisibles", "Dupont".equals(compte.getNom())
                && "Alice".equals(compte.getPrenom())
                && "alice@exemple.fr".equals(compte.getEmail()));
        compte.exporterDonnees();

        System.out.println("------- Modification du profil -------");
        compte.modifierProfil("Durand", "Alicia", "alicia@exemple.fr");
        verifier("nom modifié", "Durand".equals(compte.getNom()));
        verifier("prénom modifié", "Alicia".equals(compte.getPrenom()));
        verifier("email modifié", "alicia@exemple.fr".equals(compte.getEmail()));
        verifier("l'autre compte n'a pas changé", "Martin".equals(medecin.getNom()));

        auth.seDeconnecter();
        verifier("ancien email refusé", auth.seConnecter("alice@exemple.fr", "1234") == null);
        verifier("nouvel email accepté", auth.seConnecter("alicia@exemple.fr", "1234") == patient);

        System.out.println("------- Adresse du MEDECIN -------");
        auth.seDeconnecter();
        auth.seConnecter("paul@exemple.fr", "5678");
        medecin.definirAdresse("1 rue Alsace", "Toulouse", "31000");
        verifier("adresse enregistrée", "1 rue Alsace".equals(medecin.getAdresse()));
        verifier("ville enregistrée", "Toulouse".equals(medecin.getVille()));
        verifier("code postal enregistré", "31000".equals(medecin.getCodePostal()));

        /* ------- Test KO volontaire ------- */
        System.out.println("------- Exemples de KO (volontaires) -------");
        verifier("ancien nom toujours présent", "Dupont".equals(patient.getNom()));
    }

    private static void verifier(String test, boolean ok)
    {
        System.out.println((ok ? "[OK] " : "[KO] ") + test);
    }
}