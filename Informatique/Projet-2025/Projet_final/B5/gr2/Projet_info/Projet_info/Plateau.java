import java.util.Random;

public class Plateau {
    
    static Random random = new Random();
    
	// Nombre de navires de départ par type
	static final int NB_CUIRASSES = 1;
	static final int NB_CROISEURS = 2;
	static final int NB_DESTROYERS = 3;
	static final int NB_TORPILLEURS = 4;


    // Initialise un plateau avec de l'eau
    static void initialiserPlateau(char[][] plateau) {
        for (int i = 0; i < BatailleNavalefinale.TAILLE; i++) {
            for (int j = 0; j < BatailleNavalefinale.TAILLE; j++) {
                plateau[i][j] = BatailleNavalefinale.EAU;
            }
        }
    }
    
    // Affiche un plateau
    static void afficherPlateau(char[][] plateau) {
		System.out.print("--------PLATEAU--------");
        System.out.print("\n  ");
        for (int i = 0; i < BatailleNavalefinale.TAILLE; i++) {
            System.out.print(i + " ");
        }
        System.out.println();
        
        for (int i = 0; i < BatailleNavalefinale.TAILLE; i++) {
            System.out.print(i + " ");
            for (int j = 0; j < BatailleNavalefinale.TAILLE; j++) {
                System.out.print(plateau[i][j] + " ");
            }
            System.out.println();
        }
    }
    
    // Place tous les navires d'un joueur
    static void placerTousLesNavires(char[][] plateau) {
        placerNavire(plateau, 4, "Cuirassé");
        
        for (int i = 1; i <= 2; i++) {
            placerNavire(plateau, 3, "Croiseur " + i);
        }
        
        for (int i = 1; i <= 3; i++) {
            placerNavire(plateau, 2, "Destroyer " + i);
        }
        
        for (int i = 1; i <= 4; i++) {
            placerNavire(plateau, 1, "Torpilleur " + i);
        }
    }
    
    // Place un navire sur le plateau (mode manuel)
    static void placerNavire(char[][] plateau, int taille, String nom) {
        boolean place = false;
        
        while (!place) {
            afficherPlateau(plateau);
            System.out.println("\nPlacement du " + nom + " (taille: " + taille + ")");
            
            System.out.print("Ligne de départ (0-9): ");
            int ligne = Lire.i();
            
            System.out.print("Colonne de départ (0-9): ");
            int colonne = Lire.i();
            
            System.out.print("Direction en majuscule (H=horizontal, V=vertical): ");
            char direction = Lire.c();
            
            if (peutPlacerNavire(plateau, ligne, colonne, taille, direction)) {
                placerNavireSurPlateau(plateau, ligne, colonne, taille, direction);
                place = true;
                System.out.println("Navire placé !\n");
            } else {
                System.out.println("Position invalide, réessayez.\n");
            }
        }
    }
    
    // Place tous les navires aléatoirement (pour l'IA)
    static void placerNaviresAleatoires(char[][] plateau) {
        placerNavireAleatoire(plateau, 4);
        
        for (int i = 0; i < 2; i++) {
            placerNavireAleatoire(plateau, 3);
        }
        
        for (int i = 0; i < 3; i++) {
            placerNavireAleatoire(plateau, 2);
        }
        
        for (int i = 0; i < 4; i++) {
            placerNavireAleatoire(plateau, 1);
        }
    }
    
    // Place un navire aléatoirement
    static void placerNavireAleatoire(char[][] plateau, int taille) {
        boolean place = false;
        
        while (!place) {
            int ligne = random.nextInt(BatailleNavalefinale.TAILLE);
            int colonne = random.nextInt(BatailleNavalefinale.TAILLE);
            char direction = random.nextBoolean() ? 'H' : 'V';
            
            if (peutPlacerNavire(plateau, ligne, colonne, taille, direction)) {
                placerNavireSurPlateau(plateau, ligne, colonne, taille, direction);
                place = true;
            }
        }
    }
    
