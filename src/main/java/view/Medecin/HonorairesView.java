package view.Medecin;

import java.util.List;
import java.util.function.BiConsumer;

import javafx.scene.Node;
import javafx.scene.control.Button;
import javafx.scene.control.ComboBox;
import javafx.scene.control.ListView;
import javafx.scene.control.TextField;
import model.Activite;
import view.ViewComponents;

public class HonorairesView {

    public Node honoraires(List<Activite> activites, BiConsumer<Activite, String> modifier) {
        ComboBox<Activite> choix = new ComboBox<>();
        choix.getItems().setAll(activites);
        TextField tarif = ViewComponents.champ("Nouveau tarif (€)");
        Button bouton = new Button("Mettre à jour les honoraires");
        bouton.setOnAction(e -> modifier.accept(choix.getValue(), tarif.getText()));
        return ViewComponents.page("Honoraires par spécialité",
                ViewComponents.section("Activités et tarifs", new ListView<>(
                        javafx.collections.FXCollections.observableArrayList(activites))),
                ViewComponents.section("Modifier un tarif", choix, tarif, bouton));
    }
}
