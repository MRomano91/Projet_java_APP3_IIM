package app;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

import model.jeu.InstanceJeu;
import model.jeu.JeuVideo;
import model.personne.Administrateur;
import model.personne.Invite;
import model.personne.Joueur;
import model.personne.Membre;
import model.personne.Testeur;
import util.CSVLoader;

public class Plateforme {
    private final List<Membre> listeMembres;
    private final List<JeuVideo> catalogueJeux;
    private Membre sessionActuelle;  // Mutable pour gerer la session

    public Plateforme() {
        this.listeMembres = new ArrayList<>();
        this.catalogueJeux = new ArrayList<>();
        this.sessionActuelle = new Invite();  // Invite par defaut
    }

    /**
     * Enregistre un nouveau joueur sur la plateforme.
     * @param pseudo le pseudo du nouveau joueur
     */
    public void inscription(String pseudo) {
        // Verifier que le pseudo n'existe pas dejA
        if (listeMembres.stream().anyMatch(m -> m.getPseudo().equals(pseudo))) {
            System.out.println("/!\\ Ce pseudo est dejA utilise!");
            return;
        }
        
        // Creer un nouveau joueur
        Joueur nouveauJoueur = new Joueur(pseudo);
        listeMembres.add(nouveauJoueur);
        System.out.println("Inscription reussie! Bienvenue " + pseudo);
        System.out.println("Vous avez recu 3 jetons de demarrage.");
    }

    /**
     * Connecte un membre existant A la plateforme.
     * @param pseudo le pseudo du membre A connecter
     * @return true si la connexion a reussi, false sinon
     */
    public boolean connexion(String pseudo) {
        // Chercher le membre dans la liste
        Membre membre = listeMembres.stream()
            .filter(m -> m.getPseudo().equals(pseudo))
            .findFirst()
            .orElse(null);
        
        if (membre == null) {
            System.out.println("/!\\ Ce pseudo n'existe pas! Connexion en tant qu'Invite.");
            sessionActuelle = new Invite();
            return false;
        }
        
        if (membre.isBloque()) {
            System.out.println("/!\\ Vous etes bloque et ne pouvez pas vous connecter.");
            sessionActuelle = new Invite();
            return false;
        }
        
        sessionActuelle = membre;
        System.out.println("Connexion reussie! Bienvenue " + pseudo);
        System.out.println("Type de compte: " + membre.getClass().getSimpleName());
        return true;
    }

    /**
     * Recherche les jeux par nom, categorie ou editeur.
     * @param critere le critEre de recherche
     * @return liste des jeux correspondants
     */

    public List<JeuVideo> rechercher(String critere) {
      String recherche = critere.toLowerCase();
        
        return catalogueJeux.stream()
            .filter(jeu -> jeu.getNom().toLowerCase().contains(recherche) ||
                          jeu.getCategorie().toLowerCase().contains(recherche) ||
                          jeu.getEditeur().toLowerCase().contains(recherche))
            .collect(Collectors.toList());
    }

    /**
     * Liste les jeux par nombre de jetons accumules (decroissant).
     * Algorithme: Tri Fusion (Merge Sort) - Complexite O(n log n)
     * @return liste ordonnee des instances de jeu
     */
    public List<InstanceJeu> listerJeuxParJetons() {
        // etape 1: Creer une liste pour stocker TOUTES les instances
        List<InstanceJeu> toutesLesInstances = new ArrayList<>();
        
        // etape 2: Parcourir tous les jeux du catalogue
        for (JeuVideo jeu : catalogueJeux) {
            // Pour chaque jeu, recuperer ses instances
            List<InstanceJeu> instances = jeu.getInstancesJeu();
            
            // Ajouter chaque instance A la grande liste
            for (InstanceJeu instance : instances) {
                toutesLesInstances.add(instance);
            }
        }
        
        // etape 3: Appliquer le tri fusion
        if (toutesLesInstances.size() > 1) {
            toutesLesInstances = trierParFusion(toutesLesInstances);
        }
        
        // etape 4: Retourner la liste triee
        return toutesLesInstances;
    }

