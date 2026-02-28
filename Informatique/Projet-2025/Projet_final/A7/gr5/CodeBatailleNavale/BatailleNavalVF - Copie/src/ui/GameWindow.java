package ui;


import core.Game;
import grid.Position;
import grid.ShotResult;
import player.AIPlayer;
import player.Player;
import javax.swing.*;
// Composants Swing (JFrame, JLabel, JOptionPane, etc.)
import java.awt.*;
// Classes pour la mise en page et les styles (Layout, Font, etc.)

public class GameWindow extends JFrame {
// Fenêtre principale du jeu de bataille navale

    private final Game game;
    // Objet qui gère la logique de jeu (tours, tirs, fin de partie)

    private final Player player1;
    private final Player player2;
    private Player currentPlayer;
    // Joueurs de la partie et joueur courant

    private GridPanel playerGridPanel;
    private GridPanel enemyGridPanel;
    // Panneaux représentant la grille du joueur et celle de l’adversaire

    private JPanel leftPanel;
    private JPanel rightPanel;
    // Panneaux gauche et droit pour organiser l’affichage

    private JLabel infoLabel;
    private JLabel playerFleetLabel;
    private JLabel enemyFleetLabel;
    // Labels d’information (tour, flotte, etc.)

    /* ===================== CONSTRUCTEUR ===================== */

    public GameWindow(Player p1, Player p2) {
        // Initialise la fenêtre de jeu avec deux joueurs

        this.player1 = p1;
        this.player2 = p2;
        this.currentPlayer = player1;
        // Le joueur 1 commence la partie

        this.game = new Game(player1, player2);
        // Création de la logique de jeu

        setTitle("Bataille Navale");
        setSize(900, 500);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLayout(new BorderLayout());
        // Paramètres de base de la fenêtre

        setupUI();
        // Création de l’interface graphique

        refreshGrids();
        // Mise à jour initiale des grilles

        updateFleetLabels();
        // Mise à jour des labels de flotte

        // État initial
        disableGrid(playerGridPanel);
        // Le joueur ne peut pas cliquer sur sa propre grille

        enableGrid(enemyGridPanel);
        // La grille adverse est cliquable

        infoLabel.setText("Tour de " + currentPlayer.getName());
        // Message indiquant le joueur courant

        setVisible(true);
        // Affiche la fenêtre
    }

    /* ===================== UI ===================== */

    private void setupUI() {
        // Initialise et organise tous les composants graphiques

        infoLabel = new JLabel("", SwingConstants.CENTER);
        // Label d’information centré

        infoLabel.setFont(new Font("Arial", Font.BOLD, 16));
        // Police du texte

        add(infoLabel, BorderLayout.NORTH);
        // Place le label en haut de la fenêtre

        JPanel grids = new JPanel(new GridLayout(1, 2, 20, 0));
        // Panneau contenant les deux grilles côte à côte

        playerGridPanel = new GridPanel(player1.getGrid());
        enemyGridPanel = new GridPanel(player2.getGrid());
        // Création des panneaux de grilles

        leftPanel = new JPanel(new BorderLayout());
        rightPanel = new JPanel(new BorderLayout());
        // Panneaux contenant chaque grille + label

        playerFleetLabel = new JLabel("", SwingConstants.CENTER);
        enemyFleetLabel = new JLabel("", SwingConstants.CENTER);
        // Labels affichant les flottes

        leftPanel.add(playerFleetLabel, BorderLayout.NORTH);
        leftPanel.add(playerGridPanel, BorderLayout.CENTER);
        // Organisation du panneau gauche

        rightPanel.add(enemyFleetLabel, BorderLayout.NORTH);
        rightPanel.add(enemyGridPanel, BorderLayout.CENTER);
        // Organisation du panneau droit

        grids.add(leftPanel);
        grids.add(rightPanel);
        add(grids, BorderLayout.CENTER);
        // Ajout des grilles à la fenêtre

        attachEnemyGridListeners();
        // Ajout des listeners sur la grille ennemie
    }

    /* ===================== LISTENERS ===================== */

    private void attachEnemyGridListeners() {
        // Ajoute un listener sur chaque bouton de la grille ennemie

        for (int r = 0; r < 10; r++) {
            for (int c = 0; c < 10; c++) {
                enemyGridPanel.getButton(r, c).addActionListener(e -> {
                    CellButton btn = (CellButton) e.getSource();
                    handleShot(btn);
                    // Gère le tir lorsque l’utilisateur clique sur une case
                });
            }
        }
    }

    /* ===================== LOGIQUE DE JEU ===================== */

    private void handleShot(CellButton btn) {
        // Gère un tir effectué par le joueur humain

        if (game.isGameOver()) return;
        // Ignore l’action si la partie est terminée

        disableGrid(enemyGridPanel);
        // Désactive temporairement la grille pour éviter les doubles clics

        Position pos = btn.getPosition();
        // Récupère la position associée au bouton

        ShotResult result;

        try {
            result = game.playTurn(pos);
            // Joue le tour via la logique de jeu
        } catch (IllegalStateException e) {
            infoLabel.setText("Case déjà jouée");
            // Message d’erreur si la case a déjà été ciblée

            enableGrid(enemyGridPanel);
            return;
        }

        refreshGrids();
        // Met à jour l’affichage après le tir

        if (game.isGameOver()) {
            endGame();
            return;
        }

        // Touché → rejouer
        if (result == ShotResult.HIT || result == ShotResult.SUNK) {
            infoLabel.setText("Touché ! Rejouez");
            enableGrid(enemyGridPanel);
            return;
        }

        // Raté → changement de tour
        swapTurn();
    }

