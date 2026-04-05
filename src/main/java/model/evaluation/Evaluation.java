package model.evaluation;

import java.time.LocalDateTime;

import model.personne.Joueur;

public class Evaluation {
    private final Joueur auteur;
    private final LocalDateTime date;
    private final String texte;
    private final String versionJeu;
    private final int noteGlobale;
    private int utilitePositive;
    private int utiliteNegative;
    private boolean supprimee;
    private int nombreSignalements;
    private boolean signalee;

    public Evaluation(Joueur auteur, String texte, String versionJeu, int noteGlobale) {
        this.auteur = auteur;
        this.date = LocalDateTime.now();
        this.texte = texte;
        this.versionJeu = versionJeu;
        this.noteGlobale = noteGlobale;
        this.utilitePositive = 0;
        this.utiliteNegative = 0;
        this.supprimee = false;
        this.nombreSignalements = 0;
        this.signalee = false;
    }

    public void ajouterUtilitePositive() {
        this.utilitePositive++;
    }

    public void ajouterUtiliteNegative() {
        this.utiliteNegative++;
    }

    public void marquerCommeSupprimee() {
        this.supprimee = true;
    }

    /**
     * Signale cette evaluation comme problematique.
     * Un testeur peut signaler une evaluation suspecte (hors-charte, spam, insultes, etc.)
     */
    public void signaler() {
        this.nombreSignalements++;
        if (this.nombreSignalements >= 1) {
            this.signalee = true;  // Marquer comme signalee des le premier signalement
        }
    }

    // Getters
    public Joueur getAuteur() {
        return auteur;
    }

    public LocalDateTime getDate() {
        return date;
    }

    public String getTexte() {
        return texte;
    }

    public String getVersionJeu() {
        return versionJeu;
    }

    public int getNoteGlobale() {
        return noteGlobale;
    }

    public int getUtilitePositive() {
        return utilitePositive;
    }

    public int getUtiliteNegative() {
        return utiliteNegative;
    }

    public boolean isSupprimee() {
        return supprimee;
    }

    public int getNombreSignalements() {
        return nombreSignalements;
    }

    public boolean isSignalee() {
        return signalee;
    }

    /**
     * Calcule le score d'utilite net de l'evaluation.
     * @return score net = utilite positive - utilite negative
     */
    public int calculerUtiliteNet() {
        return utilitePositive - utiliteNegative;
    }

    /**
     * Affiche l'evaluation de maniEre formatee.
     */
    public void afficher() {
        if (supprimee) {
            System.out.println("[SUPPRIMeE] evaluation supprimee");
            return;
        }
        
        System.out.println("|-----------------------------------------|");
        System.out.println("│ evaluation par " + auteur.getPseudo());
        System.out.println("│ Version: " + versionJeu);
        System.out.println("│ Note: " + noteGlobale + "/10");
        System.out.println("│ " + texte);
        System.out.println("│ Utilite: " + utilitePositive + " " + afficherUtilite() + " " + utiliteNegative);
        System.out.println("|-----------------------------------------|");
    }

    /**
     * Retourne une representation visuelle de l'utilite.
     */
    private String afficherUtilite() {
        int net = calculerUtiliteNet();
        if (net > 0) return "+"; // Positif
        if (net < 0) return "-"; // Negatif
        return "="; // Neutre
    }

    @Override
    public String toString() {
        return auteur.getPseudo() + " : " + noteGlobale + "/10 - " + 
               "[" + utilitePositive + "+ | " + utiliteNegative + "-]";
    }
}








