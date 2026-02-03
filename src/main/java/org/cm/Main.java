package org.cm;

public class Main {
    public static void main(String[] args) {
        // Créer l'arbre généalogique
        ArbreGenealogique arbre = creerArbreExemple();

        // Afficher l'arbre
        System.out.println(arbre.afficherArbre());

        // Tester les fonctionnalités
        testerFonctionnalites(arbre);
    }

    public static ArbreGenealogique creerArbreExemple() {
        ArbreGenealogique arbre = new ArbreGenealogique();

        // Créer les grands-parents
        Parent gp1 = new Parent("Dupont", "Jean", 1940);
        Parent gp2 = new Parent("Dupont", "Marie", 1942);

        // Créer les parents
        Parent p1 = new Parent("Dupont", "Pierre", 1970);
        Parent p2 = new Parent("Martin", "Sophie", 1972);

        // Créer les enfants
        Parent e1 = new Parent("Dupont", "Lucas", 2000);
        PersonneSimple e2 = new PersonneSimple("Dupont", "Emma", 2003);
        PersonneSimple e3 = new PersonneSimple("Dupont", "Tom", 2005);

        // Construire l'arbre
        arbre.setRacine(gp1);
        gp1.ajouter(p1);
        p1.ajouter(e1);
        p1.ajouter(e2);
        p1.ajouter(e3);

        return arbre;
    }

    public static void testerFonctionnalites(ArbreGenealogique arbre) {
        System.out.println("=== TESTS DES FONCTIONNALITÉS ===");

        // Test de recherche
        System.out.println("\nRecherche de 'Lucas Dupont':");
        Personne resultat = arbre.rechercherPersonne("Dupont", "Lucas");
        if (resultat != null) {
            System.out.println(" Trouvé: " + resultat);
        } else {
            System.out.println(" Non trouvé");
        }

        // Test d'ajout
        System.out.println("\nAjout d'un nouvel enfant 'Anna':");
        Personne lucas = arbre.rechercherPersonne("Dupont", "Lucas");
        if (lucas instanceof Parent) {
            PersonneSimple nouvelEnfant = new PersonneSimple("Dupont", "Anna", 2010);
            if (((Parent) lucas).ajouter(nouvelEnfant)) {
                System.out.println("Anna ajoutée comme enfant de Lucas");
            }
        }

        System.out.println("\nArbre après ajout:");
        System.out.println(arbre.afficherArbre());

        // Test de suppression
        System.out.println("\nSuppression de 'Emma Dupont':");
        if (arbre.supprimerPersonne("Dupont", "Emma")) {
            System.out.println(" Emma supprimée");
        } else {
            System.out.println(" Erreur lors de la suppression");
        }

        System.out.println("\nArbre final:");
        System.out.println(arbre.afficherArbre());
    }
}