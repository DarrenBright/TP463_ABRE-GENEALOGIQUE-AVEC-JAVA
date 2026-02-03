package org.cm;

public class PersonneSimple implements Personne {
    private String nom;
    private String prenom;
    private int anneeNaissance;

    public PersonneSimple(String nom, String prenom, int anneeNaissance) {
        this.nom = nom;
        this.prenom = prenom;
        this.anneeNaissance = anneeNaissance;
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
        // Une personne simple ne peut pas avoir d'enfants
        return false;
    }

    @Override
    public boolean supprimer(String nom, String prenom) {
        // Rien à supprimer
        return false;
    }

    @Override
    public Personne rechercher(String nom, String prenom) {
        if (this.nom.equals(nom) && this.prenom.equals(prenom)) {
            return this;
        }
        return null;
    }

    @Override
    public String afficher(int niveau) {
        return getIndentation(niveau) + "~ " + prenom + " " + nom +
                " (" + anneeNaissance + ")\n";
    }

    @Override
    public String toString() {
        return prenom + " " + nom + " (" + anneeNaissance + ")";
    }
}