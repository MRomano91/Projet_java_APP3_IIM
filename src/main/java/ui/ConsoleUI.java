package ui;

import java.util.InputMismatchException;
import java.util.List;
import java.util.Scanner;

import app.Plateforme;
import model.evaluation.Evaluation;
import model.jeu.InstanceJeu;
import model.jeu.JeuVideo;
import model.personne.Administrateur;
import model.personne.Invite;
import model.personne.Joueur;
import model.personne.Membre;
import model.personne.Testeur;

public class ConsoleUI {
    private final Plateforme plateforme;
    private final Scanner scanner;
    private boolean enCours;

    public ConsoleUI(Plateforme plateforme) {
        this.plateforme = plateforme;
        this.scanner = new Scanner(System.in);
        this.enCours = true;
    }

    /**
     * Lance l'interface console de la plateforme.
     */
    public void demarrer() {
        System.out.println("\n" + "=".repeat(60));
        System.err.println("||" + "  ".repeat(14));
        System.out.println("||  BIENVENUE SUR LA PLATEFORME DE JEUX VIDEO  " + " ".repeat(3) + "||");
        System.err.println("||" + "  ".repeat(14));
        System.out.println("=".repeat(60));
        
        // Charger les jeux depuis le CSV
        plateforme.chargerJeuxDepuisCSV("data/vg_data.csv");
        
        // Créer un compte administrateur pré-enregistré
        creerAdminPreenregistre();
        
        while (enCours) {
            afficherMenuPrincipal();
        }
        
        System.out.println("\nAu revoir!");
        scanner.close();
    }

    /**
     * Affiche le menu principal et gère la navigation.
     */
    private void afficherMenuPrincipal() {
        System.out.println("\n" + "=".repeat(60));
        System.out.println("MENU PRINCIPAL");
        System.out.println("=".repeat(60));
        System.out.println("1. S'inscrire");
        System.out.println("2. Se connecter");
        System.out.println("3. Se connecter en tant qu'invité");
        System.out.println("4. Afficher les statistiques");
        System.out.println("5. Quitter");
        System.out.println("=".repeat(60));
        System.out.print("Votre choix: ");
        
        try {
            int choix = scanner.nextInt();
            scanner.nextLine();  // Consommer la nouvelle ligne
            
            if (choix == 1) {
                System.out.print("Entrez votre pseudo: ");
                String pseudoInscription = scanner.nextLine();
                plateforme.inscription(pseudoInscription);
            } else if (choix == 2) {
                System.out.print("Entrez votre pseudo: ");
                String pseudoConnexion = scanner.nextLine();
                if (plateforme.connexion(pseudoConnexion)) {
                    afficherMenuUtilisateur();
                }
            } else if (choix == 3) {
                connexionInvite();
            } else if (choix == 4) {
                plateforme.afficherStatistiques();
            } else if (choix == 5) {
                enCours = false;
            } else {
                System.out.println("/!\\ Choix invalide!");
            }
        } catch (Exception e) {
            System.out.println("/!\\ Erreur: " + e.getMessage());
            scanner.nextLine();
        }
    }

    /**
     * Affiche le menu approprié selon le type d'utilisateur connecté.
     */
    private void afficherMenuUtilisateur() {
        Membre utilisateur = plateforme.getSessionActuelle();
        
        if (utilisateur instanceof Invite) {
            afficherMenuInvite();
        } else if (utilisateur instanceof Administrateur) {
            afficherMenuAdmin();
        } else if (utilisateur instanceof Testeur) {
            afficherMenuTesteur();
        } else if (utilisateur instanceof Joueur) {
            afficherMenuJoueur();
        }
    }

    /**
     * Menu pour les invités (lecture seule).
     */
    private void afficherMenuInvite() {
        Invite invite = (Invite) plateforme.getSessionActuelle();
        boolean continuer = true;
        
        while (continuer) {
            System.out.println("\n" + "=".repeat(60));
            System.out.println("MENU INVITÉ");
            System.out.println("=".repeat(60));
            System.out.println("1. Consulter les jeux");
            System.out.println("2. Rechercher un jeu");
            System.out.println("3. Voir les jeux les plus populaires");
            System.out.println("4. S'inscrire");
            System.out.println("5. Se déconnecter");
            System.out.println("=".repeat(60));
            System.out.print("Votre choix: ");
            
            try {
                int choix = scanner.nextInt();
                scanner.nextLine();
                
                if (choix == 1) {
                    afficherCatalogue();
                } else if (choix == 2) {
                    System.out.print("Critère de recherche: ");
                    String critere = scanner.nextLine();
                    afficherResultatsRecherche(plateforme.rechercher(critere));
                } else if (choix == 3) {
                    afficherJeuxPopulaires();
                } else if (choix == 4) {
                    System.out.print("Entrez votre pseudo: ");
                    String pseudo = scanner.nextLine();
                    plateforme.inscription(pseudo);
                    continuer = false;
                } else if (choix == 5) {
                    plateforme.deconnexion();
                    continuer = false;
                } else {
                    System.out.println("/!\\ Choix invalide!");
                }
            } catch (Exception e) {
                System.out.println("/!\\ Erreur: " + e.getMessage());
                scanner.nextLine();
            }
        }
    }

