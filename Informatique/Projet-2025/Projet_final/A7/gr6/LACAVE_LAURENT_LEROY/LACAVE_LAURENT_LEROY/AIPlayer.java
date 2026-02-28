// AIPlayer.java
// IA améliorée : hunt / target / destroy
// - détecte l’orientation après deux touches
// - ne tire plus au hasard quand un navire est identifié

import java.util.ArrayList;
import java.util.List;
import java.util.Random;

public class AIPlayer extends Player {

    private Random rand = new Random();

    // Cases jamais tirées
    private List<int[]> availableShots = new ArrayList<>();

    // Cases candidates autour d’un HIT
    private List<int[]> targetQueue = new ArrayList<>();

    // Mémorise les hits du navire en cours
    private List<int[]> currentHits = new ArrayList<>();

    // Orientation détectée
    private enum Orientation { UNKNOWN, HORIZONTAL, VERTICAL }
    private Orientation orientation = Orientation.UNKNOWN;

    public AIPlayer(String name, int level) {
        super(name);

        // Remplir toutes les cases disponibles
        for (int r = 0; r < Board.SIZE; r++) {
            for (int c = 0; c < Board.SIZE; c++) {
                availableShots.add(new int[]{r, c});
            }
        }
    }

    @Override
    public void placeAllShips() {
        int[] sizes = {4,3,3,2,2,2,1,1,1,1};

        for (int size : sizes) {
            boolean placed = false;

            while (!placed) {
                int r = rand.nextInt(Board.SIZE);
                int c = rand.nextInt(Board.SIZE);
                boolean h = rand.nextBoolean();
                placed = board.placeShip(new Ship(size), r, c, h);
            }
        }
    }

    @Override
    public boolean playTurn(Player opponent) {
		int[][] heatmap = Heatmap.computeProbabilityMap(opponent.getBoard());
printHeatmap(heatmap);

        int[] shot;

        if (!targetQueue.isEmpty()) {
            // Phase TARGET / DESTROY
            shot = targetQueue.remove(0);
        } else {
            // Phase HUNT (damier simple)
            shot = chooseHuntShot();
        }

        int r = shot[0];
        int c = shot[1];

        removeAvailable(r, c);

        System.out.println(name + " tire en " + Utils.coordToString(r, c));

        boolean hit = opponent.getBoard().receiveShot(r, c);
        registerShot(hit);


        if (hit) {
            System.out.println("→ Touché !");
            currentHits.add(new int[]{r, c});

            detectOrientation();

            if (opponent.getBoard().wasShipSunkAt(r, c)) {
    System.out.println("→ Navire coulé !");
    markForbiddenAroundSunkShip(opponent);
    resetTargeting();
            } else {
                enqueueTargets(r, c, opponent);
            }
            return true;
        } else {
            System.out.println("→ À l'eau.");
            return false;
        }
    }

    // ================= LOGIQUE IA =================

    private int[] chooseHuntShot() {
        List<int[]> candidates = new ArrayList<>();

        // Damier : on tire seulement sur une case sur deux
        for (int[] p : availableShots) {
            if ((p[0] + p[1]) % 2 == 0) {
                candidates.add(p);
            }
        }

        if (candidates.isEmpty()) candidates = availableShots;

        return candidates.get(rand.nextInt(candidates.size()));
    }

    private void enqueueTargets(int r, int c, Player opponent) {
        int[][] dirs = {
            {-1,0}, {1,0}, {0,-1}, {0,1}
        };

        for (int[] d : dirs) {
            int nr = r + d[0];
            int nc = c + d[1];

            if (!Board.inBounds(nr, nc)) continue;

            if (opponent.getBoard().getCellStateForOpponentView(nr, nc)
                    != Cell.State.UNKNOWN)
                continue;

            // Si orientation connue, on respecte la ligne
            if (orientation == Orientation.HORIZONTAL && d[0] != 0) continue;
            if (orientation == Orientation.VERTICAL && d[1] != 0) continue;

            addUnique(targetQueue, new int[]{nr, nc});
        }
    }

    private void detectOrientation() {
        if (currentHits.size() < 2) return;

        int[] a = currentHits.get(0);
        int[] b = currentHits.get(1);

        if (a[0] == b[0]) orientation = Orientation.HORIZONTAL;
        else if (a[1] == b[1]) orientation = Orientation.VERTICAL;
    }

    private void resetTargeting() {
        targetQueue.clear();
        currentHits.clear();
        orientation = Orientation.UNKNOWN;
    }

    // ================= UTILITAIRES =================

    private void removeAvailable(int r, int c) {
        availableShots.removeIf(p -> p[0] == r && p[1] == c);
    }

    private void addUnique(List<int[]> list, int[] p) {
        for (int[] e : list) {
            if (e[0] == p[0] && e[1] == p[1]) return;
        }
        list.add(p);
    }

// Marque toutes les cases autour d’un navire coulé comme interdites
private void markForbiddenAroundSunkShip(Player opponent) {

    for (int[] hit : currentHits) {
        int r = hit[0];
        int c = hit[1];

        // Parcours des 8 voisins
        for (int dr = -1; dr <= 1; dr++) {
            for (int dc = -1; dc <= 1; dc++) {

                int nr = r + dr;
                int nc = c + dc;

                if (!Board.inBounds(nr, nc)) continue;

                // Ne pas exclure les HIT eux-mêmes
                if (opponent.getBoard().getCellStateForOpponentView(nr, nc)
                       == Cell.State.UNKNOWN) {

                    removeAvailable(nr, nc);
                }
            }
        }
    }
}
private void printHeatmap(int[][] map) {
    System.out.println("\n--- Carte de probabilité (IA) ---");

    // Affichage des lettres des colonnes
    System.out.print("    ");
    for (int c = 0; c < Board.SIZE; c++) {
        System.out.print(" " + (char)('A' + c) + "  ");
    }
    System.out.println();

    for (int r = 0; r < Board.SIZE; r++) {
        // Numéro de ligne avec alignement
        System.out.printf("%2d |", r + 1);

        for (int c = 0; c < Board.SIZE; c++) {
            int val = map[r][c];
            
            // Affichage propre : fixe la largeur à 3 caractères
            if (val == -1) System.out.print("  X "); // Déjà touché
            else if (val == -2) System.out.print("  . "); // Déjà raté
            else if (val == 0) System.out.print("    "); // Zone impossible
            else System.out.printf("%3d ", val); // Affiche le score bien aligné
        }
        System.out.println();
    }
}

}
