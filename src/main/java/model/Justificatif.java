package model;

import java.time.LocalDateTime;

public class Justificatif {
    private int id;
    private String type;
    private String fichier;
    private LocalDateTime dateDepot;
    private LocalDateTime dateVerification;
    private String motifRefus;

    public Justificatif(int id, String type, String fichier, LocalDateTime dateVerification, LocalDateTime dateDepot, String motifRefus) {
        this.id = id;
        this.type = type;
        this.fichier = fichier;
        this.dateVerification = dateVerification;
        this.dateDepot = dateDepot;
        this.motifRefus = motifRefus;
    }

    public void accepter(Moderateur moderateur){}
    public void refuser(Moderateur moderateur, String motif) {}
    public boolean estValide() { return true;}
}
