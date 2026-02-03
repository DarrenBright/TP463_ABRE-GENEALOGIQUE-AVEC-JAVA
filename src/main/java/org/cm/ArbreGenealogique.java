package org.cm;

public class ArbreGenealogique {
    private Parent racine;

    public ArbreGenealogique() {
        this.racine = null;
    }

    public void setRacine(Parent racine) {
        this.racine = racine;
    }

    public String afficherArbre() {
        if (racine == null) {
            return "Arbre vide";
        }
        return "=== ARBRE GÉNÉALOGIQUE ===\n" + racine.afficher(0);
    }

    public Personne rechercherPersonne(String nom, String prenom) {
        if (racine != null) {
            return racine.rechercher(nom, prenom);
        }
        return null;
    }

    public boolean supprimerPersonne(String nom, String prenom) {
        if (racine != null) {
            return racine.supprimer(nom, prenom);
        }
        return false;
    }

    public boolean estVide() {
        return racine == null;
    }
}