    /**
     * Menu pour les joueurs.
     */
    private void afficherMenuJoueur() {
        Joueur joueur = (Joueur) plateforme.getSessionActuelle();
        boolean continuer = true;
        
        while (continuer) {
            System.out.println("\n" + "=".repeat(60));
            System.out.println("MENU JOUEUR - " + joueur.getPseudo());
            System.out.println("=".repeat(60));
            System.out.println("1. Voir mon profil");
            System.out.println("2. Consulter les jeux");
            System.out.println("3. Rechercher un jeu");
            System.out.println("4. Voir les jeux les plus populaires");
            System.out.println("5. Ajouter un jeu à ma bibliothèque");
            System.out.println("6. Déclarer mon temps de jeu");
            System.out.println("7. Voir mes évaluations");
            System.out.println("8. Ajouter une évaluation");
            System.out.println("9. Voter sur une évaluation");
            System.out.println("10. Placer un jeton sur un jeu");
            System.out.println("11. Retirer un jeton d'un jeu");
            System.out.println("12. Se déconnecter");
            System.out.println("13. Se désinscrire");
            System.out.println("=".repeat(60));
            System.out.print("Votre choix: ");
            
            try {
                int choix = scanner.nextInt();
                scanner.nextLine();
                
                if (choix == 1) {
                    joueur.afficherInfos();
                } else if (choix == 2) {
                    afficherCatalogue();
                } else if (choix == 3) {
                    System.out.print("Critère de recherche: ");
                    String critere = scanner.nextLine();
                    afficherResultatsRecherche(plateforme.rechercher(critere));
                } else if (choix == 4) {
                    afficherJeuxPopulaires();
                } else if (choix == 5) {
                    ajouterJeuBibliotheque(joueur);
                } else if (choix == 6) {
                    declarerTempsJeu(joueur);
                } else if (choix == 7) {
                    joueur.afficherMesEvaluations();
                } else if (choix == 8) {
                    ajouterEvaluation(joueur);
                } else if (choix == 9) {
                    voterSurEvaluation(joueur);
                } else if (choix == 10) {
                    placerJeton(joueur);
                } else if (choix == 11) {
                    retirerJeton(joueur);
                } else if (choix == 12) {
                    plateforme.deconnexion();
                    continuer = false;
                } else if (choix == 13) {
                    System.out.print("Êtes-vous sûr (oui/non)? ");
                    String confirmation = scanner.nextLine().trim().toLowerCase();
                    if (confirmation.equals("oui")) {
                        plateforme.desinscription(joueur.getPseudo());
                        continuer = false;
                    } else {
                        System.out.println("Désinscription annulée.");
                    }
                } else {
                    System.out.println("/!\\ Choix invalide!");
                }
            } catch (Exception e) {
                System.out.println("/!\\ Erreur: " + e.getMessage());
                scanner.nextLine();
            }
        }
    }

    /**
     * Menu pour les testeurs.
     */
    private void afficherMenuTesteur() {
        Testeur testeur = (Testeur) plateforme.getSessionActuelle();
        boolean continuer = true;
        
        while (continuer) {
            System.out.println("\n" + "=".repeat(60));
            System.out.println("MENU TESTEUR - " + testeur.getPseudo());
            System.out.println("=".repeat(60));
            System.out.println("1. Voir mon profil");
            System.out.println("2. Consulter les jeux");
            System.out.println("3. Rechercher un jeu");
            System.out.println("4. Voir mes tests publiés");
            System.out.println("5. Voir mes évaluations");
            System.out.println("6. Publier une évaluation");
            System.out.println("7. Publier un test");
            System.out.println("8. Signaler une evaluation");
            System.out.println("9. Se déconnecter");
            System.out.println("=".repeat(60));
            System.out.print("Votre choix: ");
            
            try {
                int choix = scanner.nextInt();
                scanner.nextLine();
                
                if (choix == 1) {
                    testeur.afficherInfos();
                } else if (choix == 2) {
                    afficherCatalogue();
                } else if (choix == 3) {
                    System.out.print("Critère de recherche: ");
                    String critere = scanner.nextLine();
                    afficherResultatsRecherche(plateforme.rechercher(critere));
                } else if (choix == 4) {
                    testeur.afficherMesTests();
                } else if (choix == 5) {
                    testeur.afficherMesEvaluations();
                } else if (choix == 6) {
                    ajouterEvaluation(testeur);
                } else if (choix == 7) {
                    publierTest(testeur);
                } else if (choix == 8) {
                    signalerEvaluation(testeur);
                } else if (choix == 9) {
                    plateforme.deconnexion();
                    continuer = false;
                } else {
                    System.out.println("/!\\ Choix invalide!");
                }
            } catch (Exception e) {
                System.out.println("/!\\ Erreur: " + e.getMessage());
                scanner.nextLine();
            }
        }
    }

