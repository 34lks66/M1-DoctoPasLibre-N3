package model;

import java.time.LocalDateTime;

public class Consentement
{
    /*----- Propriétés -----*/
    private int id;
    private Utilisateur utilisateur;
    private String usage;
    private String version;
    private boolean accepte;
    private LocalDateTime dateAction;

    /*----- Constructeurs -----*/
    public Consentement(int id, Utilisateur utilisateur, String usage, String version, boolean accepte)
    {
        this.id = id;
        //this.utilisateur = utilisateur;
        this.usage = usage;
        this.version = version;
        this.accepte = accepte;
        this.dateAction = LocalDateTime.now();
    }

    /*----- Accesseurs et mutateurs -----*/
    public int getId() { return this.id; }
    public void setId(int id) { this.id = id; }

    public Utilisateur getUtilisateur() { return this.utilisateur; }
    public void setUtilisateur(Utilisateur utilisateur) { this.utilisateur = utilisateur; }

    public String getUsage() { return this.usage; }
    public void setUsage(String usage) { this.usage = usage; }

    public String getVersion() { return this.version; }
    public void setVersion(String version) { this.version = version; }

    public boolean isAccepte() { return this.accepte; }
    public void setAccepte(boolean accepte)
    {
        this.accepte = accepte;
        this.dateAction = LocalDateTime.now();
    }

    public LocalDateTime getDateAction() { return this.dateAction; }
    public void setDateAction(LocalDateTime dateAction) { this.dateAction = dateAction; }

    /*----- Méthodes -----*/
    public boolean estAccepte()
    {
        return this.accepte;
    }
}