    // Vérifie si on peut placer un navire
    static boolean peutPlacerNavire(char[][] plateau, int ligne, int col, int taille, char dir) {
        if (ligne < 0 || ligne >= BatailleNavalefinale.TAILLE || col < 0 || col >= BatailleNavalefinale.TAILLE) {
            return false;
        }
        
        if (dir == 'H') {
            if (col + taille > BatailleNavalefinale.TAILLE) return false;
            
            for (int i = -1; i <= 1; i++) {
                for (int j = -1; j < taille + 1; j++) {
                    int r = ligne + i;
                    int c = col + j;
                    if (r >= 0 && r < BatailleNavalefinale.TAILLE && c >= 0 && c < BatailleNavalefinale.TAILLE) {
                        if (plateau[r][c] == BatailleNavalefinale.NAVIRE) return false;
                    }
                }
            }
        } else if (dir == 'V') {
            if (ligne + taille > BatailleNavalefinale.TAILLE) return false;
            
            for (int i = -1; i < taille + 1; i++) {
                for (int j = -1; j <= 1; j++) {
                    int r = ligne + i;
                    int c = col + j;
                    if (r >= 0 && r < BatailleNavalefinale.TAILLE && c >= 0 && c < BatailleNavalefinale.TAILLE) {
                        if (plateau[r][c] == BatailleNavalefinale.NAVIRE) return false;
                    }
                }
            }
        } else {
            return false;
        }
        
        return true;
    }
    
    // Place le navire sur le plateau
    static void placerNavireSurPlateau(char[][] plateau, int ligne, int col, int taille, char dir) {
        if (dir == 'H') {
            for (int j = 0; j < taille; j++) {
                plateau[ligne][col + j] = BatailleNavalefinale.NAVIRE;
            }
        } else {
            for (int i = 0; i < taille; i++) {
                plateau[ligne + i][col] = BatailleNavalefinale.NAVIRE;
            }
        }
    }
    
    // Compte le nombre de cases de navires restantes
    static int compterCasesNavires(char[][] plateau) {
        int count = 0;
        for (int i = 0; i < BatailleNavalefinale.TAILLE; i++) {
            for (int j = 0; j < BatailleNavalefinale.TAILLE; j++) {
                if (plateau[i][j] == BatailleNavalefinale.NAVIRE) {
                    count++;
                }
            }
        }
        return count;
    }
    
    // Compte le nombre de cases touchées par un joueur
    static int compterCasesTouchees(char[][] grilleTirs) {
        int count = 0;
        for (int i = 0; i < BatailleNavalefinale.TAILLE; i++) {
            for (int j = 0; j < BatailleNavalefinale.TAILLE; j++) {
                if (grilleTirs[i][j] == BatailleNavalefinale.TOUCHE) {
                    count++;
                }
            }
        }
        return count;
    }
    
    // Compte le nombre de cases appartenant à des bateaux d'une taille donnée
	static int compterCasesParTaille(char[][] plateau, int taille) {
		int count = 0;
		for (int i = 0; i < BatailleNavalefinale.TAILLE; i++) {
			for (int j = 0; j < BatailleNavalefinale.TAILLE; j++) {
				if (plateau[i][j] == BatailleNavalefinale.NAVIRE ||
					plateau[i][j] == BatailleNavalefinale.TOUCHE) {

                // Déterminer la taille du bateau auquel appartient (i,j)
                int tailleBateau = determinerTailleBateau(plateau, i, j);
                if (tailleBateau == taille && plateau[i][j] == BatailleNavalefinale.NAVIRE) {
                    count++;
                }
            }
        }
    }
    return count;
}

	// Détermine la taille du bateau auquel appartient une case (i,j)
	static int determinerTailleBateau(char[][] plateau, int ligne, int colonne) {
		if (plateau[ligne][colonne] != BatailleNavalefinale.NAVIRE && plateau[ligne][colonne] != BatailleNavalefinale.TOUCHE) {
			return 0;
		}

		// On remonte/gauche pour trouver le début
		int i = ligne;
		int j = colonne;

		while (i > 0 && (plateau[i - 1][j] == BatailleNavalefinale.NAVIRE || plateau[i - 1][j] == BatailleNavalefinale.TOUCHE)) {
			i--;
		}
		while (j > 0 && (plateau[i][j - 1] == BatailleNavalefinale.NAVIRE || plateau[i][j - 1] == BatailleNavalefinale.TOUCHE)) {
			j--;
		}

		// Vérifier orientation et longueur
		int taille = 1;

		if (j + 1 < BatailleNavalefinale.TAILLE &&
			(plateau[i][j + 1] == BatailleNavalefinale.NAVIRE || plateau[i][j + 1] == BatailleNavalefinale.TOUCHE)) {
				
			// Horizontal
			int c = j + 1;
			while (c < BatailleNavalefinale.TAILLE && (plateau[i][c] == BatailleNavalefinale.NAVIRE || plateau[i][c] == BatailleNavalefinale.TOUCHE)) {
				taille++;
				c++;
			}
		} else if (i + 1 < BatailleNavalefinale.TAILLE && (plateau[i + 1][j] == BatailleNavalefinale.NAVIRE || plateau[i + 1][j] == BatailleNavalefinale.TOUCHE)) {
			
			// Vertical
			int r = i + 1;
			while (r < BatailleNavalefinale.TAILLE && (plateau[r][j] == BatailleNavalefinale.NAVIRE || plateau[r][j] == BatailleNavalefinale.TOUCHE)) {
				taille++;
				r++;
			}
		}
		
		return taille;
	}