    /**
     * Menu pour les administrateurs.
     */
    private void afficherMenuAdmin() {
        Administrateur admin = (Administrateur) plateforme.getSessionActuelle();
        boolean continuer = true;
        
        while (continuer) {
            System.out.println("\n" + "=".repeat(60));
            System.out.println("MENU ADMINISTRATEUR - " + admin.getPseudo());
            System.out.println("=".repeat(60));
            System.out.println("1. Voir mon profil");
            System.out.println("2. Consulter les jeux");
            System.out.println("3. Voir les statistiques");
            System.out.println("4. Gérer les membres");
            System.out.println("5. Supprimer une évaluation");
            System.out.println("6. Se déconnecter");
            System.out.println("=".repeat(60));
            System.out.print("Votre choix: ");
            
            try {
                int choix = scanner.nextInt();
                scanner.nextLine();
                
                if (choix == 1) {
                    admin.afficherInfos();
                } else if (choix == 2) {
                    afficherCatalogue();
                } else if (choix == 3) {
                    plateforme.afficherStatistiques();
                } else if (choix == 4) {
                    gererMembres(admin);
                } else if (choix == 5) {
                    supprimerEvaluation(admin);
                } else if (choix == 6) {
                    plateforme.deconnexion();
                    continuer = false;
                } else {
                    System.out.println("/!\\ Choix invalide!");
                }
            } catch (Exception e) {
                System.out.println("/!\\ Erreur: " + e.getMessage());
                scanner.nextLine();
            }
        }
    }

    /**
     * Affiche le catalogue de tous les jeux.
     */
    private void afficherCatalogue() {
        List<JeuVideo> jeux = plateforme.getCatalogueJeux();
        
        if (jeux.isEmpty()) {
            System.out.println("Le catalogue est vide.");
            return;
        }
        
        System.out.println("\n" + "-".repeat(60));
        System.out.println("CATALOGUE DE JEUX");
        System.out.println("-".repeat(60));
        
        for (int i = 0; i < jeux.size(); i++) {
            JeuVideo jeu = jeux.get(i);
            System.out.println("[" + (i + 1) + "] " + jeu.getNom() + " - " + jeu.getCategorie() + 
                             " (" + jeu.getInstancesJeu().size() + " plateforme(s))");
        }
        System.out.println("-".repeat(60));
    }

    /**
     * Affiche les résultats de recherche.
     */
    private void afficherResultatsRecherche(List<JeuVideo> resultats) {
        if (resultats.isEmpty()) {
            System.out.println("Aucun jeu trouvé.");
            return;
        }
        
        System.out.println("\n" + "-".repeat(60));
        System.out.println("RÉSULTATS DE RECHERCHE (" + resultats.size() + " jeu(x))");
        System.out.println("-".repeat(60));
        
        for (int i = 0; i < resultats.size(); i++) {
            JeuVideo jeu = resultats.get(i);
            System.out.println("[" + (i + 1) + "] " + jeu.toString());
        }
        System.out.println("-".repeat(60));
    }

    /**
     * Affiche les jeux les plus populaires (par jetons).
     */
    private void afficherJeuxPopulaires() {
        List<InstanceJeu> instances = plateforme.listerJeuxParJetons();
        
        if (instances.isEmpty()) {
            System.out.println("Aucun jeu dans le catalogue.");
            return;
        }
        
        System.out.println("\n" + "-".repeat(60));
        System.out.println("JEUX LES PLUS POPULAIRES");
        System.out.println("-".repeat(60));
        
        for (int i = 0; i < Math.min(20, instances.size()); i++) {
            InstanceJeu instance = instances.get(i);
            System.out.println("[" + (i + 1) + "] " + instance.toString());
        }
        System.out.println("-".repeat(60));
    }

    /**
     * Permet à un joueur d'ajouter un jeu à sa bibliothèque.
     */
    private void ajouterJeuBibliotheque(Joueur joueur) {
        afficherCatalogue();
        
        System.out.print("Numéro du jeu à ajouter: ");
        try {
            int numeroJeu = scanner.nextInt();
            scanner.nextLine();
            
            List<JeuVideo> jeux = plateforme.getCatalogueJeux();
            if (numeroJeu < 1 || numeroJeu > jeux.size()) {
                System.out.println("/!\\ Numéro invalide!");
                return;
            }
            
            JeuVideo jeu = jeux.get(numeroJeu - 1);
            
            if (jeu.getInstancesJeu().isEmpty()) {
                System.out.println("/!\\ Ce jeu n'a pas de version disponible.");
                return;
            }
            
            System.out.println("\nVersions disponibles:");
            for (int i = 0; i < jeu.getInstancesJeu().size(); i++) {
                InstanceJeu instance = jeu.getInstancesJeu().get(i);
                System.out.println("[" + (i + 1) + "] " + instance.getSupport().getNomPlateforme());
            }
            
            System.out.print("Numéro de la version: ");
            int numeroVersion = scanner.nextInt();
            scanner.nextLine();
            
            if (numeroVersion < 1 || numeroVersion > jeu.getInstancesJeu().size()) {
                System.out.println("/!\\ Numéro invalide!");
                return;
            }
            
            InstanceJeu instance = jeu.getInstancesJeu().get(numeroVersion - 1);
            joueur.ajouterJeu(instance);
            
        } catch (Exception e) {
            System.out.println("/!\\ Erreur: " + e.getMessage());
            scanner.nextLine();
        }
    }

