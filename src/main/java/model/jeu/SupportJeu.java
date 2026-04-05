package model.jeu;

public class SupportJeu {
    private final String nomPlateforme;
    private final int anneeSortie;
    private final String developpeur;
    private final double ventesGlobales;
    private final int scoreCritiqueStandard;

    public SupportJeu(String nomPlateforme, int anneeSortie, String developpeur, 
                      double ventesGlobales, int scoreCritique) {
        this.nomPlateforme = nomPlateforme;
        this.anneeSortie = anneeSortie;
        this.developpeur = developpeur;
        this.ventesGlobales = ventesGlobales;
        this.scoreCritiqueStandard = scoreCritique;
    }
    
    public String getNomPlateforme() {
        return nomPlateforme;
    }

    public int getAnneeSortie() {
        return anneeSortie;
    }

    public String getDeveloppeur() {
        return developpeur;
    }

    public double getVentesGlobales() {
        return ventesGlobales;
    }

    public int getScoreCritiqueStandard() {
        return scoreCritiqueStandard;
    }

    @Override
    public String toString() {
        return nomPlateforme + " (" + anneeSortie + ") - " + developpeur;
    }
}
