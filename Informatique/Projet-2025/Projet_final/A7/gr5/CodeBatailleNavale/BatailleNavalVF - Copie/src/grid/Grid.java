package grid;


import ship.Ship;
import java.util.*;
// Collections et utilitaires (List, ArrayList, Set, Arrays, etc.)

public class Grid {
// Classe représentant la grille de bataille navale et toutes les règles associées

    public static final int SIZE = 10;
    // Taille de la grille (10x10)

    private final CellState[][] cells = new CellState[SIZE][SIZE];
    // Tableau 2D représentant l'état de chaque case de la grille

    private final List<Ship> ships = new ArrayList<>();
    // Liste des navires placés sur la grille

    public Grid() {
        // Constructeur : initialise la grille vide

        for (int i = 0; i < SIZE; i++) {
            // Parcourt chaque ligne de la grille

            Arrays.fill(cells[i], CellState.EMPTY);
            // Initialise toutes les cases de la ligne à EMPTY
        }
    }

    /* ===================== PLACEMENT ===================== */

    public boolean canPlaceShip(Set<Position> positions) {
        // Vérifie si un navire peut être placé sur les positions données

        for (Position p : positions) {
            // Parcourt toutes les positions du navire

            if (!p.isValid()) return false;
            // Refuse si une position est hors de la grille

            if (cells[p.row][p.col] != CellState.EMPTY) return false;
            // Refuse si la case est déjà occupée

            // Vérification des cases adjacentes (y compris diagonales)
            for (int dr = -1; dr <= 1; dr++) {
                // Décalage sur les lignes autour de la position

                for (int dc = -1; dc <= 1; dc++) {
                    // Décalage sur les colonnes autour de la position

                    int r = p.row + dr;
                    int c = p.col + dc;
                    // Coordonnées de la case adjacente

                    if (r >= 0 && r < SIZE && c >= 0 && c < SIZE) {
                        // Vérifie que la case est dans la grille

                        if (cells[r][c] == CellState.SHIP) {
                            // Empêche deux navires de se toucher (même en diagonale)

                            return false;
                        }
                    }
                }
            }
        }
        return true;
        // Toutes les positions sont valides → placement possible
    }

    public boolean placeShip(Ship ship) {
        // Place réellement un navire sur la grille

        if (!canPlaceShip(ship.getPositions())) {
            // Vérifie les règles de placement

            return false;
            // Placement refusé
        }

        ships.add(ship);
        // Ajoute le navire à la liste des navires de la grille

        for (Position p : ship.getPositions()) {
            // Parcourt les positions occupées par le navire

            cells[p.row][p.col] = CellState.SHIP;
            // Marque la case comme occupée par un navire
        }
        return true;
        // Placement réussi
    }

    /* ===================== TIRS ===================== */

    public ShotResult shoot(Position p) {
        // Gère un tir sur la grille à la position p

        if (!p.isValid()) {
            // Vérifie que la position est dans la grille

            throw new IllegalArgumentException("Position invalide");
            // Erreur si la position est hors limites
        }

        CellState state = cells[p.row][p.col];
        // Récupère l'état actuel de la case

        if (state == CellState.MISS || state == CellState.HIT) {
            // Si la case a déjà été ciblée

            throw new IllegalStateException("Case déjà visée");
            // Empêche de tirer deux fois au même endroit
        }

        if (state == CellState.EMPTY) {
            // Tir dans l'eau

            cells[p.row][p.col] = CellState.MISS;
            // Marque la case comme ratée

            return ShotResult.MISS;
            // Retourne un tir raté
        }

        // state == SHIP
        cells[p.row][p.col] = CellState.HIT;
        // Marque la case comme touchée

        for (Ship ship : ships) {
            // Recherche le navire touché

            if (ship.occupies(p)) {
                // Vérifie si ce navire occupe la position tirée

                ship.hit(p);
                // Informe le navire qu'il a été touché

                return ship.isSunk() ? ShotResult.SUNK : ShotResult.HIT;
                // Retourne SUNK si le navire est coulé, sinon HIT
            }
        }

        return ShotResult.MISS;
        // Cas de secours (normalement impossible)
    }

    /* ===================== FIN DE PARTIE ===================== */

    public boolean allShipsSunk() {
        // Vérifie si tous les navires de la grille sont coulés

        for (Ship ship : ships) {
            // Parcourt tous les navires

            if (!ship.isSunk()) return false;
            // S'il en reste au moins un, la partie continue
        }
        return true;
        // Tous les navires sont coulés
    }

    /* ===================== UTILS ===================== */

    public CellState getCellState(Position p) {
        // Retourne l'état d'une case donnée

        return cells[p.row][p.col];
    }

    public List<Ship> getShips() {
        // Retourne la liste des navires présents sur la grille

        return ships;
    }
}