    /**
     * Permet à l'admin de gérer les membres.
     */
    private void gererMembres(Administrateur admin) {
        System.out.println("\n" + "=".repeat(60));
        System.out.println("GESTION DES MEMBRES");
        System.out.println("=".repeat(60));
        System.out.println("1. Liste des membres");
        System.out.println("2. Bloquer un membre");
        System.out.println("3. Débloquer un membre");
        System.out.println("4. Promouvoir un membre");
        System.out.println("5. Désinscrire un membre");
        System.out.println("6. Retour");
        System.out.println("=".repeat(60));
        System.out.print("Votre choix: ");
        
        try {
            int choix = scanner.nextInt();
            scanner.nextLine();
            
            if (choix == 1) {
                afficherListeMembres();
            } else if (choix == 2) {
                System.out.print("Pseudo du membre à bloquer: ");
                String pseudoABloquer = scanner.nextLine();
                bloquerMembre(admin, pseudoABloquer);
            } else if (choix == 3) {
                System.out.print("Pseudo du membre à débloquer: ");
                String pseudoADebloquer = scanner.nextLine();
                debloquerMembre(admin, pseudoADebloquer);
            } else if (choix == 4) {
                System.out.print("Pseudo du membre à promouvoir: ");
                String pseudoAPromouvoir = scanner.nextLine();
                System.out.println("1. Promouvoir en Testeur");
                System.out.println("2. Promouvoir en Administrateur");
                System.out.print("Votre choix: ");
                int choixPromotion = scanner.nextInt();
                scanner.nextLine();
                if (choixPromotion == 1) {
                    plateforme.promouvoir(pseudoAPromouvoir, "testeur");
                } else if (choixPromotion == 2) {
                    plateforme.promouvoir(pseudoAPromouvoir, "admin");
                } else {
                    System.out.println("/!\\ Choix invalide!");
                }
            } else if (choix == 5) {
                System.out.print("Pseudo du membre à désinscrire: ");
                String pseudoADesinscrire = scanner.nextLine();
                if (plateforme.desinscription(pseudoADesinscrire)) {
                    System.out.println("Membre désinscrits avec succès.");
                }
            } else if (choix == 6) {
                // Retour
            } else {
                System.out.println("/!\\ Choix invalide!");
            }
        } catch (Exception e) {
            System.out.println("/!\\ Erreur: " + e.getMessage());
            scanner.nextLine();
        }
    }

    /**
     * Affiche la liste des membres.
     */
    private void afficherListeMembres() {
        List<Membre> membres = plateforme.getListeMembres();
        
        if (membres.isEmpty()) {
            System.out.println("Aucun membre inscrit.");
            return;
        }
        
        System.out.println("\n" + "-".repeat(60));
        System.out.println("LISTE DES MEMBRES (" + membres.size() + ")");
        System.out.println("-".repeat(60));
        
        for (int i = 0; i < membres.size(); i++) {
            Membre membre = membres.get(i);
            String status = membre.isBloque() ? " [BLOQUÉ]" : "";
            System.out.println("[" + (i + 1) + "] " + membre.getPseudo() + 
                             " (" + membre.getClass().getSimpleName() + ")" + status);
        }
        System.out.println("-".repeat(60));
    }

    /**
     * Bloque un membre.
     */
    private void bloquerMembre(Administrateur admin, String pseudo) {
        Membre membre = plateforme.getListeMembres().stream()
            .filter(m -> m.getPseudo().equals(pseudo))
            .findFirst()
            .orElse(null);
        
        if (membre == null) {
            System.out.println("/!\\ Membre non trouvé!");
            return;
        }
        
        admin.bloquerMembre(membre);
        System.out.println(pseudo + " a été bloqué.");
    }

    /**
     * Débloque un membre.
     */
    private void debloquerMembre(Administrateur admin, String pseudo) {
        Membre membre = plateforme.getListeMembres().stream()
            .filter(m -> m.getPseudo().equals(pseudo))
            .findFirst()
            .orElse(null);
        
        if (membre == null) {
            System.out.println("/!\\ Membre non trouvé!");
            return;
        }
        
        admin.debloquerMembre(membre);
        System.out.println(pseudo + " a été débloqué.");
    }

    /**
     * Permet à un testeur de publier un test pour un jeu.
     */
    private void publierTest(Testeur testeur) {
        try {
            System.out.println("\n=== Publier un test ===");
            
            // Afficher le catalogue
            List<JeuVideo> jeux = plateforme.getCatalogueJeux();
            if (jeux.isEmpty()) {
                System.out.println("/!\\ Aucun jeu disponible!");
                return;
            }
            
            afficherCatalogue();
            System.out.print("Numéro du jeu: ");
            int numJeu = scanner.nextInt();
            scanner.nextLine();
            
            if (numJeu < 1 || numJeu > jeux.size()) {
                System.out.println("/!\\ Numéro invalide!");
                return;
            }
            
            JeuVideo jeu = jeux.get(numJeu - 1);
            
            // Sélectionner la version (instance)
            List<InstanceJeu> instances = jeu.getInstancesJeu();
            if (instances.isEmpty()) {
                System.out.println("/!\\ Ce jeu n'a pas de version disponible!");
                return;
            }
            
            // Vérifier que le testeur possède le jeu
            boolean possedeleJeu = testeur.getBibliothequeJeux().keySet().stream()
                .anyMatch(i -> i.getJeu().equals(jeu));
            
            if (!possedeleJeu) {
                System.out.println("/!\\ Vous ne possédez pas ce jeu!");
                return;
            }
            
            // Afficher les versions
            System.out.println("\nVersions disponibles:");
            for (int i = 0; i < instances.size(); i++) {
                InstanceJeu instance = instances.get(i);
                String testInfo = instance.getTestOfficiel() != null ? " [TEST EXISTANT]" : "";
                System.out.println((i + 1) + ". " + instance.getSupport().getNomPlateforme() + testInfo);
            }
            System.out.print("Numéro de version: ");
            int numVersion = scanner.nextInt();
            scanner.nextLine();
            
            if (numVersion < 1 || numVersion > instances.size()) {
                System.out.println("/!\\ Numéro de version invalide!");
                return;
            }
            
            InstanceJeu instanceChoisie = instances.get(numVersion - 1);
            
            // Vérifier qu'il n'y a pas déjà un test
            if (instanceChoisie.getTestOfficiel() != null) {
                System.out.println("/!\\ Un test existe déjà pour cette version!");
                return;
            }
            
            // Entrer le contenu du test
            System.out.print("Contenu du test: ");
            String contenu = scanner.nextLine();
            
            // Entrer la note
            System.out.print("Note du test (0-10): ");
            int note = scanner.nextInt();
            scanner.nextLine();
            
            // Publier le test
            testeur.publierTest(instanceChoisie, contenu, note);
            
        } catch (InputMismatchException e) {
            System.out.println("Erreur: entrée invalide!");
            scanner.nextLine();
        } catch (Exception e) {
            System.out.println("Erreur: " + e.getMessage());
            scanner.nextLine();
        }
    }

