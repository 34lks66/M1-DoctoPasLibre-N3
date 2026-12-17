package controller;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.List;

import javafx.scene.Node;
import javafx.stage.Stage;
import model.Medecin;
import model.Patient;
import model.RendezVous;
import model.Specialite;
import model.Utilisateur;
import service.AppSession;
import view.DoctoPasLibreView;

public class DoctoPasLibreController {
    private final Stage stage;
    private final AppSession session;
    private final DoctoPasLibreView vue;

    public DoctoPasLibreController(Stage stage, AppSession session, DoctoPasLibreView vue) {
        this.stage = stage;
        this.session = session;
        this.vue = vue;
    }

    public void demarrer() {
        stage.setTitle("DoctoPasLibre");
        stage.setMinWidth(900);
        stage.setMinHeight(650);
        afficherConnexion();
        stage.show();
    }

    private void afficherConnexion() {
        vue.afficherAuthentification(
                champs -> {
                    Utilisateur utilisateur = session.connecter(champs[0], champs[1]);
                    if (utilisateur == null) {
                        vue.afficherErreur("Adresse e-mail ou mot de passe incorrect.");
                    } else {
                        afficherEspace();
                    }
                },
                champs -> {
                    try {
                        Utilisateur utilisateur = session.inscrire(
                                champs[0], champs[1], champs[2], champs[3], champs[4]);
                        if (utilisateur == null) {
                            vue.afficherErreur("Vérifiez les champs et utilisez une adresse e-mail disponible.");
                        } else {
                            session.connecter(champs[3], champs[4]);
                            afficherEspace();
                        }
                    } catch (IllegalArgumentException ex) {
                        vue.afficherErreur(ex.getMessage());
                    }
                });
        stage.setScene(new javafx.scene.Scene((javafx.scene.Parent) vue.root(), 1000, 720));
    }

    private void afficherEspace() {
        Utilisateur utilisateur = session.utilisateurConnecte();
        vue.afficherEspace(utilisateur, this::naviguer, () -> {
            session.deconnecter();
            afficherConnexion();
        });
        stage.setScene(new javafx.scene.Scene((javafx.scene.Parent) vue.root(), 1000, 720));
        naviguer(utilisateur instanceof Patient ? "recherche" : "profil");
    }

    private void naviguer(String page) {
        Utilisateur utilisateur = session.utilisateurConnecte();
        if (utilisateur == null) {
            afficherConnexion();
            return;
        }
        if ("profil".equals(page)) {
            afficher(vue.profil(utilisateur, champs -> {
                try {
                    session.modifierProfil(utilisateur, champs[0], champs[1], champs[2]);
                    if (utilisateur instanceof Medecin medecin) {
                        session.modifierAdresse(medecin, champs[3], champs[4], champs[5]);
                    }
                    vue.afficherInformation("Les informations du profil ont été mises à jour.");
                    afficherEspace();
                    naviguer("profil");
                } catch (IllegalArgumentException ex) {
                    vue.afficherErreur(ex.getMessage());
                }
            }));
        } else if (utilisateur instanceof Medecin medecin) {
            naviguerMedecin(page, medecin);
        } else if (utilisateur instanceof Patient patient) {
            naviguerPatient(page, patient);
        }
    }

