package model.jeu;

import java.util.ArrayList;
import java.util.List;

public class JeuVideo {
    private final String nom;
    private final String categorie;
    private final String editeur;
    private final String classement;
    private final List<InstanceJeu> instancesJeu;

    public JeuVideo(String nom, String categorie, String editeur, String classement) {
        this.nom = nom;
        this.categorie = categorie;
        this.editeur = editeur;
        this.classement = classement;
        this.instancesJeu = new ArrayList<>();
    }

    public void ajouterInstance(InstanceJeu instance) {
        instancesJeu.add(instance);
    }

    public String getNom() {
        return nom;
    }

    public String getCategorie() {
        return categorie;
    }

    public String getEditeur() {
        return editeur;
    }

    public String getClassement() {
        return classement;
    }

    public List<InstanceJeu> getInstancesJeu() {
        return instancesJeu;
    }

    @Override
    public String toString() {
        return nom + " (" + categorie + ") - " + editeur;
    }
}
