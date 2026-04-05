package model.jeton;

import model.jeu.InstanceJeu;
import model.personne.Joueur;

public class Jeton {
    private final Joueur proprietaire;
    private final InstanceJeu instanceJeuCible;

    public Jeton(Joueur proprietaire, InstanceJeu instanceJeuCible) {
        this.proprietaire = proprietaire;
        this.instanceJeuCible = instanceJeuCible;
    }

    public Joueur getProprietaire() {
        return proprietaire;
    }

    public InstanceJeu getInstanceJeuCible() {
        return instanceJeuCible;
    }

    public InstanceJeu getInstanceJeu() {
        return instanceJeuCible;
    }

    @Override
    public String toString() {
        return "Jeton de " + proprietaire.getPseudo() + " pour " + instanceJeuCible.getJeu().getNom() + " sur " + instanceJeuCible.getSupport().getNomPlateforme();
    }
}








