package model.MainTestUS;

import java.util.ArrayList;
import java.util.List;

import model.Consentement;
import model.Medecin;
import model.Patient;
import model.Utilisateur;
import model.AuthentificationService;

public class Main_USUNI1
{
    /*----- Méthode principale de test -----*/
    public static void main(String[] args)
    {
        AuthentificationService authService = new AuthentificationService();
        List<Consentement> consentements = new ArrayList<>();
        int prochainConsentementId = 1;

        System.out.println("=== TEST US.U.NI.1 : Création de compte ===");

        // Création d'un compte Patient avec choix explicite du rôle
        Patient patient = authService.inscrirePatient(
                1,
                "Dupont",
                "Alice",
                "alice.dupont@exemple.fr",
                "MotDePasse123!"
        );
        consentements.add(new Consentement(
                prochainConsentementId++,
                patient,
                "GEOLOCALISATION",
                "v1.0",
                true
        ));

        afficherResultatTest(
                "Création Patient non null",
                patient != null
        );
        afficherResultatTest(
                "Rôle Patient bien défini",
                patient != null && "PATIENT".equalsIgnoreCase(patient.getRole())
        );
        afficherResultatTest(
                "Propriétés Patient initialisées (nom, email, dateCreation, actif)",
                patient != null
                        && "Dupont".equals(patient.getNom())
                        && "alice.dupont@exemple.fr".equals(patient.getEmail())
                        && patient.getDateCreation() != null
                        && patient.estActif()
        );

        // Création d'un compte Medecin avec choix explicite du rôle
        Medecin medecin = authService.inscrireMedecin(
                "10 rue des Lilas", 
                "Toulouse", 
                "31000", 
                "EN_ATTENTE", 
                2,    
                "Martin",
                "Paul",
                "dr.martin@exemple.fr",
                "SecretMed456!"
        );
        consentements.add(new Consentement(
                prochainConsentementId++,
                medecin,
                "ESPACE_DOCUMENTS",
                "v1.0",
                false
        ));

        afficherResultatTest(
                "Création Medecin non null",
                medecin != null
        );
        afficherResultatTest(
                "Rôle Medecin bien défini",
                medecin != null && "MEDECIN".equalsIgnoreCase(medecin.getRole())
        );
        afficherResultatTest(
                "Consentements enregistrés séparément pour chaque utilisateur",
                consentements.size() == 2
                        && consentements.get(0).estAccepte()
                        && !consentements.get(1).estAccepte()
        );
    }

    /*----- Utilitaire d'affichage -----*/
    private static void afficherResultatTest(String description, boolean ok)
    {
        System.out.println((ok ? "[OK] " : "[KO] ") + description);
    }
}
