/**
 * Simple conteneur pour représenter un emplacement sur la grille (ligne, colonne).
 * plutôt que trimballer un couple x, y tout le long
 */
public class Coordonnee {
    private int x; // Représente la ligneo
    private int y; // Représente la colonne

    public Coordonnee(int x, int y) {
        this.x = x;
        this.y = y;
    }

    // Getters pour accéder aux valeurs
    public int getX() { return x; }
    public int getY() { return y; }

    /**
     * Utile pour afficher les coordonnées dans la console (ex: "Tir en (4,5)")
     */
    @Override
    public String toString() {
        return "(" + x + "," + y + ")";
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;
        Coordonnee other = (Coordonnee) obj;
        return x == other.x && y == other.y;
    }
}
