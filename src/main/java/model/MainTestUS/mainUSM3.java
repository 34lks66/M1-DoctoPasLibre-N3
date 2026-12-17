package model.MainTestUS;

import model.Medecin;
import model.Specialite;
import model.Activite;

public class mainUSM3 {

    public static void main(String[] args) {

        Medecin medecin = new Medecin(
                1, "Dupont", "Jean",
                "medecin@example.com", "test123"
        );

        Specialite cardiologie = new Specialite(
                1, "Cardiologie", "Consultation cardiaque"
        );

        Specialite generale = new Specialite(
                2, "Médecine générale", "Consultation générale"
        );

        // Test 1 : définition d'un tarif
        Activite a1 = medecin.ajouterActivite(cardiologie, 60.0);

        System.out.println("Test 1 : "
                + (a1.getTarif() == 60.0
                && a1.getSpecialite() == cardiologie
                && medecin.getActivites().contains(a1)));

        // Test 2 : tarifs différents selon la spécialité
        Activite a2 = medecin.ajouterActivite(generale, 30.0);

        System.out.println("Test 2 : "
                + (medecin.getActivites().size() == 2
                && a1.getTarif() == 60.0
                && a2.getTarif() == 30.0
                && a2.getSpecialite() == generale
                && medecin.getActivites().contains(a2)));

        // Test 3 : définition d'un tarif de 0 euro
        Specialite pediatrie = new Specialite(
                3, "Pédiatrie", "Consultation des enfants"
        );

        Activite a3 = medecin.ajouterActivite(pediatrie, 0.0);

        System.out.println("Test 3 : " + (a3.getTarif() == 0.0));

        // Test 4 : refus d'un tarif négatif
        try {
            medecin.ajouterActivite(cardiologie, -20.0);
            System.out.println("Test 4 : false");
        } catch (IllegalArgumentException e) {
            System.out.println("Test 4 : true");
        }

        // Test 5 : modification d'un tarif
        a1.setTarif(75.0);

        System.out.println("Test 5 : "
                + (a1.getTarif() == 75.0
                && a2.getTarif() == 30.0));

// Test 6 : modification avec un tarif négatif
        try {
            a1.setTarif(-10.0);
            System.out.println("Test 6 : false");
        } catch (IllegalArgumentException e) {
            System.out.println("Test 6 : " + (a1.getTarif() == 75.0));
        }
    }
}