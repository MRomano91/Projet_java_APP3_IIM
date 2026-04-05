package ClassTest;

import model.personne.Administrateur;
import model.personne.Invite;
import model.personne.Joueur;
import model.personne.Testeur;

public class TestPersonne {
    public static void testInvité() {
        System.out.println("\n" + "=".repeat(60));
        System.out.println("TEST: Invité");
        System.out.println("=".repeat(60));
        
        // Test 1: Création d'un Invité
        System.out.println("\n[Test 1] Création d'un Invité");
        Invite invite = new Invite();
        assert invite.getPseudo().equals("invité");
        assert !invite.isBloque();
        System.out.println("Invité créé avec pseudo 'invité'");
        
        // Test 2: Permissions d'un invité (lecture seule)
        System.out.println("\n[Test 2] Vérification des permissions");
        assert invite.peutFaire("consulter");
        assert invite.peutFaire("chercher");
        assert invite.peutFaire("lire");
        assert !invite.peutFaire("publier");
        assert !invite.peutFaire("voter");
        assert !invite.peutFaire("bloquer");
        assert !invite.peutFaire("supprimer");
        System.out.println("Permissions correctes (lecture seule)");
        
        // Test 3: Affichage des infos
        System.out.println("\n[Test 3] Affichage des informations");
        System.out.println("Affichage du profil invité:");
        invite.afficherInfos();
        System.out.println("Informations affichées");
        
        System.out.println("\nInvité: TOUS LES TESTS RÉUSSIS");
    }
    
    public static void testTesteur() {
        System.out.println("\n" + "=".repeat(60));
        System.out.println("TEST: Testeur");
        System.out.println("=".repeat(60));
        
        // Test 1: Création d'un Testeur
        System.out.println("\n[Test 1] Création d'un Testeur");
        Testeur testeur = new Testeur("Bob");
        assert testeur.getPseudo().equals("Bob");
        assert testeur.getStockJetons() == 3;
        assert testeur.getTestsPublies().isEmpty();
        System.out.println("Testeur créé avec pseudo 'Bob'");
        
        // Test 2: Permissions d'un testeur
        System.out.println("\n[Test 2] Vérification des permissions");
        assert testeur.peutFaire("consulter");
        assert testeur.peutFaire("publier");
        assert testeur.peutFaire("publier test");
        assert testeur.peutFaire("signaler");
        assert !testeur.peutFaire("bloquer");
        assert !testeur.peutFaire("supprimer");
        System.out.println("Permissions correctes pour un testeur");
        
        // Test 3: Affichage des infos
        System.out.println("\n[Test 3] Affichage des informations");
        System.out.println("Affichage du profil testeur:");
        testeur.afficherInfos();
        System.out.println("Informations affichées");
        
        System.out.println("\n✅ Testeur: TOUS LES TESTS RÉUSSIS");
    }
    
    public static void testAdministrateur() {
        System.out.println("\n" + "=".repeat(60));
        System.out.println("TEST: Administrateur");
        System.out.println("=".repeat(60));
        
        // Test 1: Création d'un Administrateur
        System.out.println("\n[Test 1] Création d'un Administrateur");
        Administrateur admin = new Administrateur("Charlie");
        assert admin.getPseudo().equals("Charlie");
        assert admin.getStockJetons() == 3;
        System.out.println("Administrateur créé avec pseudo 'Charlie'");
        
        // Test 2: Permissions d'un administrateur
        System.out.println("\n[Test 2] Vérification des permissions");
        assert admin.peutFaire("consulter");
        assert admin.peutFaire("publier");
        assert admin.peutFaire("bloquer");
        assert admin.peutFaire("debloquer");
        assert admin.peutFaire("supprimer");
        assert admin.peutFaire("promouvoir");
        System.out.println("Permissions correctes pour un administrateur");
        
        // Test 3: Blocage/déblocage de membres
        System.out.println("\n[Test 3] Gestion des blocages");
        Joueur joueur = new Joueur("Dave");
        admin.bloquerMembre(joueur);
        assert joueur.isBloque();
        
        admin.debloquerMembre(joueur);
        assert !joueur.isBloque();
        System.out.println("Blocage et déblocage de membres fonctionnels");
        
        // Test 4: Affichage des infos
        System.out.println("\n[Test 4] Affichage des informations");
        System.out.println("Affichage du profil admin:");
        admin.afficherInfos();
        System.out.println("Informations affichées");
        
        System.out.println("\nAdministrateur: TOUS LES TESTS RÉUSSIS");
    }
    
    public static void lunchTestsPersonne() {
        try {
            testInvité();
            testTesteur();
            testAdministrateur();
        } catch (AssertionError e) {
            System.out.println("ERREUR: " + e.getMessage());
        }
    }
}
