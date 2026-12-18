package view.Medecin;

import java.util.List;
import java.util.function.Consumer;

import javafx.scene.Node;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.ListView;
import javafx.scene.control.TextField;
import javafx.stage.FileChooser;
import model.Justificatif;
import view.ViewComponents;

public class JustificatifsView {

    public Node justificatifs(List<Justificatif> justificatifs, Consumer<String[]> deposer) {
        TextField type = ViewComponents.champ("Type (diplôme, certification...)");
        TextField fichier = ViewComponents.champ("Nom ou chemin du fichier");
        Button parcourir = new Button("Choisir un fichier");
        parcourir.setOnAction(e -> {
            FileChooser selecteur = new FileChooser();
            selecteur.setTitle("Sélectionner un justificatif");
            java.io.File selection = selecteur.showOpenDialog(fichier.getScene().getWindow());
            if (selection != null) {
                fichier.setText(selection.getAbsolutePath());
            }
        });
        Button bouton = new Button("Déposer le justificatif");
        bouton.setOnAction(e -> deposer.accept(new String[]{type.getText(), fichier.getText()}));
        ListView<Justificatif> liste = new ListView<>();
        liste.getItems().setAll(justificatifs);
        return ViewComponents.page("Mes justificatifs",
                new Label("Le modèle conserve une référence textuelle au fichier, pas le fichier lui-même."),
                ViewComponents.section("Nouveau justificatif", type, fichier, parcourir, bouton),
                ViewComponents.section("Documents déposés", liste));
    }  
}
