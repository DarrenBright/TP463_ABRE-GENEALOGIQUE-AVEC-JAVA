package org.cm;

import java.util.Scanner;

public class InterfaceConsole {
    private ArbreGenealogique arbre;
    private Scanner scanner;

    public InterfaceConsole() {
        this.arbre = new ArbreGenealogique();
        this.scanner = new Scanner(System.in);
    }

    public void demarrer() {
        while (true) {
            afficherMenu();
            String choix = scanner.nextLine();

            switch (choix) {
                case "1":
                    creerRacine();
                    break;
                case "2":
                    ajouterEnfant();
                    break;
                case "3":
                    supprimerPersonne();
                    break;
                case "4":
                    rechercherPersonne();
                    break;
                case "5":
                    afficherArbre();
                    break;
                case "6":
                    System.out.println("Au revoir!");
                    return;
                default:
                    System.out.println("Choix invalide!");
            }
        }
    }

    private void afficherMenu() {
        System.out.println("\n=== GESTIONNAIRE D'ARBRE GÉNÉALOGIQUE ===");
        System.out.println("1. Créer une personne racine");
        System.out.println("2. Ajouter un enfant");
        System.out.println("3. Supprimer une personne");
        System.out.println("4. Rechercher une personne");
        System.out.println("5. Afficher l'arbre");
        System.out.println("6. Quitter");
        System.out.print("Votre choix: ");
    }

    private void creerRacine() {
        System.out.println("\nCréation de la personne racine:");
        Parent racine = creerParent();
        arbre.setRacine(racine);
        System.out.println(" Personne racine créée!");
    }

    private Parent creerParent() {
        System.out.print("Nom: ");
        String nom = scanner.nextLine();
        System.out.print("Prénom: ");
        String prenom = scanner.nextLine();
        System.out.print("Année de naissance: ");
        int annee = Integer.parseInt(scanner.nextLine());
        return new Parent(nom, prenom, annee);
    }

    private PersonneSimple creerPersonneSimple() {
        System.out.print("Nom: ");
        String nom = scanner.nextLine();
        System.out.print("Prénom: ");
        String prenom = scanner.nextLine();
        System.out.print("Année de naissance: ");
        int annee = Integer.parseInt(scanner.nextLine());
        return new PersonneSimple(nom, prenom, annee);
    }

    private void ajouterEnfant() {
        if (arbre.estVide()) {
            System.out.println("Créez d'abord une racine!");
            return;
        }

        System.out.print("Nom du parent: ");
        String nomParent = scanner.nextLine();
        System.out.print("Prénom du parent: ");
        String prenomParent = scanner.nextLine();

        Personne parent = arbre.rechercherPersonne(nomParent, prenomParent);
        if (parent instanceof Parent) {
            System.out.println("\nCréation de l'enfant:");
            Personne enfant = creerPersonneSimple();
            if (((Parent) parent).ajouter(enfant)) {
                System.out.println(" Enfant ajouté!");
            }
        } else {
            System.out.println("Parent non trouvé ou ne peut pas avoir d'enfants!");
        }
    }

    private void supprimerPersonne() {
        if (arbre.estVide()) {
            System.out.println("Arbre vide!");
            return;
        }

        System.out.print("Nom à supprimer: ");
        String nom = scanner.nextLine();
        System.out.print("Prénom à supprimer: ");
        String prenom = scanner.nextLine();

        if (arbre.supprimerPersonne(nom, prenom)) {
            System.out.println("Personne supprimée!");
        } else {
            System.out.println("Personne non trouvée!");
        }
    }

    private void rechercherPersonne() {
        if (arbre.estVide()) {
            System.out.println("Arbre vide!");
            return;
        }

        System.out.print("Nom à rechercher: ");
        String nom = scanner.nextLine();
        System.out.print("Prénom à rechercher: ");
        String prenom = scanner.nextLine();

        Personne resultat = arbre.rechercherPersonne(nom, prenom);
        if (resultat != null) {
            System.out.println("Trouvé: " + resultat);
        } else {
            System.out.println("Non trouvé!");
        }
    }

    private void afficherArbre() {
        if (arbre.estVide()) {
            System.out.println("Arbre vide!");
        } else {
            System.out.println(arbre.afficherArbre());
        }
    }

    public static void main(String[] args) {
        InterfaceConsole app = new InterfaceConsole();
        app.demarrer();
    }
}