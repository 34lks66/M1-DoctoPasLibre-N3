package model.MainTestUS;

import model.Medecin;
import model.Specialite;
import model.Creneau;
import model.Activite;
import java.time.LocalDate;

public class MainUSM2 {

    public static void main(String[] args) {

        // US.M2 - Gestion des disponibilités

        // 1. Création du médecin
        Medecin m1 = new Medecin(
                1,
                "Dupont",
                "Jean",
                "jean.dupont@example.com",
                "mdp123"
        );

        m1.definirAdresse("7 rue de Narbonne", "Toulouse", "31000");
        m1.setStatutVerification("VERIFIE");

        // 2. Création des spécialités
        Specialite s1 = new Specialite(
                1, "Cardiologie", "Consultation cardiaque"
        );

        Specialite s2 = new Specialite(
                2, "Médecine générale", "Consultation générale"
        );

        // 3. Création des activités
        Activite a1 = m1.ajouterActivite(s1, 60);
        Activite a2 = m1.ajouterActivite(s2, 30);

        // 4. Création des créneaux
        LocalDate jour = LocalDate.now().plusDays(1);

        // Cardiologie
        Creneau c1 = new Creneau(1, a1, jour.atTime(9, 0), jour.atTime(9, 30), 1);
        Creneau c2 = new Creneau(2, a1, jour.atTime(9, 30), jour.atTime(10, 0), 1);
        Creneau c3 = new Creneau(3, a1, jour.atTime(10, 0), jour.atTime(10, 30), 1);

        // Médecine générale
        Creneau c4 = new Creneau(4, a2, jour.atTime(14, 0), jour.atTime(15, 0), 2);
        Creneau c5 = new Creneau(5, a2, jour.atTime(15, 0), jour.atTime(16, 0), 2);

        // 5. Ajout des créneaux aux activités
        a1.ajouterCreneau(c1);
        a1.ajouterCreneau(c2);
        a1.ajouterCreneau(c3);

        a2.ajouterCreneau(c4);
        a2.ajouterCreneau(c5);


        // 6. Affichage des disponibilités par spécialité
        System.out.println("Disponibilités du Dr " + m1.getNom());
        System.out.println("Date : " + jour);

        afficherDisponibilites(m1);

        // 7. Test de chevauchement
        System.out.println("\n--- Test de chevauchement ---");

        Creneau c6 = new Creneau(6, a2, jour.atTime(9, 15),
                jour.atTime(9, 45), 1);

        System.out.println("Chevauchement entre c1 et c2 : "
                + c1.chevauche(c2)); // false

        System.out.println("Chevauchement entre c1 et c6 : "
                + c1.chevauche(c6)); // true

        System.out.println("Conflit avec les créneaux du médecin : "
                + m1.aConflit(c6)); // true

        if (!m1.aConflit(c6)) {
            a2.ajouterCreneau(c6);
            System.out.println("Créneau ajouté avec succès.");
        } else {
            System.out.println("Ajout impossible : conflit horaire.");
        }

        // 8. Test de désactivation d'une activité
        System.out.println("\n--- Test de désactivation ---");

        a1.desactiver();

        System.out.println("Cardiologie active : " + a1.estActive());
        System.out.println("Médecine générale active : " + a2.estActive());

        System.out.println("\nDisponibilités après désactivation :");

        afficherDisponibilites(m1);
    }

    // Méthode d'affichage des disponibilités
    public static void afficherDisponibilites(Medecin medecin) {

        for (Activite a : medecin.getActivites()) {

            if (a.estActive()) {

                System.out.println("\nSpécialité : "
                        + a.getSpecialite().getNom());

                System.out.println("Tarif : " + a.getTarif() + " €");

                for (Creneau c : a.getCreneaux()) {

                    if (c.estDisponible()) {

                        System.out.println(
                                c.getDebut().toLocalTime()
                                        + " - " + c.getFin().toLocalTime()
                                        + " | Places restantes : "
                                        + c.getPlacesRestantes()
                        );
                    }
                }
            }
        }
    }
}