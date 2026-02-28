import java.util.Scanner;

public class Player {

    private String name;
    private Grid grid;

    // initialisation

    public void init(String name) {
        this.name = name;
        grid = new Grid();
        grid.init();
    }

    public String getName() {
        return name;
    }

    public Grid getGrid() {
        return grid;
    }

    // placement des navires

    public void placeShips(Scanner scanner) {
        System.out.println(name + ", place tes navires.");

        placeShip(scanner, 4);
        placeShip(scanner, 3);
        placeShip(scanner, 3);
        placeShip(scanner, 2);
        placeShip(scanner, 2);
        placeShip(scanner, 2);
        placeShip(scanner, 1);
        placeShip(scanner, 1);
        placeShip(scanner, 1);
        placeShip(scanner, 1);
    }

    private void placeShip(Scanner scanner, int size) {

        boolean placed = false;

        while (!placed) {

            System.out.println("Navire de taille " + size);
            System.out.print("Placement (ex: HB5 ou VA3) : ");

            String input = scanner.next().toUpperCase();

            if (input.length() != 3) {
                System.out.println("Format invalide.");
                continue;
            }

            char orientation = input.charAt(0);
            char colChar = input.charAt(1);
            char rowChar = input.charAt(2);

            boolean horizontal;
            if (orientation == 'H') {
                horizontal = true;
            } else if (orientation == 'V') {
                horizontal = false;
            } else {
                System.out.println("Orientation invalide.");
                continue;
            }

            int col = colChar - 'A';
            int row = rowChar - '0';

            if (col < 0 || col >= 10 || row < 0 || row >= 10) {
                System.out.println("Coordonnées hors grille.");
                continue;
            }

            Ship ship = new Ship();
            ship.init(size);

            placed = grid.placeShip(ship, row, col, horizontal);

            if (!placed) {
                System.out.println("Placement invalide.");
            } else {
                grid.display(true);
            }
        }
    }

    // tour de jeu

    public void playTurn(Player opponent, Scanner scanner) {

    boolean replay;

    do {

        System.out.print("Tir (ex: B5) : ");
        String input = scanner.next().toUpperCase();

        if (input.length() != 2) {
            System.out.println("Format invalide.");
            replay = true;
            continue;
        }

        int col = input.charAt(0) - 'A';
        int row = input.charAt(1) - '0';

        if (row < 0 || row >= 10 || col < 0 || col >= 10) {
            System.out.println("Coordonnées hors grille.");
            replay = true;
            continue;
        }

        if (opponent.grid.alreadyShot(row, col)) {
            System.out.println("Case déjà tirée.");
            replay = true;
            continue;
        }

        boolean hit = opponent.grid.shoot(row, col);

        System.out.println("\nGrille de l'adversaire :");
        opponent.grid.display(false);
        
        if (opponent.hasLost()) {
            System.out.println("Tous les navires sont coulés !");
            replay = false; // on arrête le tour 
            break;
        }

        if (hit) {
            System.out.println("Touché !");
            replay = true;
        } else {
            System.out.println("À l'eau.");
            replay = false;
        }

    } while (replay);
}


    // défaite

    public boolean hasLost() {
        return grid.allShipsSunk();
    }
}
