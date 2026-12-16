package model.MainTestUS;

import model.Specialite;

public class mainUSM1 {
gi
    public static void main(String[] args) {
        // Créer une spécialité
        Specialite specialite =
                new Specialite(1, "Cardiologie", "Spécialité du cœur");

        // Tester le constructeur et les getters
        System.out.println("ID : " + specialite.getId());
        System.out.println("Nom : " + specialite.getNom());
        System.out.println("Description : " + specialite.getDescription());

        // Tester les setters
        specialite.setId(2);
        specialite.setNom("Neurologie");
        specialite.setDescription("Spécialité du système nerveux");

        // Afficher les valeurs après modification
        System.out.println("\nAprès modification :");
        System.out.println("ID : " + specialite.getId());
        System.out.println("Nom : " + specialite.getNom());
        System.out.println("Description : " + specialite.getDescription());
    }
}