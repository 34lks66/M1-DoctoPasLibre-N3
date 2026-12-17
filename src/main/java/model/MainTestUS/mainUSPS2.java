package model.MainTestUS;

import model.*;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;

public class mainUSPS2 {

    public static void main(String[] args) {
        DateTimeFormatter fmt = DateTimeFormatter.ofPattern("dd/MM/yyyy 'à' HH:mm");
        RendezVousService rdvService = new RendezVousService();

        // =====================================================================
        // INITIALISATION DU CONTEXTE DE TEST
        // =====================================================================
        Patient patient1 = new Patient(1, "Dupont", "Marie", "marie.dupont@mail.fr", "hash123");
        Patient patient2 = new Patient(2, "Bernard", "Luc", "luc.bernard@mail.fr", "hash456");

        // Médecin 1 : vérifié par un modérateur
        Medecin medecinVerifie = new Medecin(10, "Martin", "Paul", "dr.martin@sante.fr", "1234");
        medecinVerifie.definirAdresse("12 Rue des Lilas", "Toulouse", "31000");

        Moderateur moderateur = new Moderateur(99, "Admin", "Claire", "claire@doctopaslibre.fr", "hash789");
        Justificatif justificatif = new Justificatif(1, "DIPLOME_ETAT", "/chiffre/diplome_martin.pdf");
        medecinVerifie.deposerJustificatif(justificatif);
        moderateur.accepterJustificatif(justificatif);

        // Médecin 2 : non vérifié (en attente)
        Medecin medecinNonVerifie = new Medecin(11, "Dubois", "Sophie", "dr.dubois@sante.fr", "5678");
        medecinNonVerifie.definirAdresse("5 Avenue Jean Jaurès", "Toulouse", "31000");

        // Médecin 3 : vérifié (pour tester le conflit horaire d'un patient sur deux médecins)
        Medecin medecinAutre = new Medecin(12, "Leroy", "Antoine", "dr.leroy@sante.fr", "9012");
        Justificatif justifLeroy = new Justificatif(2, "DIPLOME_ETAT", "/chiffre/diplome_leroy.pdf");
        medecinAutre.deposerJustificatif(justifLeroy);
        moderateur.accepterJustificatif(justifLeroy);

        // Spécialités, activités et créneaux
        Specialite generaliste = new Specialite(1, "Médecine générale", "Consultation générale");
        Specialite cardio = new Specialite(2, "Cardiologie", "Bilan cardiaque");

        Activite actMartin = medecinVerifie.ajouterActivite(generaliste, 26.50);
        Activite actInactive = medecinVerifie.ajouterActivite(cardio, 50.00);
        actInactive.desactiver();

        Activite actDubois = medecinNonVerifie.ajouterActivite(generaliste, 26.50);
        Activite actLeroy = medecinAutre.ajouterActivite(cardio, 55.00);

        Creneau c1 = new Creneau(101, actMartin,
                LocalDateTime.of(2026, 12, 18, 9, 0),
                LocalDateTime.of(2026, 12, 18, 9, 30), 1);

        Creneau c2 = new Creneau(102, actMartin,
                LocalDateTime.of(2026, 12, 18, 10, 0),
                LocalDateTime.of(2026, 12, 18, 10, 30), 1);

        Creneau cInactif = new Creneau(103, actInactive,
                LocalDateTime.of(2026, 12, 18, 11, 0),
                LocalDateTime.of(2026, 12, 18, 11, 30), 1);

        Creneau cNonVerifie = new Creneau(104, actDubois,
                LocalDateTime.of(2026, 12, 18, 14, 0),
                LocalDateTime.of(2026, 12, 18, 14, 30), 1);

        // Créneau chez Dr. Leroy qui chevauche c1 (9h15 -> 9h45 vs 9h00 -> 9h30)
        Creneau cChevauchement = new Creneau(105, actLeroy,
                LocalDateTime.of(2026, 12, 18, 9, 15),
                LocalDateTime.of(2026, 12, 18, 9, 45), 1);

        actMartin.ajouterCreneau(c1);
        actMartin.ajouterCreneau(c2);
        actInactive.ajouterCreneau(cInactif);
        actDubois.ajouterCreneau(cNonVerifie);
        actLeroy.ajouterCreneau(cChevauchement);

        // =====================================================================
        // TÂCHE 1 : AFFICHAGE DES DISPONIBILITÉS DU MÉDECIN
        // =====================================================================
        System.out.println("=== DISPONIBILITÉS DU DR. " + medecinVerifie.getNom().toUpperCase() + " ===");
        List<Creneau> dispos = new ArrayList<>();
        for (Activite act : medecinVerifie.getActivites()) {
            if (act.estActive()) {
                for (Creneau c : act.getCreneaux()) {
                    if (c.estDisponible()) {
                        dispos.add(c);
                        System.out.println("- [" + act.getSpecialite().getNom() + "] "
                                + c.getDebut().format(fmt) + " -> " + c.getFin().format(fmt)
                                + " (" + act.getTarif() + " €)");
                    }
                }
            }
        }

        // =====================================================================
        // TEST 1 : RÉSERVATION NOMINALE (Doit réussir)
        // =====================================================================
        System.out.println("\n[TEST 1] Réservation normale par Marie Dupont sur le créneau de 09h00...");
        RendezVous rdv1 = rdvService.reserver(patient1, c1, "Renouvellement ordonnance et fièvre");
        System.out.println("SUCCÈS -> RDV créé (ID=" + rdv1.getId()
                + ", Statut=" + rdv1.getStatut()
                + ", Motif=\"" + rdv1.getMotif() + "\""
                + ", Tarif=" + rdv1.getTarif() + "€"
                + ", Places restantes sur c1=" + c1.getPlacesRestantes() + ")");

        // =====================================================================
        // TEST 2 : DOUBLE RÉSERVATION SUR UN CRÉNEAU DÉJÀ PRIS (Doit échouer)
        // =====================================================================
        System.out.println("\n[TEST 2] Tentative de réservation par un autre patient sur le même créneau complet...");
        try {
            rdvService.reserver(patient2, c1, "Douleur au dos");
            System.out.println("ÉCHEC DU TEST -> La réservation aurait dû être bloquée !");
        } catch (IllegalStateException e) {
            System.out.println("SUCCÈS (Blocage attendu) -> " + e.getMessage());
        }

        // =====================================================================
        // TEST 3 : PRISE DE 2 RDV EN MÊME TEMPS PAR LE MÊME PATIENT (Chevauchement)
        // =====================================================================
        System.out.println("\n[TEST 3] Tentative de Marie Dupont de réserver chez Dr. Leroy à 09h15 (chevauche 09h00-09h30)...");
        try {
            rdvService.reserver(patient1, cChevauchement, "Bilan cardiaque");
            System.out.println("ÉCHEC DU TEST -> Le conflit horaire du patient aurait dû être détecté !");
        } catch (IllegalStateException e) {
            System.out.println("SUCCÈS (Blocage attendu) -> " + e.getMessage());
        }

        // =====================================================================
        // TEST 4 : RÉSERVATION CHEZ UN MÉDECIN NON VÉRIFIÉ (Doit échouer)
        // =====================================================================
        System.out.println("\n[TEST 4] Tentative de réservation chez Dr. Dubois (statut EN_ATTENTE)...");
        try {
            rdvService.reserver(patient2, cNonVerifie, "Consultation générale");
            System.out.println("ÉCHEC DU TEST -> Un médecin non vérifié ne doit pas recevoir de RDV !");
        } catch (IllegalStateException e) {
            System.out.println("SUCCÈS (Blocage attendu) -> " + e.getMessage());
        }

        // =====================================================================
        // TEST 5 : RÉSERVATION SUR UNE ACTIVITÉ DÉSACTIVÉE (Doit échouer)
        // =====================================================================
        System.out.println("\n[TEST 5] Tentative de réservation sur l'activité Cardiologie désactivée de Dr. Martin...");
        try {
            rdvService.reserver(patient2, cInactif, "ECG");
            System.out.println("ÉCHEC DU TEST -> Une activité désactivée ne doit pas être réservable !");
        } catch (IllegalStateException e) {
            System.out.println("SUCCÈS (Blocage attendu) -> " + e.getMessage());
        }

        // =====================================================================
        // TEST 6 : ANNULATION D'UN RDV ET LIBÉRATION DU CRÉNEAU (Doit réussir)
        // =====================================================================
        System.out.println("\n[TEST 6] Annulation du RDV de Marie Dupont puis réservation du créneau libéré par Luc Bernard...");
        System.out.println("RDV de Marie Dupont (avant annulation) :");    
        System.out.println(patient1.getRendezVous());
        rdvService.annuler(rdv1);
        System.out.println("Statut RDV1 après annulation : " + rdv1.getStatut()
                + " | Créneau c1 disponible ? " + c1.estDisponible());

        System.out.println("RDV de Marie Dupont (apres annulation) :");
        System.out.println(patient1.getRendezVous());

        System.out.println("RDV de Luc Bernard : ");
        System.out.println(patient2.getRendezVous());
        RendezVous rdv2 = rdvService.reserver(patient2, c1, "Consultation suite à désistement");
        System.out.println("SUCCÈS -> Créneau repris par " + rdv2.getPatient().getPrenom()
                + " (Statut=" + rdv2.getStatut() + ")");
        System.out.println("RDV de Luc Bernard : ");
        System.out.println(patient2.getRendezVous());
    }
}
