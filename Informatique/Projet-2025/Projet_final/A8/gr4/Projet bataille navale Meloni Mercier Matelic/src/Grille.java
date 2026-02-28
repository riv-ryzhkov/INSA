public class Grille {
    private static final int TAILLE = 10;
    private char[][] visuel; // '.' (eau), 'X' (touché), 'O' (manqué)
    private Navire[][] occupation; // Stocke la référence du navire présent sur la case

    public Grille() {
        visuel = new char[TAILLE][TAILLE];
        occupation = new Navire[TAILLE][TAILLE];
        for (int i = 0; i < TAILLE; i++) {
            for (int j = 0; j < TAILLE; j++) {
                visuel[i][j] = '.';
            }
        }
    }

    /**
     * Vérifie si un placement est possible (dans les limites et sans contact).
     */
    public boolean peutPlacer(int x, int y, int taille, boolean horizontal) {
        for (int i = 0; i < taille; i++) {
            int curX = horizontal ? x : x + i;
            int curY = horizontal ? y + i : y;

            // 1. Vérifie les limites du plateau
            if (curX < 0 || curX >= TAILLE || curY < 0 || curY >= TAILLE) return false;

            // 2. Vérifie si la case est déjà occupée
            if (occupation[curX][curY] != null) return false;

            // 3. Règle du SANS CONTACT (y compris diagonales)
            for (int dx = -1; dx <= 1; dx++) {
                for (int dy = -1; dy <= 1; dy++) {
                    int nx = curX + dx;
                    int ny = curY + dy;
                    if (nx >= 0 && nx < TAILLE && ny >= 0 && ny < TAILLE) {
                        if (occupation[nx][ny] != null) return false;
                    }
                }
            }
        }
        return true;
    }

    /**
     * Place physiquement le navire sur la grille.
     */
    public void placer(Navire navire, int x, int y, boolean horizontal) {
        for (int i = 0; i < navire.getTaille(); i++) {
            int curX = horizontal ? x : x + i;
            int curY = horizontal ? y + i : y;
            occupation[curX][curY] = navire;
        }
    }

    /**
     * Traite un tir et retourne le message résultat.
     */
    public String enregistrerTir(Coordonnee c) {
        int x = c.getX();
        int y = c.getY();

        if (visuel[x][y] == 'X' || visuel[x][y] == 'O') {
            return "Vous avez déjà tiré ici !";
        }

        if (occupation[x][y] != null) {
            Navire n = occupation[x][y];
            n.enregistrerTouche();
            visuel[x][y] = 'X';
            if (n.estCoule()) {
                return "Touché-Coulé ! (" + n.getNom() + ")";
            }
            return "Touché !";
        } else {
            visuel[x][y] = 'O';
            return "À l'eau...";
        }
    }

    public boolean tousLesNaviresCoulés() {
        for (int i = 0; i < TAILLE; i++) {
            for (int j = 0; j < TAILLE; j++) {
                if (occupation[i][j] != null && !occupation[i][j].estCoule()) {
                    return false;
                }
            }
        }
        return true;
    }

    public void afficher(boolean masquerNavires) {
        System.out.println("\n  0 1 2 3 4 5 6 7 8 9");
        for (int i = 0; i < TAILLE; i++) {
            System.out.print(i + " ");
            for (int j = 0; j < TAILLE; j++) {
                if (visuel[i][j] == '.') {
                    // Si on ne masque pas, on affiche 'N' pour les navires
                    System.out.print((!masquerNavires && occupation[i][j] != null) ? "N " : ". ");
                } else {
                    System.out.print(visuel[i][j] + " ");
                }
            }
            System.out.println();
        }
    }

/* Methodes pour indiquer la couleur des cases pour l'interface graphique */
    public boolean estTouche(int x, int y) {
        return visuel[x][y] == 'X';
    }

    public boolean estALeau(int x, int y) {
        return visuel[x][y] == 'O';
    }

    public boolean aUnNavire(int x, int y) {
        return occupation[x][y] != null;
    }
}