	// Retourne le nombre de navires restants d'une taille donnée
	static int compterNaviresRestantsParTaille(char[][] plateau, int taille, int nbNaviresDepart) {
		int casesParNavire = taille;
		int casesRestantes = compterCasesParTaille(plateau, taille);
		// Chaque navire de cette taille a 'taille' cases
		return casesRestantes / casesParNavire;
	}

    // Vérifie si tous les navires sont coulés
    static boolean tousNaviresCoulés(char[][] plateau) {
        for (int i = 0; i < BatailleNavalefinale.TAILLE; i++) {
            for (int j = 0; j < BatailleNavalefinale.TAILLE; j++) {
                if (plateau[i][j] == BatailleNavalefinale.NAVIRE) {
                    return false;
                }
            }
        }
        return true;
    }
    
    // Vérifie si le bateau auquel appartient (l,c) est coulé
    static boolean bateauCoule(char[][] plateau, int ligne, int colonne) {
        int i = ligne;
        int j = colonne;

        while (i > 0 && (plateau[i-1][j] == BatailleNavalefinale.TOUCHE || plateau[i-1][j] == BatailleNavalefinale.NAVIRE)) {
            i--;
        }
        while (j > 0 && (plateau[i][j-1] == BatailleNavalefinale.TOUCHE || plateau[i][j-1] == BatailleNavalefinale.NAVIRE)) {
            j--;
        }

        boolean horizontal = false;
        if (j + 1 < BatailleNavalefinale.TAILLE && (plateau[i][j+1] == BatailleNavalefinale.TOUCHE || plateau[i][j+1] == BatailleNavalefinale.NAVIRE)) {
            horizontal = true;
        }

        if (horizontal) {
            int c = j;
            while (c < BatailleNavalefinale.TAILLE && (plateau[i][c] == BatailleNavalefinale.TOUCHE || plateau[i][c] == BatailleNavalefinale.NAVIRE)) {
                if (plateau[i][c] == BatailleNavalefinale.NAVIRE) return false;
                c++;
            }
        } else {
            int r = i;
            while (r < BatailleNavalefinale.TAILLE && (plateau[r][j] == BatailleNavalefinale.TOUCHE || plateau[r][j] == BatailleNavalefinale.NAVIRE)) {
                if (plateau[r][j] == BatailleNavalefinale.NAVIRE) return false;
                r++;
            }
        }

        return true;
    }
    
    // Entoure le bateau de zéros 
    static void entourerBateauDeZeros(char[][] plateauAdverse, char[][] grilleTirs, int ligne, int colonne) {
        int minL = ligne, maxL = ligne;
        int minC = colonne, maxC = colonne;

        // Chercher vers le HAUT
        while (minL > 0 && plateauAdverse[minL - 1][colonne] == BatailleNavalefinale.TOUCHE) minL--;
        // Chercher vers le BAS
        while (maxL < BatailleNavalefinale.TAILLE - 1 && plateauAdverse[maxL + 1][colonne] == BatailleNavalefinale.TOUCHE) maxL++;
        // Chercher vers la GAUCHE
        while (minC > 0 && plateauAdverse[ligne][minC - 1] == BatailleNavalefinale.TOUCHE) minC--;
        // Chercher vers la DROITE
        while (maxC < BatailleNavalefinale.TAILLE - 1 && plateauAdverse[ligne][maxC + 1] == BatailleNavalefinale.TOUCHE) maxC++;

        // On parcourt une zone un peu plus large que le bateau
        for (int i = minL - 1; i <= maxL + 1; i++) {
            for (int j = minC - 1; j <= maxC + 1; j++) {
                if (i >= 0 && i < BatailleNavalefinale.TAILLE && j >= 0 && j < BatailleNavalefinale.TAILLE) {
                    if (grilleTirs[i][j] == BatailleNavalefinale.EAU) {
                        grilleTirs[i][j] = BatailleNavalefinale.RATE;
                    }
                }
            }
        }
    }
}
