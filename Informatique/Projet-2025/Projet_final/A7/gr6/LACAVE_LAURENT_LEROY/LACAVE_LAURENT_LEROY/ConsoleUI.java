// ConsoleUI.java
// Fonctions d'affichage des grilles dans la console.
// Affiche colonnes A-J, lignes 1-10 ; permet de voir la grille du joueur (avec navires) et
// la grille adverse (seulement hits/misses).

public class ConsoleUI {

    // affiche une grille avec coordonnées (pour placement : on montre les navires)
    public static void printBoardWithCoords(Board b) {
        System.out.println("   A B C D E F G H I J");
        for (int r = 0; r < Board.SIZE; r++) {
            StringBuilder line = new StringBuilder();
            if (r < 9) line.append(" "); // espacement pour aligner 1..9 et 10
            line.append((r+1) + " ");
            for (int c = 0; c < Board.SIZE; c++) {
                Cell cell = b.getCell(r, c);
                if (cell.hasShip()) {
                    if (cell.getState() == Cell.State.HIT) line.append("X ");
                    else line.append("O "); // O pour navire (non touché)
                } else {
                    if (cell.getState() == Cell.State.MISS) line.append("~ ");
                    else line.append(". ");
                }
            }
            System.out.println(line.toString());
        }
    }

    // affiche la grille telle que vue pendant le tir : on voit les hits/misses de l'adversaire
    // et notre propre grille côte à côte pour contexte.
    public static void printBothBoards(Board own, Board opp, String playerName) {
        System.out.println("\nGrilles pour " + playerName + " :");
        System.out.println("Votre grille (O=navire, X=touché)                 Grille adversaire (X=touché, ~=à l'eau)");
        System.out.println("   A B C D E F G H I J         A B C D E F G H I J");
        for (int r = 0; r < Board.SIZE; r++) {
            StringBuilder left = new StringBuilder();
            StringBuilder right = new StringBuilder();
            if (r < 9) {
                left.append(" ");
                right.append(" ");
            }
            left.append((r+1) + " ");
            right.append((r+1) + " ");
            for (int c = 0; c < Board.SIZE; c++) {
                Cell lc = own.getCell(r, c);
                // gauche : notre grille
                if (lc.hasShip()) {
                    if (lc.getState() == Cell.State.HIT) left.append("X ");
                    else left.append("O ");
                } else {
                    if (lc.getState() == Cell.State.MISS) left.append("~ ");
                    else left.append(". ");
                }
                // droite : vue de l'adversaire (seulement HIT/MISS/UNKNOWN)
                Cell.State st = opp.getCellStateForOpponentView(r, c);
                if (st == Cell.State.HIT) right.append("X ");
                else if (st == Cell.State.MISS) right.append("~ ");
                else right.append(". ");
            }
            System.out.println(left.toString() + "     " + right.toString());
        }
    }

    // affiche une carte de probabilités simple (entiers) en console
 public static void printProbabilityMap(int[][] map) {
    System.out.println("   A B C D E F G H I J");
    for (int r = 0; r < Board.SIZE; r++) {
        StringBuilder line = new StringBuilder();
        if (r < 9) line.append(" "); // Alignement
        line.append((r + 1) + " ");
        
        for (int c = 0; c < Board.SIZE; c++) {
            int v = map[r][c];
            
            if (v == -1) {
                line.append("X "); // Case déjà touchée
            } else if (v == -2) {
                line.append(". "); // Case ratée (eau)
            } else if (v == 0) {
                line.append(". "); // Impossible (un MISS bloque le bateau)
            } else if (v >= 100) {
                line.append("! "); // PRIORITÉ MAXIMALE (bateau touché à côté)
            } else if (v > 20) {
                line.append("* "); // Zone très probable
            } else {
                line.append("? "); // Zone de recherche normale
            }
        }
        System.out.println(line.toString());
    }
}

    // affiche le plateau complet (utilisé à la fin pour montrer le plateau vaincu)
    public static void printFullBoard(Board b) {
        System.out.println("Plateau complet de l'adversaire :");
        printBoardWithCoords(b);
    }
}
