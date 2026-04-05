package model.jeu;

import java.util.ArrayList;
import java.util.List;

import model.evaluation.Evaluation;
import model.personne.Joueur;
import model.test.Test;

/**
 * Represente une version specifique d'un jeu sur une plateforme donnee.
 * 
 * Exemples :
 *  - Wii Sports sur Wii
 *  - Wii Sports sur Wii U
 *  - Mario Kart 8 sur Wii U
 * 
 * Cette classe associe un JeuVideo A un SupportJeu et gEre les donnees
 * specifiques A cette combinaison : jetons, evaluations, test officiel.
 */
public class InstanceJeu {
    private final JeuVideo jeu;
    private final SupportJeu support;
    private int jetonsAccumules;
    private final List<Joueur> proprietairesJetons;
    private Test testOfficiel;
    private final List<Evaluation> evaluationsJoueurs;

    public InstanceJeu(JeuVideo jeu, SupportJeu support) {
        this.jeu = jeu;
        this.support = support;
        this.jetonsAccumules = 0;
        this.proprietairesJetons = new ArrayList<>();
        this.testOfficiel = null;
        this.evaluationsJoueurs = new ArrayList<>();
    }

    // =================== GESTION DES JETONS ===================
    public void ajouterJeton(Joueur joueur) {
        proprietairesJetons.add(joueur);
        jetonsAccumules++;
    }

    public void retirerJeton(Joueur joueur) {
        if (proprietairesJetons.remove(joueur)) {
            jetonsAccumules--;
        }
    }

    public void libererJetons() {
        proprietairesJetons.clear();
        jetonsAccumules = 0;
    }

    // =================== GESTION DES eVALUATIONS ===================
    public void ajouterEvaluation(Evaluation eval) {
        evaluationsJoueurs.add(eval);
    }

    // =================== GETTERS ===================
    public JeuVideo getJeu() {
        return jeu;
    }

    public SupportJeu getSupport() {
        return support;
    }

    public int getJetonsAccumules() {
        return jetonsAccumules;
    }

    public List<Joueur> getProprietairesJetons() {
        return proprietairesJetons;
    }

    public Test getTestOfficiel() {
        return testOfficiel;
    }

    public void setTestOfficiel(Test test) {
        this.testOfficiel = test;
        if (test != null) {
            libererJetons();  // Les jetons sont liberes quand un test est publie
        }
    }

    public List<Evaluation> getEvaluationsJoueurs() {
        return evaluationsJoueurs;
    }

    /**
     * Affiche toutes les evaluations de cette instance de jeu.
     * Trie par utilite decroissante, puis par date (plus anciennes d'abord).
     */
    public void afficherEvaluations() {
        System.out.println("\n" + "=".repeat(60));
        System.out.println("EVALUATIONS: " + jeu.getNom() + " | " + support.getNomPlateforme());
        System.out.println("=".repeat(60));
        
        if (evaluationsJoueurs.isEmpty()) {
            System.out.println("Aucune evaluation pour ce jeu.\n");
            return;
        }
        
        // Trier par utilite nette decroissante, puis par date croissante
        List<Evaluation> evaluationTriees = new ArrayList<>(evaluationsJoueurs);
        evaluationTriees.sort((e1, e2) -> {
            int netDiff = Integer.compare(e2.calculerUtiliteNet(), e1.calculerUtiliteNet());
            if (netDiff != 0) return netDiff;
            return e1.getDate().compareTo(e2.getDate());
        });
        
        // Afficher les evaluations
        for (int i = 0; i < evaluationTriees.size(); i++) {
            System.out.println("[" + (i + 1) + "/" + evaluationTriees.size() + "]");
            evaluationTriees.get(i).afficher();
        }
        System.out.println();
    }

    /**
     * Affiche les statistiques des evaluations de ce jeu.
     */
    public void afficherStatistiquesEvaluations() {
        System.out.println("\n" + "=".repeat(60));
        System.out.println("STATISTIQUES: " + jeu.getNom() + " sur " + support.getNomPlateforme());
        System.out.println("=".repeat(60));
        
        if (evaluationsJoueurs.isEmpty()) {
            System.out.println("Pas encore d'evaluation.");
            System.out.println("-----------------------------------------------------\n");
            return;
        }
        
        int totalEvals = evaluationsJoueurs.size();
        int evalsFiltrees = (int) evaluationsJoueurs.stream().filter(e -> !e.isSupprimee()).count();
        double noteMoyenne = evaluationsJoueurs.stream()
            .filter(e -> !e.isSupprimee())
            .mapToInt(Evaluation::getNoteGlobale)
            .average()
            .orElse(0.0);
        
        int totalUtilitePositive = evaluationsJoueurs.stream()
            .mapToInt(Evaluation::getUtilitePositive)
            .sum();
        
        int totalUtiliteNegative = evaluationsJoueurs.stream()
            .mapToInt(Evaluation::getUtiliteNegative)
            .sum();
        
        System.out.println("Nombre d'evaluations: " + evalsFiltrees + "/" + totalEvals);
        System.out.println("Note moyenne: " + String.format("%.1f", noteMoyenne) + "/10");
        System.out.println("Utilite totale: " + totalUtilitePositive + "+ | " + totalUtiliteNegative + "-");
        System.out.println("=".repeat(60) + "\n");
    }

    // =================== AFFICHAGE ===================
    @Override
    public String toString() {
        return jeu.getNom() + " sur " + support.getNomPlateforme() 
               + " (" + support.getAnneeSortie() + ")"
               + " [Jetons: " + jetonsAccumules + "]";
    }
}








