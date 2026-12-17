package model.MainTestUS;

import model.Medecin;
import model.Justificatif;

public class mainUSM8 {

    public static void main(String[] args) {

        Medecin medecin = new Medecin(
                1, "Dupont", "Jean",
                "medecin@example.com", "test123"
        );

        // Test 1 : dépôt d'un diplôme
        Justificatif diplome = new Justificatif(
                1, medecin, "Diplome", "diplome.pdf"
        );

                Medecin medecin2 = new Medecin(
                2, "yvan", "ABC",
                "medecin@example.com", "test123"
        );

        medecin2.deposerJustificatif(diplome);
        //medecin.deposerJustificatif(diplome);

        System.out.println("Test 1 : "
                + (medecin.getJustificatifs().size() == 1
                && medecin.getJustificatifs().contains(diplome)));

        // Test 2 : dépôt d'une certification
        Justificatif certification = new Justificatif(
                2, medecin, "Certification", "certification.pdf"
        );

        medecin.deposerJustificatif(certification);

        System.out.println("Test 2 : "
                + (medecin.getJustificatifs().size() == 2
                && medecin.getJustificatifs().contains(diplome)
                && medecin.getJustificatifs().contains(certification)));

        // Test 3 : justificatifs non validés après le dépôt
        System.out.println("Test 3 : "
                + (!diplome.estValide() && !certification.estValide()));

        // Test 4 : médecin en attente de vérification
        System.out.println("Test 4 : "
                + ("EN_ATTENTE".equals(medecin.getStatutVerification())
                && !medecin.estVerifie()));

        // Test 5 : dépôt d'un justificatif null
        try {
            medecin.deposerJustificatif(null);
            System.out.println("Test 5 : false");
        } catch (IllegalArgumentException e) {
            System.out.println("Test 5 : true");
        }
    }
}