// Game.java
// Contient la logique d'une partie : placement, boucle de tours, détection de fin, affichages etc.

import java.util.Scanner;

public class Game {
    private Player p1; // joueur 1
    private Player p2; // joueur 2 (ou IA)
    private Scanner scanner; // scanner partagé

    // constructeur recevnat les deux joueurs et le scanner
    public Game(Player p1, Player p2, Scanner scanner) {
        this.p1 = p1;
        this.p2 = p2;
        this.scanner = scanner;
    }

    // méthode principale pour jouer une partie
    public void play() {
        System.out.println("\n--- Placement des navires pour " + p1.getName() + " ---");
        p1.placeAllShips(); // demande au joueur 1 de placer sa flotte (affiche sa grille)

        System.out.println("\n--- Placement des navires pour " + p2.getName() + " ---");
        p2.placeAllShips(); // idem pour joueur 2 ou IA

        // état initial de la heatmap, suggestions, etc.
        Heatmap heatmap = new Heatmap();

        Player current = p1;
        Player opponent = p2;

        // boucle jusqu'à ce qu'un joueur n'ait plus de navires
        while (true) {
            System.out.println("\nTour de " + current.getName());
            // affichage : montre au joueur sa propre grille et la grille adverse connue
            ConsoleUI.printBothBoards(current.getBoard(), opponent.getBoard(), current.getName());

            // proposer suggestion de coup et afficher heatmap sommaire si joueur humain
            if (current instanceof HumanPlayer) {
                int[][] suggestion = Heatmap.computeProbabilityMap(opponent.getBoard());
                System.out.println("Suggestion (cases probables) : ");
                ConsoleUI.printProbabilityMap(suggestion);
            }

            // joueur tire
            boolean getsAnotherTurn = current.playTurn(opponent);


            // vérifier si l'adversaire a perdu
            if (opponent.getBoard().allShipsSunk()) {
                System.out.println("\n" + current.getName() + " a gagné ! Félicitations !");
                ConsoleUI.printFullBoard(opponent.getBoard());
                System.out.println("\n===== STATISTIQUES DE LA PARTIE =====");
				p1.printStats();
				p2.printStats();

                break;
            }

            // si raté, on passe la main
            if (!getsAnotherTurn) {
                Player tmp = current;
                current = opponent;
                opponent = tmp;
            } else {
                System.out.println(current.getName() + " rejoue (touché) !");
            }
        }
    }
}
