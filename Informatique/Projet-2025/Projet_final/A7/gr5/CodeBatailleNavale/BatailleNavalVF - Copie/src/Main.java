import ai.HuntTargetStrategy;
import ai.RandomStrategy;
import analyse.HeatMap;
import analyse.ShotSuggestion;
import core.Game;
import grid.Position;
import grid.ShotResult;
import player.AIPlayer;
import player.HumanPlayer;
import player.Player;
import utils.ConsoleDisplay;
import utils.InputReader;
// Lecture sécurisée des positions

import java.util.Scanner;
// Scanner utilisé pour le menu et les pauses

public class Main {


    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
        // Scanner pour lire les choix du menu

        /* ================= MENU ================= */

        System.out.println("=== BATAILLE NAVALE ===");

        int mode;
        // Variable qui stocke le mode de jeu choisi

        while (true) {
            // Boucle jusqu’à ce que l’utilisateur entre un choix valide

            System.out.println("1 - Joueur vs Joueur");
            System.out.println("2 - Joueur vs Ordinateur");
            System.out.print("Choix du mode : ");

            try {
                mode = Integer.parseInt(scanner.nextLine());
                // Lecture sécurisée de l'entrée utilisateur

                if (mode == 1 || mode == 2) {
                    // Choix valide → on sort de la boucle
                    break;
                }

                System.out.println("❌ Choix invalide. Tapez 1 ou 2.");

            } catch (NumberFormatException e) {
                // L’utilisateur n’a pas entré un nombre
                System.out.println("❌ Veuillez entrer un nombre.");
            }
        }

        Player player1;
        Player player2;
        // Déclaration des deux joueurs

        /* ================= CRÉATION DES JOUEURS ================= */

        if (mode == 1) {

            player1 = new HumanPlayer("Joueur 1");
            player2 = new HumanPlayer("Joueur 2");

        } else {

            int difficulty;
            // Variable stockant la difficulté de l'IA

            while (true) {
                // Boucle jusqu’à une difficulté valide

                System.out.println("\nChoisir la difficulté de l'IA :");
                System.out.println("1 - Facile (aléatoire)");
                System.out.println("2 - Difficile (chasse-ciblage)");
                System.out.print("Choix : ");

                try {
                    difficulty = Integer.parseInt(scanner.nextLine());
                    // Lecture sécurisée

                    if (difficulty == 1 || difficulty == 2) {
                        break;
                    }

                    System.out.println("❌ Choix invalide. Tapez 1 ou 2.");

                } catch (NumberFormatException e) {
                    System.out.println("❌ Veuillez entrer un nombre.");
                }
            }

            player1 = new HumanPlayer("Joueur");
            // Création du joueur humain

            if (difficulty == 2) {
                player2 = new AIPlayer("Ordinateur", new HuntTargetStrategy());
                // IA difficile
            } else {
                player2 = new AIPlayer("Ordinateur", new RandomStrategy());
                // IA facile
            }
        }

        /* ================= PLACEMENT DES NAVIRES ================= */

        player1.placeShips();
        // Placement des navires du joueur 1

        player2.placeShips();
        // Placement des navires du joueur 2

        Game game = new Game(player1, player2);
        // Initialisation de la partie

        /* ================= BOUCLE DE JEU ================= */

        while (!game.isGameOver()) {
            // La partie continue tant qu’il n’y a pas de gagnant

            Player current = game.getCurrentPlayer();
            Player opponent = game.getOpponent();

            System.out.println("\n--- Tour de " + current.getName() + " ---");

            // Affichage de la grille adverse (navires cachés)
            ConsoleDisplay.printGrid(opponent.getGrid(), true);

            // Suggestion de tir pour un joueur humain
            if (current instanceof HumanPlayer) {
                Position suggestion = ShotSuggestion.suggest(opponent.getGrid());

                if (suggestion != null) {
                    System.out.println("Suggestion de coup : (" +
                            suggestion.row + ", " + suggestion.col + ")");
                }
            }

            // Choix du tir
            Position shot;
            if (current instanceof AIPlayer) {
                shot = current.chooseShot();
                // Tir automatique pour l’IA
            } else {
                shot = InputReader.readPosition();
                // Tir saisi par le joueur humain
            }

            // Exécution du tir
            ShotResult result = game.playTurn(shot);

            // Notification à l’IA (si besoin)
            if (current instanceof AIPlayer) {
                ((AIPlayer) current).notifyShotResult(shot, result);
            }

            System.out.println("Résultat : " + result);

            // Heatmap si l’adversaire est humain
            if (opponent instanceof HumanPlayer) {
                HeatMap.print(opponent.getShotHistory().getAllCounts());
            }

            // Pause entre les tours
            System.out.println("\nAppuyez sur Entrée pour continuer...");
            scanner.nextLine();

            // Nettoyage visuel de la console
            for (int i = 0; i < 30; i++) {
                System.out.println();
            }
        }

        /* ================= FIN DE PARTIE ================= */

        System.out.println("\n🎉 Victoire de " + game.getWinner().getName() + " 🎉");

    }
}

