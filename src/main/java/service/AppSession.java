package service;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

import model.Activite;
import model.AuthentificationService;
import model.Creneau;
import model.Justificatif;
import model.Medecin;
import model.Moderateur;
import model.Patient;
import model.RendezVous;
import model.RendezVousService;
import model.Specialite;
import model.Utilisateur;
import model.Recherche.MedecinService;

public class AppSession {
    private final AuthentificationService authentification = new AuthentificationService();
    private final RendezVousService rendezVousService = new RendezVousService();
    private final List<Utilisateur> utilisateurs = new ArrayList<>();
    private final List<Medecin> medecins = new ArrayList<>();
    private final List<Specialite> specialites = new ArrayList<>();
    private final MedecinService rechercheMedecins = new MedecinService(medecins);
    private int prochainIdSpecialite = 1;
    private int prochainIdCreneau = 1;
    private int prochainIdJustificatif = 1;

    public AppSession() {
        initialiserDonneesDemo();
    }

    public Utilisateur inscrire(String role, String nom, String prenom, String email, String motDePasse) {
        Utilisateur nouvelUtilisateur;
        if ("PATIENT".equals(role)) {
            nouvelUtilisateur = authentification.inscrirePatient(nom, prenom, email, motDePasse);
        } else if ("MEDECIN".equals(role)) {
            nouvelUtilisateur = authentification.inscrireMedecin(nom, prenom, email, motDePasse);
            if (nouvelUtilisateur != null) {
                medecins.add((Medecin) nouvelUtilisateur);
            }
        } else {
            throw new IllegalArgumentException("Choisissez un rôle valide.");
        }

        if (nouvelUtilisateur != null) {
            utilisateurs.add(nouvelUtilisateur);
        }
        return nouvelUtilisateur;
    }

    public Utilisateur connecter(String email, String motDePasse) {
        return authentification.seConnecter(email, motDePasse);
    }

    public void deconnecter() {
        authentification.seDeconnecter();
    }

    public Utilisateur utilisateurConnecte() {
        return authentification.getUtilisateurConnecte();
    }

    public void modifierProfil(Utilisateur utilisateur, String nom, String prenom, String email) {
        if (utilisateurs.stream().anyMatch(autre -> autre != utilisateur
                && autre.getEmail().equalsIgnoreCase(email))) {
            throw new IllegalArgumentException("Cette adresse e-mail est déjà utilisée.");
        }
        utilisateur.modifierProfil(nom, prenom, email);
    }

    public void modifierAdresse(Medecin medecin, String adresse, String ville, String codePostal) {
        medecin.modifierAdresse(adresse, ville, codePostal);
    }

    public List<Specialite> specialites() {
        return new ArrayList<>(specialites);
    }

    public List<Activite> activites(Medecin medecin) {
        return medecin.getActivites();
    }

    public Specialite creerSpecialite(String nom, String description) {
        if (nom == null || nom.isBlank()) {
            throw new IllegalArgumentException("Le nom de la spécialité est obligatoire.");
        }
        boolean existe = specialites.stream()
                .anyMatch(specialite -> specialite.getNom().equalsIgnoreCase(nom.trim()));
        if (existe) {
            throw new IllegalArgumentException("Cette spécialité existe déjà.");
        }
        Specialite specialite = new Specialite(prochainIdSpecialite++, nom.trim(), description);
        specialites.add(specialite);
        return specialite;
    }

    public Activite ajouterSpecialite(Medecin medecin, Specialite specialite, double tarif) {
        return medecin.ajouterActivite(specialite, tarif);
    }

    public void retirerSpecialite(Medecin medecin, Specialite specialite) {
        medecin.retirerActivite(specialite);
    }

    public void modifierTarif(Activite activite, double tarif) {
        activite.setTarif(tarif);
    }

