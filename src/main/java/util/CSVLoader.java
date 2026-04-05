package util;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

import model.jeu.InstanceJeu;
import model.jeu.JeuVideo;
import model.jeu.SupportJeu;

/**
 * Utilitaire de chargement des donnees de jeux video depuis un fichier CSV.
 * 
 * Format attendu : Name, Platform, Year_of_Release, Genre, Publisher, 
 * NA_Sales, EU_Sales, JP_Sales, Other_Sales, Global_Sales, Critic_Score, 
 * Critic_Count, User_Score, User_Count, Developer, Rating
 */
public class CSVLoader {
    private final String cheminFichier;
    private static final String SEPARATEUR = ",";
    private static final int INDEX_NOM = 1;
    private static final int INDEX_PLATEFORME = 2;
    private static final int INDEX_ANNEE = 3;
    private static final int INDEX_GENRE = 4;
    private static final int INDEX_EDITEUR = 5;
    private static final int INDEX_VENTES = 10;
    private static final int INDEX_SCORE_CRITIQUE = 11;
    private static final int INDEX_DEVELOPPEUR = 15;
    private static final int INDEX_CLASSEMENT = 16;

    public CSVLoader(String cheminFichier) {
        this.cheminFichier = cheminFichier;
    }

    /**
     * Charge tous les jeux depuis le fichier CSV.
     * Groupe les supports par jeu (un jeu peut avoir plusieurs plateformes).
     * 
     * @return Liste de JeuVideo avec leurs supports respectifs
     * @throws IOException si le fichier n'existe pas ou ne peut pas etre lu
     */
    public List<JeuVideo> chargerJeux() throws IOException {
        Map<String, JeuVideo> jeuxMap = new LinkedHashMap<>();
        
        try (BufferedReader lecteur = new BufferedReader(new FileReader(cheminFichier))) {
            String ligne;
            boolean estEntete = true;
            
            while ((ligne = lecteur.readLine()) != null) {
                if (estEntete) {
                    estEntete = false;
                    continue; // skip la premiEre ligne (en-tetes)
                }
                
                String[] donnees = ligne.split(SEPARATEUR, -1);
                if (donnees.length < 17) continue; // Valider taille minimale
                
                String nom = donnees[INDEX_NOM].trim();
                
                // Creer le jeu s'il n'existe pas
                if (!jeuxMap.containsKey(nom)) {
                    JeuVideo jeu = construireJeuVideo(donnees);
                    if (jeu != null) {
                        jeuxMap.put(nom, jeu);
                    }
                }
                
                // Ajouter le support au jeu
                if (jeuxMap.containsKey(nom)) {
                    SupportJeu support = extraireSupport(donnees);
                    if (support != null) {
                        InstanceJeu instance = new InstanceJeu(jeuxMap.get(nom), support);
                        jeuxMap.get(nom).ajouterInstance(instance);
                    }
                }
            }
        }
        
        return new ArrayList<>(jeuxMap.values());
    }

    /**
     * Construit un JeuVideo A partir d'une ligne CSV.
     * Extrait : nom, genre (categorie), editeur, classement d'age.
     * 
     * @param donnees tableau des donnees CSV d'une ligne
     * @return JeuVideo ou null si donnees invalides
     */
    private JeuVideo construireJeuVideo(String[] donnees) {
        try {
            String nom = donnees[INDEX_NOM].trim();
            String categorie = donnees[INDEX_GENRE].trim();
            String editeur = donnees[INDEX_EDITEUR].trim();
            String classement = donnees[INDEX_CLASSEMENT].trim();
            
            if (nom.isEmpty() || categorie.isEmpty() || editeur.isEmpty()) {
                return null;
            }
            
            return new JeuVideo(nom, categorie, editeur, classement);
        } catch (Exception e) {
            System.err.println("Erreur lors de la construction du jeu : " + e.getMessage());
            return null;
        }
    }

    /**
     * Extrait un SupportJeu (version specifique sur une plateforme) depuis une ligne CSV.
     * Extrait : plateforme, annee, developpeur, ventes globales, score critique.
     * 
     * @param donnees tableau des donnees CSV d'une ligne
     * @return SupportJeu ou null si donnees invalides ou incomplEtes
     */
    private SupportJeu extraireSupport(String[] donnees) {
        try {
            String plateforme = donnees[INDEX_PLATEFORME].trim();
            
            // Valider annee
            String anneeStr = donnees[INDEX_ANNEE].trim();
            if (anneeStr.isEmpty()) return null;
            int annee = Integer.parseInt(anneeStr);
            
            String developpeur = donnees[INDEX_DEVELOPPEUR].trim();
            if (developpeur.isEmpty()) return null;
            
            // Valider ventes
            String ventesStr = donnees[INDEX_VENTES].trim();
            if (ventesStr.isEmpty()) return null;
            double ventes = Double.parseDouble(ventesStr);
            
            // Valider score critique
            String scoreStr = donnees[INDEX_SCORE_CRITIQUE].trim();
            if (scoreStr.isEmpty()) return null;
            int score = Integer.parseInt(scoreStr);
            
            return new SupportJeu(plateforme, annee, developpeur, ventes, score);
        } catch (NumberFormatException e) {
            System.err.println("Erreur parsing numerique : " + e.getMessage());
            return null;
        } catch (Exception e) {
            System.err.println("Erreur lors de l'extraction du support : " + e.getMessage());
            return null;
        }
    }
}








