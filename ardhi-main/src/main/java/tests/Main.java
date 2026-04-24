package tests;

import models.Utilisateur;
import services.UtilisateurService;
import utils.MyDataBase;

import java.sql.Connection;
import java.sql.SQLException;
import java.sql.Timestamp;
import java.time.Instant;
import java.util.List;
import java.util.Scanner;

public class Main {

    private static final Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        System.out.println("Lancement de l'application de gestion des utilisateurs...");

        Connection connection = MyDataBase.getInstance().getConnection();

        if (connection == null) {
            System.out.println("Echec de connexion a MySQL.");
            return;
        }

        System.out.println("Connexion a MySQL reussie.");

        UtilisateurService utilisateurService = new UtilisateurService();
        lancerMenu(utilisateurService);
    }

    private static void lancerMenu(UtilisateurService utilisateurService) {
        int choix = -1;

        while (choix != 0) {
            afficherMenu();
            choix = lireEntier("Votre choix : ");

            try {
                switch (choix) {
                    case 1:
                        ajouterUtilisateur(utilisateurService);
                        break;
                    case 2:
                        afficherUtilisateurs(utilisateurService);
                        break;
                    case 3:
                        rechercherUtilisateur(utilisateurService);
                        break;
                    case 4:
                        modifierUtilisateur(utilisateurService);
                        break;
                    case 5:
                        supprimerUtilisateur(utilisateurService);
                        break;
                    case 0:
                        System.out.println("Fermeture de l'application.");
                        break;
                    default:
                        System.out.println("Choix invalide. Reessayez.");
                }
            } catch (SQLException e) {
                System.out.println("Erreur SQL : " + e.getMessage());
                System.out.println("SQLState : " + e.getSQLState());
                System.out.println("Code erreur MySQL : " + e.getErrorCode());
            }

            System.out.println();
        }
    }

    private static void afficherMenu() {
        System.out.println("===== MENU UTILISATEUR =====");
        System.out.println("1. Ajouter un utilisateur");
        System.out.println("2. Afficher tous les utilisateurs");
        System.out.println("3. Rechercher un utilisateur par id");
        System.out.println("4. Modifier un utilisateur");
        System.out.println("5. Supprimer un utilisateur");
        System.out.println("0. Quitter");
    }

    private static void ajouterUtilisateur(UtilisateurService utilisateurService) throws SQLException {
        System.out.println("=== Ajout Utilisateur ===");

        Utilisateur utilisateur = lireUtilisateur(false);
        utilisateurService.add(utilisateur);

        System.out.println("Utilisateur ajoute avec succes. Id genere : " + utilisateur.getId());
    }

    private static void afficherUtilisateurs(UtilisateurService utilisateurService) throws SQLException {
        System.out.println("=== Liste des utilisateurs ===");

        List<Utilisateur> utilisateurs = utilisateurService.select();

        if (utilisateurs.isEmpty()) {
            System.out.println("Aucun utilisateur trouve.");
            return;
        }

        for (Utilisateur utilisateur : utilisateurs) {
            System.out.println(utilisateur);
        }
    }

    private static void rechercherUtilisateur(UtilisateurService utilisateurService) throws SQLException {
        System.out.println("=== Recherche Utilisateur ===");

        int id = lireEntier("Entrez l'id : ");
        Utilisateur utilisateur = utilisateurService.getById(id);

        if (utilisateur == null) {
            System.out.println("Aucun utilisateur trouve avec l'id " + id + ".");
            return;
        }

        System.out.println(utilisateur);
    }

    private static void modifierUtilisateur(UtilisateurService utilisateurService) throws SQLException {
        System.out.println("=== Modification Utilisateur ===");

        int id = lireEntier("Entrez l'id de l'utilisateur a modifier : ");
        Utilisateur existant = utilisateurService.getById(id);

        if (existant == null) {
            System.out.println("Aucun utilisateur trouve avec l'id " + id + ".");
            return;
        }

        System.out.println("Utilisateur actuel : " + existant);
        Utilisateur utilisateurModifie = lireUtilisateur(true);
        utilisateurModifie.setId(id);

        utilisateurService.update(utilisateurModifie);
        System.out.println("Utilisateur modifie avec succes.");
    }

    private static void supprimerUtilisateur(UtilisateurService utilisateurService) throws SQLException {
        System.out.println("=== Suppression Utilisateur ===");

        int id = lireEntier("Entrez l'id de l'utilisateur a supprimer : ");
        Utilisateur utilisateur = utilisateurService.getById(id);

        if (utilisateur == null) {
            System.out.println("Aucun utilisateur trouve avec l'id " + id + ".");
            return;
        }

        System.out.println("Utilisateur trouve : " + utilisateur);
        String confirmation = lireTexte("Confirmer la suppression ? (oui/non) : ");

        if (!confirmation.equalsIgnoreCase("oui")) {
            System.out.println("Suppression annulee.");
            return;
        }

        utilisateurService.delete(id);
        System.out.println("Utilisateur supprime avec succes.");
    }

    private static Utilisateur lireUtilisateur(boolean pourModification) {
        String nom = lireTexte("Nom : ");
        String prenom = lireTexte("Prenom : ");
        String email = lireTexte("Email : ");
        String motDePasse = lireTexte("Mot de passe : ");
        String telephone = lireTexte("Telephone : ");
        String statut = lireTexte("Statut : ");
        int idRole = lireEntier("Id role : ");

        Timestamp dateInscription;
        if (pourModification) {
            String dateTexte = lireTexte("Date inscription (laisser vide pour maintenant) : ");
            dateInscription = dateTexte.isEmpty() ? Timestamp.from(Instant.now()) : Timestamp.valueOf(dateTexte);
        } else {
            dateInscription = Timestamp.from(Instant.now());
        }

        return new Utilisateur(nom, prenom, email, motDePasse, telephone, dateInscription, statut, idRole);
    }

    private static int lireEntier(String message) {
        while (true) {
            System.out.print(message);
            String valeur = scanner.nextLine();

            try {
                return Integer.parseInt(valeur);
            } catch (NumberFormatException e) {
                System.out.println("Veuillez entrer un nombre valide.");
            }
        }
    }

    private static String lireTexte(String message) {
        System.out.print(message);
        return scanner.nextLine().trim();
    }
}
