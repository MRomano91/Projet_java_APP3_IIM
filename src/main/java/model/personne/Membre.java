package model.personne;

import java.time.LocalDate;

public abstract class Membre {
    protected String pseudo;
    protected LocalDate dateInscription;
    protected Boolean bloque;

    public Membre(String pseudo) {
        this.pseudo = pseudo;
        this.dateInscription = LocalDate.now();
        this.bloque = false;
    }

    public abstract void afficherInfos();

    /**
     * Verifie si ce membre peut effectuer une action donnee.
     * 
     * @param action l'action A verifier
     * @return true si l'action est autorisee, false sinon
     */
    public abstract boolean peutFaire(String action);

    public String getPseudo() {
        return pseudo;
    }

    public LocalDate getDateInscription() {
        return dateInscription;
    }

    public boolean isBloque() {
        return bloque;
    }

    public void bloquer() {
        this.bloque = true;
    }

    public void debloquer() {
        this.bloque = false;
    }
}








