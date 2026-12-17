package model.MainTestUS;

import model.Justificatif;
import model.Medecin;

public class mainUSM8V2 {

    public static void main(String[] args) {

        Medecin medecin = new Medecin(
                1, "Dupont", "Jean",
                "medecin@example.com", "test123"
        );

        Justificatif certification = new Justificatif(1, "certification", "certification.pdf");

        medecin.deposerJustificatif(certification);
        System.out.println(medecin.getJustificatifs());

        // Déposer un justificatif qu'on a déjà déposé
        medecin.deposerJustificatif(certification);
        System.out.println(medecin.getJustificatifs());

        Medecin medecin2 = new Medecin(
            2, "Tonpud", "Naej",
            "medecin@example.com", "test123"
        );

        // Déposer un justificatif qui appartient à un autre médecin
        medecin2.deposerJustificatif(certification);
        System.out.println(medecin2.getJustificatifs());
    }
}
