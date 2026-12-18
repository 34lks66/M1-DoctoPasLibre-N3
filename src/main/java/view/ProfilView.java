package view;

import java.util.function.Consumer;

import javafx.scene.Node;
import javafx.scene.control.Button;
import javafx.scene.control.TextField;
import javafx.scene.layout.VBox;
import model.Medecin;
import model.Utilisateur;

public class ProfilView {

    public Node profil(Utilisateur utilisateur, Consumer<String[]> enregistrer) {
        TextField nom = ViewComponents.champ("Nom");
        nom.setText(utilisateur.getNom());
        TextField prenom = ViewComponents.champ("Prénom");
        prenom.setText(utilisateur.getPrenom());
        TextField email = ViewComponents.champ("Adresse e-mail");
        email.setText(utilisateur.getEmail());

        VBox elements = new VBox(10, nom, prenom, email);
        if (utilisateur instanceof Medecin medecin) {
            TextField adresse = ViewComponents.champ("Adresse");
            adresse.setText(ViewComponents.valeur(medecin.getAdresse()));
            TextField ville = ViewComponents.champ("Ville");
            ville.setText(ViewComponents.valeur(medecin.getVille()));
            TextField codePostal = ViewComponents.champ("Code postal");
            codePostal.setText(ViewComponents.valeur(medecin.getCodePostal()));
            TextField statut = ViewComponents.champ("Statut verification");
            statut.setText(ViewComponents.valeur(medecin.getStatutVerification()));
            statut.setEditable(false);
            statut.setStyle("-fx-control-inner-background: #E8E8E8;");
            elements.getChildren().addAll(adresse, ville, codePostal, statut);
        }
        Button sauvegarder = new Button("Enregistrer les modifications");
        sauvegarder.setOnAction(e -> {
            String adresse = "";
            String ville = "";
            String codePostal = "";
            if (elements.getChildren().size() > 3) {
                adresse = ((TextField) elements.getChildren().get(3)).getText();
                ville = ((TextField) elements.getChildren().get(4)).getText();
                codePostal = ((TextField) elements.getChildren().get(5)).getText();
            }
            enregistrer.accept(new String[]{
                    nom.getText(), prenom.getText(), email.getText(), adresse, ville, codePostal
            });
        });
        elements.getChildren().add(sauvegarder);
        return ViewComponents.page("Configuration du compte", elements);
    }
}
