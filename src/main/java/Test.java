import ClassTest.TestCSVLoader;
import ClassTest.TestEvaluation;
import ClassTest.TestInstanceJeu;
import ClassTest.TestJeuVideo;
import ClassTest.TestJoueur;
import ClassTest.TestPersonne;
import ClassTest.TestSupportJeu;

/**
 * Classe principale de tests pour le package model.
 * Teste le chargement des donnees, les entites du modEle, et les comportements attendus.
 */
public class Test {
    public static void LunchTests() {
        System.out.println("\n" + "=".repeat(60));
        System.err.println("||".repeat(30));
        String title1 = "     SUITE COMPLETE DE TESTS - PACKAGE MODEL     ";
        System.out.println("||" + String.format("%-58s", title1).substring(0, 58) + "||");
        System.err.println("||".repeat(30));
        System.out.println("=".repeat(60) + "\n");
        
        // Tests du CSV Loader
        System.out.println(">>> PHASE 1: Chargement des donnees CSV");
        System.out.println("----------------------------------------");
        TestCSVLoader.LunchTestsCSV();
        
        // Tests des jeux video
        System.out.println("\n>>> PHASE 2: Tests du modEle JeuVideo");
        System.out.println("----------------------------------------");
        TestJeuVideo.lunchTestsJeuVideo();
        
        // Tests des supports de jeu
        System.out.println("\n>>> PHASE 3: Tests du modEle SupportJeu");
        System.out.println("----------------------------------------");
        TestSupportJeu.lunchTestsSupportJeu();
        
        // Tests des instances de jeu
        System.out.println("\n>>> PHASE 4: Tests du modEle InstanceJeu");
        System.out.println("----------------------------------------");
        TestInstanceJeu.lunchTestsInstanceJeu();
        
        // Tests des joueurs
        System.out.println("\n>>> PHASE 5: Tests du modEle Joueur");
        System.out.println("----------------------------------------");
        TestJoueur.lunchTestsJoueur();
        
        // Tests des autres personnes (Invite, Testeur, Admin)
        System.out.println("\n>>> PHASE 6: Tests des autres personnes");
        System.out.println("----------------------------------------");
        TestPersonne.lunchTestsPersonne();
        
        // Tests des evaluations, tests et jetons
        System.out.println("\n>>> PHASE 7: Tests des evaluations, tests et jetons");
        System.out.println("----------------------------------------");
        TestEvaluation.lunchTestsEvaluationAndMore();
        
        // Resume final
        System.out.println("\n" + "=".repeat(60));
        System.err.println("||".repeat(30));
        String titleEnd = "   TOUS LES TESTS TERMINES AVEC SUCCES   ";
        System.out.println("||" + String.format("%-58s", titleEnd).substring(0, 58) + "||");
        System.err.println("||".repeat(30));
        System.out.println("=".repeat(60) + "\n");
    }
}







