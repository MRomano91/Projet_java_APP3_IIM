package ClassTest;

import model.jeu.InstanceJeu;
import model.jeu.JeuVideo;
import model.jeu.SupportJeu;

public class TestJeuVideo {
    public static void testJeuVideo() {
        System.out.println("\n" + "=".repeat(60));
        System.out.println("TEST: JeuVideo");
        System.out.println("=".repeat(60));
        
        // Test 1: Creation d'un JeuVideo
        System.out.println("\n[Test 1] Creation d'un JeuVideo");
        JeuVideo jeu = new JeuVideo("Mario Kart 8", "Course", "Nintendo", "T pour Tous");
        assert jeu.getNom().equals("Mario Kart 8") : "Nom incorrect";
        assert jeu.getCategorie().equals("Course") : "Categorie incorrecte";
        assert jeu.getEditeur().equals("Nintendo") : "editeur incorrect";
        assert jeu.getClassement().equals("T pour Tous") : "Classement incorrect";
        assert jeu.getInstancesJeu().isEmpty() : "Instances initialement vides";
        System.out.println("JeuVideo cree correctement");
        
        // Test 2: ToString
        System.out.println("\n[Test 2] Affichage du JeuVideo");
        String affichage = jeu.toString();
        assert affichage.contains("Mario Kart 8") : "toString ne contient pas le nom";
        System.out.println(affichage);
        
        // Test 3: Ajouter une instance de jeu
        System.out.println("\n[Test 3] Ajout d'instances du jeu");
        SupportJeu support1 = new SupportJeu("Switch", 2014, "Nintendo", 59.2, 92);
        SupportJeu support2 = new SupportJeu("Wii U", 2013, "Nintendo", 13.5, 88);
        
        InstanceJeu instance1 = new InstanceJeu(jeu, support1);
        InstanceJeu instance2 = new InstanceJeu(jeu, support2);
        
        jeu.ajouterInstance(instance1);
        jeu.ajouterInstance(instance2);
        
        assert jeu.getInstancesJeu().size() == 2 : "Nombre d'instances incorrect";
        System.out.println("2 instances ajoutees");
        
        // Test 4: Getters
        System.out.println("\n[Test 4] Verification des getters");
        assert jeu.getNom().equals("Mario Kart 8");
        assert jeu.getCategorie().equals("Course");
        assert jeu.getEditeur().equals("Nintendo");
        assert jeu.getClassement().equals("T pour Tous");
        assert jeu.getInstancesJeu().contains(instance1);
        assert jeu.getInstancesJeu().contains(instance2);
        System.out.println("Tous les getters fonctionnent");
        
        System.out.println("\n JeuVideo: TOUS LES TESTS ReUSSIS");
    }
    
    public static void lunchTestsJeuVideo() {
        try {
            testJeuVideo();
        } catch (AssertionError e) {
            System.out.println("ERREUR: " + e.getMessage());
        }
    }
}








