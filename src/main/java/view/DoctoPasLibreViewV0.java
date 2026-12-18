package view;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.List;
import java.util.function.BiConsumer;
import java.util.function.Consumer;

import javafx.geometry.Insets;
import javafx.scene.Node;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.ComboBox;
import javafx.scene.control.DatePicker;
import javafx.scene.control.Label;
import javafx.scene.control.ListView;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Priority;
import javafx.scene.layout.VBox;
import javafx.stage.FileChooser;
import model.Activite;
import model.Creneau;
import model.Justificatif;
import model.Medecin;
import model.Patient;
import model.RendezVous;
import model.Specialite;
import model.Utilisateur;

public class DoctoPasLibreViewV0 {
    private final BorderPane root = new BorderPane();

    public Node root() {
        return root;
    }

    public void afficherAuthentification(Consumer<String[]> connexion, Consumer<String[]> inscription) {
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

        TextField nom = champ("Nom");
        TextField prenom = champ("Prénom");
        TextField email = champ("Adresse e-mail");
        PasswordField motDePasse = new PasswordField();
        motDePasse.setPromptText("Mot de passe");
        ComboBox<String> role = new ComboBox<>();
        role.getItems().addAll("PATIENT", "MEDECIN");
        role.setValue("PATIENT");
        Button boutonInscription = new Button("Créer mon compte");
        boutonInscription.setOnAction(e -> inscription.accept(new String[]{
                role.getValue(), nom.getText(), prenom.getText(), email.getText(), motDePasse.getText()
        }));

        VBox connexionBox = section("Connexion", emailConnexion, mdpConnexion, boutonConnexion);
        VBox inscriptionBox = section("Créer un compte", role, nom, prenom, email, motDePasse, boutonInscription);
        HBox formulaires = new HBox(24, connexionBox, inscriptionBox);
        HBox.setHgrow(connexionBox, Priority.ALWAYS);
        HBox.setHgrow(inscriptionBox, Priority.ALWAYS);
        connexionBox.setMaxWidth(Double.MAX_VALUE);
        inscriptionBox.setMaxWidth(Double.MAX_VALUE);

        VBox contenu = new VBox(20, titre, new Label("Votre santé, simplement."), demo, formulaires);
        contenu.setMaxWidth(820);
        contenu.setPadding(new Insets(36));
        root.setCenter(contenu);
        BorderPane.setMargin(contenu, new Insets(24));
    }

    public void afficherEspace(Utilisateur utilisateur, Consumer<String> navigation, Runnable deconnexion) {
        Label identite = new Label(utilisateur.getPrenom() + " " + utilisateur.getNom()
                + " · " + utilisateur.getRole());
        identite.setStyle("-fx-font-weight: bold;");
        HBox barre = new HBox(12, new Label("DoctoPasLibre"), identite);
        barre.setPadding(new Insets(16));

        HBox menu = new HBox(8);
        ajouterNavigation(menu, "Mon profil", "profil", navigation);
        if (utilisateur instanceof Medecin) {
            ajouterNavigation(menu, "Spécialités", "specialites", navigation);
            ajouterNavigation(menu, "Disponibilités", "disponibilites", navigation);
            ajouterNavigation(menu, "Honoraires", "honoraires", navigation);
            ajouterNavigation(menu, "Justificatifs", "justificatifs", navigation);
        }
        if (utilisateur instanceof Patient) {
            ajouterNavigation(menu, "Rechercher un médecin", "recherche", navigation);
            ajouterNavigation(menu, "Mes rendez-vous", "rendezvous", navigation);
        }
        Button sortie = new Button("Déconnexion");
        sortie.setOnAction(e -> deconnexion.run());
        menu.getChildren().add(sortie);
        menu.setPadding(new Insets(12, 16, 12, 16));

        VBox haut = new VBox(barre, menu);
        root.setTop(haut);
        root.setCenter(page("Bienvenue", new Label("Choisissez une rubrique dans la barre de navigation.")));
    }

    public void afficherContenu(Node contenu) {
        root.setCenter(contenu);
    }