    private void naviguerMedecin(String page, Medecin medecin) {
        if ("specialites".equals(page)) {
            afficher(vue.specialites(session.specialites(), session.activites(medecin),
                    champs -> executer(() -> session.creerSpecialite(champs[0], champs[1]),
                            "La spécialité a été ajoutée au catalogue.", "specialites"),
                    champs -> {
                        try {
                            Specialite specialite = session.specialites().stream()
                                    .filter(item -> item.getId() == Integer.parseInt(champs[0]))
                                    .findFirst().orElseThrow(() ->
                                            new IllegalArgumentException("Sélectionnez une spécialité."));
                            double tarif = Double.parseDouble(champs[1]);
                            session.ajouterSpecialite(medecin, specialite, tarif);
                            vue.afficherInformation("La spécialité a été associée à votre profil.");
                            naviguer("specialites");
                        } catch (NumberFormatException ex) {
                            vue.afficherErreur("Saisissez un tarif valide.");
                        } catch (IllegalArgumentException ex) {
                            vue.afficherErreur(ex.getMessage());
                        }
                    },
                    activite -> executer(() -> session.retirerSpecialite(medecin, activite.getSpecialite()),
                            "La spécialité a été retirée.", "specialites")));
        } else if ("disponibilites".equals(page)) {
            afficher(vue.disponibilites(session.activites(medecin), session.creneaux(medecin),
                    (activite, champs) -> {
                        try {
                            LocalDate date = LocalDate.parse(champs[0]);
                            LocalTime debut = LocalTime.parse(champs[1]);
                            LocalTime fin = LocalTime.parse(champs[2]);
                            int capacite = Integer.parseInt(champs[3]);
                            session.ajouterDisponibilite(medecin, activite,
                                    date.atTime(debut), date.atTime(fin), capacite);
                            vue.afficherInformation("La disponibilité a été ajoutée.");
                            naviguer("disponibilites");
                        } catch (RuntimeException ex) {
                            afficherErreurSaisie(ex);
                        }
                    }));
        } else if ("honoraires".equals(page)) {
            afficher(vue.honoraires(session.activites(medecin), (activite, tarifSaisi) -> {
                try {
                    if (activite == null) {
                        throw new IllegalArgumentException("Sélectionnez une spécialité.");
                    }
                    session.modifierTarif(activite, Double.parseDouble(tarifSaisi));
                    vue.afficherInformation("Les honoraires ont été mis à jour.");
                    naviguer("honoraires");
                } catch (NumberFormatException ex) {
                    vue.afficherErreur("Saisissez un tarif valide.");
                } catch (IllegalArgumentException ex) {
                    vue.afficherErreur(ex.getMessage());
                }
            }));
        } else if ("justificatifs".equals(page)) {
            afficher(vue.justificatifs(medecin.getJustificatifs(), champs -> {
                try {
                    session.deposerJustificatif(medecin, champs[0], champs[1]);
                    vue.afficherInformation("Le justificatif a été déposé.");
                    naviguer("justificatifs");
                } catch (IllegalArgumentException ex) {
                    vue.afficherErreur(ex.getMessage());
                }
            }));
        }
    }

    private void naviguerPatient(String page, Patient patient) {
        if ("recherche".equals(page)) {
            afficher(vue.recherche(List.of(), this::effectuerRecherche,
                    medecin -> afficherReservation(medecin, patient)));
        } else if ("rendezvous".equals(page)) {
            afficher(vue.rendezVous(session.rendezVous(patient)));
        }
    }

    private void effectuerRecherche(String terme) {
        Utilisateur utilisateur = session.utilisateurConnecte();
        if (utilisateur instanceof Patient patient) {
            afficher(vue.recherche(session.rechercherMedecins(terme),
                    this::effectuerRecherche,
                    medecin -> afficherReservation(medecin, patient)));
        }
    }

    private void afficherReservation(Medecin medecin, Patient patient) {
        afficher(vue.reservation(medecin, session.creneauxDisponibles(medecin), saisie -> {
            try {
                if (saisie.creneau() == null) {
                    throw new IllegalArgumentException("Sélectionnez un créneau.");
                }
                RendezVous rendezVous = session.reserver(patient, saisie.creneau(), saisie.motif());
                vue.afficherInformation("Rendez-vous confirmé le " + rendezVous.getDebut() + ".");
                naviguerPatient("rendezvous", patient);
            } catch (IllegalArgumentException | IllegalStateException ex) {
                vue.afficherErreur(ex.getMessage());
            }
        }));
    }

    private void afficher(Node node) {
        vue.afficherContenu(node);
    }

    private void executer(Runnable action, String succes, String page) {
        try {
            action.run();
            vue.afficherInformation(succes);
            naviguer(page);
        } catch (IllegalArgumentException ex) {
            vue.afficherErreur(ex.getMessage());
        }
    }

    private void afficherErreurSaisie(RuntimeException ex) {
        if (ex instanceof IllegalArgumentException || ex instanceof IllegalStateException) {
            vue.afficherErreur(ex.getMessage());
        } else {
            vue.afficherErreur("Vérifiez la date, les heures et la capacité saisies.");
        }
    }
}
