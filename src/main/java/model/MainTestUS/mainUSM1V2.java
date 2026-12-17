package model.MainTestUS;

import model.Activite;
import model.Medecin;
import model.Specialite;

public class mainUSM1V2 {

    public static void main(String[] args) {

        Medecin medecin = new Medecin(10, "Dupont", "Marie", "marie@example.com", "motDePasse");
        Specialite cardio = new Specialite(1, "Cardiologie", "Spécialité du cœur");
        Specialite pediatrie = new Specialite(2, "Pédiatrie", "Soins des enfants");

        Specialite pediatrie2 = new Specialite(2, "Pédiatrie", "Soins des enfants");


        Activite activiteCardio = medecin.ajouterActivite(cardio, 60.0);
        Activite activitePediatrie = medecin.ajouterActivite(pediatrie, 50.0);
        
        System.out.println("Nombre activité du médecin : " + medecin.getActivites().size());
        System.out.println("Activité : " + medecin.getActivites());

        /**
        System.out.println();
        System.out.println("Ajout d'une spécialité qui existe déjà");
        medecin.ajouterActivite(pediatrie, 50);
        System.out.println("Nombre activité du médecin : " + medecin.getActivites().size());
        System.out.println("Activité : " + medecin.getActivites());
        */

        System.out.println();
        System.out.println("Retirer une spécialité");
        medecin.retirerSpecialite(cardio);
        System.out.println(medecin.getActivites());

        /**
        System.out.println();
        System.out.println("Suspendre la cardiologie");
        activiteCardio.desactiver();
        System.out.println("Activité : " + medecin.getActivites());
        System.out.println("Cardiologie active : " + activiteCardio.estActive());
        */
    }
}