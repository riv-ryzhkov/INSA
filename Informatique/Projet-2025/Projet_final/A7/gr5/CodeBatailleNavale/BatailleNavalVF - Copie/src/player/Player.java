package player;

import grid.Grid;
import grid.Position;
import grid.ShotResult;
import java.util.HashSet;
// Implémentation de Set pour stocker les tirs déjà effectués
import java.util.Set;
// Interface Set pour éviter les doublons de positions tirées
import analyse.ShotHistory;


public abstract class Player {
// Classe abstraite représentant un joueur générique (humain ou IA)

    protected final String name;
    // Nom du joueur

    protected final Grid grid;
    // Grille personnelle du joueur

    protected final Set<Position> shotsTaken = new HashSet<>();
    // Ensemble des positions déjà tirées par ce joueur

    public Player(String name) {
        // Constructeur du joueur

        this.name = name;
        // Initialise le nom du joueur

        this.grid = new Grid();
        // Crée une nouvelle grille vide pour le joueur
    }

    public String getName() {
        // Retourne le nom du joueur

        return name;
    }

    public Grid getGrid() {
        // Retourne la grille du joueur

        return grid;
    }

    public boolean hasLost() {
        // Indique si le joueur a perdu la partie

        return grid.allShipsSunk();
        // Le joueur a perdu si tous ses navires sont coulés
    }

    public ShotResult shoot(Player opponent, Position position) {
        // Gère un tir du joueur sur la grille adverse

        if (shotsTaken.contains(position)) {
            // Vérifie si le joueur a déjà tiré à cette position

            throw new IllegalStateException("Tir déjà effectué");
            // Empêche les tirs en double
        }

        shotsTaken.add(position);
        // Enregistre la position comme déjà tirée

        return opponent.grid.shoot(position);
        // Effectue le tir sur la grille de l'adversaire et retourne le résultat
    }

    /** Placement des navires (humain ou IA) */
    public abstract void placeShips();
    // Méthode à implémenter par les sous-classes

    /** Choix du prochain tir */
    public abstract Position chooseShot();
    // Méthode à implémenter pour choisir la prochaine cible

    protected final ShotHistory shotHistory = new ShotHistory();
    // Historique des tirs reçus par ce joueur

    public void recordIncomingShot(Position p) {
        // Enregistre un tir subi par le joueur (pour analyse/statistiques)

        shotHistory.recordShot(p);
        // Incrémente le compteur pour la position touchée
    }

    public ShotHistory getShotHistory() {
        // Retourne l'historique des tirs reçus

        return shotHistory;
    }
}

