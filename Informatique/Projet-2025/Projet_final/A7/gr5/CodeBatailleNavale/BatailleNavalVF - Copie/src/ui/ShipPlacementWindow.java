package ui;


import player.AIPlayer;
import player.Player;
import ship.ShipType;
import javax.swing.*;
// Composants Swing (JFrame, JButton, JLabel, etc.)

import java.awt.*;
// Gestion de la mise en page et des composants graphiques

import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
// Gestion des événements souris (survol)

public class ShipPlacementWindow extends JFrame {
// Fenêtre dédiée au placement des navires avant le début de la partie

    private final Player player1;
    private final Player player2;
    // Les deux joueurs de la partie

    private Player currentPlayer;
    // Joueur actuellement en train de placer ses navires

    private int currentPlayerIndex = 1;
    // Indique quel joueur est en train de jouer (1 ou 2)

    private PlacementGridPanel gridPanel;
    // Grille graphique utilisée pour placer les navires

    private JLabel info;
    // Label informatif (instructions, joueur courant, etc.)

    private JButton validate;

    private int shipIndex = 0;
    // Indice du navire en cours de placement

    private boolean horizontal = true;

    private static final ShipType[] ORDER = {
            ShipType.BATTLESHIP,
            ShipType.CRUISER, ShipType.CRUISER,
            ShipType.DESTROYER, ShipType.DESTROYER, ShipType.DESTROYER,
            ShipType.TORPEDO, ShipType.TORPEDO, ShipType.TORPEDO, ShipType.TORPEDO
    };
    // Ordre exact et nombre de navires à placer

    /* ===================== CONSTRUCTEUR ===================== */

    public ShipPlacementWindow(Player p1, Player p2) {
        // Initialise la fenêtre de placement avec deux joueurs

        this.player1 = p1;
        this.player2 = p2;

        currentPlayer = player1;
        // Le joueur 1 commence le placement

        gridPanel = new PlacementGridPanel(currentPlayer.getGrid());
        // Grille de placement associée au joueur courant

        setupUI();
        // Initialisation de l’interface graphique
    }

    /* ===================== UI ===================== */

    private void setupUI() {
        // Configure l’interface graphique de la fenêtre

        setTitle("Placement des bateaux");
        setSize(500, 550);
        setLayout(new BorderLayout());
        setDefaultCloseOperation(EXIT_ON_CLOSE);

        info = new JLabel(
                "Placement des bateaux — " + currentPlayer.getName(),
                SwingConstants.CENTER
        );


        add(info, BorderLayout.NORTH);

        add(gridPanel, BorderLayout.CENTER);
        // Ajoute la grille au centre de la fenêtre

        JButton rotate = new JButton("Rotation");

        rotate.addActionListener(e -> horizontal = !horizontal);
        // Inverse l’orientation à chaque clic

        validate = new JButton("Valider");


        validate.setEnabled(false);
        // Désactivé tant que tous les navires ne sont pas placés

        validate.addActionListener(e -> handleValidate());
        // Gère la validation du placement

        JPanel controls = new JPanel();
        // Panneau contenant les boutons

        controls.add(rotate);
        controls.add(validate);
        add(controls, BorderLayout.SOUTH);

        attachGridListeners();
        // Ajoute les interactions souris sur la grille

        setVisible(true);
        // Affiche la fenêtre
    }

    /* ===================== GRILLE ===================== */

    private void attachGridListeners() {
        // Ajoute les listeners aux boutons de la grille

        for (Component c : gridPanel.getComponents()) {
            if (c instanceof CellButton btn) {

                // SURVOL : aperçu vert / rouge
                btn.addMouseListener(new MouseAdapter() {
                    @Override
                    public void mouseEntered(MouseEvent e) {
                        if (shipIndex >= ORDER.length) return;
                        // Ignore si tous les navires sont déjà placés

                        gridPanel.previewShip(
                                btn.getPosition(),
                                ORDER[shipIndex],
                                horizontal
                        );
                        // Affiche un aperçu du navire à placer
                    }

                    @Override
                    public void mouseExited(MouseEvent e) {
                        gridPanel.refreshPlacedShips();
                        // Restaure l’affichage réel de la grille
                    }
                });

                // CLIC : placement réel
                btn.addActionListener(e -> {
                    if (shipIndex >= ORDER.length) return;
                    // Sécurité si tous les navires sont déjà placés

                    boolean placed = gridPanel.tryPlaceShip(
                            btn.getPosition(),
                            ORDER[shipIndex],
                            horizontal
                    );
                    // Tente de placer réellement le navire

                    if (placed) {
                        shipIndex++;
                        // Passe au navire suivant

                        gridPanel.refreshPlacedShips();
                        // Met à jour l’affichage

                        if (shipIndex >= ORDER.length) {
                            info.setText("Placement terminé — cliquez sur Valider");
                            validate.setEnabled(true);
                            disablePlacement();
                            // Tous les navires sont placés
                        } else {
                            info.setText("Placement des bateaux — " + currentPlayer.getName());
                        }
                    }
                });
            }
        }
    }

    /* ===================== VALIDATION ===================== */

    private void handleValidate() {
        // Gère le clic sur le bouton "Valider"

        if (currentPlayerIndex == 1) {
            // ----- Passage au joueur 2 -----

            currentPlayerIndex = 2;
            currentPlayer = player2;

            JOptionPane.showMessageDialog(
                    this,
                    "Passe le PC à " + currentPlayer.getName(),
                    "Changement de joueur",
                    JOptionPane.INFORMATION_MESSAGE
            );
            // Message demandant de passer l’ordinateur au joueur suivant

            // Si IA → placement auto puis jeu
            if (currentPlayer instanceof AIPlayer ai) {
                ai.placeShips();
                startGame();
                return;
            }

            // Humain → reset placement dans la même fenêtre
            gridPanel.setGrid(currentPlayer.getGrid());
            shipIndex = 0;

            validate.setEnabled(false);
            enablePlacement();

            info.setText("Placement des bateaux — " + currentPlayer.getName());

        } else {

            startGame();
        }
    }

    /* ===================== OUTILS ===================== */

    private void disablePlacement() {
        // Désactive tous les boutons de la grille

        for (Component c : gridPanel.getComponents()) {
            c.setEnabled(false);
        }
    }

    private void enablePlacement() {
        // Réactive tous les boutons de la grille

        for (Component c : gridPanel.getComponents()) {
            c.setEnabled(true);
        }
    }

    private void startGame() {
        // Lance la fenêtre de jeu principale

        dispose();
        // Ferme la fenêtre de placement

        new GameWindow(player1, player2);

    }
}
