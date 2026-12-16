package model.MainTestUS;

import java.time.LocalDateTime;

import model.Activite;
import model.Creneau;
import model.Justificatif;
import model.Medecin;
import model.Moderateur;
import model.Specialite;

public class mainUSM1 {

    public static void main(String[] args) {

        System.out.println("===== Test de Specialite =====");

        Specialite specialite =
                new Specialite(1, "Cardiologie", "Spécialité du cœur");

        System.out.println("ID : " + specialite.getId());
        System.out.println("Nom : " + specialite.getNom());
        System.out.println("Description : " + specialite.getDescription());

        specialite.setNom("Neurologie");
        specialite.setDescription("Spécialité du système nerveux");

        System.out.println("\nAprès modification :");
        System.out.println("ID : " + specialite.getId());
        System.out.println("Nom : " + specialite.getNom());
        System.out.println("Description : " + specialite.getDescription());


        System.out.println("\n===== Test de Medecin =====");

        Medecin medecin = new Medecin(
                10,
                "Dupont",
                "Marie",
                "marie@example.com",
                "motDePasse"
        );

        System.out.println("Rôle : " + medecin.getRole());

        // Adresse
        medecin.definirAdresse("12 rue de Paris", "Lyon", "69000");

        System.out.println("\nAdresse : " + medecin.getAdresse());
        System.out.println("Ville : " + medecin.getVille());
        System.out.println("Code postal : " + medecin.getCodePostal());

        medecin.modifierAdresse("25 avenue Victor Hugo", "Paris", "75016");

        System.out.println("\nAprès modifierAdresse :");
        System.out.println("Adresse : " + medecin.getAdresse());
        System.out.println("Ville : " + medecin.getVille());
        System.out.println("Code postal : " + medecin.getCodePostal());

        // Activité
        Specialite cardiologie =
                new Specialite(2, "Cardiologie", "Spécialité du cœur");

        Activite activite = medecin.ajouterActivite(cardiologie, 60.0);

        System.out.println("\nActivité :");
        System.out.println("Médecin : " + activite.getMedecin().getNom());
        System.out.println("Spécialité : " + activite.getSpecialite().getNom());
        System.out.println("Tarif : " + activite.getTarif());
        System.out.println("Nombre d'activités : " + medecin.getActivites().size());

        // Conflit de créneaux
        Creneau creneau1 = new Creneau(
                1,
                activite,
                LocalDateTime.of(2026, 12, 17, 9, 0),
                LocalDateTime.of(2026, 12, 17, 10, 0),
                1
        );

        activite.ajouterCreneau(creneau1);

        Creneau creneau2 = new Creneau(
                2,
                activite,
                LocalDateTime.of(2026, 12, 17, 9, 30),
                LocalDateTime.of(2026, 12, 17, 10, 30),
                1
        );

        System.out.println("\nConflit entre les créneaux : "
                + medecin.aConflit(creneau2));

        // Vérification du médecin
        medecin.setStatutVerification("EN_ATTENTE");

        System.out.println("\nStatut : " + medecin.getStatutVerification());
        System.out.println("Médecin vérifié : " + medecin.estVerifie());

        Justificatif justificatif = new Justificatif(
                1,
                medecin,
                "Diplôme",
                "diplome.pdf"
        );

        medecin.deposerJustificatif(justificatif);

        Moderateur moderateur = new Moderateur(
                20,
                "Bernard",
                "Paul",
                "paul@example.com",
                "motDePasse"
        );

        justificatif.accepter(moderateur);

        System.out.println("\nAprès acceptation du justificatif :");
        System.out.println("Statut : " + medecin.getStatutVerification());
        System.out.println("Médecin vérifié : " + medecin.estVerifie());
    }
}