package analyse;


import grid.CellState;
import grid.Grid;
import grid.Position;
import java.util.ArrayList;
// Implémentation concrète de List pour stocker les positions candidates
import java.util.List;
// Interface List pour manipuler des collections ordonnées
import java.util.Random;
// Utilisé pour choisir une position aléatoire parmi les candidates

public class ShotSuggestion {
// Classe utilitaire proposant un tir "intelligent" basé sur l'état de la grille adverse

    public static Position suggest(Grid enemyGrid) {
        // Méthode statique qui suggère une position de tir à partir de la grille ennemie

        List<Position> candidates = new ArrayList<>();
        // Liste des positions potentielles intéressantes à tirer

        // 1 priorité : autour des HIT
        for (int r = 0; r < Grid.SIZE; r++) {
            // Parcourt les lignes de la grille

            for (int c = 0; c < Grid.SIZE; c++) {
                // Parcourt les colonnes de la grille

                Position p = new Position(r, c);
                // Crée une position correspondant à la case (r, c)

                if (enemyGrid.getCellState(p) == CellState.HIT) {
                    // Si la case a déjà été touchée (présence d'un navire)

                    addIfValid(enemyGrid, candidates, r - 1, c);
                    // Case au-dessus du HIT

                    addIfValid(enemyGrid, candidates, r + 1, c);
                    // Case en dessous du HIT

                    addIfValid(enemyGrid, candidates, r, c - 1);
                    // Case à gauche du HIT

                    addIfValid(enemyGrid, candidates, r, c + 1);
                    // Case à droite du HIT
                }
            }
        }

        if (!candidates.isEmpty()) {
            // Si des positions intéressantes ont été trouvées

            return candidates.get(new Random().nextInt(candidates.size()));
            // Choisit aléatoirement une position parmi les candidates
        }

        // 2 sinon : première case libre
        for (int r = 0; r < Grid.SIZE; r++) {
            // Parcourt les lignes

            for (int c = 0; c < Grid.SIZE; c++) {
                // Parcourt les colonnes

                Position p = new Position(r, c);
                // Crée une position courante

                if (enemyGrid.getCellState(p) == CellState.EMPTY) {
                    // Si la case n'a pas encore été tirée

                    return p;
                    // Retourne la première case libre trouvée
                }
            }
        }

        return null;
        // Aucun tir possible (grille pleine) → valeur de secours
    }

    private static void addIfValid(Grid grid, List<Position> list, int r, int c) {
        // Ajoute une position à la liste si elle est valide et encore libre

        if (r >= 0 && r < Grid.SIZE && c >= 0 && c < Grid.SIZE) {
            // Vérifie que la position est bien dans les limites de la grille

            Position p = new Position(r, c);
            // Crée la position correspondante

            if (grid.getCellState(p) == CellState.EMPTY) {
                // Vérifie que la case n'a pas encore été jouée

                list.add(p);
                // Ajoute la position à la liste des candidates
            }
        }
    }
}

