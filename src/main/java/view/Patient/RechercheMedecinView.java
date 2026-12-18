package view.Patient;

import java.util.List;
import java.util.function.Consumer;

import javafx.scene.Node;
import javafx.scene.control.Button;
import javafx.scene.control.ListView;
import javafx.scene.control.TextField;
import model.Medecin;
import view.ViewComponents;

public class RechercheMedecinView {

    public Node recherche(List<Medecin> medecins, Consumer<String> rechercher,
                          Consumer<Medecin> choisir) {
        TextField terme = ViewComponents.champ("Nom, prénom ou ville");
        Button boutonRechercher = new Button("Rechercher");
        boutonRechercher.setOnAction(e -> rechercher.accept(terme.getText()));
        ListView<Medecin> resultats = new ListView<>();
        resultats.getItems().setAll(medecins);
        Button boutonChoisir = new Button("Voir les créneaux");
        boutonChoisir.setOnAction(e -> {
            if (resultats.getSelectionModel().getSelectedItem() != null) {
                choisir.accept(resultats.getSelectionModel().getSelectedItem());
            }
        });
        return ViewComponents.page("Recherche de médecins",
                ViewComponents.section("Recherche", terme, boutonRechercher),
                ViewComponents.section("Résultats", resultats, boutonChoisir));
    }
}
