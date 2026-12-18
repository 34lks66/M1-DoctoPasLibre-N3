package view.Patient;

import java.util.List;
import java.util.function.Consumer;

import javafx.scene.Node;
import javafx.scene.control.Button;
import javafx.scene.control.ComboBox;
import javafx.scene.control.TextField;
import model.Creneau;
import model.Medecin;
import view.DoctoPasLibreView;
import view.ViewComponents;

public class ReservationView {

    public Node reservation(Medecin medecin, List<Creneau> creneaux,
                            Consumer<DoctoPasLibreView.ReservationSaisie> reserver) {
        ComboBox<Creneau> choixCreneau = new ComboBox<>();
        choixCreneau.getItems().setAll(creneaux);
        TextField motif = ViewComponents.champ("Motif de consultation");
        Button bouton = new Button("Confirmer le rendez-vous");
        bouton.setOnAction(e -> reserver.accept(new DoctoPasLibreView.ReservationSaisie(choixCreneau.getValue(), motif.getText())));
        return ViewComponents.page("Rendez-vous avec Dr " + medecin.getPrenom() + " " + medecin.getNom(),
                ViewComponents.section("Créneaux disponibles", choixCreneau, motif, bouton));
    }  
}