    /**
     * Permet à un testeur de signaler une evaluation.
     */
    private void signalerEvaluation(Testeur testeur) {
        List<JeuVideo> jeux = plateforme.getCatalogueJeux();
        
        if (jeux.isEmpty()) {
            System.out.println("Aucun jeu disponible.");
            return;
        }
        
        System.out.print("Entrez le nom du jeu dont vous voulez signaler une evaluation: ");
        String nomJeu = scanner.nextLine();
        
        JeuVideo jeuTrouve = null;
        for (JeuVideo jeu : jeux) {
            if (jeu.getNom().equalsIgnoreCase(nomJeu)) {
                jeuTrouve = jeu;
                break;
            }
        }
        
        if (jeuTrouve == null) {
            System.out.println("Jeu non trouvé.");
            return;
        }
        
        // Afficher les instances du jeu avec ses evaluations
        List<InstanceJeu> instances = jeuTrouve.getInstancesJeu();
        if (instances.isEmpty()) {
            System.out.println("Aucune version de ce jeu.");
            return;
        }
        
        System.out.println("\nVersions du jeu:");
        for (int i = 0; i < instances.size(); i++) {
            System.out.println((i + 1) + ". " + instances.get(i).toString());
        }
        
        System.out.print("Choisir une version (numéro): ");
        try {
            int choixVersion = scanner.nextInt();
            scanner.nextLine();
            
            if (choixVersion < 1 || choixVersion > instances.size()) {
                System.out.println("Choix invalide.");
                return;
            }
            
            InstanceJeu instance = instances.get(choixVersion - 1);
            List<Evaluation> evals = instance.getEvaluationsJoueurs();
            
            if (evals.isEmpty()) {
                System.out.println("Aucune evaluation pour cette version.");
                return;
            }
            
            System.out.println("\nevaluations disponibles:");
            for (int i = 0; i < evals.size(); i++) {
                Evaluation eval = evals.get(i);
                System.out.println((i + 1) + ". " + eval.getAuteur().getPseudo() + " - Note: " + eval.getNoteGlobale() + "/10 - Signalements: " + eval.getNombreSignalements());
            }
            
            System.out.print("Choisir une evaluation à signaler (numéro): ");
            int choixEval = scanner.nextInt();
            scanner.nextLine();
            
            if (choixEval < 1 || choixEval > evals.size()) {
                System.out.println("Choix invalide.");
                return;
            }
            
            Evaluation evalASignaler = evals.get(choixEval - 1);
            testeur.signalerEvaluation(evalASignaler);
            
        } catch (Exception e) {
            System.out.println("Erreur: " + e.getMessage());
            scanner.nextLine();
        }
    }

