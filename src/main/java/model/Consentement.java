package model;

import java.time.LocalDateTime;
import java.util.Objects;

public class Consentement
{
    /*----- Propriétés -----*/
    private int id;
    private Utilisateur utilisateur;
    private String usage;
    private String version;
    private boolean accepte;
    private LocalDateTime dateAction;

    /*----- Constructeur -----*/
    // Enregistre un choix, dater du moment de la création
    public Consentement(int id, Utilisateur utilisateur, String usage, String version, boolean accepte) {
        this.id = id;
        this.utilisateur = Objects.requireNonNull(utilisateur, "L'utilisateur est obligatoire.");
        this.usage = Objects.requireNonNull(usage, "L'usage est obligatoire.");
        this.version = Objects.requireNonNull(version, "La version est obligatoire.");
        this.accepte = accepte;
        this.dateAction = LocalDateTime.now();
    }

    /*----- Getters et setters -----*/
    public int getId() { return this.id; }
    public Utilisateur getUtilisateur() { return this.utilisateur; }
    public String getUsage() { return this.usage; }
    public String getVersion() { return this.version; }
    public LocalDateTime getDateAction() { return this.dateAction; }

    /*----- Méthodes -----*/
    // Retourne vrai si le consentement est accepté, sinon faux
    public boolean estAccepte() {
        return this.accepte;
    }

    @Override
    public String toString() {
        return this.usage + " (v" + this.version + ") : " + (this.accepte ? "accepté" : "refusé");
    }
}