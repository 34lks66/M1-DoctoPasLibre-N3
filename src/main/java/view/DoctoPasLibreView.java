package view;

import java.util.List;
import java.util.function.BiConsumer;
import java.util.function.Consumer;

import javafx.scene.control.Alert;
import javafx.scene.Node;
import javafx.scene.control.Label;
import javafx.scene.layout.BorderPane;
import model.Activite;
import model.Creneau;
import model.Justificatif;
import model.Medecin;
import model.RendezVous;
import model.Specialite;
import model.Utilisateur;
import view.Medecin.DisponibilitesView;
import view.Medecin.HonorairesView;
import view.Medecin.JustificatifsView;
import view.Medecin.SpecialitesView;
import view.Patient.RechercheMedecinView;
import view.Patient.RendezVousView;
import view.Patient.ReservationView;

public class DoctoPasLibreView {

    private final BorderPane root = new BorderPane();

    private final AuthView authView = new AuthView();
    private final MainLayout mainLayout = new MainLayout();

    private final ProfilView profilView = new ProfilView();
    private final SpecialitesView specialitesView = new SpecialitesView();
    private final DisponibilitesView disponibilitesView = new DisponibilitesView();
    private final HonorairesView honorairesView = new HonorairesView();
    private final JustificatifsView justificatifsView = new JustificatifsView();

    private final RechercheMedecinView rechercheView = new RechercheMedecinView();
    private final ReservationView reservationView = new ReservationView();
    private final RendezVousView rendezVousView = new RendezVousView();

    public Node root() {
        return root;
    }

    public void afficherAuthentification(Consumer<String[]> connexion, Consumer<String[]> inscription) {
        root.setCenter(authView.afficher(connexion, inscription));
        root.setTop(null);
    }

    public void afficherContenu(Node contenu) {
        root.setCenter(contenu);
    }

    public void afficherEspace(Utilisateur utilisateur, Consumer<String> navigation, Runnable deconnexion) {
        root.setTop(mainLayout.creerEntete(utilisateur, navigation, deconnexion));
        root.setCenter(ViewComponents.page("Bienvenue", new Label("Choisissez une rubrique dans la barre de navigation.")));
    }

    // PROFIL
    public Node profil(Utilisateur utilisateur, Consumer<String[]> enregistrer) {
        return profilView.profil(utilisateur, enregistrer);
    }

    // MEDECIN
    public Node specialites(List<Specialite> catalogue, List<Activite> activites, Consumer<String[]> creer, Consumer<String[]> ajouter, Consumer<Activite> retirer) {
        return specialitesView.specialites(catalogue, activites, creer, ajouter, retirer);
    }

    public Node disponibilites(List<Activite> activites, List<Creneau> creneaux, BiConsumer<Activite, String[]> ajouter) {
        return disponibilitesView.disponibilites(activites, creneaux, ajouter);
    }

    public Node honoraires(List<Activite> activites, BiConsumer<Activite, String> modifier) {
        return honorairesView.honoraires(activites, modifier);
    }

    public Node justificatifs(List<Justificatif> justificatifs, Consumer<String[]> deposer) {
        return justificatifsView.justificatifs(justificatifs, deposer);
    }

    // PATIENT
    public Node recherche(List<Medecin> medecins, Consumer<String> rechercher, Consumer<Medecin> choisir) {
        return rechercheView.recherche(medecins, rechercher, choisir);
    }

    public Node reservation(Medecin medecin, List<Creneau> creneaux, Consumer<ReservationSaisie> reserver) {
        return reservationView.reservation(medecin, creneaux, reserver);
    }

    public Node rendezVous(List<RendezVous> rendezVous) {
        return rendezVousView.rendezVous(rendezVous);
    }

    public record ReservationSaisie(Creneau creneau, String motif) {}

    public void afficherErreur(String message) {
        Alert alert = new Alert(Alert.AlertType.ERROR);
        alert.setTitle("Erreur");
        alert.setHeaderText(null);
        alert.setContentText(message);
        alert.showAndWait();
    }

    public void afficherInformation(String message) {
        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setTitle("Information");
        alert.setHeaderText(null);
        alert.setContentText(message);
        alert.showAndWait();
    }
}
