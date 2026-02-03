package org.cm;

public interface Personne {
        String getNom();
        String getPrenom();
        int getAnneeNaissance();
        // Méthodes du pattern Composite
        boolean ajouter(Personne personne);
        boolean supprimer(String nom, String prenom);
        Personne rechercher(String nom, String prenom);
        String afficher(int niveau);

        // Méthodes utilitaires
        default String getIndentation(int niveau) {
            return "  ".repeat(niveau);
        }

}
