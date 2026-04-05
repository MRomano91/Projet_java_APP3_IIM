package ClassTest;

import java.io.IOException;
import java.util.List;

import model.jeu.InstanceJeu;
import model.jeu.JeuVideo;
import util.CSVLoader;

public class TestCSVLoader {
    private static int testsReussis = 0;
    private static int testsEchoues = 0;

    public static void LunchTestsCSV() {
        System.out.println("==============================================");
        System.err.println("||                                          ||");
        System.out.println("||       TESTS DE LA CLASSE CSVLoader       ||");
        System.err.println("||                                          ||");
        System.out.println("==============================================\n");

        testChargementFichierValide();
        testFichierNonExistant();
        testRegroupementJeux();
        testExtractionDonnees();
        testIgnoranceLignesIncompletes();
        
        afficherResume();
    }

    /**
     * Test 1 : Charge un CSV valide et verifie qu'on reCoit une liste non vide
     */
    private static void testChargementFichierValide() {
        System.out.println("TEST 1 : Chargement d'un fichier CSV valide");
        System.out.println("---------------------------------------------");
        try {
            CSVLoader loader = new CSVLoader("data/test_vg_data.csv");
            List<JeuVideo> jeux = loader.chargerJeux();
            
            if (jeux != null && !jeux.isEmpty()) {
                System.out.println("[OK] REUSSI : " + jeux.size() + " jeu(x) charge(s)");
                for (JeuVideo jeu : jeux) {
                    System.out.println("   - " + jeu.getNom() + " (" + jeu.getCategorie() + ")");
                }
                testsReussis++;
            } else {
                System.out.println("[KO] ECHOUE : Liste vide ou null");
                testsEchoues++;
            }
        } catch (IOException e) {
            System.out.println("[KO] ECHOUE : " + e.getMessage());
            testsEchoues++;
        }
        System.out.println();
    }

    /**
     * Test 2 : Tente de charger un fichier qui n'existe pas
     */
    private static void testFichierNonExistant() {
        System.out.println("TEST 2 : Gestion d'un fichier inexistant");
        System.out.println("---------------------------------------------");
        try {
            CSVLoader loader = new CSVLoader("data/fichier_inexistant.csv");
            List<JeuVideo> jeux = loader.chargerJeux();
            jeux.get(0).toString();
            System.out.println("[KO] ECHOUE : Aurait du lever une IOException");
            testsEchoues++;
        } catch (IOException e) {
            System.out.println("[OK] REUSSI : IOException correctement levee");
            System.out.println("   Message : " + e.getMessage());
            testsReussis++;
        }
        System.out.println();
    }

    /**
     * Test 3 : Verifie que les supports d'un meme jeu sont regroupes
     * (Ex: Wii Sports existe sur Wii et PS3, doit etre un seul JeuVideo)
     */
    private static void testRegroupementJeux() {
        System.out.println("TEST 3 : Regroupement des supports par jeu");
        System.out.println("---------------------------------------------");
        try {
            CSVLoader loader = new CSVLoader("data/test_vg_data.csv");
            List<JeuVideo> jeux = loader.chargerJeux();
            
            // Chercher "Wii Sports" qui doit avoir 2 supports (Wii et PS3)
            JeuVideo wiiSports = jeux.stream()
                .filter(j -> j.getNom().equals("Wii Sports"))
                .findFirst()
                .orElse(null);
            
            if (wiiSports != null && wiiSports.getInstancesJeu().size() == 2) {
                System.out.println("[OK] REUSSI : Wii Sports possede 2 instances");
                for (InstanceJeu instance : wiiSports.getInstancesJeu()) {
                    System.out.println("   - " + instance.getSupport().getNomPlateforme() + " (" + instance.getSupport().getAnneeSortie() + ")");
                }
                testsReussis++;
            } else {
                int count = wiiSports != null ? wiiSports.getInstancesJeu().size() : 0;
                System.out.println("[KO] ECHOUE : Wii Sports possede " + count + " instance(s) au lieu de 2");
                testsEchoues++;
            }
        } catch (IOException e) {
            System.out.println("[KO] ECHOUE : " + e.getMessage());
            testsEchoues++;
        }
        System.out.println();
    }

