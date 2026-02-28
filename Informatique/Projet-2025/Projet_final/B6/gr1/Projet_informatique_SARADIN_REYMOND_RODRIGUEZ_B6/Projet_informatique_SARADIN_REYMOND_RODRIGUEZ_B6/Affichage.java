public class Affichage {

    /* ---------- Méthodes déplacées depuis le Main ---------- */

    // Placement interactif pour un joueur humain
    public static void PlacementNaviresManuel(int[][] etatPlateau, int[][] idNavires, String nomJoueur, boolean silencieux) {
        System.out.println("Vous devez placer les navires suivants (format d'entrée : <col> <ligne> <H/V>)");
        System.out.println("Exemple : B 7 H   (colonne B, ligne 7, horizontal)");
        for (int i = 0; i < Plateau.NB_NAVIRES; i++) {
            int len = Plateau.TAILLES_NAVIRES[i];
            boolean placed = false;
            while (!placed) {
                System.out.println("\nPlacement du navire n°" + (i + 1) + " (taille " + len + ")");
                // On utilise les méthodes de la classe elle-même
                afficherGrille(etatPlateau, idNavires, new int[Plateau.NB_NAVIRES], false);
                String input = lireChaineNonVide("Entrez (col lettre A-J) (ligne 1-10) (H/V) : ");
                
                String[] parts = input.trim().split("\\s+");
                if (parts.length != 3) {
                    System.out.println("Format invalide. Exemple valide : B 7 H");
                    continue;
                }
                String colStr = parts[0];
                String rowStr = parts[1];
                String hv = parts[2];
                int col = convertirColVersIndice(colStr);
                int row = analyserLigne(rowStr);
                boolean horiz = hv.equalsIgnoreCase("H");
                if (col < 0 || row < 0 || (!hv.equalsIgnoreCase("H") && !hv.equalsIgnoreCase("V"))) {
                    System.out.println("Coordonnées/ orientation invalides. Recommencez.");
                    continue;
                }
                // On appelle Plateau pour la validation
                if (!Plateau.PlacementValide(idNavires, row, col, len, horiz)) {
                    System.out.println("Placement impossible ici (chevauchement ou contact / hors grille). Recommencez.");
                    continue;
                }
                // On appelle Plateau pour l'action
                Plateau.placerNavire(idNavires, i, row, col, len, horiz);
                placed = true;
            }
        }
        System.out.println("Placement terminé pour " + nomJoueur + ".");
    }

    // Déroulement d'un tour pour un joueur humain
    public static boolean playerMove(String nomJoueur, int[][] etatPlateauAdv, int[][] idNaviresAdv, int[] touchesNaviresAdv) {
        while (true) {
            String input = lireChaineNonVide("Entrez la case à tirer (ex: E 4) : ");
            String[] parts = input.trim().split("\\s+");
            if (parts.length != 2) {
                System.out.println("Format invalide. Exemple : E 4");
                continue;
            }
            int col = convertirColVersIndice(parts[0]);
            int row = analyserLigne(parts[1]);
            if (col < 0 || row < 0) {
                System.out.println("Coordonnées invalides. Colonnes A-J, lignes 1-10.");
                continue;
            }
            if (etatPlateauAdv[row][col] == Plateau.MISS || etatPlateauAdv[row][col] == Plateau.HIT) {
                System.out.println("Cette case a déjà été visée. Choisissez une autre case.");
                continue;
            }
            // appliquer le tir
            if (idNaviresAdv[row][col] == -1) {
                etatPlateauAdv[row][col] = Plateau.MISS;
                System.out.println("À l'eau !");
                return false; 
            } else {
                etatPlateauAdv[row][col] = Plateau.HIT;
                int shipIndex = idNaviresAdv[row][col];
                touchesNaviresAdv[shipIndex] = touchesNaviresAdv[shipIndex] + 1;
                if (touchesNaviresAdv[shipIndex] >= Plateau.TAILLES_NAVIRES[shipIndex]) {
                    System.out.println("Touché et coulé ! (navire taille " + Plateau.TAILLES_NAVIRES[shipIndex] + ")");
                } else {
                    System.out.println("Touché !");
                }
                return true;
            }
        }
    }

    /* ---------- Helpers & Affichage (Code existant) ---------- */

    public static int convertirColVersIndice(String s) {
        s = s.trim();
        if (s.length() == 0) return -1;
        char ch = Character.toUpperCase(s.charAt(0));
        if (ch >= 'A' && ch <= 'J') {
            return ch - 'A';
        }
        try {
            int v = Integer.parseInt(s);
            if (v >= 1 && v <= 10) return v - 1;
        } catch (Exception e) {
            return -1;
        }
        return -1;
    }

    public static int analyserLigne(String s) {
        s = s.trim();
        try {
            int v = Integer.parseInt(s);
            if (v >= 1 && v <= 10) return v - 1;
        } catch (Exception e) {
            return -1;
        }
        return -1;
    }

    public static String colToLetter(int col) {
        if (col >= 0 && col < 10) return "" + (char) ('A' + col);
        return "?";
    }

    public static String lireChaineNonVide(String prompt) {
        System.out.print(prompt);
        String line = Lire.S(); 
        
        if (line == null) line = "";
        line = line.trim();
        if (line.length() == 0) {
            System.out.println("Entrée vide. Réessayez.");
            return lireChaineNonVide(prompt);
        }
        return line;
    }

    public static int lireEntierDansIntervalle(String prompt, int min, int max) {
        System.out.print(prompt);
        return Lire.entierCompris(min, max); 
    }

    public static String lireChoixDeuxOptions(String prompt, String option1, String option2) {
        String input; 
        do {
            System.out.print(prompt);
            input = Lire.S().toUpperCase();
        } while (!input.equals(option1) && !input.equals(option2));
        return input;
    }

    public static void attendreEntree() { 
        System.out.println("\n[Appuyez sur Entrée pour passer au prochain tour...]");
        Lire.S(); 
    }

    public static void afficherGrille(int[][] etatPlateau, int[][] masquerNavires, int[] NaviresTouche, boolean hideShips) {
        System.out.print("  ");
        for (int c = 0; c < Plateau.N; c++) System.out.print(" " + (char) ('A' + c));
        System.out.println();
        
        for (int r = 0; r < Plateau.N; r++) {
            if (r + 1 < 10) System.out.print((r + 1) + " ");
            else System.out.print((r + 1));
            
            for (int c = 0; c < Plateau.N; c++) {
                char ch = ' ';
                int id = masquerNavires[r][c];

                switch (etatPlateau[r][c]) {
                    case Plateau.MISS: 
                        ch = 'o'; 
                        break;
                    case Plateau.HIT:
                        if (id != -1 && NaviresTouche[id] >= Plateau.TAILLES_NAVIRES[id]) {
                            ch = 'S'; 
                        } else {
                            ch = 'X'; 
                        }
                        break;
                    default: 
                        if (!hideShips && id != -1) ch = 'S'; 
                        else ch = '.'; 
                        break;
                }
                System.out.print(" " + ch);
            }
            System.out.println();
        }
    }

    public static void afficherDeuxGrilles(int[][] monEtatPlateau, int[][] mesIdNavires, int[] mesTouchesNavires, 
                                    int[][] etatPlateauAdv, int[][] idNaviresAdv, int[] touchesNaviresAdv, 
                                    boolean hideOppShips) {
        
        System.out.println("\nVotre grille (S = bateau/coulé, X = touché, o = à l'eau) :");
        afficherGrille(monEtatPlateau, mesIdNavires, mesTouchesNavires, false);
        
        System.out.println("\nVue sur l'adversaire (S = coulé, X = touché, o = à l'eau) :");
        afficherGrille(etatPlateauAdv, idNaviresAdv, touchesNaviresAdv, hideOppShips);
    }

    public static void afficherHeatmap(double[][] heatmap, int[][] oppBoardState) {
        System.out.println("\nHeatmap probabiliste :");
        System.out.print("    "); 
        for (int c = 0; c < Plateau.N; c++) {
            System.out.printf("%6c", (char) ('A' + c));
        }
        System.out.println();

        for (int r = 0; r < Plateau.N; r++) {
            System.out.printf("%3d ", r + 1); 
            for (int c = 0; c < Plateau.N; c++) {
                if (oppBoardState[r][c] == Plateau.HIT || oppBoardState[r][c] == Plateau.MISS) {
                    System.out.printf("%6s", "X");
                } else {
                    System.out.printf("%6.3f", heatmap[r][c]);
                }
            }
            System.out.println();
        }
    }
}