
package model.MainTestUS;

import model.Activite;
import model.Medecin;
import model.Specialite;

public class mainUSM1V3 {

    public static void main(String[] args) {

        Medecin medecin = new Medecin(10, "Dupont", "Marie", "marie@example.com", "motDePasse");

        Specialite cardio = new Specialite(1, "Cardiologie", "Spécialité du cœur");
        Specialite pediatrie = new Specialite(2, "Pédiatrie", "Soins des enfants");


        // 1. Ajouter deux spécialités
        System.out.println("===== 1. Ajouter des spécialités =====");

        Activite activiteCardio = medecin.ajouterActivite(cardio, 60.0);
        Activite activitePediatrie = medecin.ajouterActivite(pediatrie, 50.0);

        System.out.println("Nombre d'activités : " + medecin.getActivites().size());
        System.out.println("Activités : " + medecin.getActivites());


        // 2. Tester l'ajout d'une spécialité déjà existante
        System.out.println("\n===== 2. Tester les doublons =====");

        try {
            medecin.ajouterActivite(pediatrie, 50);
        } catch (IllegalArgumentException e) {
            System.out.println("Erreur : " + e.getMessage());
        }

        System.out.println("Nombre d'activités : " + medecin.getActivites().size());


        // 3. Désactiver la cardiologie
        System.out.println("\n===== 3. Retirer la cardiologie =====");

        try {
            medecin.retirerSpecialite(1);
            System.out.println("Cardiologie désactivée avec succès.");
        } catch (IllegalArgumentException e) {
            System.out.println("Erreur : " + e.getMessage());
        }

        System.out.println("Cardiologie active : " + activiteCardio.estActive());


        // 4. Consulter l'état des spécialités
        System.out.println("\n===== 4. Consulter les spécialités =====");

        for (Activite activite : medecin.getActivites()) {
            System.out.println(
                activite.getSpecialite().getNom() + " : "
                + (activite.estActive() ? "ACTIF" : "INACTIF")
            );
        }


        // 5. Essayer de désactiver une spécialité déjà désactivée
        System.out.println("\n===== 5. Tester une deuxième désactivation =====");

        try {
            medecin.retirerSpecialite(1);
        } catch (IllegalArgumentException e) {
            System.out.println("Erreur : " + e.getMessage());
        }


        // 6. Essayer de retirer une spécialité inexistante
        System.out.println("\n===== 6. Tester une spécialité inexistante =====");

        try {
            medecin.retirerSpecialite(99);
        } catch (IllegalArgumentException e) {
            System.out.println("Erreur : " + e.getMessage());
        }


        // 7. Ajouter à nouveau la cardiologie
        System.out.println("\n===== 7. Ajouter à nouveau la cardiologie =====");

        try {
            Activite nouvelleCardio = medecin.ajouterActivite(cardio, 70.0);
            System.out.println("Cardiologie ajoutée à nouveau avec succès.");
            System.out.println("Nouvelle cardiologie active : " + nouvelleCardio.estActive());
        } catch (IllegalArgumentException e) {
            System.out.println("Erreur : " + e.getMessage());
        }


        // 8. Afficher l'état final de toutes les activités
        System.out.println("\n===== 8. État final des activités =====");

        for (Activite activite : medecin.getActivites()) {
            System.out.println(
                activite.getSpecialite().getNom() + " : "
                + (activite.estActive() ? "ACTIF" : "INACTIF")
                + " | Tarif : " + activite.getTarif()
            );
        }

        System.out.println("\nNombre total d'activités : " + medecin.getActivites().size());

    }
}