    /**
     * Algorithme de tri fusion (Merge Sort) - O(n log n)
     * Divise la liste en deux, trie recursivement, puis fusionne
     */
    private List<InstanceJeu> trierParFusion(List<InstanceJeu> instances) {
        // CAS DE BASE: Si la liste a 0 ou 1 element, elle est dejA triee
        if (instances.size() <= 1) {
            return instances;
        }
        
        // eTAPE 1: Trouver le milieu
        int milieu = instances.size() / 2;
        
        // eTAPE 2: Diviser en deux moities
        List<InstanceJeu> moitieGauche = new ArrayList<>();
        for (int i = 0; i < milieu; i++) {
            moitieGauche.add(instances.get(i));
        }
        
        List<InstanceJeu> moitieDroite = new ArrayList<>();
        for (int i = milieu; i < instances.size(); i++) {
            moitieDroite.add(instances.get(i));
        }
        
        // eTAPE 3: Appeler recursivement sur les deux moities (Diviser)
        List<InstanceJeu> gaucheTriee = trierParFusion(moitieGauche);
        List<InstanceJeu> droiteTriee = trierParFusion(moitieDroite);
        
        // eTAPE 4: Fusionner les deux moities triees (Conquerir)
        return fusionner(gaucheTriee, droiteTriee);
    }

    /**
     * Fusionne deux listes dejA triees en une seule liste triee (decroissante)
     */
    private List<InstanceJeu> fusionner(List<InstanceJeu> gauche, List<InstanceJeu> droite) {
        List<InstanceJeu> resultat = new ArrayList<>();
        
        int i = 0;  // Index pour la moitie gauche
        int j = 0;  // Index pour la moitie droite
        
        // Compare et ajoute les elements (du plus grand au plus petit)
        while (i < gauche.size() && j < droite.size()) {
            InstanceJeu instanceGauche = gauche.get(i);
            InstanceJeu instanceDroite = droite.get(j);
            
            // Si gauche a plus de jetons, l'ajouter en premier (decroissant)
            if (instanceGauche.getJetonsAccumules() >= instanceDroite.getJetonsAccumules()) {
                resultat.add(instanceGauche);
                i++;
            } else {
                resultat.add(instanceDroite);
                j++;
            }
        }
        
        // Ajouter les elements restants de gauche
        while (i < gauche.size()) {
            resultat.add(gauche.get(i));
            i++;
        }
        
        // Ajouter les elements restants de droite
        while (j < droite.size()) {
            resultat.add(droite.get(j));
            j++;
        }
        
        return resultat;
    }

    /**
     * Charge les jeux depuis un fichier CSV.
     * @param cheminFichier le chemin du fichier CSV
     */
    public void chargerJeuxDepuisCSV(String cheminFichier) {
        try {
            CSVLoader loader = new CSVLoader(cheminFichier);
            List<JeuVideo> jeuxCharges = loader.chargerJeux();
            // Filtrer pour ne garder que les jeux avec au moins un support
            List<JeuVideo> jeuxAvecSupport = new ArrayList<>();
            for (JeuVideo jeu : jeuxCharges) {
                if (jeu.getInstancesJeu() != null && !jeu.getInstancesJeu().isEmpty()) {
                    jeuxAvecSupport.add(jeu);
                }
            }
            catalogueJeux.addAll(jeuxAvecSupport);
            System.out.println(jeuxAvecSupport.size() + " jeu(x) avec support charge(s) depuis " + cheminFichier);
        } catch (IOException e) {
            System.out.println("/!\\ Erreur lors du chargement du CSV: " + e.getMessage());
        }
    }

    /**
     * Affiche les statistiques de la plateforme.
     */
    public void afficherStatistiques() {
        System.out.println("\n" + "=".repeat(50));
        System.out.println("STATISTIQUES DE LA PLATEFORME");
        System.out.println("=".repeat(50));
        System.out.println("Nombre de membres: " + listeMembres.size());
        System.out.println("Nombre de jeux: " + catalogueJeux.size());
        int totalInstances = (int) catalogueJeux.stream()
            .mapToInt(jeu -> jeu.getInstancesJeu().size())
            .sum();
        System.out.println("Nombre de versions de jeux: " + totalInstances);
        System.out.println("Session actuelle: " + sessionActuelle.getPseudo() + 
                          " (" + sessionActuelle.getClass().getSimpleName() + ")");
        System.out.println("═".repeat(50) + "\n");
    }

