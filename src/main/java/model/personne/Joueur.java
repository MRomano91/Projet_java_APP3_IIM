package model.personne;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import model.evaluation.Evaluation;
import model.jeu.InstanceJeu;

public class Joueur extends Membre {
    // Constante pour le temps minimum de jeu requis pour évaluer
    public static final int TEMPS_JEU_MINIMUM = 1; // En heures
    
    protected int stockJetons;
    protected int evaluationsPositivesGagnees; // Compteur pour les récompenses en jetons
    protected final Map<InstanceJeu, Integer> bibliothequeJeux;
    protected final List<Evaluation> mesEvaluations;

    public Joueur(String pseudo) {
        super(pseudo);
        this.stockJetons = 3; // Initialise A 3
        this.evaluationsPositivesGagnees = 0; // Compteur de votes positifs
        this.bibliothequeJeux = new HashMap<>();
        this.mesEvaluations = new ArrayList<>();
    }

    @Override
    public void afficherInfos() {
        System.out.println("================================================");
        System.err.println("||".repeat(24));
        String title = "                  PROFIL: JOUEUR                  ";
        System.out.println("||" + String.format("%-46s", title).substring(0, 46) + "||");
        System.err.println("||".repeat(24));
        System.out.println("================================================\n");
        System.out.println("Pseudo: " + pseudo);
        System.out.println("Inscrit depuis: " + dateInscription);
        System.out.println("Jetons disponibles: " + stockJetons);
        System.out.println("Jeux possedes: " + bibliothequeJeux.size());
        
        if (!bibliothequeJeux.isEmpty()) {
            System.out.println("\n  Temps de jeu par instance:");
            for (InstanceJeu instance : bibliothequeJeux.keySet()) {
                int heures = bibliothequeJeux.get(instance);
                System.out.println("    - " + instance.toString() + ": " + heures + "h");
            }
        }
        
        System.out.println("evaluations publiees: " + mesEvaluations.size());
        
        // Calculer et afficher les votes reçus sur les évaluations
        int votePositifs = 0;
        int voteNegatifs = 0;
        for (Evaluation eval : mesEvaluations) {
            if (!eval.isSupprimee()) {
                votePositifs += eval.getUtilitePositive();
                voteNegatifs += eval.getUtiliteNegative();
            }
        }
        System.out.println("Votes reçus sur mes evaluations: " + votePositifs + " utile(s) | " + voteNegatifs +" inutile(s)");
        
        System.out.println("evaluations positives gagnees: " + evaluationsPositivesGagnees + " (prochaine recompense a " + (10 - (evaluationsPositivesGagnees % 10)) + ")");
        System.out.println("================================================");
    }

    public void ajouterJeu(InstanceJeu instance) {
        if (!bibliothequeJeux.containsKey(instance)) {
            bibliothequeJeux.put(instance, 0);
            System.out.println(instance.toString() + " ajoute A la bibliotheque");
        } else {
            System.out.println("/!\\ Ce jeu est dejA dans votre bibliotheque");
        }
    }

    public void declarerTempsJeu(InstanceJeu instance, int heures) {
        if (heures <= 0) {
            System.out.println("/!\\ Le temps de jeu doit être positif (minimum 1 heure)");
            return;
        }
        
        if (bibliothequeJeux.containsKey(instance)) {
            int currentHeures = bibliothequeJeux.get(instance);
            bibliothequeJeux.put(instance, currentHeures + heures);
            System.out.println(heures + " heures ajoutees (Total: " + (currentHeures + heures) + "h)");
        } else {
            System.out.println("/!\\ Vous ne possedez pas cette instance de jeu");
        }
    }

    public void placerJeton(InstanceJeu instance) {
        if (stockJetons > 0) {
            instance.ajouterJeton(this);
            stockJetons--;
            System.out.println("Jeton place sur " + instance.toString() + " (Jetons restants: " + stockJetons + ")");
        } else {
            System.out.println("/!\\ Vous n'avez plus de jetons disponibles");
        }
    }

    public void retirerJeton(InstanceJeu instance) {
        if (instance.getJetonsAccumules() > 0) {
            instance.retirerJeton(this);
            stockJetons++;
            System.out.println("Jeton retire de " + instance.toString() + " (Jetons recuperes: " + stockJetons + ")");
        } else {
            System.out.println("/!\\ Aucun jeton A retirer de ce jeu");
        }
    }

    /**
     * Ajoute des jetons au stock du joueur.
     * Utilise notamment lors de la publication d'un test (5 jetons).
     */
    public void ajouterJetons(int nombre) {
        if (nombre > 0) {
            stockJetons += nombre;
            System.out.println("" + nombre + " jeton(s) ajoute(s) au stock (Total: " + stockJetons + ")");
        }
    }

