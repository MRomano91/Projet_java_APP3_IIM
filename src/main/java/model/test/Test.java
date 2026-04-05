package model.test;

import java.time.LocalDateTime;

import model.jeu.InstanceJeu;
import model.personne.Testeur;

public class Test {
    private final Testeur auteur;
    private final InstanceJeu instanceJeuTestee;
    private final LocalDateTime date;
    private final String contenu;
    private final int note;

    public Test(Testeur auteur, InstanceJeu instanceJeuTestee, String contenu, int note) {
        this.auteur = auteur;
        this.instanceJeuTestee = instanceJeuTestee;
        this.date = LocalDateTime.now();
        this.contenu = contenu;
        this.note = note;
    }

    public Testeur getAuteur() {
        return auteur;
    }

    public InstanceJeu getInstanceJeuTestee() {
        return instanceJeuTestee;
    }

    public InstanceJeu getInstanceJeu() {
        return instanceJeuTestee;
    }

    public LocalDateTime getDate() {
        return date;
    }

    public String getContenu() {
        return contenu;
    }

    public int getNote() {
        return note;
    }

    /**
     * Affiche le test de manière formatée.
     */
    public void afficher() {
        System.out.println("  " + "-".repeat(50));
        System.out.println("  TEST - Note: " + String.format("%2d", note) + "/10");
        System.out.println("  " + "-".repeat(50));
        System.out.println("  Testeur: " + auteur.getPseudo());
        System.out.println("  Jeu: " + instanceJeuTestee.toString());
        System.out.println("  Date: " + date);
        System.out.println("  Contenu: " + contenu);
        System.out.println("  " + "-".repeat(50));
    }

    @Override
    public String toString() {
        return "Test(" + auteur.getPseudo() + ", " + instanceJeuTestee.getJeu().getNom() + ", " + note + "/10)";
    }
}
