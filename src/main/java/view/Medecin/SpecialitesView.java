package view.Medecin;

import java.util.List;
import java.util.function.Consumer;

import javafx.scene.Node;
import javafx.scene.control.Button;
import javafx.scene.control.ComboBox;
import javafx.scene.control.ListView;
import javafx.scene.control.TextField;
import model.Activite;
import model.Specialite;
import view.ViewComponents;

public class SpecialitesView {

    public Node specialites(List<Specialite> catalogue, List<Activite> activites,
                           Consumer<String[]> creer, Consumer<String[]> ajouter,
                           Consumer<Activite> retirer) {
        TextField nom = ViewComponents.champ("Nom de la spécialité");
        TextField description = ViewComponents.champ("Description");
        Button boutonCreer = new Button("Créer la spécialité");
        boutonCreer.setOnAction(e -> creer.accept(new String[]{nom.getText(), description.getText()}));

        ComboBox<Specialite> choix = new ComboBox<>();
        choix.getItems().setAll(catalogue);
        ComboBox<Activite> activiteRetrait = new ComboBox<>();
        activiteRetrait.getItems().setAll(activites);
        TextField tarif = ViewComponents.champ("Honoraires (€)");
        Button boutonAjouter = new Button("Ajouter à mon profil");
        boutonAjouter.setOnAction(e -> ajouter.accept(new String[]{
                choix.getValue() == null ? "" : String.valueOf(choix.getValue().getId()), tarif.getText()
        }));
        Button boutonRetirer = new Button("Retirer la spécialité sélectionnée");
        boutonRetirer.setOnAction(e -> {
            if (activiteRetrait.getValue() != null) {
                retirer.accept(activiteRetrait.getValue());
            }
        });
        return ViewComponents.page("Mes spécialités",
                ViewComponents.section("Créer une spécialité du catalogue", nom, description, boutonCreer),
                ViewComponents.section("Associer au profil médical", choix, tarif, boutonAjouter),
                ViewComponents.section("Activités actuelles", new ListView<>(javafx.collections.FXCollections.observableArrayList(activites)),
                        activiteRetrait, boutonRetirer));
    }  
}
