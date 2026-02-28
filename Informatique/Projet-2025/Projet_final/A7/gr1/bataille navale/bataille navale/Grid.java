import java.util.Random;

public class Grid {

    // constantes

    private static final int SIZE = 10;
    private static final int MAX_SHIPS = 10;

    private Ship[][] ships;
    private boolean[][] shots;
    private Ship[] fleet;
    private int shipCount;

    // initialisation

    public void init() {
        ships = new Ship[SIZE][SIZE];
        shots = new boolean[SIZE][SIZE];
        fleet = new Ship[MAX_SHIPS];
        shipCount = 0;
    }

// placement des bateaux

    public boolean placeShip(Ship ship, int row, int col, boolean horizontal) {

        if (!canPlace(ship, row, col, horizontal)) {
            return false;
        }

        for (int i = 0; i < ship.getSize(); i++) {

            int r = row;
            int c = col;

            if (horizontal) {
                c += i;
            } else {
                r += i;
            }

            ships[r][c] = ship;
        }

        fleet[shipCount] = ship;
        shipCount++;

        return true;
    }

    private boolean canPlace(Ship ship, int row, int col, boolean horizontal) {

        for (int i = 0; i < ship.getSize(); i++) {

            int r = row;
            int c = col;

            if (horizontal) {
                c += i;
            } else {
                r += i;
            }

            if (r < 0 || r >= SIZE || c < 0 || c >= SIZE) {
                return false;
            }

            if (ships[r][c] != null) {
                return false;
            }

            // pas de contact
            for (int dr = -1; dr <= 1; dr++) {
                for (int dc = -1; dc <= 1; dc++) {

                    int nr = r + dr;
                    int nc = c + dc;

                    if (nr >= 0 && nr < SIZE && nc >= 0 && nc < SIZE) {
                        if (ships[nr][nc] != null) {
                            return false;
                        }
                    }
                }
            }
        }

        return true;
    }

//placement aléatoire de l'IA

    public void placeFleetRandomly() {

        int[] sizes = {4, 3, 3, 2, 2, 2, 1, 1, 1, 1};
        Random random = new Random();

        for (int i = 0; i < sizes.length; i++) {

            boolean placed = false;

            while (!placed) {

                int row = random.nextInt(SIZE);
                int col = random.nextInt(SIZE);
                boolean horizontal = random.nextBoolean();

                Ship ship = new Ship();
                ship.init(sizes[i]);

                placed = placeShip(ship, row, col, horizontal);
            }
        }
    }

    // tirs

    public boolean shoot(int row, int col) {

        if (shots[row][col]) {
            return false;
        }

        shots[row][col] = true;

        if (ships[row][col] != null) {
            Ship ship = ships[row][col];
            ship.hit();

            if (ship.isSunk()) {
                System.out.println("Navire coulé !");
            }

            return true;
        }

        return false;
    }

    public boolean alreadyShot(int row, int col) {
        return shots[row][col];
    }

    // fin de la partie

    public boolean allShipsSunk() {

        for (int i = 0; i < shipCount; i++) {
            if (!fleet[i].isSunk()) {
                return false;
            }
        }

        return true;
    }

    // affichage de la grille

    public void display(boolean showShips) {

        System.out.print("    ");
        for (char c = 'A'; c <= 'J'; c++) {
            System.out.print(c + " ");
        }
        System.out.println();

        System.out.println("  ┌─────────────────────┐");

        for (int row = 0; row < SIZE; row++) {

            System.out.print(row + " │ ");

            for (int col = 0; col < SIZE; col++) {

                char symbol = '.';

                if (shots[row][col]) {
                    symbol = (ships[row][col] != null) ? 'X' : 'O';
                } else if (showShips && ships[row][col] != null) {
                    symbol = 'S';
                }

                System.out.print(symbol + " ");
            }

            System.out.println("│");
        }

        System.out.println("  └─────────────────────┘");
    }
}
