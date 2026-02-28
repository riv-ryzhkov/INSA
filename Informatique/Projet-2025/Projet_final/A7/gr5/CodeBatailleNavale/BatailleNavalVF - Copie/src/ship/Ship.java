package ship;


import grid.Position;
import java.util.HashSet;
// Implémentation de Set pour stocker des positions sans doublons
import java.util.Set;
// Interface Set utilisée pour les collections de positions

public class Ship {
// Classe représentant un navire de la bataille navale

    private final ShipType type;
    // Type du navire (battleship, cruiser, etc.)

    private final Set<Position> positions = new HashSet<>();
    // Ensemble des positions occupées par le navire

    private final Set<Position> hits = new HashSet<>();
    // Ensemble des positions du navire qui ont été touchées

    public Ship(ShipType type, Set<Position> positions) {
        // Constructeur du navire

        this.type = type;
        // Initialise le type du navire

        this.positions.addAll(positions);
        // Copie toutes les positions passées en paramètre
    }

    public boolean occupies(Position p) {
        // Vérifie si le navire occupe la position p

        return positions.contains(p);
        // Retourne true si la position fait partie du navire
    }

    public void hit(Position p) {
        // Enregistre un tir sur le navire

        if (positions.contains(p)) {
            // Vérifie que la position appartient bien au navire

            hits.add(p);
            // Ajoute la position à l'ensemble des impacts
        }
    }

    public boolean isSunk() {
        // Indique si le navire est coulé

        return hits.size() == positions.size();
        // Le navire est coulé lorsque toutes ses positions ont été touchées
    }

    public ShipType getType() {
        // Retourne le type du navire

        return type;
    }

    public Set<Position> getPositions() {
        // Retourne les positions occupées par le navire

        return positions;
    }
}

