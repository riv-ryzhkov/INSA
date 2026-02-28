package ui;


import grid.Position;
import javax.swing.*;
// Composants Swing (JButton, etc.)
import java.awt.*;
// Classes graphiques (Dimension, Color, etc.)

public class CellButton extends JButton {
// Bouton graphique représentant une case de la grille

    private final Position position;
    // Position associée à ce bouton dans la grille

    public CellButton(Position position) {
        // Constructeur du bouton de cellule

        this.position = position;
        // Associe la position logique au bouton

        setPreferredSize(new Dimension(40, 40));
        // Définit la taille du bouton (case carrée)

        setFocusPainted(false);
        // Désactive l'effet visuel du focus

        setBackground(new Color(180, 220, 255)); // eau
        // Couleur par défaut représentant l'eau
    }

    public Position getPosition() {
        // Retourne la position associée au bouton

        return position;
    }

    public void setMiss() {
        // Met à jour l'apparence du bouton pour un tir raté

        setBackground(new Color(90, 150, 255));
        // Couleur plus foncée pour représenter l'eau touchée

        setText("•");
        // Symbole pour indiquer un tir raté

        setEnabled(false);
        // Désactive le bouton pour empêcher de re-tirer
    }

    public void setHit() {
        // Met à jour l'apparence du bouton pour un tir réussi

        setBackground(new Color(220, 60, 60));
        // Couleur rouge pour représenter un navire touché

        setText("X");
        // Symbole indiquant un impact

        setEnabled(false);
        // Désactive le bouton après le tir
    }

}


