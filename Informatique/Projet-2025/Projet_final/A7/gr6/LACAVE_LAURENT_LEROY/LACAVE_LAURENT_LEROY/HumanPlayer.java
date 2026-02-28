// HumanPlayer.java
// Implémentation d'un joueur humain via la console

import java.util.Scanner;

public class HumanPlayer extends Player {
    private Scanner scanner; // scanner pour lire les entrées utilisateur

    public HumanPlayer(String name, Scanner scanner) {
        super(name);
        this.scanner = scanner;
    }

    // place tous les navires en demandant des entrées à l'utilisateur
    @Override
    public void placeAllShips() {
        // Flotte : taille et nombre selon le sujet
        int[] sizes = {4, 3, 3, 2, 2, 2, 1, 1, 1, 1};
        for (int size : sizes) {
            boolean placed = false;
            while (!placed) {
                ConsoleUI.printBoardWithCoords(board); // affiche grille pendant placement
                System.out.println(name + ", place un navire de taille " + size + ".");
                System.out.print("Coordonnée de départ (ex A1) : ");
                String coord = scanner.nextLine().trim().toUpperCase();
                System.out.print("Orientation (H pour horizontale, V pour verticale) : ");
                String ori = scanner.nextLine().trim().toUpperCase();
                try {
                    int row = Utils.parseRow(coord);
                    int col = Utils.parseCol(coord);
                    boolean horizontal = ori.startsWith("H");
                    // essaie de placer le navire
                    placed = board.placeShip(new Ship(size), row, col, horizontal);
                    if (!placed) {
                        System.out.println("Placement invalide (collision ou hors limite ou contact). Réessaye.");
                    }
                } catch (IllegalArgumentException e) {
                    System.out.println("Entrée invalide : " + e.getMessage() + ". Réessaye.");
                }
            }
        }
        System.out.println(name + " a terminé le placement.");
    }

    // joue un tour : demande une coordonnée et effectue le tir sur l'adversaire
    @Override
    public boolean playTurn(Player opponent) {
        while (true) {
            System.out.print(name + ", entre la case à viser (ex A1) : ");
            String coord = scanner.nextLine().trim().toUpperCase();
            try {
                int row = Utils.parseRow(coord);
                int col = Utils.parseCol(coord);
                // vérifie qu'on n'a pas déjà tiré là (on regarde le board adverse "connu" via hits/misses)
                Cell.State prev = opponent.getBoard().getCellStateForOpponentView(row, col);
                if (prev == Cell.State.MISS || prev == Cell.State.HIT) {
                    System.out.println("Tu as déjà tiré sur cette case. Choisis une autre case.");
                    continue;
                }
                // effectue le tir
                boolean hit = opponent.getBoard().receiveShot(row, col);
                registerShot(hit);
				if (hit) {
				// On vérifie immédiatement si le tir a coulé le bateau
					if (opponent.getBoard().wasShipSunkAt(row, col)) {
						System.out.println(">>> TOUCHÉ COULÉ ! <<<");
					} else {
						System.out.println("Touché !");
					}
					return true; // Le joueur rejoue car il a touché
					} else {
						System.out.println("À l'eau...");
					return false; // Le joueur passe la main
}
            } catch (IllegalArgumentException e) {
                System.out.println("Entrée invalide : " + e.getMessage());
            }
        }
    }
}
