package view.Medecin;

import java.time.LocalDate;
import java.util.List;
import java.util.function.BiConsumer;

import javafx.scene.Node;
import javafx.scene.control.Button;
import javafx.scene.control.ComboBox;
import javafx.scene.control.DatePicker;
import javafx.scene.control.ListView;
import javafx.scene.control.TextField;
import model.Activite;
import model.Creneau;
import view.ViewComponents;

public class DisponibilitesView {

    public Node disponibilites(List<Activite> activites, List<Creneau> creneaux,
                              BiConsumer<Activite, String[]> ajouter) {
        ComboBox<Activite> choixActivite = new ComboBox<>();
        choixActivite.getItems().setAll(activites);
        DatePicker date = new DatePicker(LocalDate.now().plusDays(1));
        TextField debut = ViewComponents.champ("Début (HH:mm)");
        debut.setText("09:00");
        TextField fin = ViewComponents.champ("Fin (HH:mm)");
        fin.setText("09:30");
        TextField capacite = ViewComponents.champ("Nombre de places");
        capacite.setText("1");
        Button boutonAjouter = new Button("Ajouter le créneau");
        boutonAjouter.setOnAction(e -> ajouter.accept(choixActivite.getValue(), new String[]{
                date.getValue() == null ? "" : date.getValue().toString(),
                debut.getText(), fin.getText(), capacite.getText()
        }));
        ListView<Creneau> liste = new ListView<>();
        liste.getItems().setAll(creneaux);
        return ViewComponents.page("Gérer les disponibilités",
                ViewComponents.section("Nouvelle disponibilité", choixActivite, date, debut, fin, capacite, boutonAjouter),
                ViewComponents.section("Créneaux existants", liste));
    }  
}
