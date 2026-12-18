package view.Patient;

import java.time.format.DateTimeFormatter;
import java.util.List;

import javafx.scene.Node;
import javafx.scene.control.ListView;
import model.RendezVous;
import view.ViewComponents;

public class RendezVousView {

    public Node rendezVous(List<RendezVous> rendezVous) {
        ListView<String> liste = new ListView<>();
        rendezVous.stream()
                .map(rdv -> rdv.getDebut().format(DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm"))
                        + " · Dr " + rdv.getMedecin().getPrenom() + " " + rdv.getMedecin().getNom()
                        + " · " + rdv.getSpecialite().getNom() + " · " + rdv.getTarif() + " €"
                        + " · " + rdv.getStatut() + " · Motif : " + rdv.getMotif())
                .forEach(liste.getItems()::add);
        return ViewComponents.page("Mes rendez-vous", liste);
    }
}