    public int getStockJetons() {
        return stockJetons;
    }

    public Map<InstanceJeu, Integer> getBibliothequeJeux() {
        return bibliothequeJeux;
    }

    public List<Evaluation> getMesEvaluations() {
        return mesEvaluations;
    }
    
    public int getEvaluationsPositivesGagnees() {
        return evaluationsPositivesGagnees;
    }
    
    public void setEvaluationsPositivesGagnees(int nombre) {
        this.evaluationsPositivesGagnees = nombre;
    }
    
    public void evaluerEvaluation(Evaluation eval, int sentiment) {
        // sentiment : 1 = Positif, 0 = Neutre, -1 = Negatif
        if (eval.isSupprimee()) {
            System.out.println("/!\\ Cette evaluation a ete supprimee");
            return;
        }
        
        if (sentiment == 1) {
            eval.ajouterUtilitePositive();
            System.out.println("Vous avez trouve cette evaluation utile (+1)");
            
            // Verifier et attribuer les recompenses de jetons
            evaluationsPositivesGagnees++;
            if (evaluationsPositivesGagnees % 10 == 0) {
                ajouterJetons(1);
                System.out.println("RECOMPENSE: Vous avez gagne +1 jeton pour " + evaluationsPositivesGagnees + " evaluations positives!");
            }
        } else if (sentiment == -1) {
            eval.ajouterUtiliteNegative();
            System.out.println("Vous avez trouve cette evaluation peu utile (-1)");
        } else {
            System.out.println("evaluation marquee comme neutre");
        }
    }

    /**
     * Publie une evaluation pour un jeu.
     * Le joueur doit avoir joue au moins 1 heure pour pouvoir evaluer.
     * Gagne 1 jeton par groupe de 10 evaluations positives.
     */
    public void publierEvaluation(InstanceJeu instance, String texte, String versionJeu, int note) {
        if (bloque) {
            System.out.println("/!\\ Vous etes bloque et ne pouvez pas publier d'evaluation");
            return;
        }
        
        // Verifier si le joueur possEde le jeu
        if (!bibliothequeJeux.containsKey(instance)) {
            System.out.println("/!\\ Vous devez posseder ce jeu pour l'evaluer");
            return;
        }
        
        // Verifier s'il a joue au moins le temps minimum
        int heuresJouees = bibliothequeJeux.get(instance);
        if (heuresJouees < TEMPS_JEU_MINIMUM) {
            System.out.println("/!\\ Vous devez avoir joue au moins " + TEMPS_JEU_MINIMUM + " heure(s) pour evaluer ce jeu (" + heuresJouees + "h actuellement)");
            return;
        }
        
        // Creer et ajouter l'evaluation
        if (note < 0 || note > 10) {
            System.out.println("/!\\ La note doit etre entre 0 et 10");
            return;
        }
        
        Evaluation eval = new Evaluation(this, texte, versionJeu, note);
        instance.ajouterEvaluation(eval);
        mesEvaluations.add(eval);
        
        System.out.println("evaluation publiee avec succEs !");
        System.out.println("  Note: " + note + "/10");
        System.out.println("  Version: " + versionJeu);
    }

    /**
     * Verifie si le joueur peut effectuer une action.
     * Les joueurs peuvent presque tout faire sauf se bloquer eux-memes ou supprimer.
     * 
     * @param action l'action A verifier
     * @return true si le joueur peut faire l'action, false sinon
     */
    @Override
    public boolean peutFaire(String action) {
        String act = action.toLowerCase();
        
        if (bloque) {
            return false;  // Un joueur bloque ne peut rien faire
        }
        
        if (act.equals("consulter") || act.equals("chercher") || act.equals("lire") ||
            act.equals("publier") || act.equals("voter") || act.equals("jouer") ||
            act.equals("ajouter") || act.equals("evaluer")) {
            return true;
        } else if (act.equals("bloquer") || act.equals("supprimer") || act.equals("promouvoir")) {
            return false;  // Seuls les admins
        } else {
            return false;
        }
    }

    /**
     * Affiche les evaluations du joueur.
     */
    public void afficherMesEvaluations() {
        System.out.println("\n" + "=".repeat(60));
        System.out.println("MES EVALUATIONS (" + mesEvaluations.size() + ")");
        System.out.println("=".repeat(60));
        
        if (mesEvaluations.isEmpty()) {
            System.out.println("Vous n'avez pas encore publie d'evaluation.");
        } else {
            for (int i = 0; i < mesEvaluations.size(); i++) {
                System.out.println("\n[" + (i + 1) + "] " + mesEvaluations.get(i).toString());
            }
        }
        System.out.println("=".repeat(60) + "\n");
    }

}








