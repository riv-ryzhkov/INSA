package analyse;


import grid.Position;


public class ShotHistory {
// Classe qui mémorise l'historique des tirs sous forme de compteur par case

    private final int[][] counts = new int[10][10];
    // Tableau 2D représentant la grille
    // Chaque case contient le nombre de fois où elle a été ciblée

    public void recordShot(Position p) {
        // Enregistre un tir effectué à la position p

        counts[p.row][p.col]++;
        // Incrémente le compteur correspondant à la position tirée
    }

    public int getCount(Position p) {
        // Retourne le nombre de tirs effectués sur la position p

        return counts[p.row][p.col];
        // Accède directement à la valeur stockée dans le tableau
    }

    public int[][] getAllCounts() {
        // Permet d'obtenir l'ensemble de la grille des compteurs

        return counts;
        // Retourne le tableau 2D (attention : référence directe)
    }
}
