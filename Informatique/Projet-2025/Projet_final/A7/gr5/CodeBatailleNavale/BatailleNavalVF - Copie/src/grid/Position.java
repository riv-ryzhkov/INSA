package grid;


public class Position {
// Classe représentant une position (ligne, colonne) sur la grille

    public final int row;
    // Numéro de ligne (coordonnée verticale)

    public final int col;
    // Numéro de colonne (coordonnée horizontale)

    public Position(int row, int col) {
        // Constructeur : crée une position avec une ligne et une colonne

        this.row = row;
        // Initialise la ligne

        this.col = col;
        // Initialise la colonne
    }

    public boolean isValid() {
        // Vérifie si la position est dans les limites de la grille

        return row >= 0 && row < 10 && col >= 0 && col < 10;
        // La position est valide si elle est comprise entre 0 et 9
    }

    @Override
    public boolean equals(Object o) {
        // Redéfinition de equals pour comparer deux positions

        if (!(o instanceof Position)) return false;
        // Si l'objet n'est pas une Position, elles ne sont pas égales

        Position p = (Position) o;
        // Conversion de l'objet en Position

        return row == p.row && col == p.col;
        // Deux positions sont égales si leurs coordonnées sont identiques
    }

    @Override
    public int hashCode() {
        // Redéfinition de hashCode pour être cohérent avec equals
        // Indispensable pour l'utilisation dans des Set ou Map

        return row * 31 + col;
        // Calcul simple du hash à partir des coordonnées
    }

}


