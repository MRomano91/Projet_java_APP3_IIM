package model.personne;

import java.util.ArrayList;
import java.util.List;

import model.evaluation.Evaluation;
import model.jeu.InstanceJeu;

public class Administrateur extends Testeur {
    private final List<Membre> membresBloques ;

    /**
     * Constructeur standard pour creer un nouvel administrateur.
     * @param pseudo le pseudo de l'administrateur
     */
    public Administrateur(String pseudo) {
        super(pseudo);
        this.membresBloques = new ArrayList<>();
    }

    /**
     * Constructeur de copie pour promouvoir un Testeur en Administrateur.
     * Preserve tous les champs du testeur (jetons, bibliotheque, evaluations, tests, etc.)
     * @param testeur le testeur A promouvoir
     */
    public Administrateur(Testeur testeur) {
        super(testeur);
        // Le constructeur de copie de Testeur preserve deja tous les champs du Joueur
        // Il suffit d'initialiser la liste des membres bloques
        this.membresBloques = new ArrayList<>();
    }

    @Override
    public void afficherInfos() {
        System.out.println("================================================");
        System.err.println("||".repeat(24));
        String title = "              PROFIL: ADMINISTRATEUR              ";
        System.out.println("||" + String.format("%-46s", title).substring(0, 46) + "||");
        System.err.println("||".repeat(24));
        System.out.println("================================================\n");
        System.out.println("Pseudo: " + pseudo);
        System.out.println("Inscrit depuis: " + dateInscription);
        System.out.println("Jetons disponibles: " + stockJetons);
        System.out.println("Jeux possedes: " + bibliothequeJeux.size());
        
        if (!bibliothequeJeux.isEmpty()) {
            System.out.println("\n  Temps de jeu par instance:");
            for (InstanceJeu instance : bibliothequeJeux.keySet()) {
                int heures = bibliothequeJeux.get(instance);
                System.out.println("    - " + instance.toString() + ": " + heures + "h");
            }
        }
        
        System.out.println("evaluations publiees: " + mesEvaluations.size());
        
        // Calculer et afficher les votes reçus sur les évaluations
        int votePositifs = 0;
        int voteNegatifs = 0;
        for (Evaluation eval : mesEvaluations) {
            if (!eval.isSupprimee()) {
                votePositifs += eval.getUtilitePositive();
                voteNegatifs += eval.getUtiliteNegative();
            }
        }
        System.out.println("Votes reçus sur mes evaluations: " + votePositifs + " utile(s) | " + voteNegatifs +" inutile(s)");
        
        System.out.println("Tests publies: " + testsPublies.size());
        
        System.out.println("\n--- DROITS D'ADMINISTRATEUR ---");
        System.out.println("Membres bloqués: " + membresBloques.size());
        
        if (!membresBloques.isEmpty()) {
            System.out.println("\nListe des membres bloqués:");
            for (Membre membre : membresBloques) {
                System.out.println("  - " + membre.getPseudo());
            }
        }
        System.out.println("================================================");
    }

    public void supprimerEvaluation(Evaluation eval) {
        if (!eval.isSupprimee()) {
            System.out.println("Évaluation supprimée par l'admin " + pseudo);
            eval.marquerCommeSupprimee();
        } else {
            System.out.println("/!\\ Cette évaluation a déjà été supprimée");
        }
    }

    public void bloquerMembre(Membre membre) {
        if (membre.equals(this)) {
            System.out.println("/!\\ Vous ne pouvez pas vous bloquer vous-même");
            return;
        }
        
        if (membre.isBloque()) {
            System.out.println("/!\\ Ce membre est déjà bloqué");
            return;
        }
        
        membre.bloquer();
        membresBloques.add(membre);
        System.out.println("Membre " + membre.getPseudo() + " bloqué par " + pseudo);
    }

    public void debloquerMembre(Membre membre) {
        if (!membre.isBloque()) {
            System.out.println("/!\\ Ce membre n'est pas bloqué");
            return;
        }
        
        membre.debloquer();
        membresBloques.remove(membre);
        System.out.println("Membre " + membre.getPseudo() + " débloqué par " + pseudo);
    }

    public void promouvoirMembre(Joueur joueur) {
        System.out.println(joueur.getPseudo() + " a été promu par " + pseudo);
        // Logique de promotion : Joueur -> Testeur -> Administrateur
    }

    /**
     * Vérifie si l'admin peut effectuer une action.
     * Les admins peuvent tout faire : bloquer, supprimer, promouvoir, etc.
     * 
     * @param action l'action à vérifier
     * @return true si l'admin peut faire l'action, false sinon
     */
    @Override
    public boolean peutFaire(String action) {
        String act = action.toLowerCase();
        
        // Les admins peuvent tout faire (même s'ils sont bloqués, ils gardent les droits d'admin)
        if (act.equals("bloquer") || act.equals("debloquer") || act.equals("supprimer") ||
            act.equals("promouvoir") || act.equals("signaler")) {
            return true;
        }
        
        // Hérite de tous les droits du testeur
        return super.peutFaire(action);
    }
}