    public List<Creneau> creneauxDisponibles(Medecin medecin) {
        if (!medecin.estActif() || !medecin.estVerifie()) {
            return List.of();
        }
        return medecin.getActivites().stream()
                .filter(Activite::estActive)
                .flatMap(activite -> activite.getCreneaux().stream())
                .filter(Creneau::estDisponible)
                .toList();
    }

    public Creneau ajouterDisponibilite(Medecin medecin, Activite activite,
                                        LocalDateTime debut, LocalDateTime fin, int capacite) {
        if (activite == null || activite.getMedecin() != medecin) {
            throw new IllegalArgumentException("Sélectionnez une spécialité de votre compte.");
        }
        if (debut == null || fin == null || !fin.isAfter(debut)) {
            throw new IllegalArgumentException("La fin doit être postérieure au début.");
        }
        if (capacite < 1) {
            throw new IllegalArgumentException("La capacité doit être supérieure à zéro.");
        }

        Creneau creneau = new Creneau(prochainIdCreneau++, activite, debut, fin, capacite);
        if (medecin.aConflit(creneau)) {
            throw new IllegalArgumentException("Ce créneau chevauche une disponibilité existante.");
        }
        activite.ajouterCreneau(creneau);
        return creneau;
    }

    public List<Creneau> creneaux(Medecin medecin) {
        return medecin.getActivites().stream()
                .flatMap(activite -> activite.getCreneaux().stream())
                .toList();
    }

    public Justificatif deposerJustificatif(Medecin medecin, String type, String fichier) {
        if (type == null || type.isBlank() || fichier == null || fichier.isBlank()) {
            throw new IllegalArgumentException("Le type et le nom du fichier sont obligatoires.");
        }
        Justificatif justificatif = new Justificatif(prochainIdJustificatif++, type.trim(), fichier.trim());
        medecin.deposerJustificatif(justificatif);
        return justificatif;
    }

    public List<Medecin> rechercherMedecins(String terme) {
        return rechercheMedecins.rechercher(terme == null ? "" : terme.trim());
    }

    public List<Medecin> medecins() {
        return new ArrayList<>(medecins);
    }

    public RendezVous reserver(Patient patient, Creneau creneau, String motif) {
        return rendezVousService.reserver(patient, creneau, motif);
    }

    public List<RendezVous> rendezVous(Patient patient) {
        return patient.getRendezVous();
    }

    private void initialiserDonneesDemo() {
        Patient patient = authentification.inscrirePatient(
                "Dupont", "Alice", "alice@doctopaslibre.fr", "demo123");
        Medecin medecin = authentification.inscrireMedecin(
                "Martin", "Paul", "paul@doctopaslibre.fr", "demo123");
        Moderateur moderateur = authentification.ajouter(
                new Moderateur(3, "Admin", "Claire", "admin@doctopaslibre.fr", "demo123"));
        utilisateurs.add(patient);
        utilisateurs.add(medecin);
        utilisateurs.add(moderateur);
        medecins.add(medecin);

        medecin.definirAdresse("12 rue des Lilas", "Toulouse", "31000");
        Justificatif diplome = new Justificatif(prochainIdJustificatif++, "DIPLOME_ETAT", "diplome-demo.pdf");
        medecin.deposerJustificatif(diplome);
        moderateur.accepterJustificatif(diplome);

        Specialite generale = creerSpecialite("Médecine générale", "Consultation générale");
        Specialite cardiologie = creerSpecialite("Cardiologie", "Consultation cardiaque");
        Activite activiteGenerale = medecin.ajouterActivite(generale, 26.50);
        Activite activiteCardiologie = medecin.ajouterActivite(cardiologie, 55.00);

        LocalDate demain = LocalDate.now().plusDays(1);
        ajouterDisponibilite(medecin, activiteGenerale, demain.atTime(9, 0), demain.atTime(9, 30), 1);
        ajouterDisponibilite(medecin, activiteGenerale, demain.atTime(10, 0), demain.atTime(10, 30), 1);
        ajouterDisponibilite(medecin, activiteCardiologie, demain.atTime(14, 0), demain.atTime(14, 45), 1);
    }
}