    /**
     * Test 4 : Verifie l'extraction correcte des donnees
     */
    private static void testExtractionDonnees() {
        System.out.println("TEST 4 : Extraction correcte des donnees");
        System.out.println("---------------------------------------------");
        try {
            CSVLoader loader = new CSVLoader("data/test_vg_data.csv");
            List<JeuVideo> jeux = loader.chargerJeux();
            
            if (jeux.isEmpty()) {
                System.out.println("[KO] ECHOUE : Aucun jeu charge");
                testsEchoues++;
                return;
            }
            
            // Verifier le premier jeu : Wii Sports
            JeuVideo jeu = jeux.get(0);
            InstanceJeu instance = jeu.getInstancesJeu().get(0);
            
            boolean nomOk = jeu.getNom().equals("Wii Sports");
            boolean categorieOk = jeu.getCategorie().equals("Sports");
            boolean editeurOk = jeu.getEditeur().equals("Nintendo");
            boolean classementOk = jeu.getClassement().equals("E");
            
            boolean plateformeOk = instance.getSupport().getNomPlateforme().equals("Wii");
            boolean anneeOk = instance.getSupport().getAnneeSortie() == 2006;
            boolean ventesOk = Math.abs(instance.getSupport().getVentesGlobales() - 82.53) < 0.01;
            boolean scoreOk = instance.getSupport().getScoreCritiqueStandard() == 76;
            
            if (nomOk && categorieOk && editeurOk && classementOk && 
                plateformeOk && anneeOk && ventesOk && scoreOk) {
                System.out.println("[OK] REUSSI : Toutes les donnees extraites correctement");
                System.out.println("   Jeu: " + jeu.getNom() + " - " + jeu.getCategorie());
                System.out.println("   Support: " + instance.getSupport().getNomPlateforme() + " (" + instance.getSupport().getAnneeSortie() + ")");
                System.out.println("   Ventes: " + instance.getSupport().getVentesGlobales() + "M | Score: " + instance.getSupport().getScoreCritiqueStandard());
                testsReussis++;
            } else {
                System.out.println("[KO] ECHOUE : Donnees extraites incorrectement");
                System.out.println("   Jeu: " + (nomOk ? "OK" : "KO") + " nom");
                System.out.println("   Categorie: " + (categorieOk ? "OK" : "KO"));
                System.out.println("   Editeur: " + (editeurOk ? "OK" : "KO"));
                System.out.println("   Support: " + (plateformeOk ? "OK" : "KO") + " plateforme");
                System.out.println("   Annee: " + (anneeOk ? "OK" : "KO"));
                System.out.println("   Ventes: " + (ventesOk ? "OK" : "KO"));
                System.out.println("   Score: " + (scoreOk ? "OK" : "KO"));
                testsEchoues++;
            }
        } catch (IOException e) {
            System.out.println("[KO] ECHOUE : " + e.getMessage());
            testsEchoues++;
        }
        System.out.println();
    }

    /**
     * Test 5 : Verifie que les lignes incomplEtes sont ignorees
     * (Ex: Super Mario Bros. n'a pas de Critic_Score, doit etre ignore)
     */
    private static void testIgnoranceLignesIncompletes() {
        System.out.println("TEST 5 : Ignorance des lignes incompletes");
        System.out.println("---------------------------------------------");
        try {
            CSVLoader loader = new CSVLoader("data/test_vg_data.csv");
            List<JeuVideo> jeux = loader.chargerJeux();
            
            // Verifier que "Super Mario Bros." n'a pas de supports
            // (car il manque Critic_Score qui est obligatoire)
            JeuVideo superMario = jeux.stream()
                .filter(j -> j.getNom().equals("Super Mario Bros."))
                .findFirst()
                .orElse(null);
            
            if (superMario == null || superMario.getInstancesJeu().isEmpty()) {
                System.out.println("[OK] REUSSI : Super Mario Bros. ignore (donnees incompletes)");
                System.out.println("   Jeux valides charges : " + jeux.size());
                testsReussis++;
            } else {
                System.out.println("[KO] ECHOUE : Super Mario Bros. a ete charge malgre donnees manquantes");
                System.out.println("   Instances trouvees : " + superMario.getInstancesJeu().size());
                testsEchoues++;
            }
        } catch (IOException e) {
            System.out.println("[KO] ECHOUE : " + e.getMessage());
            testsEchoues++;
        }
        System.out.println();
    }

    /**
     * Affiche un resume des resultats des tests
     */
    private static void afficherResume() {
        int total = testsReussis + testsEchoues;
        double pourcentage = total > 0 ? (testsReussis * 100.0 / total) : 0;
        
        System.out.println("\n==================================================");
        System.err.println("||                                              ||");
        System.out.println("||             RESUME DES TESTS CSV             ||");
        System.err.println("||                                              ||");
        System.out.println("==================================================");
        System.out.println("|| Reussis    : " + String.format("%-32d||", testsReussis));
        System.out.println("|| Echoues    : " + String.format("%-32d||", testsEchoues));
        System.out.println("|| Total      : " + String.format("%-32d||", total));
        System.out.println("|| Taux       : " + String.format("%-30.1f %%||", pourcentage));
        System.out.println("==================================================");
        
        if (testsEchoues == 0) {
            System.out.println("\nTOUS LES TESTS du CSV LOADER SONT PASSES AVEC SUCCES !");
        }
    }
}