    /**
     * Permet à un administrateur de supprimer une évaluation.
     */
    private void supprimerEvaluation(Administrateur admin) {
        List<JeuVideo> jeux = plateforme.getCatalogueJeux();
        
        if (jeux.isEmpty()) {
            System.out.println("/!\\ Aucun jeu disponible.");
            return;
        }
        
        System.out.println("\n=== Supprimer une évaluation ===");
        afficherCatalogue();
        System.out.print("Numéro du jeu: ");
        
        try {
            int numJeu = scanner.nextInt();
            scanner.nextLine();
            
            if (numJeu < 1 || numJeu > jeux.size()) {
                System.out.println("/!\\ Numéro invalide!");
                return;
            }
            
            JeuVideo jeu = jeux.get(numJeu - 1);
            List<InstanceJeu> instances = jeu.getInstancesJeu();
            
            if (instances.isEmpty()) {
                System.out.println("/!\\ Ce jeu n'a pas de version disponible!");
                return;
            }
            
            // Afficher les versions
            System.out.println("\nVersions disponibles:");
            for (int i = 0; i < instances.size(); i++) {
                InstanceJeu instance = instances.get(i);
                System.out.println((i + 1) + ". " + instance.getSupport().getNomPlateforme());
            }
            System.out.print("Numéro de version: ");
            int numVersion = scanner.nextInt();
            scanner.nextLine();
            
            if (numVersion < 1 || numVersion > instances.size()) {
                System.out.println("/!\\ Numéro de version invalide!");
                return;
            }
            
            InstanceJeu instanceChoisie = instances.get(numVersion - 1);
            List<Evaluation> evaluations = instanceChoisie.getEvaluationsJoueurs();
            
            if (evaluations.isEmpty()) {
                System.out.println("/!\\ Aucune évaluation pour cette version!");
                return;
            }
            
            // Afficher les évaluations
            System.out.println("\nÉvaluations disponibles:");
            for (int i = 0; i < evaluations.size(); i++) {
                Evaluation eval = evaluations.get(i);
                System.out.println((i + 1) + ". " + eval.getAuteur().getPseudo() + " - Note: " + eval.getNoteGlobale() + "/10");
                System.out.println("   Texte: " + eval.getTexte());
                System.out.println("   Signalements: " + eval.getNombreSignalements() + " | Supprimée: " + (eval.isSupprimee() ? "OUI" : "NON"));
            }
            
            System.out.print("\nNuméro de l'évaluation à supprimer: ");
            int numEval = scanner.nextInt();
            scanner.nextLine();
            
            if (numEval < 1 || numEval > evaluations.size()) {
                System.out.println("/!\\ Numéro d'évaluation invalide!");
                return;
            }
            
            Evaluation evalASupprimer = evaluations.get(numEval - 1);
            
            // Confirmation
            System.out.print("Êtes-vous sûr de vouloir supprimer cette évaluation? (oui/non): ");
            String confirmation = scanner.nextLine().trim().toLowerCase();
            
            if (confirmation.equals("oui")) {
                admin.supprimerEvaluation(evalASupprimer);
            } else {
                System.out.println("Suppression annulée.");
            }
            
        } catch (InputMismatchException e) {
            System.out.println("Erreur: entrée invalide!");
            scanner.nextLine();
        } catch (Exception e) {
            System.out.println("Erreur: " + e.getMessage());
            scanner.nextLine();
        }
    }

    /**
     * Permet à un joueur de placer un jeton sur un jeu.
     */
    private void placerJeton(Joueur joueur) {
        try {
            System.out.println("\n=== Placer un jeton ===");
            System.out.println("Jetons disponibles: " + joueur.getStockJetons());
            
            if (joueur.getStockJetons() <= 0) {
                System.out.println("/!\\ Vous n'avez plus de jetons!");
                return;
            }
            
            // Afficher les jeux de la bibliothèque du joueur
            if (joueur.getBibliothequeJeux().isEmpty()) {
                System.out.println("/!\\ Vous ne possédez aucun jeu!");
                return;
            }
            
            System.out.println("\nVos jeux:");
            List<InstanceJeu> mesJeux = new java.util.ArrayList<>(joueur.getBibliothequeJeux().keySet());
            for (int i = 0; i < mesJeux.size(); i++) {
                InstanceJeu instance = mesJeux.get(i);
                System.out.println((i + 1) + ". " + instance.getJeu().getNom() + " (" + instance.getSupport().getNomPlateforme() + ")");
            }
            
            System.out.print("Numéro du jeu: ");
            int numJeu = scanner.nextInt();
            scanner.nextLine();
            
            if (numJeu < 1 || numJeu > mesJeux.size()) {
                System.out.println("/!\\ Numéro invalide!");
                return;
            }
            
            InstanceJeu instanceChoisie = mesJeux.get(numJeu - 1);
            joueur.placerJeton(instanceChoisie);
            
        } catch (InputMismatchException e) {
            System.out.println("Erreur: entrée invalide!");
            scanner.nextLine();
        } catch (Exception e) {
            System.out.println("Erreur: " + e.getMessage());
            scanner.nextLine();
        }
    }

    /**
     * Permet à un joueur de retirer un jeton d'un jeu.
     */
    private void retirerJeton(Joueur joueur) {
        try {
            System.out.println("\n=== Retirer un jeton ===");
            
            // Afficher les jeux de la bibliothèque du joueur qui ont des jetons
            if (joueur.getBibliothequeJeux().isEmpty()) {
                System.out.println("/!\\ Vous ne possédez aucun jeu!");
                return;
            }
            
            // Filtrer pour les jeux avec des jetons
            List<InstanceJeu> jeuxAvecJetons = new java.util.ArrayList<>();
            for (InstanceJeu instance : joueur.getBibliothequeJeux().keySet()) {
                if (instance.getJetonsAccumules() > 0) {
                    jeuxAvecJetons.add(instance);
                }
            }
            
            if (jeuxAvecJetons.isEmpty()) {
                System.out.println("/!\\ Aucun de vos jeux n'a de jetons à retirer!");
                return;
            }
            
            System.out.println("\nJeux avec jetons à retirer:");
            for (int i = 0; i < jeuxAvecJetons.size(); i++) {
                InstanceJeu instance = jeuxAvecJetons.get(i);
                System.out.println((i + 1) + ". " + instance.getJeu().getNom() + " (" + instance.getSupport().getNomPlateforme() + ") - Jetons: " + instance.getJetonsAccumules());
            }
            
            System.out.print("Numéro du jeu: ");
            int numJeu = scanner.nextInt();
            scanner.nextLine();
            
            if (numJeu < 1 || numJeu > jeuxAvecJetons.size()) {
                System.out.println("/!\\ Numéro invalide!");
                return;
            }
            
            InstanceJeu instanceChoisie = jeuxAvecJetons.get(numJeu - 1);
            joueur.retirerJeton(instanceChoisie);
            
        } catch (InputMismatchException e) {
            System.out.println("Erreur: entrée invalide!");
            scanner.nextLine();
        } catch (Exception e) {
            System.out.println("Erreur: " + e.getMessage());
            scanner.nextLine();
        }
    }

