// Heatmap.java
// Génère une carte de probabilité logique pour aider à choisir les tirs.
// Plus le chiffre est haut, plus la probabilité de trouver un bateau est élevée.

public class Heatmap {


     //~ @param board Le plateau de l'adversaire (vu par le joueur actuel)
     //~ @return Une matrice d'entiers représentant les scores de probabilité
    public static int[][] computeProbabilityMap(Board board) {
        int n = Board.SIZE;
        int[][] map = new int[n][n];

        // 1. Définir la flotte restante (on ne calcule que pour les bateaux non coulés)
        int[] fleet = {4, 3, 3, 2, 2, 2, 1, 1, 1, 1};
        boolean[] used = new boolean[fleet.length];
        
        for (Ship s : board.getShips()) {
            if (s.isSunk()) {
                for (int i = 0; i < fleet.length; i++) {
                    if (!used[i] && fleet[i] == s.getSize()) {
                        used[i] = true;
                        break;
                    }
                }
            }
        }

        // 2. Parcourir chaque navire encore en jeu pour tester tous les placements
        for (int i = 0; i < fleet.length; i++) {
            if (used[i]) continue;
            int size = fleet[i];

            for (int r = 0; r < n; r++) {
                for (int c = 0; c < n; c++) {
                    // Test placement Horizontal
                    addWeightIfPossible(board, map, r, c, size, true);
                    // Test placement Vertical
                    addWeightIfPossible(board, map, r, c, size, false);
                }
            }
        }

        // 3. Post-traitement : Marquer les cases déjà tirées pour l'affichage
        // On utilise des valeurs négatives pour que ConsoleUI sache quoi afficher
        for (int r = 0; r < n; r++) {
            for (int c = 0; c < n; c++) {
                Cell.State st = board.getCellStateForOpponentView(r, c);
                if (st == Cell.State.HIT) {
                    map[r][c] = -1; // Case déjà touchée
                } else if (st == Cell.State.MISS) {
                    map[r][c] = -2; // Case à l'eau
                }
            }
        }
        return map;
    }

 //~ Vérifie si un navire d'une certaine taille peut être placé à (r, c).
//~ Si oui, ajoute du poids aux cases concernées dans la map.
private static void addWeightIfPossible(Board board, int[][] map, int r, int c, int size, boolean horizontal) {
    int endRow = r + (horizontal ? 0 : size - 1);
    int endCol = c + (horizontal ? size - 1 : 0);

    if (!Board.inBounds(endRow, endCol)) return;

    int hitsInPath = 0;
    
    for (int i = 0; i < size; i++) {
        int currR = r + (horizontal ? 0 : i);
        int currC = c + (horizontal ? i : 0);
        
        Cell.State viewState = board.getCellStateForOpponentView(currR, currC);

        // 1. Si on croise un MISS ou un HIT déjà coulé, c'est impossible
        if (viewState == Cell.State.MISS) return;
        if (viewState == Cell.State.HIT && board.wasShipSunkAt(currR, currC)) return;

        // 2. RÈGLE DU SANS CONTACT : 
        // Si la case actuelle (UNKNOWN) touche un bateau déjà COULÉ, le placement est invalide
        if (viewState == Cell.State.UNKNOWN) {
            if (isAdjacentToSunkShip(board, currR, currC)) {
                return; // On ne peut pas placer de bateau ici
            }
        }

        if (viewState == Cell.State.HIT) hitsInPath++;
    }

    // Si on arrive ici, le placement est valide : on ajoute le poids
    int weight = 1 + (hitsInPath * 100); 
    for (int i = 0; i < size; i++) {
        int currR = r + (horizontal ? 0 : i);
        int currC = c + (horizontal ? i : 0);
        if (board.getCellStateForOpponentView(currR, currC) == Cell.State.UNKNOWN) {
            map[currR][currC] += weight;
        }
    }
}

 //~ Méthode utilitaire pour vérifier si une case touche un navire déjà coulé
private static boolean isAdjacentToSunkShip(Board board, int r, int c) {
    for (int dr = -1; dr <= 1; dr++) {
        for (int dc = -1; dc <= 1; dc++) {
            int nr = r + dr;
            int nc = c + dc;
            if (Board.inBounds(nr, nc)) {
                // Si le voisin est un HIT et qu'il est coulé
                if (board.getCellStateForOpponentView(nr, nc) == Cell.State.HIT 
                    && board.wasShipSunkAt(nr, nc)) {
                    return true;
                }
            }
        }
    }
    return false;
}
}
