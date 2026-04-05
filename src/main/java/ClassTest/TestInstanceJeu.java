package ClassTest;

import model.evaluation.Evaluation;
import model.jeu.InstanceJeu;
import model.jeu.JeuVideo;
import model.jeu.SupportJeu;
import model.personne.Joueur;
import model.personne.Testeur;
import model.test.Test;

public class TestInstanceJeu {
    public static void testInstanceJeu() {
        System.out.println("\n" + "=".repeat(60));
        System.out.println("TEST: InstanceJeu");
        System.out.println("=".repeat(60));
        
        // Preparation des donnees
        JeuVideo jeu = new JeuVideo("The Legend of Zelda", "Aventure", "Nintendo", "T10+");
        SupportJeu support = new SupportJeu("Nintendo Switch", 2017, "Nintendo", 139.3, 95);
        
        // Test 1: Creation d'une InstanceJeu
        System.out.println("\n[Test 1] Creation d'une InstanceJeu");
        InstanceJeu instance = new InstanceJeu(jeu, support);
        assert instance.getJeu() == jeu;
        assert instance.getSupport() == support;
        assert instance.getJetonsAccumules() == 0;
        assert instance.getTestOfficiel() == null;
        assert instance.getEvaluationsJoueurs().isEmpty();
        System.out.println("InstanceJeu creee correctement");
        
        // Test 2: Gestion des jetons
        System.out.println("\n[Test 2] Gestion des jetons");
        Joueur joueur1 = new Joueur("Alice");
        Joueur joueur2 = new Joueur("Bob");
        
        instance.ajouterJeton(joueur1);
        assert instance.getJetonsAccumules() == 1;
        assert instance.getProprietairesJetons().contains(joueur1);
        
        instance.ajouterJeton(joueur2);
        assert instance.getJetonsAccumules() == 2;
        
        instance.retirerJeton(joueur1);
        assert instance.getJetonsAccumules() == 1;
        assert !instance.getProprietairesJetons().contains(joueur1);
        
        System.out.println("Gestion des jetons fonctionnelle");
        
        // Test 3: Liberation des jetons
        System.out.println("\n[Test 3] Liberation des jetons");
        instance.libererJetons();
        assert instance.getJetonsAccumules() == 0;
        assert instance.getProprietairesJetons().isEmpty();
        System.out.println("Jetons liberes correctement");
        
        // Test 4: Gestion des evaluations
        System.out.println("\n[Test 4] Gestion des evaluations");
        Joueur evaluateur = new Joueur("Charlie");
        evaluateur.ajouterJeu(instance);
        evaluateur.declarerTempsJeu(instance, 5);
        
        Evaluation eval = new Evaluation(evaluateur, "Excellent jeu!", "1.0", 9);
        instance.ajouterEvaluation(eval);
        assert instance.getEvaluationsJoueurs().size() == 1;
        assert instance.getEvaluationsJoueurs().contains(eval);
        System.out.println("evaluations gerees correctement");
        
        // Test 5: Test officiel
        System.out.println("\n[Test 5] Gestion du test officiel");
        assert instance.getTestOfficiel() == null;
        
        // Creer un testeur et un test
        Testeur testeur = new Testeur("David");
        // Note: Nous ne pouvons pas appeler directement publierTest sans effectuer les verifications,
        // donc nous testons setTestOfficiel directement
        Test testOfficial = new Test(testeur, instance, "Test complet effectue", 8);
        instance.setTestOfficiel(testOfficial);
        
        assert instance.getTestOfficiel() == testOfficial;
        System.out.println("Test officiel assigne correctement");
        
        // Test 6: ToString
        System.out.println("\n[Test 6] Affichage de l'InstanceJeu");
        String affichage = instance.toString();
        assert affichage.contains("The Legend of Zelda");
        assert affichage.contains("Nintendo Switch");
        System.out.println("" + affichage);
        
        // Test 7: Getters
        System.out.println("\n[Test 7] Verification des getters");
        assert instance.getJeu() == jeu;
        assert instance.getSupport() == support;
        assert instance.getEvaluationsJoueurs().size() == 1;
        System.out.println("Tous les getters fonctionnent");
        
        System.out.println("\nInstanceJeu: TOUS LES TESTS ReUSSIS");
    }
    
    public static void lunchTestsInstanceJeu() {
        try {
            testInstanceJeu();
        } catch (AssertionError e) {
            System.out.println("ERREUR: " + e.getMessage());
        } catch (Exception e) {
            System.out.println("EXCEPTION: " + e.getMessage());
        }
    }
}