    /**
     * Deconnecte l'utilisateur actuel.
     */
    public void deconnexion() {
        System.out.println("Deconnexion de " + sessionActuelle.getPseudo());
        sessionActuelle = new Invite();
    }

    /**
     * Supprime un membre de la plateforme.
     * @param pseudo le pseudo du membre A desinscrire
     * @return true si la desinscription a reussi, false sinon
     */
    public boolean desinscription(String pseudo) {
        // Chercher le membre
        Membre membreASupprimer = listeMembres.stream()
            .filter(m -> m.getPseudo().equals(pseudo))
            .findFirst()
            .orElse(null);
        
        if (membreASupprimer == null) {
            System.out.println("/!\\ Ce pseudo n'existe pas!");
            return false;
        }
        
        // Si c'est l'utilisateur actuel qui se desinscrits
        if (membreASupprimer.equals(sessionActuelle)) {
            System.out.println("Vos donnees ont ete supprimees de la plateforme.");
            sessionActuelle = new Invite();
        } else {
            System.out.println("Le membre " + pseudo + " a ete desinscrits.");
        }
        
        listeMembres.remove(membreASupprimer);
        return true;
    }

    /**
     * Promeut un membre A un niveau superieur.
     * Joueur → Testeur, puis Testeur → Administrateur
     * Preserve tous les champs et donnees du membre lors de la promotion.
     * @param pseudo le pseudo du membre A promouvoir
     * @param nouveauNiveau "testeur" ou "admin"
     * @return true si la promotion a reussi, false sinon
     */
    public boolean promouvoir(String pseudo, String nouveauNiveau) {
        // Chercher le membre
        Membre membre = listeMembres.stream()
            .filter(m -> m.getPseudo().equals(pseudo))
            .findFirst()
            .orElse(null);
        
        if (membre == null) {
            System.out.println("/!\\ Ce pseudo n'existe pas!");
            return false;
        }
        
        Membre membrePromu = null;
        
        // Promotion en Testeur
        if (nouveauNiveau.equalsIgnoreCase("testeur")) {
            if (membre instanceof Testeur) {
                System.out.println("/!\\ Ce membre est deja Testeur ou Admin!");
                return false;
            }
            if (!(membre instanceof Joueur)) {
                System.out.println("/!\\ Seuls les Joueurs peuvent devenir Testeurs!");
                return false;
            }
            // Utiliser le constructeur de copie pour preserver les donnees
            membrePromu = new Testeur((Joueur) membre);
        }
        // Promotion en Administrateur
        else if (nouveauNiveau.equalsIgnoreCase("admin")) {
            if (membre instanceof Administrateur) {
                System.out.println("/!\\ Ce membre est deja Administrateur!");
                return false;
            }
            if (!(membre instanceof Testeur)) {
                System.out.println("/!\\ Seuls les Testeurs peuvent devenir Administrateurs!");
                return false;
            }
            // Utiliser le constructeur de copie pour preserver les donnees
            membrePromu = new Administrateur((Testeur) membre);
        } else {
            System.out.println("/!\\ Type de promotion invalide (testeur ou admin)!");
            return false;
        }
        
        // Remplacer le membre dans la liste
        int index = listeMembres.indexOf(membre);
        if (index >= 0) {
            listeMembres.set(index, membrePromu);
            System.out.println("" + pseudo + " a ete promu " + nouveauNiveau + " avec succes!");
            return true;
        }
        
        return false;
    }

    // =================== GETTERS ===================
    
    public List<Membre> getListeMembres() {
        return listeMembres;
    }

    public List<JeuVideo> getCatalogueJeux() {
        return catalogueJeux;
    }

    public Membre getSessionActuelle() {
        return sessionActuelle;
    }
}








