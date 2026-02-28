// Board.java
// Représentation du plateau de jeu 10x10, placement des navires, réception des tirs.
// Contient la logique "sans contact" (aucun navire adjacent, pas même en diagonale).

import java.util.ArrayList;
import java.util.List;

public class Board {
    public static final int SIZE = 10; // dimension 10x10
    private Cell[][] grid;             // matrice de cellules
    private List<Ship> ships;          // liste des navires du plateau

    public Board() {
        grid = new Cell[SIZE][SIZE];
        ships = new ArrayList<>();
        for (int r = 0; r < SIZE; r++) {
            for (int c = 0; c < SIZE; c++) {
                grid[r][c] = new Cell();
            }
        }
    }

    // retourne vrai si toutes les cases d'un navire sont touchées
    public boolean allShipsSunk() {
        for (Ship s : ships) {
            if (!s.isSunk()) return false;
        }
        return true;
    }

    // placer un navire (size donné via Ship), test de collision et contact
    // row, col sont indices 0-based ; horizontal true = vers la droite
    public boolean placeShip(Ship ship, int row, int col, boolean horizontal) {
        int size = ship.getSize();
        // calcule les coordonnées finales
        int endRow = row + (horizontal ? 0 : size - 1);
        int endCol = col + (horizontal ? size - 1 : 0);

        // vérifier limites
        if (!inBounds(row, col) || !inBounds(endRow, endCol)) return false;

        // vérifier collision et contact (voisins 8-direction)
        for (int i = 0; i < size; i++) {
            int r = row + (horizontal ? 0 : i);
            int c = col + (horizontal ? i : 0);
            // s'il y a déjà un navire sur la case -> impossible
            if (grid[r][c].hasShip()) return false;
            // vérifier les 8 voisins pour interdiction de contact
            for (int dr = -1; dr <= 1; dr++) {
                for (int dc = -1; dc <= 1; dc++) {
                    int nr = r + dr;
                    int nc = c + dc;
                    if (inBounds(nr, nc) && grid[nr][nc].hasShip()) {
                        return false; // contact détecté
                    }
                }
            }
        }

        // si tout ok, placer le navire et mémoriser les cases
        List<int[]> coords = new ArrayList<>();
        for (int i = 0; i < size; i++) {
            int r = row + (horizontal ? 0 : i);
            int c = col + (horizontal ? i : 0);
            grid[r][c].placeShip();
            coords.add(new int[]{r, c});
        }
        ship.setCoordinates(coords);
        ships.add(ship);
        return true;
    }

    // méthode pour recevoir un tir : renvoie true si touché
    public boolean receiveShot(int row, int col) {
        if (!inBounds(row, col)) throw new IllegalArgumentException("Coordonnée hors limites.");
        Cell cell = grid[row][col];
        // si déjà tiré ici, lever une exception (appelant doit vérifier)
        if (cell.getState() == Cell.State.HIT || cell.getState() == Cell.State.MISS) {
            throw new IllegalArgumentException("Case déjà visée.");
        }
        if (cell.hasShip()) {
            cell.setState(Cell.State.HIT);
            // retrouver le navire et marquer sa case
            Ship s = findShipByCoordinate(row, col);
            if (s != null) {
                s.registerHit(row, col);
            }
            return true;
        } else {
            cell.setState(Cell.State.MISS);
            return false;
        }
    }

    // retourne l'état de la case tel que vu par l'adversaire (UNKNOWN/HIT/MISS)
    public Cell.State getCellStateForOpponentView(int row, int col) {
        Cell.State s = grid[row][col].getState();
        if (s == Cell.State.HIT) return Cell.State.HIT;
        if (s == Cell.State.MISS) return Cell.State.MISS;
        return Cell.State.UNKNOWN;
    }

    // retourne si un navire a été coulé à cette coordonnée (après un hit)
    public boolean wasShipSunkAt(int row, int col) {
        Ship s = findShipByCoordinate(row, col);
        if (s == null) return false;
        return s.isSunk();
    }

    // trouve le navire contenant une coordonnée
    private Ship findShipByCoordinate(int row, int col) {
        for (Ship s : ships) {
            if (s.containsCoordinate(row, col)) return s;
        }
        return null;
    }

    // utilitaires
    public static boolean inBounds(int r, int c) {
        return r >= 0 && r < SIZE && c >= 0 && c < SIZE;
    }

    // accès pour affichage et outils
    public Cell getCell(int r, int c) { return grid[r][c]; }
    public List<Ship> getShips() { return ships; }
}
