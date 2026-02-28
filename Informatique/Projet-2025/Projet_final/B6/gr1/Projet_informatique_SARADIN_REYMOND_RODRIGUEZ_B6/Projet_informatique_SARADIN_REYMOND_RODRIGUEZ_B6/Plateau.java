public class Plateau {
    // Constantes d'état des cases
    public static final int VIDE = 0;
    public static final int HIT = 2;
    public static final int MISS = 3;

    // Dimensions
    public static final int N = 10; // 10x10

    // Flotte (ordre fixe) : 1x4, 2x3, 3x2, 4x1
    public static final int[] TAILLES_NAVIRES = {4, 3, 3, 2, 2, 2, 1, 1, 1, 1};
    public static final int NB_NAVIRES = TAILLES_NAVIRES.length;

    /* ---------- Création et utilitaires de plateau ---------- */

    public static int[][] creerGrilleEtatVide() {
        int[][] b = new int[N][N];
        for (int i = 0; i < N; i++) {
            for (int j = 0; j < N; j++) {
                b[i][j] = VIDE;
            }
        }
        return b;
    }

    public static int[][] creerGrilleNavires() {
        int[][] s = new int[N][N];
        for (int i = 0; i < N; i++) {
            for (int j = 0; j < N; j++) {
                s[i][j] = -1;
            }
        }
        return s;
    }

    public static boolean PartieTerminee(int[] navireTouche) {
        for (int i = 0; i < NB_NAVIRES; i++) {
            if (navireTouche[i] < TAILLES_NAVIRES[i]) return false;
        }
        return true;
    }

    public static boolean estDansLimites(int r, int c) {
        return r >= 0 && r < N && c >= 0 && c < N;
    }

    /* ---------- Logique de Placement ---------- */

    public static void PlacementNaviresAleatoire(int[][] idNavire) {
        // remet à -1 les shipId
        for (int r = 0; r < N; r++) for (int c = 0; c < N; c++) idNavire[r][c] = -1;
        for (int i = 0; i < NB_NAVIRES; i++) {
            int len = TAILLES_NAVIRES[i];
            boolean placed = false;
            int tries = 0;
            while (!placed && tries < 10000) {
                tries++;
                int ligne = (int) (Math.random() * N);
                int col = (int) (Math.random() * N);
                boolean horiz = Math.random() < 0.5;
                if (PlacementValide(idNavire, ligne, col, len, horiz)) {
                    placerNavire(idNavire, i, ligne, col, len, horiz);
                    placed = true;
                }
            }
            if (!placed) {
                // en cas d'échec improbable, re-tenter tout le placement depuis le début (simple)
                for (int r = 0; r < N; r++) for (int c = 0; c < N; c++) idNavire[r][c] = -1;
                i = -1; // repart depuis le début du for (++i deviendra 0)
            }
        }
    }

    public static boolean PlacementValide(int[][] idNavires, int row, int col, int len, boolean horiz) {
        for (int i = 0; i < len; i++) {
            int r = row + (horiz ? 0 : i);
            int c = col + (horiz ? i : 0);
            if (!estDansLimites(r, c)) return false;
            if (idNavires[r][c] != -1) return false;
            // vérifier voisins
            for (int dr = -1; dr <= 1; dr++) {
                for (int dc = -1; dc <= 1; dc++) {
                    int nr = r + dr;
                    int nc = c + dc;
                    if (estDansLimites(nr, nc) && idNavires[nr][nc] != -1) return false;
                }
            }
        }
        return true;
    }

    public static void placerNavire(int[][] idNavire, int indexNavire, int ligne, int col, int taille, boolean horiz) {
        for (int i = 0; i < taille; i++) {
            int r = ligne + (horiz ? 0 : i);
            int c = col + (horiz ? i : 0);
            idNavire[r][c] = indexNavire;
        }
    }

    /* ---------- Logique Heatmap ---------- */

    public static double[][] creerHeatmap(int[][] etatPlateaudv, int[][] idNaviresAdv, int[] NaviresToucheAdv) {
        double[][] heatmap = new double[N][N];

        // --- Étape 1 : initialisation ---
        int unknownCount = 0;
        for (int r = 0; r < N; r++) {
            for (int c = 0; c < N; c++) {
                if (etatPlateaudv[r][c] == VIDE) {
                    heatmap[r][c] = -1;
                    unknownCount++;
                } else {
                    heatmap[r][c] = 0.0;
                }
            }
        }

        // --- Étape 2 : bateaux coulés → zones interdites ---
        for (int ship = 0; ship < NB_NAVIRES; ship++) {
            if (NaviresToucheAdv[ship] >= TAILLES_NAVIRES[ship]) {
                for (int r = 0; r < N; r++) {
                    for (int c = 0; c < N; c++) {
                        if (idNaviresAdv[r][c] == ship) {
                            for (int dr = -1; dr <= 1; dr++) {
                                for (int dc = -1; dc <= 1; dc++) {
                                    int nr = r + dr;
                                    int nc = c + dc;
                                    if (estDansLimites(nr, nc)) {
                                        heatmap[nr][nc] = 0.0;
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }

        boolean toucheTrouvee = false;
        double assignedProb = 0.0;

        // --- Étape 3 : traitement des HIT non coulés ---
        for (int r = 0; r < N; r++) {
            for (int c = 0; c < N; c++) {
                if (etatPlateaudv[r][c] == HIT && NaviresToucheAdv[idNaviresAdv[r][c]] < TAILLES_NAVIRES[idNaviresAdv[r][c]]) {
                    toucheTrouvee = true;
                    boolean up    = estDansLimites(r-1, c) && etatPlateaudv[r-1][c] == HIT;
                    boolean down  = estDansLimites(r+1, c) && etatPlateaudv[r+1][c] == HIT;
                    boolean left  = estDansLimites(r, c-1) && etatPlateaudv[r][c-1] == HIT;
                    boolean right = estDansLimites(r, c+1) && etatPlateaudv[r][c+1] == HIT;

                    int[][] direction;
                    if (left || right) {
                        direction = new int[][]{{0,-1},{0,1}};
                    } else if (up || down) {
                        direction = new int[][]{{-1,0},{1,0}};
                    } else {
                        direction = new int[][]{{-1,0},{1,0},{0,-1},{0,1}};
                    }

                    int possible = 0;
                    for (int[] d : direction) {
                        int nr = r + d[0];
                        int nc = c + d[1];
                        if (estDansLimites(nr, nc) && etatPlateaudv[nr][nc] == VIDE && heatmap[nr][nc] != 0.0) {
                            possible++;
                        }
                    }

                    if (possible > 0) {
                        double p = 1.0 / possible;
                        for (int[] d : direction) {
                            int nr = r + d[0];
                            int nc = c + d[1];
                            if (estDansLimites(nr, nc) && etatPlateaudv[nr][nc] == VIDE && heatmap[nr][nc] != 0.0) {
                                heatmap[nr][nc] = Math.max(heatmap[nr][nc], p);
                                assignedProb += p;
                            }
                        }
                    }
                }
            }
        }

        // --- Étape 4 : répartition du reste ---
        if (toucheTrouvee) {
            int caseLibres = 0;
            for (int r = 0; r < N; r++)
                for (int c = 0; c < N; c++)
                    if (heatmap[r][c] == -1) caseLibres++;

            double rest = (caseLibres > 0) ? (1.0 - assignedProb) / caseLibres : 0.0;

            for (int r = 0; r < N; r++)
                for (int c = 0; c < N; c++)
                    if (heatmap[r][c] == -1) heatmap[r][c] = rest;
        } else {
            double uniform = 1.0 / unknownCount;
            for (int r = 0; r < N; r++)
                for (int c = 0; c < N; c++)
                    if (heatmap[r][c] == -1) heatmap[r][c] = uniform;
        }
        return heatmap;
    }
}