package model.MainTestUS;

import model.Medecin;
import model.Patient;
import model.AuthentificationService;

/**
 * US.U.NI.1 - Création de compte.
 * Je veux pouvoir me créer un compte, en choisissant mon rôle.
 */
public class mainUSUNI1 {
    /*----- Méthode principale de test -----*/
     public static void main(String[] args) {
        AuthentificationService auth = new AuthentificationService();

        System.out.println("------- Compte PATIENT -------");
        Patient patient = auth.inscrirePatient("Dupont", "Alice", "alice@exemple.fr", "1234");
        verifier("compte créé", patient != null);
        verifier("rôle PATIENT", "PATIENT".equals(patient.getRole()));
        verifier("informations enregistrees", "Dupont".equals(patient.getNom())
                && "Alice".equals(patient.getPrenom())
                && "alice@exemple.fr".equals(patient.getEmail()));
        verifier("compte actif et daté", patient.estActif() && patient.getDateCreation() != null);

        System.out.println("------- Compte MEDECIN -------");
        Medecin medecin = auth.inscrireMedecin("Martin", "Paul", "paul@exemple.fr", "5678");
        verifier("compte créé", medecin != null);
        verifier("rôle MEDECIN", "MEDECIN".equals(medecin.getRole()));
        verifier("identifiant différent du patient", medecin.getId() != patient.getId());

        System.out.println("=== 3. Connexion aux comptes créés ===");
        verifier("patient connecté", auth.seConnecter("alice@exemple.fr", "1234") == patient);
        verifier("médecin connecté", auth.seConnecter("paul@exemple.fr", "5678") == medecin);
        verifier("mauvais mot de passe refusé", auth.seConnecter("alice@exemple.fr", "0000") == null);

        System.out.println("------- Créations refusées -------");
        verifier("email déjà utilisé",
                auth.inscrirePatient("A", "B", "alice@exemple.fr", "x") == null);
        verifier("même email en majuscules",
                auth.inscrirePatient("A", "B", "ALICE@EXEMPLE.FR", "x") == null);
        verifier("même email avec un autre rôle",
                auth.inscrireMedecin("A", "B", "alice@exemple.fr", "x") == null);
        verifier("nom vide", auth.inscrirePatient("", "B", "c@exemple.fr", "x") == null);
        verifier("prénom avec des espaces", auth.inscrirePatient("A", "  ", "c@exemple.fr", "x") == null);
        verifier("email absent", auth.inscrireMedecin("A", "B", null, "x") == null);
        verifier("mot de passe vide", auth.inscrireMedecin("A", "B", "c@exemple.fr", "") == null);
    

        /* ------- Test KO volontaire ------- */
        System.out.println("------- Exemples de KO (volontaires) -------");
        verifier("rôle MEDECIN pour un patient", "MEDECIN".equals(patient.getRole()));
        verifier("nom égal à Durand", "Durand".equals(patient.getNom()));
        verifier("connexion avec un mauvais mot de passe",
                auth.seConnecter("alice@exemple.fr", "0000") != null);
        verifier("création avec un email déjà utilisé",
                auth.inscrirePatient("A", "B", "alice@exemple.fr", "x") != null);

        }


    private static void verifier(String test, boolean ok)
    {
        System.out.println((ok ? "[OK] " : "[KO] ") + test);
    }
}
