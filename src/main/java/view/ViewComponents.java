package view;

import javafx.geometry.Insets;
import javafx.scene.Node;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.layout.VBox;

public class ViewComponents {

    private ViewComponents() {}

    public static TextField champ(String invite) {
        TextField champ = new TextField();
        champ.setPromptText(invite);
        return champ;
    }

    public static String valeur(String texte) {
        return texte == null ? "" : texte;
    }

    public static VBox section(String titre, Node... enfants) {
        VBox section = new VBox(10);
        section.setPadding(new Insets(14));
        section.setStyle("-fx-border-color: #d7dce2; -fx-border-radius: 6;");
        section.getChildren().add(new Label(titre));
        section.getChildren().addAll(enfants);
        return section;
    }

    public static VBox page(String titre, Node... contenu) {
        Label enTete = new Label(titre);
        enTete.setStyle("-fx-font-size: 22px; -fx-font-weight: bold;");
        VBox page = new VBox(16);
        page.setPadding(new Insets(24));
        page.getChildren().add(enTete);
        page.getChildren().addAll(contenu);
        return page;
    }  
}
