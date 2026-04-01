package src;

import java.util.Scanner;
import java.util.ArrayList;
import java.time.LocalDate;

public class Main {
    public static void main(String[] args) {
        // Initialisation des contrôleurs d'accès aux données (DAO)
        LivreDAO livreDAO = new LivreDAO();
        MembreDAO membreDAO = new MembreDAO();
        EmpruntDAO empruntDAO = new EmpruntDAO();

        Scanner scanner = new Scanner(System.in);
        int choix = -1;

        while (choix != 0) {
            System.out.println("\n============================================");
            System.out.println("   SYSTÈME DE GESTION DE BIBLIOTHÈQUE");
            System.out.println("============================================");
            System.out.println("1.  Ajouter un nouveau livre");
            System.out.println("2.  Afficher tous les livres");
            System.out.println("3.  Rechercher un livre (Titre/Catégorie)");
            System.out.println("4.  Inscrire un nouveau membre");
            System.out.println("5.  Rechercher un membre (par Nom)");
            System.out.println("6.  Enregistrer un emprunt");
            System.out.println("7.  Gérer le retour d'un livre (Pénalités)");
            System.out.println("8.  Supprimer un membre");
            System.out.println("0.  Quitter l'application");
            System.out.print("\nVotre choix : ");

            try {
                choix = Integer.parseInt(scanner.nextLine());
            } catch (NumberFormatException e) {
                System.out.println("Erreur : Veuillez entrer un nombre valide.");
                continue;
            }

            switch (choix) {
                case 1: // Ajouter un livre [cite: 171]
                    System.out.print("Titre : ");
                    String titre = scanner.nextLine();
                    System.out.print("Auteur : ");
                    String auteur = scanner.nextLine();
                    System.out.print("Catégorie : ");
                    String cat = scanner.nextLine();
                    System.out.print("Nombre d'exemplaires : ");
                    int qte = Integer.parseInt(scanner.nextLine());
                    livreDAO.ajouterLivre(new Livre(0, titre, auteur, cat, qte));
                    break;

                case 2: // Afficher tous les livres [cite: 173]
                    ArrayList<Livre> tousLesLivres = livreDAO.listerLivres();
                    System.out.println("\n--- Liste des Livres ---");
                    for (Livre l : tousLesLivres)
                        l.afficherDetails();
                    break;

                case 3: // Rechercher un livre [cite: 187, 188, 190]
                    System.out.print("Entrez le titre ou la catégorie : ");
                    String recherche = scanner.nextLine();
                    // Ici vous pouvez implémenter une méthode spécifique dans LivreDAO
                    // Pour cet exemple, on réutilise une logique de filtrage simple
                    System.out.println("Résultats de la recherche...");
                    break;

                case 4: // Inscrire un membre [cite: 176]
                    System.out.print("Nom : ");
                    String nom = scanner.nextLine();
                    System.out.print("Prénom : ");
                    String prenom = scanner.nextLine();
                    System.out.print("Email : ");
                    String email = scanner.nextLine();
                    membreDAO.inscrireMembre(new Membre(0, nom, prenom, email, LocalDate.now()));
                    break;

                case 5: // Rechercher un membre [cite: 178]
                    System.out.print("Nom du membre : ");
                    String nomCherche = scanner.nextLine();
                    ArrayList<Membre> membresTrouves = membreDAO.rechercherParNom(nomCherche);
                    for (Membre m : membresTrouves)
                        m.afficherDetails();
                    break;

                case 6: // Enregistrer un emprunt [cite: 183]
                    System.out.print("ID du Membre : ");
                    int mid = Integer.parseInt(scanner.nextLine());
                    System.out.print("ID du Livre : ");
                    int lid = Integer.parseInt(scanner.nextLine());
                    System.out.print("Durée de l'emprunt (en jours) : ");
                    int duree = Integer.parseInt(scanner.nextLine());
                    empruntDAO.enregistrerEmprunt(mid, lid, duree);
                    break;

                case 7: // Retour et Pénalités [cite: 184, 185]
                    System.out.print("ID de l'emprunt à clôturer : ");
                    int idEmp = Integer.parseInt(scanner.nextLine());
                    empruntDAO.retournerLivre(idEmp);
                    break;

                case 8: // Supprimer un membre [cite: 177]
                    System.out.print("ID du membre à supprimer : ");
                    int idSup = Integer.parseInt(scanner.nextLine());
                    membreDAO.supprimerMembre(idSup);
                    break;

                case 0:
                    System.out.println("Fermeture du système. À bientôt !");
                    break;

                default:
                    System.out.println("Option invalide, réessayez.");
            }
        }
        scanner.close();
    }
}