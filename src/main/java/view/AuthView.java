package view;

import java.util.function.Consumer;

import javafx.scene.Node;
import javafx.geometry.Insets;
import javafx.scene.control.Button;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Priority;
import javafx.scene.layout.VBox;

public class AuthView {

    public Node afficher(Consumer<String[]> connexion, Consumer<String[]> inscription) {
        Label titre = new Label("DoctoPasLibre");
        titre.setStyle("-fx-font-size: 30px; -fx-font-weight: bold;");
        Label demo = new Label("Compte de démonstration : alice@doctopaslibre.fr / demo123");

        TextField emailConnexion = new TextField();
        emailConnexion.setPromptText("Adresse e-mail");
        PasswordField mdpConnexion = new PasswordField();
        mdpConnexion.setPromptText("Mot de passe");
        Button boutonConnexion = new Button("Se connecter");
        boutonConnexion.setDefaultButton(true);
        boutonConnexion.setOnAction(e -> connexion.accept(new String[]{
                emailConnexion.getText(), mdpConnexion.getText()
        }));

        TextField nom = ViewComponents.champ("Nom");
        TextField prenom = ViewComponents.champ("Prénom");
        TextField email = ViewComponents.champ("Adresse e-mail");
        PasswordField motDePasse = new PasswordField();
        motDePasse.setPromptText("Mot de passe");
        ComboBox<String> role = new ComboBox<>();
        role.getItems().addAll("PATIENT", "MEDECIN");
        role.setValue("PATIENT");
        Button boutonInscription = new Button("Créer mon compte");
        boutonInscription.setOnAction(e -> inscription.accept(new String[]{
                role.getValue(), nom.getText(), prenom.getText(), email.getText(), motDePasse.getText()
        }));

        VBox connexionBox = ViewComponents.section("Connexion", emailConnexion, mdpConnexion, boutonConnexion);
        VBox inscriptionBox = ViewComponents.section("Créer un compte", role, nom, prenom, email, motDePasse, boutonInscription);
        HBox formulaires = new HBox(24, connexionBox, inscriptionBox);
        HBox.setHgrow(connexionBox, Priority.ALWAYS);
        HBox.setHgrow(inscriptionBox, Priority.ALWAYS);
        connexionBox.setMaxWidth(Double.MAX_VALUE);
        inscriptionBox.setMaxWidth(Double.MAX_VALUE);

        VBox contenu = new VBox(20, titre, new Label("Votre santé, simplement."), demo, formulaires);
        contenu.setMaxWidth(820);
        contenu.setPadding(new Insets(36));
        //root.setCenter(contenu);
        BorderPane.setMargin(contenu, new Insets(24));
        return contenu;
    }  
}
