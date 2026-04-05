package model.personne;

/**
 * Profil Invite (anonyme)
 * 
 * Droits limites :
 * Consulter et chercher des evaluations
 * Voir les jeux disponibles
 * ✗ Publier une evaluation
 * ✗ Placer des jetons
 * ✗ Acceder a une bibliotheque personnelle
 */
public class Invite extends Membre {
    
    public Invite() {
        super("Invite");
    }

    @Override
    public void afficherInfos() {
        System.out.println("\n" + "=".repeat(60));
        System.err.println("||".repeat(30));
        String title = "        PROFIL: INVITE (ANONYME)        ";
        System.out.println("||" + String.format("%-58s", title).substring(0, 58) + "||");
        System.err.println("||".repeat(30));
        System.out.println("=".repeat(60));
        System.out.println("\nVous pouvez consulter :");
        System.out.println("  • Les evaluations des joueurs");
        System.out.println("  • Chercher des jeux par criteres");
        System.out.println("  • Voir les statistiques des jeux");
        System.out.println("\n✗ Vous ne pouvez pas :");
        System.out.println("  • Publier une evaluation");
        System.out.println("  • Placer des jetons pour voter");
        System.out.println("  • Posseder des jeux");
        System.out.println("\n→ Inscrivez-vous pour devenir Joueur et debloquer toutes les fonctionnalites !\n");
    }

    public void consulterEvaluations() {
        System.out.println("\n" + "=".repeat(60));
        System.out.println("MODE CONSULTATION (INVITE)");
        System.out.println("=".repeat(60));
        System.out.println("\nOptions disponibles :");
        System.out.println("  1. Voir les evaluations d'un jeu");
        System.out.println("  2. Chercher une evaluation");
        System.out.println("  3. Voir les jeux les mieux evalues");
        System.out.println("  4. Quitter le mode consultation");
        System.out.println("\n⚠ Note: Vous ne pouvez pas publier d'evaluation en tant qu'Invite.\n");
    }

    /**
     * Affiche un message A propos de l'impossibilite de publier.
     */
    public void afficherMessageInscription() {
        System.out.println("\n" + "=".repeat(60));
        System.out.println("INSCRIPTION POUR PUBLIER UNE EVALUATION");
        System.out.println("=".repeat(60));
        System.out.println("\n💡 Pour publier une evaluation, vous devez d'abord :");
        System.out.println("  1. Vous inscrire (creer un pseudo)");
        System.out.println("  2. Ajouter le jeu A votre bibliotheque");
        System.out.println("  3. Declarer au moins 1 heure de jeu");
        System.out.println("  4. Publier votre evaluation\n");
    }

    /**
     * Indique que l'Invite n'a pas accEs aux jetons.
     */
    public void afficherMessageJetons() {
        System.out.println("\n⚠ Les Invites ne peuvent pas placer de jetons.");
        System.out.println("Inscrivez-vous pour participer au systEme de vote des testeurs !\n");
    }

    /**
     * Verifie si l'utilisateur peut effectuer une action.
     * 
     * @param action l'action A verifier
     * @return true si l'Invite peut faire l'action, false sinon
     */
    @Override
    public boolean peutFaire(String action) {
        String act = action.toLowerCase();
        
        if (act.equals("consulter") || act.equals("chercher") || act.equals("lire")) {
            return true;
        } else if (act.equals("publier") || act.equals("voter") || act.equals("bloquer") || act.equals("supprimer")) {
            return false;
        } else {
            return false;
        }
    }

    /**
     * Retourne une description des droits de l'Invite.
     */
    @Override
    public String toString() {
        return "Invite (droits limites: lecture seule)";
    }
}








