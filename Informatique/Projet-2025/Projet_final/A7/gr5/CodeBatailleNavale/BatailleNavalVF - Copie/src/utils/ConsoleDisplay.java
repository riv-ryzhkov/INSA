package utils;
// Package regroupant les utilitaires pour l'affichage console

import grid.CellState;
import grid.Grid;
import grid.Position;
public class ConsoleDisplay {
// Classe pour afficher la grille dans la console

    public static void printGrid(Grid grid, boolean hideShips) {
        // Affiche la grille en mode texte dans la console

        System.out.print("  ");
        // Décalage pour aligner les numéros de colonnes

        for (int c = 0; c < Grid.SIZE; c++) {
            // Affiche les indices de colonnes

            System.out.print(c + " ");
        }
        System.out.println();
        // Retour à la ligne après l'en-tête

        for (int r = 0; r < Grid.SIZE; r++) {

            System.out.print(r + " ");
            // Affiche l'indice de ligne

            for (int c = 0; c < Grid.SIZE; c++) {

                CellState state = grid.getCellState(new Position(r, c));
                // Récupère l'état logique de la case

                char symbol = cellToChar(state, hideShips);
                // Convertit l'état en symbole affichable

                System.out.print(symbol + " ");
                // Affiche le symbole correspondant
            }
            System.out.println();
            // Retour à la ligne après chaque ligne de la grille
        }
    }

    private static char cellToChar(CellState state, boolean hideShips) {
        // Convertit l'état d'une case en caractère pour l'affichage console

        switch (state) {
            case EMPTY: return '.';

            case SHIP:  return hideShips ? '.' : 'S';
            // Navire visible ou caché selon le contexte

            case HIT:   return 'X';

            case MISS:  return 'o';

            default:    return '?';
            // Cas de sécurité
        }
    }
}