    public Node profil(Utilisateur utilisateur, Consumer<String[]> enregistrer) {
        TextField nom = champ("Nom");
        nom.setText(utilisateur.getNom());
        TextField prenom = champ("Prénom");
        prenom.setText(utilisateur.getPrenom());
        TextField email = champ("Adresse e-mail");
        email.setText(utilisateur.getEmail());

        VBox elements = new VBox(10, nom, prenom, email);
        if (utilisateur instanceof Medecin medecin) {
            TextField adresse = champ("Adresse");
            adresse.setText(valeur(medecin.getAdresse()));
            TextField ville = champ("Ville");
            ville.setText(valeur(medecin.getVille()));
            TextField codePostal = champ("Code postal");
            codePostal.setText(valeur(medecin.getCodePostal()));
            elements.getChildren().addAll(adresse, ville, codePostal);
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
        return page("Configuration du compte", elements);
    }

    public Node specialites(List<Specialite> catalogue, List<Activite> activites,
                           Consumer<String[]> creer, Consumer<String[]> ajouter,
                           Consumer<Activite> retirer) {
        TextField nom = champ("Nom de la spécialité");
        TextField description = champ("Description");
        Button boutonCreer = new Button("Créer la spécialité");
        boutonCreer.setOnAction(e -> creer.accept(new String[]{nom.getText(), description.getText()}));

        ComboBox<Specialite> choix = new ComboBox<>();
        choix.getItems().setAll(catalogue);
        ComboBox<Activite> activiteRetrait = new ComboBox<>();
        activiteRetrait.getItems().setAll(activites);
        TextField tarif = champ("Honoraires (€)");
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
        return page("Mes spécialités",
                section("Créer une spécialité du catalogue", nom, description, boutonCreer),
                section("Associer au profil médical", choix, tarif, boutonAjouter),
                section("Activités actuelles", new ListView<>(javafx.collections.FXCollections.observableArrayList(activites)),
                        activiteRetrait, boutonRetirer));
    }

    public Node disponibilites(List<Activite> activites, List<Creneau> creneaux,
                              BiConsumer<Activite, String[]> ajouter) {
        ComboBox<Activite> choixActivite = new ComboBox<>();
        choixActivite.getItems().setAll(activites);
        DatePicker date = new DatePicker(LocalDate.now().plusDays(1));
        TextField debut = champ("Début (HH:mm)");
        debut.setText("09:00");
        TextField fin = champ("Fin (HH:mm)");
        fin.setText("09:30");
        TextField capacite = champ("Nombre de places");
        capacite.setText("1");
        Button boutonAjouter = new Button("Ajouter le créneau");
        boutonAjouter.setOnAction(e -> ajouter.accept(choixActivite.getValue(), new String[]{
                date.getValue() == null ? "" : date.getValue().toString(),
                debut.getText(), fin.getText(), capacite.getText()
        }));
        ListView<Creneau> liste = new ListView<>();
        liste.getItems().setAll(creneaux);
        return page("Gérer les disponibilités",
                section("Nouvelle disponibilité", choixActivite, date, debut, fin, capacite, boutonAjouter),
                section("Créneaux existants", liste));
    }

    public Node honoraires(List<Activite> activites, BiConsumer<Activite, String> modifier) {
        ComboBox<Activite> choix = new ComboBox<>();
        choix.getItems().setAll(activites);
        TextField tarif = champ("Nouveau tarif (€)");
        Button bouton = new Button("Mettre à jour les honoraires");
        bouton.setOnAction(e -> modifier.accept(choix.getValue(), tarif.getText()));
        return page("Honoraires par spécialité",
                section("Activités et tarifs", new ListView<>(
                        javafx.collections.FXCollections.observableArrayList(activites))),
                section("Modifier un tarif", choix, tarif, bouton));
    }

    public Node justificatifs(List<Justificatif> justificatifs, Consumer<String[]> deposer) {
        TextField type = champ("Type (diplôme, certification...)");
        TextField fichier = champ("Nom ou chemin du fichier");
        Button parcourir = new Button("Choisir un fichier");
        parcourir.setOnAction(e -> {
            FileChooser selecteur = new FileChooser();
            selecteur.setTitle("Sélectionner un justificatif");
            java.io.File selection = selecteur.showOpenDialog(root.getScene().getWindow());
            if (selection != null) {
                fichier.setText(selection.getAbsolutePath());
            }
        });
        Button bouton = new Button("Déposer le justificatif");
        bouton.setOnAction(e -> deposer.accept(new String[]{type.getText(), fichier.getText()}));
        ListView<Justificatif> liste = new ListView<>();
        liste.getItems().setAll(justificatifs);
        return page("Mes justificatifs",
                new Label("Le modèle conserve une référence textuelle au fichier, pas le fichier lui-même."),
                section("Nouveau justificatif", type, fichier, parcourir, bouton),
                section("Documents déposés", liste));
    }

    public Node recherche(List<Medecin> medecins, Consumer<String> rechercher,
                          Consumer<Medecin> choisir) {
        TextField terme = champ("Nom, prénom ou ville");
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
        return page("Recherche de médecins",
                section("Recherche", terme, boutonRechercher),
                section("Résultats", resultats, boutonChoisir));
    }

    public Node reservation(Medecin medecin, List<Creneau> creneaux,
                            Consumer<ReservationSaisie> reserver) {
        ComboBox<Creneau> choixCreneau = new ComboBox<>();
        choixCreneau.getItems().setAll(creneaux);
        TextField motif = champ("Motif de consultation");
        Button bouton = new Button("Confirmer le rendez-vous");
        bouton.setOnAction(e -> reserver.accept(new ReservationSaisie(choixCreneau.getValue(), motif.getText())));
        return page("Rendez-vous avec Dr " + medecin.getPrenom() + " " + medecin.getNom(),
                section("Créneaux disponibles", choixCreneau, motif, bouton));
    }

    public Node rendezVous(List<RendezVous> rendezVous) {
        ListView<String> liste = new ListView<>();
        rendezVous.stream()
                .map(rdv -> rdv.getDebut().format(DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm"))
                        + " · Dr " + rdv.getMedecin().getPrenom() + " " + rdv.getMedecin().getNom()
                        + " · " + rdv.getSpecialite().getNom() + " · " + rdv.getTarif() + " €"
                        + " · " + rdv.getStatut() + " · Motif : " + rdv.getMotif())
                .forEach(liste.getItems()::add);
        return page("Mes rendez-vous", liste);
    }

    public void afficherErreur(String message) {
        Alert alerte = new Alert(Alert.AlertType.ERROR);
        alerte.setTitle("Action impossible");
        alerte.setHeaderText(null);
        alerte.setContentText(message);
        alerte.showAndWait();
    }

    public void afficherInformation(String message) {
        Alert alerte = new Alert(Alert.AlertType.INFORMATION);
        alerte.setTitle("DoctoPasLibre");
        alerte.setHeaderText(null);
        alerte.setContentText(message);
        alerte.showAndWait();
    }

    private static void ajouterNavigation(HBox menu, String libelle, String cle,
                                          Consumer<String> navigation) {
        Button bouton = new Button(libelle);
        bouton.setOnAction(e -> navigation.accept(cle));
        menu.getChildren().add(bouton);
    }

    private static TextField champ(String invite) {
        TextField champ = new TextField();
        champ.setPromptText(invite);
        return champ;
    }

    private static String valeur(String texte) {
        return texte == null ? "" : texte;
    }

    private static VBox section(String titre, Node... enfants) {
        VBox section = new VBox(10);
        section.setPadding(new Insets(14));
        section.setStyle("-fx-border-color: #d7dce2; -fx-border-radius: 6;");
        section.getChildren().add(new Label(titre));
        section.getChildren().addAll(enfants);
        return section;
    }

    private static VBox page(String titre, Node... contenu) {
        Label enTete = new Label(titre);
        enTete.setStyle("-fx-font-size: 22px; -fx-font-weight: bold;");
        VBox page = new VBox(16);
        page.setPadding(new Insets(24));
        page.getChildren().add(enTete);
        page.getChildren().addAll(contenu);
        return page;
    }

    public record ReservationSaisie(Creneau creneau, String motif) {
    }
}