    /**
     * Permet à un joueur de déclarer son temps de jeu.
     */
    private void declarerTempsJeu(Joueur joueur) {
        try {
            System.out.println("\n=== Déclarer mon temps de jeu ===");
            
            // Vérifier si le joueur a des jeux
            if (joueur.getBibliothequeJeux().isEmpty()) {
                System.out.println("/!\\ Vous ne possédez aucun jeu!");
                return;
            }
            
            // Afficher les jeux de la bibliothèque
            System.out.println("\nVos jeux:");
            List<InstanceJeu> mesJeux = new java.util.ArrayList<>(joueur.getBibliothequeJeux().keySet());
            for (int i = 0; i < mesJeux.size(); i++) {
                InstanceJeu instance = mesJeux.get(i);
                int heures = joueur.getBibliothequeJeux().get(instance);
                System.out.println((i + 1) + ". " + instance.getJeu().getNom() + " (" + instance.getSupport().getNomPlateforme() + ") - Temps actuel: " + heures + "h");
            }
            
            System.out.print("Numéro du jeu: ");
            int numJeu = scanner.nextInt();
            scanner.nextLine();
            
            if (numJeu < 1 || numJeu > mesJeux.size()) {
                System.out.println("/!\\ Numéro invalide!");
                return;
            }
            
            InstanceJeu instanceChoisie = mesJeux.get(numJeu - 1);
            
            // Demander les heures à ajouter
            System.out.print("Nombre d'heures à ajouter (minimum 1): ");
            int heures = scanner.nextInt();
            scanner.nextLine();
            
            // Déclarer le temps de jeu
            joueur.declarerTempsJeu(instanceChoisie, heures);
            
            // Afficher le temps nécessaire pour évaluer
            int tempsActuel = joueur.getBibliothequeJeux().get(instanceChoisie);
            if (tempsActuel >= Joueur.TEMPS_JEU_MINIMUM) {
                System.out.println("Vous pouvez maintenant évaluer ce jeu!");
            } else {
                int tempsRestant = Joueur.TEMPS_JEU_MINIMUM - tempsActuel;
                System.out.println("/!\\ Il vous reste " + tempsRestant + " heure(s) à jouer avant de pouvoir l'évaluer.");
            }
            
        } catch (InputMismatchException e) {
            System.out.println("Erreur: entrée invalide!");
            scanner.nextLine();
        } catch (Exception e) {
            System.out.println("Erreur: " + e.getMessage());
            scanner.nextLine();
        }
    }

    /**
     * Ajoute une évaluation pour un jeu
     */
    private void ajouterEvaluation(Joueur joueur) {
        try {
            System.out.println("\n=== Ajouter une évaluation ===");
            
            // Sélectionner le jeu
            List<JeuVideo> jeux = plateforme.getCatalogueJeux();
            if (jeux.isEmpty()) {
                System.out.println("/!\\ Aucun jeu disponible!");
                return;
            }
            
            afficherCatalogue();
            System.out.print("Numéro du jeu: ");
            int numJeu = scanner.nextInt();
            scanner.nextLine();
            
            if (numJeu < 1 || numJeu > jeux.size()) {
                System.out.println("/!\\ Numéro invalide!");
                return;
            }
            
            JeuVideo jeu = jeux.get(numJeu - 1);
            
            // Sélectionner la version (instance)
            List<InstanceJeu> instances = jeu.getInstancesJeu();
            if (instances.isEmpty()) {
                System.out.println("/!\\ Ce jeu n'a pas de version disponible!");
                return;
            }
            
            // Vérifier que le joueur possède le jeu
            InstanceJeu instanceChoisie = null;
            for (InstanceJeu instance : instances) {
                if (joueur.getBibliothequeJeux().containsKey(instance)) {
                    instanceChoisie = instance;
                    break;
                }
            }
            
            if (instanceChoisie == null) {
                System.out.println("/!\\ Vous ne possédez pas ce jeu!");
                return;
            }
            
            // Afficher les versions
            System.out.println("\nVersions disponibles:");
            for (int i = 0; i < instances.size(); i++) {
                InstanceJeu instance = instances.get(i);
                System.out.println((i + 1) + ". " + instance.getSupport().getNomPlateforme());
            }
            System.out.print("Numéro de version: ");
            int numVersion = scanner.nextInt();
            scanner.nextLine();
            
            if (numVersion < 1 || numVersion > instances.size()) {
                System.out.println("/!\\ Numéro de version invalide!");
                return;
            }
            
            instanceChoisie = instances.get(numVersion - 1);
            
            // Entrer le texte de l'évaluation
            System.out.print("Votre évaluation: ");
            String texte = scanner.nextLine();
            
            // Entrer la note
            System.out.print("Note (0-10): ");
            int note = scanner.nextInt();
            scanner.nextLine();
            
            // Publier l'évaluation
            String version = instanceChoisie.getSupport().getNomPlateforme();
            joueur.publierEvaluation(instanceChoisie, texte, version, note);
            
        } catch (InputMismatchException e) {
            System.out.println("Erreur: entrée invalide!");
            scanner.nextLine();
        } catch (Exception e) {
            System.out.println("Erreur: " + e.getMessage());
            scanner.nextLine();
        }
    }

