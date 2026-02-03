package org.cm;

import java.util.ArrayList;
import java.util.List;


public class Parent implements Personne {
    private String nom;
    private String prenom;
    private int anneeNaissance;
    private List<Personne> enfants;
    private Personne conjoint;

    public Parent(String nom, String prenom, int anneeNaissance) {
        this.nom = nom;
        this.prenom = prenom;
        this.anneeNaissance = anneeNaissance;
        this.enfants = new ArrayList<>();
        this.conjoint = null;
    }

    @Override
    public String getNom() {
        return nom;
    }

    @Override
    public String getPrenom() {
        return prenom;
    }

    @Override
    public int getAnneeNaissance() {
        return anneeNaissance;
    }

    @Override
    public boolean ajouter(Personne personne) {
        if (personne != null) {
            enfants.add(personne);
            return true;
        }
        return false;
    }

    @Override
    public boolean supprimer(String nom, String prenom) {
        // Supprimer un enfant direct
        for (int i = 0; i < enfants.size(); i++) {
            Personne enfant = enfants.get(i);
            if (enfant.getNom().equals(nom) && enfant.getPrenom().equals(prenom)) {
                enfants.remove(i);
                return true;
            }

            // Recherche récursive pour les parents
            if (enfant instanceof Parent) {
                if (((Parent) enfant).supprimer(nom, prenom)) {
                    return true;
                }
            }
        }
        return false;
    }

    @Override
    public Personne rechercher(String nom, String prenom) {
        // Recherche dans cette personne
        if (this.nom.equals(nom) && this.prenom.equals(prenom)) {
            return this;
        }

        // Recherche récursive dans les enfants
        for (Personne enfant : enfants) {
            Personne resultat = enfant.rechercher(nom, prenom);
            if (resultat != null) {
                return resultat;
            }
        }
        return null;
    }

    @Override
    public String afficher(int niveau) {
        StringBuilder resultat = new StringBuilder();
        resultat.append(getIndentation(niveau))
                .append("~~~~ ")
                .append(prenom).append(" ").append(nom)
                .append(" (").append(anneeNaissance).append(")\n");

        // Afficher les enfants
        for (Personne enfant : enfants) {
            resultat.append(enfant.afficher(niveau + 1));
        }

        return resultat.toString();
    }

    public void ajouterConjoint(String nom, String prenom, int anneeNaissance) {
        this.conjoint = new PersonneSimple(nom, prenom, anneeNaissance);
    }

    public List<Personne> getEnfants() {
        return new ArrayList<>(enfants);
    }

    public boolean aDesEnfants() {
        return !enfants.isEmpty();
    }

    @Override
    public String toString() {
        return prenom + " " + nom + " (" + anneeNaissance + ")";
    }
}
