package ui;


import grid.CellState;
import grid.Grid;
import grid.Position;
import ship.Ship;
import ship.ShipType;
import javax.swing.*;
// Composants Swing (JPanel, etc.)
import java.awt.*;
// Classes graphiques (GridLayout, Color, etc.)
import java.util.HashSet;
// Implémentation de Set pour stocker les positions sans doublons
import java.util.Set;
// Interface Set pour regrouper les positions d’un navire


public class PlacementGridPanel extends JPanel {
// Panneau graphique utilisé pour le placement des navires

    private final CellButton[][] buttons = new CellButton[10][10];


    private Grid grid;


    public PlacementGridPanel(Grid grid) {
        // Constructeur du panneau de placement

        this.grid = grid;
        // Associe la grille logique au panneau

        setLayout(new GridLayout(10, 10));


        for (int r = 0; r < 10; r++) {

            for (int c = 0; c < 10; c++) {


                Position pos = new Position(r, c);
                // Crée la position associée à la case

                CellButton btn = new CellButton(pos);
                // Crée le bouton graphique de la case

                buttons[r][c] = btn;
                // Stocke le bouton dans le tableau

                add(btn);
                // Ajoute le bouton au panneau
            }
        }
    }

    public boolean tryPlaceShip(Position start, ShipType type, boolean horizontal) {
        // Tente de placer un navire à partir d’une position donnée

        Set<Position> positions = new HashSet<>();
        // Ensemble des positions occupées par le navire

        for (int i = 0; i < type.size; i++) {
            // Calcule toutes les positions du navire selon sa taille

            int r = start.row + (horizontal ? 0 : i);
            // Ligne calculée selon l’orientation

            int c = start.col + (horizontal ? i : 0);
            // Colonne calculée selon l’orientation

            positions.add(new Position(r, c));
            // Ajoute la position calculée
        }

        Ship ship = new Ship(type, positions);
        // Crée le navire avec son type et ses positions

        return grid.placeShip(ship);
        // Tente de placer le navire sur la grille logique
    }

    public void refresh() {


        for (int r = 0; r < 10; r++) {
            for (int c = 0; c < 10; c++) {
                buttons[r][c].setBackground(Color.CYAN);
                // Couleur eau par défaut
            }
        }
    }

    public void previewShip(Position start, ShipType type, boolean horizontal) {
        // Affiche un aperçu du placement d’un navire

        refreshPlacedShips();

        for (int i = 0; i < type.size; i++) {
            // Parcourt chaque case du navire

            int r = start.row + (horizontal ? 0 : i);
            int c = start.col + (horizontal ? i : 0);

            if (r < 0 || r >= 10 || c < 0 || c >= 10) {
                // Ignore les cases hors grille
                continue;
            }

            Position p = new Position(r, c);
            // Position testée

            if (grid.getCellState(p) == CellState.SHIP) {
                buttons[r][c].setBackground(Color.RED);
                // Rouge → collision avec un navire existant
            } else {
                buttons[r][c].setBackground(new Color(120, 220, 120));
                // Vert → aperçu valide
            }
        }
    }

    public void clearPreview() {
        // Supprime l’aperçu et remet la couleur par défaut

        for (int r = 0; r < 10; r++) {
            for (int c = 0; c < 10; c++) {
                buttons[r][c].setBackground(new Color(180, 220, 255));
                // Couleur eau claire
            }
        }
    }

    public void refreshPlacedShips() {
        // Met à jour l’affichage des navires réellement placés

        for (int r = 0; r < 10; r++) {
            for (int c = 0; c < 10; c++) {

                Position p = new Position(r, c);
                // Position courante

                if (grid.getCellState(p) == CellState.SHIP) {
                    buttons[r][c].setBackground(new Color(100, 100, 100));
                    // Gris → navire déjà placé
                } else {
                    buttons[r][c].setBackground(new Color(180, 220, 255));
                    // Eau
                }
            }
        }
    }

    public void setGrid(Grid newGrid) {
        // Change la grille logique associée au panneau

        this.grid = newGrid;
        // Met à jour la référence

        refreshPlacedShips();
        // Rafraîchit l’affichage
    }
}

