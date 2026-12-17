package model.MainTestUS;

import java.util.ArrayList;
import java.util.List;

import model.Medecin;
import model.Recherche.MedecinService;

public class mainUSPS1 {

    public static void main(String[] args) {

        List<Medecin> medecins = new ArrayList<>();

        //medecins.add(new Medecin("25 rue test", "Toulouse", "31100", "valide", 1, "Dupont", "Jean", "dupontJean@gmail.com", "123abc"));
        //medecins.add(new Medecin("12 rue cascade", "Blagnac", "31700", "valide", 2, "John", "Marston", "johnMarston@gmail.com", "abc123"));

        medecins.add(new Medecin(1, "Dupont", "Jean", "dupontJean@gmail.com", "123abc"));
        medecins.add(new Medecin(2, "John", "Marston", "johnMarston@gmail.com", "abc123"));

        MedecinService service = new MedecinService(medecins);

        System.out.println("Recherche par ville : Toulouse");
        service.rechercher("Toulouse").forEach(System.out::println);

        System.out.println("Recherche par nom : John");
        service.rechercher("John").forEach(System.out::println);
    }
    
}
