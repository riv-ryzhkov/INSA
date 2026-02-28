package core;


import grid.Position;
import grid.ShotResult;
import player.Player;


public class Game {
// Classe qui gère le déroulement de la partie (tour par tour, changement de joueur, fin de partie)

    private Player currentPlayer;
    // Joueur dont c'est actuellement le tour

    private Player opponent;
    // Joueur adverse (celui qui subit le tir)

    public Game(Player player1, Player player2) {
        // Constructeur qui initialise la partie avec deux joueurs

        this.currentPlayer = player1;
        // Le premier joueur commence la partie

        this.opponent = player2;
        // Le second joueur est l'adversaire
    }

    public Player getCurrentPlayer() {
        // Retourne le joueur dont c'est le tour

        return currentPlayer;
    }

    public Player getOpponent() {
        // Retourne le joueur adverse

        return opponent;
    }

    /**
     * Joue un tour pour le joueur courant
     */
    public ShotResult playTurn(Position position) {
        // Exécute un tir du joueur courant sur l'adversaire

        ShotResult result = currentPlayer.shoot(opponent, position);
        // Le joueur courant tire sur l'adversaire à la position donnée

        // Si raté → on change de joueur
        if (result == ShotResult.MISS) {
            // Un tir raté fait perdre le tour

            swapPlayers();
            // Inverse le joueur courant et l'adversaire
        }

        return result;
        // Retourne le résultat du tir
    }

    private void swapPlayers() {
        // Échange le joueur courant et l'adversaire

        Player temp = currentPlayer;
        // Variable temporaire pour effectuer l'échange

        currentPlayer = opponent;
        // L'adversaire devient le joueur courant

        opponent = temp;
        // L'ancien joueur courant devient l'adversaire
    }

    /**
     * La partie est finie si un joueur a perdu tous ses navires
     */
    public boolean isGameOver() {
        // Vérifie si la partie est terminée

        return currentPlayer.hasLost() || opponent.hasLost();
        // La partie est finie si l'un des deux joueurs a perdu
    }

    /**
     * Retourne le gagnant (si la partie est finie)
     */
    public Player getWinner() {
        // Détermine le gagnant de la partie

        if (!isGameOver()) {
            // Si la partie n'est pas terminée

            return null;
            // Il n'y a pas encore de gagnant
        }

        return currentPlayer.hasLost() ? opponent : currentPlayer;
        // Si le joueur courant a perdu, le gagnant est l'adversaire, sinon c'est le joueur courant
    }
}