    /**
     * Permet de voter sur une évaluation existante
     */
    private void voterSurEvaluation(Joueur joueur) {
        try {
            System.out.println("\n=== Voter sur une évaluation ===");
            
            // Sélectionner le jeu
            List<JeuVideo> jeux = plateforme.getCatalogueJeux();
            if (jeux.isEmpty()) {
                System.out.println("/!\\ Aucun jeu disponible!");
                return;
            }
            
            afficherCatalogue();
            System.out.print("Numéro du jeu: ");
            int numJeu = scanner.nextInt();
            scanner.nextLine();
            
            if (numJeu < 1 || numJeu > jeux.size()) {
                System.out.println("/!\\ Numéro invalide!");
                return;
            }
            
            JeuVideo jeu = jeux.get(numJeu - 1);
            
            // Sélectionner la version (instance)
            List<InstanceJeu> instances = jeu.getInstancesJeu();
            if (instances.isEmpty()) {
                System.out.println("/!\\ Ce jeu n'a pas de version disponible!");
                return;
            }
            
            // Afficher les versions
            System.out.println("\nVersions disponibles:");
            for (int i = 0; i < instances.size(); i++) {
                InstanceJeu instance = instances.get(i);
                System.out.println((i + 1) + ". " + instance.getSupport().getNomPlateforme());
            }
            System.out.print("Numéro de version: ");
            int numVersion = scanner.nextInt();
            scanner.nextLine();
            
            if (numVersion < 1 || numVersion > instances.size()) {
                System.out.println("/!\\ Numéro de version invalide!");
                return;
            }
            
            InstanceJeu instanceChoisie = instances.get(numVersion - 1);
            
            // Afficher les évaluations
            List<Evaluation> evaluations = instanceChoisie.getEvaluationsJoueurs();
            if (evaluations.isEmpty()) {
                System.out.println("/!\\ Aucune évaluation pour cette version!");
                return;
            }
            
            System.out.println("\nÉvaluations pour " + jeu.getNom() + " - " + instanceChoisie.getSupport().getNomPlateforme() + ":");
            for (int i = 0; i < evaluations.size(); i++) {
                Evaluation eval = evaluations.get(i);
                System.out.println("\n" + (i + 1) + ".");
                eval.afficher();
                System.out.println("   Utilité: " + eval.getUtilitePositive() + " utile(s) | " + eval.getUtiliteNegative() + " inutile(s)");
            }
            
            System.out.print("\nNuméro de l'évaluation: ");
            int numEval = scanner.nextInt();
            scanner.nextLine();
            
            if (numEval < 1 || numEval > evaluations.size()) {
                System.out.println("/!\\ Numéro d'évaluation invalide!");
                return;
            }
            
            Evaluation evaluationChoisie = evaluations.get(numEval - 1);
            
            // Demander le sentiment
            System.out.println("\nFaire votre choix:");
            System.out.println("1. Utile");
            System.out.println("2. Neutre");
            System.out.println("3. Peu utile");
            System.out.print("Votre choix: ");
            int choix = scanner.nextInt();
            scanner.nextLine();
            
            if (choix == 1) {
                joueur.evaluerEvaluation(evaluationChoisie, 1);
                // Afficher la progression vers la prochaine récompense
                int prochaine = 10 - (joueur.getEvaluationsPositivesGagnees() % 10);
                System.out.println("   [Progression: " + joueur.getEvaluationsPositivesGagnees() + " votes positifs] Prochaine récompense dans " + prochaine + " votes");
            } else if (choix == 2) {
                joueur.evaluerEvaluation(evaluationChoisie, 0);
            } else if (choix == 3) {
                joueur.evaluerEvaluation(evaluationChoisie, -1);
            } else {
                System.out.println("/!\\ Choix invalide!");
            }
            
        } catch (InputMismatchException e) {
            System.out.println("Erreur: entrée invalide!");
            scanner.nextLine();
        } catch (Exception e) {
            System.out.println("Erreur: " + e.getMessage());
            scanner.nextLine();
        }
    }

    /**
     * Permet la connexion en tant qu'invité anonyme.
     */
    private void connexionInvite() {
        System.out.println("\nConnexion en tant qu'invité...");
        System.out.println("Vous avez accès à la consultation des jeux et des évaluations.");
        afficherMenuUtilisateur();
    }

    /**
     * Crée un compte administrateur pré-enregistré au démarrage.
     * Compte: "Admin" - mot de passe: "Admin"
     */
    private void creerAdminPreenregistre() {
        // Vérifier si le compte "Admin" existe déjà
        List<Membre> membres = plateforme.getListeMembres();
        boolean adminExiste = membres.stream()
            .anyMatch(m -> m.getPseudo().equalsIgnoreCase("Admin"));
        
        if (adminExiste) {
            return;  // Le compte admin existe déjà, ne rien faire
        }
        
        // Créer le compte Admin
        System.out.println("\n=== Configuration initiale ===");
        plateforme.inscription("Admin");
        
        // Promouvoir en Testeur
        plateforme.promouvoir("Admin", "testeur");
        
        // Promouvoir en Administrateur
        plateforme.promouvoir("Admin", "admin");
        
        System.out.println("Compte administrateur pré-enregistré prêt!");
        System.out.println("  Pseudo: Admin");
        System.out.println();
    }
}


