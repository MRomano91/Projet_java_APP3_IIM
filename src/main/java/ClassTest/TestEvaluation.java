package ClassTest;

import model.evaluation.Evaluation;
import model.jeton.Jeton;
import model.jeu.InstanceJeu;
import model.jeu.JeuVideo;
import model.jeu.SupportJeu;
import model.personne.Joueur;
import model.personne.Testeur;
import model.test.Test;

public class TestEvaluation {
    public static void testEvaluation() {
        System.out.println("\n" + "=".repeat(60));
        System.out.println("TEST: Evaluation");
        System.out.println("=".repeat(60));
        
        // Preparation des donnees
        Joueur joueur = new Joueur("Alice");
        
        // Test 1: Creation d'une Evaluation
        System.out.println("\n[Test 1] Creation d'une Evaluation");
        Evaluation eval = new Evaluation(joueur, "Excellent jeu!", "1.0", 9);
        assert eval.getAuteur() == joueur;
        assert eval.getTexte().equals("Excellent jeu!");
        assert eval.getVersionJeu().equals("1.0");
        assert eval.getNoteGlobale() == 9;
        assert eval.getUtilitePositive() == 0;
        assert eval.getUtiliteNegative() == 0;
        assert !eval.isSupprimee();
        System.out.println("Evaluation creee correctement");
        
        // Test 2: Calcul d'utilite nette
        System.out.println("\n[Test 2] Calcul d'utilite nette");
        assert eval.calculerUtiliteNet() == 0;
        eval.ajouterUtilitePositive();
        assert eval.getUtilitePositive() == 1;
        assert eval.calculerUtiliteNet() == 1;
        
        eval.ajouterUtiliteNegative();
        assert eval.getUtiliteNegative() == 1;
        assert eval.calculerUtiliteNet() == 0;
        System.out.println("Calcul d'utilite net correct");
        
        // Test 3: Suppression d'une evaluation
        System.out.println("\n[Test 3] Suppression d'une evaluation");
        assert !eval.isSupprimee();
        eval.marquerCommeSupprimee();
        assert eval.isSupprimee();
        System.out.println("evaluation marquee comme supprimee");
        
        // Test 4: ToString
        System.out.println("\n[Test 4] Affichage de l'Evaluation");
        String affichage = eval.toString();
        assert affichage.contains("Alice");
        assert affichage.contains("9");
        System.out.println(affichage);
        
        // Test 5: Affichage formate
        System.out.println("\n[Test 5] Affichage formate");
        eval.afficher();
        System.out.println("Affichage formate complete");
        
        System.out.println("\nEvaluation: TOUS LES TESTS ReUSSIS");
    }
    
    public static void testTest() {
        System.out.println("\n" + "=".repeat(60));
        System.out.println("TEST: Test");
        System.out.println("=".repeat(60));
        
        // Preparation des donnees
        Testeur testeur = new Testeur("Bob");
        JeuVideo jeu = new JeuVideo("Zelda", "Aventure", "Nintendo", "T");
        SupportJeu support = new SupportJeu("Switch", 2017, "Nintendo", 139.3, 95);
        InstanceJeu instance = new InstanceJeu(jeu, support);
        
        // Test 1: Creation d'un Test
        System.out.println("\n[Test 1] Creation d'un Test");
        Test test = new Test(testeur, instance, "Test complet effectue", 8);
        assert test.getAuteur() == testeur;
        assert test.getInstanceJeuTestee() == instance;
        assert test.getInstanceJeu() == instance;
        assert test.getContenu().equals("Test complet effectue");
        assert test.getNote() == 8;
        assert test.getDate() != null;
        System.out.println("Test cree correctement");
        
        // Test 2: Validation des notes
        System.out.println("\n[Test 2] Validation des notes");
        Test testZero = new Test(testeur, instance, "Test basique", 0);
        assert testZero.getNote() == 0;
        
        Test testDix = new Test(testeur, instance, "Test excellent", 10);
        assert testDix.getNote() == 10;
        System.out.println("Notes valides (0-10) acceptees");
        
        // Test 3: ToString
        System.out.println("\n[Test 3] Affichage du Test");
        String affichage = test.toString();
        assert affichage.contains("Bob");
        assert affichage.contains("Zelda");
        System.out.println(affichage);
        
        // Test 4: Affichage formate
        System.out.println("\n[Test 4] Affichage formate");
        test.afficher();
        System.out.println("Affichage formate complete");
        
        System.out.println("\nTest: TOUS LES TESTS ReUSSIS");
    }
    
    public static void testJeton() {
        System.out.println("\n" + "=".repeat(60));
        System.out.println("TEST: Jeton");
        System.out.println("=".repeat(60));
        
        // Preparation des donnees
        Joueur joueur = new Joueur("Charlie");
        JeuVideo jeu = new JeuVideo("Mario Kart", "Course", "Nintendo", "T");
        SupportJeu support = new SupportJeu("Switch", 2017, "Nintendo", 139.3, 95);
        InstanceJeu instance = new InstanceJeu(jeu, support);
        
        // Test 1: Creation d'un Jeton
        System.out.println("\n[Test 1] Creation d'un Jeton");
        Jeton jeton = new Jeton(joueur, instance);
        assert jeton.getProprietaire() == joueur;
        assert jeton.getInstanceJeuCible() == instance;
        assert jeton.getInstanceJeu() == instance;
        System.out.println("Jeton cree correctement");
        
        // Test 2: ToString
        System.out.println("\n[Test 2] Affichage du Jeton");
        String affichage = jeton.toString();
        assert affichage.contains("Charlie");
        assert affichage.contains("Mario Kart");
        assert affichage.contains("Switch");
        System.out.println(affichage);
        
        // Test 3: Plusieurs jetons
        System.out.println("\n[Test 3] Creation de plusieurs jetons");
        Joueur joueur2 = new Joueur("Dave");
        Jeton jeton2 = new Jeton(joueur, instance);
        Jeton jeton3 = new Jeton(joueur2, instance);
        
        assert jeton.getProprietaire() == joueur;
        assert jeton2.getProprietaire() == joueur;
        assert jeton3.getProprietaire() == joueur2;
        System.out.println("Plusieurs jetons crees avec proprietaires differents");
        
        System.out.println("\nJeton: TOUS LES TESTS ReUSSIS");
    }
    
    public static void lunchTestsEvaluationAndMore() {
        try {
            testEvaluation();
            testTest();
            testJeton();
        } catch (AssertionError e) {
            System.out.println("ERREUR: " + e.getMessage());
        }
    }
}








