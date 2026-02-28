package ui;


import grid.CellState;
import grid.Grid;
import grid.Position;
import javax.swing.*;
// Composants Swing (JPanel, etc.)
import java.awt.*;
// Classes graphiques (GridLayout, Color, etc.)

public class GridPanel extends JPanel {
// Panneau graphique représentant une grille de bataille navale

    private final CellButton[][] buttons = new CellButton[10][10];
    // Tableau 2D de boutons correspondant aux cases de la grille

    private Grid grid;
    // Grille logique associée à ce panneau (stockée mais peu utilisée ici)

    public GridPanel(Grid grid) {
        // Constructeur du panneau de grille

        setLayout(new GridLayout(10, 10));
        // Organisation en grille 10x10

        for (int r = 0; r < 10; r++) {
            // Parcourt les lignes

            for (int c = 0; c < 10; c++) {
                // Parcourt les colonnes

                Position pos = new Position(r, c);
                // Crée la position logique associée au bouton

                CellButton btn = new CellButton(pos);
                // Crée le bouton graphique de la case

                buttons[r][c] = btn;
                // Stocke le bouton dans le tableau

                add(btn);
                // Ajoute le bouton au panneau
            }
        }
    }

    public void refresh(Grid grid, boolean hideShips) {
        // Met à jour l'affichage des boutons selon l'état de la grille

        for (int r = 0; r < 10; r++) {
            for (int c = 0; c < 10; c++) {

                Position p = new Position(r, c);
                // Position correspondant à la case courante

                CellState state = grid.getCellState(p);
                // Récupère l'état logique de la case

                CellButton btn = buttons[r][c];
                // Bouton graphique associé à la case

                switch (state) {
                    case EMPTY:
                        btn.setBackground(Color.CYAN);
                        // Case vide → couleur eau

                        btn.setText("");
                        // Aucun symbole affiché
                        break;

                    case SHIP:
                        btn.setBackground(hideShips ? Color.CYAN : Color.GRAY);
                        // Navire visible ou caché selon le contexte
                        break;

                    case HIT:
                        btn.setHit();
                        // Affichage d'un tir réussi
                        break;

                    case MISS:
                        btn.setMiss();
                        // Affichage d'un tir raté
                        break;
                }
            }
        }
    }

    public CellButton getButton(int r, int c) {
        // Retourne le bouton correspondant à une position donnée

        return buttons[r][c];
    }

    public void setGrid(grid.Grid newGrid) {
        // Permet de changer la grille associée au panneau (ex : changement de joueur)

        this.grid = newGrid;
    }

}


