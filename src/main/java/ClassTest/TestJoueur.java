package ClassTest;

import model.evaluation.Evaluation;
import model.jeu.InstanceJeu;
import model.jeu.JeuVideo;
import model.jeu.SupportJeu;
import model.personne.Joueur;

public class TestJoueur {
    public static void testJoueur() {
        System.out.println("\n" + "=".repeat(60));
        System.out.println("TEST: Joueur");
        System.out.println("=".repeat(60));
        
        // Test 1: Création d'un Joueur
        System.out.println("\n[Test 1] Création d'un Joueur");
        Joueur joueur = new Joueur("Alice");
        assert joueur.getPseudo().equals("Alice");
        assert joueur.getStockJetons() == 3;
        assert !joueur.isBloque();
        System.out.println("Joueur créé avec 3 jetons et pseudo 'Alice'");
        
        // Test 2: Gestion de la bibliothèque de jeux
        System.out.println("\n[Test 2] Gestion de la bibliothèque de jeux");
        JeuVideo jeu = new JeuVideo("Mario Kart", "Course", "Nintendo", "T");
        SupportJeu support = new SupportJeu("Switch", 2017, "Nintendo", 139.3, 95);
        InstanceJeu instance = new InstanceJeu(jeu, support);
        
        joueur.ajouterJeu(instance);
        assert joueur.getBibliothequeJeux().containsKey(instance);
        System.out.println("Jeu ajouté à la bibliothèque");
        
        // Test 3: Déclaration de temps de jeu
        System.out.println("\n[Test 3] Déclaration de temps de jeu");
        joueur.declarerTempsJeu(instance, 5);
        assert joueur.getBibliothequeJeux().get(instance) == 5;
        joueur.declarerTempsJeu(instance, 3);
        assert joueur.getBibliothequeJeux().get(instance) == 8;
        System.out.println("Temps de jeu déclaré: 8 heures");
        
        // Test 4: Gestion des jetons
        System.out.println("\n[Test 4] Gestion des jetons");
        int jetonsInitiaux = joueur.getStockJetons();
        joueur.placerJeton(instance);
        assert joueur.getStockJetons() == jetonsInitiaux - 1;
        assert instance.getJetonsAccumules() == 1;
        
        joueur.retirerJeton(instance);
        assert joueur.getStockJetons() == jetonsInitiaux;
        assert instance.getJetonsAccumules() == 0;
        System.out.println("Jetons placés et retirés correctement");
        
        // Test 5: Ajout de jetons
        System.out.println("\n[Test 5] Ajout de jetons");
        joueur.ajouterJetons(5);
        assert joueur.getStockJetons() == 8;
        System.out.println("5 jetons ajoutés au stock (Total: 8)");
        
        // Test 6: Publication d'évaluation
        System.out.println("\n[Test 6] Publication d'évaluation");
        joueur.publierEvaluation(instance, "Très bon jeu!", "1.0", 9);
        assert joueur.getMesEvaluations().size() == 1;
        System.out.println("Évaluation publiée et ajoutée aux évaluations du joueur");
        
        // Test 7: Evaluation d'une évaluation
        System.out.println("\n[Test 7] Évaluation d'une évaluation");
        Evaluation eval = joueur.getMesEvaluations().get(0);
        joueur.evaluerEvaluation(eval, 1);
        assert eval.getUtilitePositive() == 1;
        System.out.println("Évaluation marquée comme utile");
        
        // Test 8: Vérification de peutFaire
        System.out.println("\n[Test 8] Vérification des permissions avec peutFaire()");
        assert joueur.peutFaire("consulter");
        assert joueur.peutFaire("evaluer");
        assert !joueur.peutFaire("bloquer");
        assert !joueur.peutFaire("supprimer");
        System.out.println("Permissions correctes pour un joueur normal");
        
        // Test 9: Blocage du joueur
        System.out.println("\n[Test 9] Joueur bloqué");
        joueur.bloquer();
        assert joueur.isBloque();
        assert !joueur.peutFaire("consulter");
        joueur.debloquer();
        assert !joueur.isBloque();
        assert joueur.peutFaire("consulter");
        System.out.println("Blocage/déblocage fonctionnel");
        
        // Test 10: Affichage des infos
        System.out.println("\n[Test 10] Affichage des informations");
        System.out.println("Affichage du profil:");
        joueur.afficherInfos();
        System.out.println("Informations affichées");
        
        System.out.println("\nJoueur: TOUS LES TESTS RÉUSSIS");
    }
    
    public static void lunchTestsJoueur() {
        try {
            testJoueur();
        } catch (AssertionError e) {
            System.out.println("ERREUR: " + e.getMessage());
        }
    }
}
