package model;

import java.time.LocalDateTime;

public class JournalAcces {

    /*----- Propriétés -----*/
    private final int id;
    private final String action;
    private final String typeCible;
    private final int idCible;
    private final LocalDateTime dateAction;
    
    private final Utilisateur acteur;

    /*----- Constructeur -----*/
    public JournalAcces(int id, Utilisateur acteur, String action, String typeCible, int idCible) {
        this.id = id;
        this.acteur = acteur;
        this.action = action;
        this.typeCible = typeCible;
        this.idCible = idCible;
        this.dateAction = LocalDateTime.now();
    }

    /*----- Getters -----*/
    public int getId() { return id; }

    public String getAction() { return action; }

    public String getTypeCible() { return typeCible; }

    public int getIdCible() { return idCible; }

    public LocalDateTime getDateAction() { return dateAction; }

    public Utilisateur getActeur() { return acteur; }
}
