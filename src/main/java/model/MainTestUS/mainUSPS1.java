package model.MainTestUS;

import java.util.ArrayList;
import java.util.List;

import model.Medecin;
import model.Recherche.MedecinService;

public class mainUSPS1 {

    public static void main(String[] args) {

        List<Medecin> medecins = new ArrayList<>();
        
        Medecin m1 = new Medecin(1, "Dupont", "Jean", "dupontJean@gmail.com", "123abc");
        Medecin m2 = new Medecin(2, "John", "Marston", "johnMarston@gmail.com", "abc123");
        //m1.definirAdresse("25 rue test", "Toulouse", "31100");
        //m2.definirAdresse("12 rue cascade", "Blagnac", "31700");

        medecins.add(m1);
        medecins.add(m2);

        MedecinService service = new MedecinService(medecins);

        System.out.println("Recherche par ville : Toulouse");
        service.rechercher("Toulouse").forEach(System.out::println);

        System.out.println("Recherche par nom : John");
        service.rechercher("John").forEach(System.out::println);
    }
    
}
