// Ship.java
// Représente un navire avec sa taille, ses coordonnées et les hits reçus.

import java.util.ArrayList;
import java.util.List;

public class Ship {
    private int size;                // taille du navire
    private List<int[]> coords;      // coordonnées occupées par le navire
    private List<boolean[]> hits;    // marqueurs de touches (on garde simple en comparant coords)

    public Ship(int size) {
        this.size = size;
        this.coords = new ArrayList<>();
    }

    public int getSize() { return size; }

    public void setCoordinates(List<int[]> coords) {
        this.coords = coords;
        // initialise l'état des hits
        this.hits = new ArrayList<>();
        for (int i = 0; i < coords.size(); i++) {
            this.hits.add(new boolean[]{false}); // simple enveloppe bool
        }
    }

    // enregistre un hit à une coord (si elle appartient au navire)
    public void registerHit(int row, int col) {
        for (int i = 0; i < coords.size(); i++) {
            int[] p = coords.get(i);
            if (p[0] == row && p[1] == col) {
                hits.get(i)[0] = true;
                return;
            }
        }
    }

    // vérifie si le navire est coulé
    public boolean isSunk() {
        for (boolean[] b : hits) {
            if (!b[0]) return false;
        }
        return true;
    }

    // vérifie si une coord appartient au navire
    public boolean containsCoordinate(int r, int c) {
        for (int[] p : coords) {
            if (p[0] == r && p[1] == c) return true;
        }
        return false;
    }
}
