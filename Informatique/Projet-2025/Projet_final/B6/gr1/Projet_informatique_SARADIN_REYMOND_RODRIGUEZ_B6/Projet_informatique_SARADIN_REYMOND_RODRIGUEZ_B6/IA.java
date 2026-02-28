public class IA {

    /*
     * Gère le tour de l'ordinateur.
     * Retourne true si l'ordinateur a touché (et doit rejouer), false sinon.
     */
    public static boolean computerMove(String name, int[][] oppBoardState, int[][] oppShipId, int[] oppShipHits, int difficulty) {
        System.out.println(name + " réfléchit (Niveau " + difficulty + ")...");

        int targetRow = -1;
        int targetCol = -1;
        boolean foundTarget = false;
        
        // Décider si l'IA utilise sa stratégie ce tour-ci
        boolean useSmartLogic = false;
        if (difficulty == 1) useSmartLogic = false;          // Facile (Jamais)
        else if (difficulty == 3) useSmartLogic = true;      // Difficile (Toujours)
        else if (difficulty == 2) useSmartLogic = (Math.random() < 0.5); // Moyen (50%)

        // 1. Mode Chasse-Ciblage (Smart Logic)
        if (useSmartLogic) {
            for (int r = 0; r < Plateau.N && !foundTarget; r++) {
                for (int c = 0; c < Plateau.N && !foundTarget; c++) {
                    // Si on trouve un 'TOUCHÉ' (HIT), on cherche autour
                    if (oppBoardState[r][c] == Plateau.HIT) {
                        // Cherche un voisin non exploré (Haut, Bas, Gauche, Droite)
                        int[][] deltas = {{-1, 0}, {1, 0}, {0, -1}, {0, 1}};
                        for (int[] d : deltas) {
                            int nr = r + d[0];
                            int nc = c + d[1];
                            // On vérifie les limites via Plateau.estDansLimites
                            if (Plateau.estDansLimites(nr, nc) && oppBoardState[nr][nc] == Plateau.VIDE) {
                                targetRow = nr;
                                targetCol = nc;
                                foundTarget = true;
                                break;
                            }
                        }
                    }
                }
            }
        }

        // 2. Mode Aléatoire (si pas de cible trouvée ou mode facile)
        if (!foundTarget) {
            do {
                targetRow = (int) (Math.random() * Plateau.N);
                targetCol = (int) (Math.random() * Plateau.N);
            } while (oppBoardState[targetRow][targetCol] != Plateau.VIDE);
        }

        // 3. Application du tir
        // On utilise Affichage.colToLetter pour l'affichage correct
        System.out.println(name + " tire en " + Affichage.colToLetter(targetCol) + " " + (targetRow + 1));

        if (oppShipId[targetRow][targetCol] == -1) {
            oppBoardState[targetRow][targetCol] = Plateau.MISS;
            System.out.println("-> À l'eau !");
            return false;
        } else {
            oppBoardState[targetRow][targetCol] = Plateau.HIT;
            int shipIndex = oppShipId[targetRow][targetCol];
            oppShipHits[shipIndex]++;
            if (oppShipHits[shipIndex] >= Plateau.TAILLES_NAVIRES[shipIndex]) {
                System.out.println("-> BOUM ! Touché et coulé !");
            } else {
                System.out.println("-> Touché !");
            }
            return true;
        }
    }


    public static double[][] creerHeatmap(int[][] oppBoardState, int[][] oppShipId, int[] oppShipHits) {
        double[][] heatmap = new double[Plateau.N][Plateau.N];
        boolean[][] forbidden = new boolean[Plateau.N][Plateau.N]; 
        double totalScore = 0.0;

        // --- ÉTAPE 1 : LOGIQUE DÉDUCTIVE (Zones Interdites) ---

        for (int r = 0; r < Plateau.N; r++) {
            for (int c = 0; c < Plateau.N; c++) {
                // 1. Les 'Raté' (MISS) sont interdits
                if (oppBoardState[r][c] == Plateau.MISS) {
                    forbidden[r][c] = true;
                }
                
                // 2. Les bateaux coulés sont interdits
                if (oppShipId[r][c] != -1 && oppShipHits[oppShipId[r][c]] >= Plateau.TAILLES_NAVIRES[oppShipId[r][c]]) {
                    forbidden[r][c] = true;
                }

                // 3. Règle "Pas de contact" : Les diagonales d'un 'HIT' sont forcément vides !
                if (oppBoardState[r][c] == Plateau.HIT) {
                    DiagonalesInterdites(forbidden, r, c);
                }
            }
        }

        // 4. Règle "Pas de contact" autour des bateaux coulés (Voisins directs interdits)
        for (int ship = 0; ship < Plateau.NB_NAVIRES; ship++) {
            if (oppShipHits[ship] >= Plateau.TAILLES_NAVIRES[ship]) {
                for (int r = 0; r < Plateau.N; r++) {
                    for (int c = 0; c < Plateau.N; c++) {
                        if (oppShipId[r][c] == ship) {
                            VoisinInterdit(forbidden, r, c);
                        }
                    }
                }
            }
        }

        

        // --- ÉTAPE 2 : CALCUL DE DENSITÉ (Probabilités) ---
        for (int shipIndex = 0; shipIndex < Plateau.NB_NAVIRES; shipIndex++) {
            if (oppShipHits[shipIndex] >= Plateau.TAILLES_NAVIRES[shipIndex]) continue; // Ignorer coulés

            int len = Plateau.TAILLES_NAVIRES[shipIndex];

            for (int r = 0; r < Plateau.N; r++) {
                for (int c = 0; c < Plateau.N; c++) {
                    // Test Horizontal
                    if (peutPlacerBateau(forbidden, r, c, len, true)) {
                        int score = 1;
                        score += compteHitsRecouverts(oppBoardState, r, c, len, true) * 50; 
                        for (int k = 0; k < len; k++) heatmap[r][c + k] += score;
                    }
                    // Test Vertical
                    if (peutPlacerBateau(forbidden, r, c, len, false)) {
                        int score = 1;
                        score += compteHitsRecouverts(oppBoardState, r, c, len, false) * 50; 
                        for (int k = 0; k < len; k++) heatmap[r + k][c] += score;
                    }
                }
            }
        }

        // --- ÉTAPE 3 : NORMALISATION ET SUGGESTION ---
        double maxProb = -1.0;
        int bestR = -1, bestC = -1;

        for (int r = 0; r < Plateau.N; r++) {
            for (int c = 0; c < Plateau.N; c++) {
                if (oppBoardState[r][c] != Plateau.VIDE) {
                    heatmap[r][c] = 0.0;
                }
                totalScore += heatmap[r][c];
            }
        }

        if (totalScore > 0) {
            for (int r = 0; r < Plateau.N; r++) {
                for (int c = 0; c < Plateau.N; c++) {
                    heatmap[r][c] /= totalScore; // Normalisation
                    
                    // On retient la meilleure case
                    if (heatmap[r][c] > maxProb) {
                        maxProb = heatmap[r][c];
                        bestR = r;
                        bestC = c;
                    }
                }
            }
        }

        // Affichage de la suggestion pour le joueur
        if (bestR != -1) {
            System.out.println(">> Conseil IA : Tirez en " + Affichage.colToLetter(bestC) + " " + (bestR + 1) + " (" + String.format("%.1f", maxProb * 100) + "%)");
        }

        return heatmap;
    }

    // ---  Interdit les diagonales  ---
    private static void DiagonalesInterdites(boolean[][] forbidden, int r, int c) {
        int[][] diags = {{-1, -1}, {-1, 1}, {1, -1}, {1, 1}}; // Les 4 coins
        for (int[] d : diags) {
            int nr = r + d[0];
            int nc = c + d[1];
            if (Plateau.estDansLimites(nr, nc)) {
                forbidden[nr][nc] = true;
            }
        }
    }

    // --- Autres Helpers  ---

    private static void VoisinInterdit(boolean[][] forbidden, int r, int c) {
        for (int dr = -1; dr <= 1; dr++) {
            for (int dc = -1; dc <= 1; dc++) {
                int nr = r + dr;
                int nc = c + dc;
                if (Plateau.estDansLimites(nr, nc)) forbidden[nr][nc] = true;
            }
        }
    }

    private static boolean peutPlacerBateau(boolean[][] forbidden, int r, int c, int len, boolean horiz) {
        if (horiz) {
            if (c + len > Plateau.N) return false;
            for (int k = 0; k < len; k++) if (forbidden[r][c + k]) return false;
        } else {
            if (r + len > Plateau.N) return false;
            for (int k = 0; k < len; k++) if (forbidden[r + k][c]) return false;
        }
        return true;
    }

    private static int compteHitsRecouverts(int[][] board, int r, int c, int len, boolean horiz) {
        int count = 0;
        for (int k = 0; k < len; k++) {
            int nr = r + (horiz ? 0 : k);
            int nc = c + (horiz ? k : 0);
            if (board[nr][nc] == Plateau.HIT) count++;
        }
        return count;
    }

}  
