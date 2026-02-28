package player;


import ai.AIStrategy;
import grid.Position;
import ship.Ship;
import ship.ShipType;
import java.util.HashSet;
// Implémentation de Set pour stocker des positions sans doublons
import java.util.Random;
// Utilisé pour générer des placements aléatoires
import java.util.Set;
// Interface Set pour stocker les positions des navires
import grid.ShotResult;


public class AIPlayer extends Player {
// Joueur contrôlé par une intelligence artificielle

    private final AIStrategy strategy;
    // Stratégie utilisée par l'IA pour choisir ses tirs

    private final Random random = new Random();
    // Générateur aléatoire pour le placement des navires

    public AIPlayer(String name, AIStrategy strategy) {
        // Constructeur de l'IA

        super(name);
        // Appelle le constructeur de la classe Player

        this.strategy = strategy;
        // Associe la stratégie de tir à l'IA
    }

    @Override
    public void placeShips() {
        // Placement automatique des navires pour l'IA

        for (ShipType type : ShipType.values()) {
            // Parcourt tous les types de navires

            int count = getCount(type);
            // Nombre de navires à placer pour ce type

            for (int i = 0; i < count; i++) {
                // Place chaque navire un par un

                placeShipRandomly(type);
            }
        }
    }

    private int getCount(ShipType type) {
        // Retourne le nombre de navires à placer pour chaque type

        switch (type) {
            case BATTLESHIP: return 1;
            case CRUISER: return 2;
            case DESTROYER: return 3;
            case TORPEDO: return 4;
        }
        return 0;
        // Cas de sécurité (normalement jamais atteint)
    }

    private void placeShipRandomly(ShipType type) {
        // Place un navire de manière aléatoire sur la grille

        boolean placed = false;
        // Indique si le navire a été placé avec succès

        while (!placed) {
            // Réessaie tant que le placement échoue

            boolean horizontal = random.nextBoolean();
            // Choisit aléatoirement l'orientation du navire

            int row = random.nextInt(10);
            // Ligne de départ aléatoire

            int col = random.nextInt(10);
            // Colonne de départ aléatoire

            Set<Position> positions = new HashSet<>();
            // Ensemble des positions occupées par le navire

            for (int i = 0; i < type.size; i++) {
                // Crée toutes les positions du navire selon sa taille

                int r = row + (horizontal ? 0 : i);
                // Ligne calculée selon l'orientation

                int c = col + (horizontal ? i : 0);
                // Colonne calculée selon l'orientation

                positions.add(new Position(r, c));
                // Ajoute la position au Set
            }

            Ship ship = new Ship(type, positions);
            // Crée le navire avec son type et ses positions

            placed = grid.placeShip(ship);
            // Tente de placer le navire sur la grille
        }
    }

    @Override
    public Position chooseShot() {
        // Choisit la position de tir selon la stratégie de l'IA

        return strategy.chooseShot(shotsTaken);
        // Délègue le choix à la stratégie en passant les tirs déjà effectués
    }

    public void notifyShotResult(Position position, ShotResult result) {
        // Informe la stratégie du résultat du tir (utile pour les IA évoluées)

        if (strategy instanceof ai.HuntTargetStrategy) {
            // Vérifie si la stratégie utilisée est HuntTargetStrategy

            ai.HuntTargetStrategy ht = (ai.HuntTargetStrategy) strategy;
            // Conversion de la stratégie vers le type concret

            if (result == ShotResult.HIT) {
                // Si un navire est touché

                ht.notifyHit(position);
                // Informe la stratégie de la position touchée

            } else if (result == ShotResult.SUNK) {
                // Si un navire est coulé

                ht.notifySunk();
                // Réinitialise le mode ciblage
            }
        }
    }
}


