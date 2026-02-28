package analyse;


public class HeatMap {
// Classe utilitaire permettant d'afficher une "carte de chaleur" des tirs

    public static void print(int[][] data) {
        // Méthode statique : elle peut être appelée sans créer d'objet HeatMap
        // Le paramètre data représente une grille 2D contenant le nombre de tirs par case

        System.out.println("\nHeatmap des tirs adverses :");
        // Affiche un titre pour rendre la sortie plus lisible

        System.out.print("  ");
        // Espace pour aligner l'en-tête des colonnes avec les lignes

        for (int c = 0; c < 10; c++) {
            // Parcourt les indices de colonnes (0 à 9)

            System.out.print(c + " ");
            // Affiche le numéro de la colonne
        }
        System.out.println();
        // Passe à la ligne après l'en-tête

        for (int r = 0; r < 10; r++) {
            // Parcourt les lignes de la grille

            System.out.print(r + " ");
            // Affiche le numéro de la ligne à gauche

            for (int c = 0; c < 10; c++) {
                // Parcourt les colonnes de la ligne courante

                System.out.print(data[r][c] + " ");
                // Affiche la valeur stockée pour la case (r, c)
            }
            System.out.println();
            // Passe à la ligne après chaque ligne de la heatmap
        }
    }
}

