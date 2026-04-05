package ClassTest;

import model.jeu.SupportJeu;

public class TestSupportJeu {
    public static void testSupportJeu() {
        System.out.println("\n" + "=".repeat(60));
        System.out.println("TEST: SupportJeu");
        System.out.println("=".repeat(60));
        
        // Test 1: Creation d'un SupportJeu
        System.out.println("\n[Test 1] Creation d'un SupportJeu");
        SupportJeu support = new SupportJeu("Nintendo Switch", 2017, "Nintendo", 139.3, 95);
        assert support.getNomPlateforme().equals("Nintendo Switch");
        assert support.getAnneeSortie() == 2017;
        assert support.getDeveloppeur().equals("Nintendo");
        assert support.getVentesGlobales() == 139.3;
        assert support.getScoreCritiqueStandard() == 95;
        System.out.println("SupportJeu cree correctement");
        
        // Test 2: ToString
        System.out.println("\n[Test 2] Affichage du SupportJeu");
        String affichage = support.toString();
        assert affichage.contains("Nintendo Switch");
        assert affichage.contains("2017");
        System.out.println(affichage);
        
        // Test 3: Getters
        System.out.println("\n[Test 3] Verification des getters");
        assert support.getNomPlateforme().equals("Nintendo Switch");
        assert support.getAnneeSortie() == 2017;
        assert support.getDeveloppeur().equals("Nintendo");
        assert support.getVentesGlobales() == 139.3;
        assert support.getScoreCritiqueStandard() == 95;
        System.out.println("Tous les getters fonctionnent");
        
        // Test 4: Differents supports
        System.out.println("\n[Test 4] Creation de differents supports");
        SupportJeu ps5 = new SupportJeu("PlayStation 5", 2020, "Sony", 38.5, 94);
        SupportJeu xbox = new SupportJeu("Xbox Series X", 2020, "Microsoft", 18.2, 94);
        SupportJeu wii = new SupportJeu("Nintendo Wii", 2006, "Nintendo", 101.6, 76);
        
        assert ps5.getNomPlateforme().equals("PlayStation 5");
        assert xbox.getNomPlateforme().equals("Xbox Series X");
        assert wii.getNomPlateforme().equals("Nintendo Wii");
        System.out.println("Plusieurs supports crees avec succEs");
        
        System.out.println("\nSupportJeu: TOUS LES TESTS ReUSSIS");
    }
    
    public static void lunchTestsSupportJeu() {
        try {
            testSupportJeu();
        } catch (AssertionError e) {
            System.out.println("ERREUR: " + e.getMessage());
        }
    }
}








