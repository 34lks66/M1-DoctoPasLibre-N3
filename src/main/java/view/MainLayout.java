package view;

import java.util.function.Consumer;

import javafx.geometry.Insets;
import javafx.scene.Node;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import model.Medecin;
import model.Patient;
import model.Utilisateur;

public class MainLayout {

    public Node creerEntete(Utilisateur utilisateur, Consumer<String> navigation, Runnable deconnexion) {
        Label identite = new Label(utilisateur.getPrenom() + " " + utilisateur.getNom()
                + " · " + utilisateur.getRole());
        identite.setStyle("-fx-font-weight: bold;");
        HBox barre = new HBox(12, new Label("DoctoPasLibre"), identite);
        barre.setPadding(new Insets(16));

        HBox menu = new HBox(8);
        ajouterNavigation(menu, "Mon profil", "profil", navigation);
        if (utilisateur instanceof Medecin) {
            ajouterNavigation(menu, "Spécialités", "specialites", navigation);
            ajouterNavigation(menu, "Disponibilités", "disponibilites", navigation);
            ajouterNavigation(menu, "Honoraires", "honoraires", navigation);
            ajouterNavigation(menu, "Justificatifs", "justificatifs", navigation);
        }
        if (utilisateur instanceof Patient) {
            ajouterNavigation(menu, "Rechercher un médecin", "recherche", navigation);
            ajouterNavigation(menu, "Mes rendez-vous", "rendezvous", navigation);
        }
        Button sortie = new Button("Déconnexion");
        sortie.setOnAction(e -> deconnexion.run());
        menu.getChildren().add(sortie);
        menu.setPadding(new Insets(12, 16, 12, 16));

        VBox haut = new VBox(barre, menu);
        //root.setTop(haut);
        //root.setCenter(ViewComponents.page("Bienvenue", new Label("Choisissez une rubrique dans la barre de navigation.")));
        return haut;
    }

    private static void ajouterNavigation(HBox menu, String libelle, String cle, Consumer<String> navigation) {
        Button bouton = new Button(libelle);
        bouton.setOnAction(e -> navigation.accept(cle));
        menu.getChildren().add(bouton);
    }
}