    /* ===================== GESTION DES TOURS ===================== */

    private void swapTurn() {
        // Change le tour de jeu

        // ===== MODE HUMAIN VS IA =====
        if (isHumanVsAI()) {
            infoLabel.setText("Tour de l'ordinateur...");
            disableGrid(enemyGridPanel);
            // Le joueur ne peut plus cliquer pendant le tour de l’IA

            SwingUtilities.invokeLater(() -> handleAITurn((AIPlayer) player2));
            // Lance le tour de l’IA
            return;
        }

        // ===== MODE HUMAIN VS HUMAIN =====
        currentPlayer = (currentPlayer == player1) ? player2 : player1;
        // Change le joueur courant

        updateGridsForCurrentPlayer();
        updateFleetLabels();
        // Met à jour l’interface pour le nouveau joueur

        infoLabel.setText("Tour de " + currentPlayer.getName());
        enableGrid(enemyGridPanel);
    }

    private void handleAITurn(AIPlayer ai) {
        // Gère le tour de l’IA

        while (true) {
            Position shot = ai.chooseShot();
            // L’IA choisit une position de tir

            ShotResult result;

            try {
                result = game.playTurn(shot);
                // Joue le tir
            } catch (IllegalStateException e) {
                continue;
                // Si tir invalide, l’IA réessaie
            }

            refreshGrids();

            if (game.isGameOver()) {
                endGame();
                return;
            }

            if (result == ShotResult.MISS) {
                break;
                // L’IA s’arrête si elle rate
            }
        }

        // Retour au joueur humain (sans changer l'écran)
        infoLabel.setText("Tour de " + player1.getName());
        enableGrid(enemyGridPanel);
    }

    /* ===================== MISE À JOUR UI ===================== */

    private void updateGridsForCurrentPlayer() {
        // Met à jour les grilles selon le joueur courant (H vs H)

        if (isHumanVsAI()) return;
        // Pas de changement d’écran en mode IA

        playerGridPanel.setGrid(currentPlayer.getGrid());
        enemyGridPanel.setGrid(getOpponent().getGrid());
        refreshGrids();
    }

    private void updateFleetLabels() {
        // Met à jour les labels des flottes

        if (isHumanVsAI()) {
            playerFleetLabel.setText("Flotte de " + player1.getName());
            enemyFleetLabel.setText("Flotte de l'ordinateur");
        } else {
            playerFleetLabel.setText("Flotte de " + currentPlayer.getName());
            enemyFleetLabel.setText("Flotte de " + getOpponent().getName());
        }
    }

    private void refreshGrids() {
        // Rafraîchit l’affichage des grilles

        if (isHumanVsAI()) {
            playerGridPanel.refresh(player1.getGrid(), false);
            enemyGridPanel.refresh(player2.getGrid(), true);
        } else {
            playerGridPanel.refresh(currentPlayer.getGrid(), false);
            enemyGridPanel.refresh(getOpponent().getGrid(), true);
        }
    }

    private Player getOpponent() {
        // Retourne l’adversaire du joueur courant

        return (currentPlayer == player1) ? player2 : player1;
    }

    private boolean isHumanVsAI() {
        // Indique si la partie est en mode humain contre IA

        return player2 instanceof AIPlayer;
    }

    /* ===================== FIN DE PARTIE ===================== */

    private void endGame() {
        // Gère la fin de la partie

        disableGrid(enemyGridPanel);
        // Désactive la grille

        Player winner = game.getWinner();
        // Récupère le gagnant

        int choice = JOptionPane.showOptionDialog(
                this,
                "Victoire de " + winner.getName() + " 🎉\nQue voulez-vous faire ?",
                "Fin de partie",
                JOptionPane.YES_NO_OPTION,
                JOptionPane.INFORMATION_MESSAGE,
                null,
                new String[]{"Rejouer", "Quitter"},
                "Rejouer"
        );
        // Fenêtre de choix après la victoire

        if (choice == JOptionPane.YES_OPTION) {
            dispose();
            new MainMenu();
            // Relance le menu principal
        } else {
            System.exit(0);
            // Quitte l’application
        }
    }

    /* ===================== UTILITAIRES ===================== */

    private void disableGrid(GridPanel panel) {
        // Désactive tous les boutons d’une grille

        for (int r = 0; r < 10; r++) {
            for (int c = 0; c < 10; c++) {
                panel.getButton(r, c).setEnabled(false);
            }
        }
    }

    private void enableGrid(GridPanel panel) {
        // Active tous les boutons d’une grille

        for (int r = 0; r < 10; r++) {
            for (int c = 0; c < 10; c++) {
                panel.getButton(r, c).setEnabled(true);
            }
        }
    }
}





