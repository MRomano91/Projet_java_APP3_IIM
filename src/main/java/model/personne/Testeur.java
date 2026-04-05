package model.personne;

import java.util.ArrayList;
import java.util.List;

import model.evaluation.Evaluation;
import model.jeu.InstanceJeu;
import model.test.Test;

public class Testeur extends Joueur {
    protected final List<Test> testsPublies;

    /**
     * Constructeur standard pour creer un nouveau testeur.
     * @param pseudo le pseudo du testeur
     */
    public Testeur(String pseudo) {
        super(pseudo);
        this.testsPublies = new ArrayList<>();
    }

    /**
     * Constructeur de copie pour promouvoir un Joueur en Testeur.
     * Preserve tous les champs du joueur (jetons, bibliotheque, evaluations, etc.)
     * @param joueur le joueur A promouvoir
     */
    public Testeur(Joueur joueur) {
        super(joueur.getPseudo());
        // Copier les champs du Membre
        this.dateInscription = joueur.getDateInscription();
        this.bloque = joueur.isBloque();
        // Copier les champs du Joueur (bibliotheque, jetons, evaluations)
        this.bibliothequeJeux.putAll(joueur.getBibliothequeJeux());
        this.stockJetons = joueur.getStockJetons();
        this.mesEvaluations.addAll(joueur.getMesEvaluations());
        this.evaluationsPositivesGagnees = joueur.getEvaluationsPositivesGagnees();
        // Initialiser les tests publies du nouveau testeur
        this.testsPublies = new ArrayList<>();
    }

    @Override
    public void afficherInfos() {
        super.afficherInfos();
        System.out.println("Type: Testeur");
        System.out.println("Tests publies: " + testsPublies.size());
    }

    /**
     * Verifie si le testeur peut effectuer une action.
     * Les testeurs heritent des droits des joueurs + peuvent publier des tests.
     * 
     * @param action l'action A verifier
     * @return true si le testeur peut faire l'action, false sinon
     */
    @Override
    public boolean peutFaire(String action) {
        String act = action.toLowerCase();
        
        if (bloque) {
            return false;  // Un testeur bloque ne peut rien faire
        }
        
        // Herite des droits du joueur + peut publier des tests
        if (act.equals("publier test") || act.equals("signaler")) {
            return true;
        }
        
        // DelEgue au parent (Joueur) pour les autres actions
        return super.peutFaire(action);
    }

    /**
     * Signale une evaluation comme problematique.
     * Un testeur peut signaler une evaluation qui contient du spam, des insultes, ou autre contenu inapproprie.
     * @param eval l'evaluation A signaler
     */
    public void signalerEvaluation(Evaluation eval) {
        if (bloque) {
            System.out.println("/!\\ Vous etes bloque et ne pouvez pas signaler d'evaluation");
            return;
        }
        
        if (eval.isSupprimee()) {
            System.out.println("/!\\ Cette evaluation a deja ete supprimee");
            return;
        }
        
        eval.signaler();
        System.out.println("evaluation signalee par " + this.pseudo + " (Total signalements: " + eval.getNombreSignalements() + ")");
    }

    /**
     * Publie un test officiel pour une instance de jeu.
     * Ajoute 5 jetons au testeur et libEre les jetons des utilisateurs sur ce jeu.
     */
    public void publierTest(InstanceJeu instance, String contenu, int note) {
        if (bloque) {
            System.out.println("/!\\ Vous etes bloque et ne pouvez pas publier de test");
            return;
        }
        
        if (note < 0 || note > 10) {
            System.out.println("/!\\ La note du test doit etre entre 0 et 10");
            return;
        }
        
        // Creer et publier le test
        Test test = new Test(this, instance, contenu, note);
        instance.setTestOfficiel(test);
        testsPublies.add(test);
        
        // Ajouter 5 jetons en recompense
        ajouterJetons(5);
        
        System.out.println("Test publie avec succEs pour " + instance.toString());
        test.afficher();
    }

    /**
     * Affiche tous les tests publies par ce testeur.
     */
    public void afficherMesTests() {
        System.out.println("\n================================================");
        System.out.println("MES TESTS PUBLIES (" + testsPublies.size() + ")");
        System.out.println("------------------------------------------------");
        
        if (testsPublies.isEmpty()) {
            System.out.println("Vous n'avez pas encore publie de test.");
        } else {
            for (int i = 0; i < testsPublies.size(); i++) {
                System.out.println("\n[" + (i + 1) + "] " + testsPublies.get(i).toString());
            }
        }
        System.out.println("================================================\n");
    }

    public List<Test> getTestsPublies() {
        return testsPublies;
    }
}








