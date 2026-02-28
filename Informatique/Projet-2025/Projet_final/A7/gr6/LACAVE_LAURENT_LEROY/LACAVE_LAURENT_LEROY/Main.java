// Main.java
// Point d'entrée de l'application. Gère le menu principal et lance des parties.

import java.util.Scanner;

public class Main {
    // méthode principale qui lance le programme
    public static void main(String[] args) {
        // Scanner global pour lire les entrées utilisateur dans la console
        Scanner scanner = new Scanner(System.in);

        System.out.println("=== Bataille Navale ===");
        System.out.println("1) Joueur vs Joueur (local)");
        System.out.println("2) Joueur vs Ordinateur");
        System.out.println("3) Quitter");

        int choice;
        // boucle pour lire un choix valide
        while (true) {
            System.out.print("Choix : ");
            choice = Utils.readIntInRange(scanner, 1, 3); // utilitaire pour lecture robuste
            if (choice >= 1 && choice <= 3) break;
            System.out.println("Choix invalide, réessaye.");
        }

        if (choice == 3) {
            System.out.println("Au revoir !");
            scanner.close();
            return;
        }

        Player player1 = new HumanPlayer("Joueur 1", scanner); // premier joueur humain

        if (choice == 1) {
            // Joueur vs Joueur local
            Player player2 = new HumanPlayer("Joueur 2", scanner);
            Game game = new Game(player1, player2, scanner);
            game.play();
        } else {
            // Joueur vs Ordinateur : demander niveau IA
            System.out.println("Niveau de l'IA : 1) Aléatoire  2) Chasse-ciblage");
            int lvl;
            while (true) {
                System.out.print("Choix niveau : ");
                lvl = Utils.readIntInRange(scanner, 1, 2);
                if (lvl == 1 || lvl == 2) break;
                System.out.println("Choix invalide.");
            }
            Player ai = new AIPlayer("Ordinateur", lvl);
            Game game = new Game(player1, ai, scanner);
            game.play();
        }

        scanner.close();
    }
}
