package insa.bataillenavale.avance;

import java.util.ArrayList;

/**
 * [NOUVEAU] : Classe pour générer et afficher une heatmap des tirs
 * 
 * La heatmap montre la densité des tirs de l'adversaire sur la grille
 * 
 * L'affichage utilise des symboles pour représenter la chaleur :
 *   · (point)     = 0 tir
 *   ░ (clair)     = 1-2 tirs
 *   ▒ (moyen)     = 3-4 tirs  
 *   ▓ (foncé)     = 5+ tirs
 *
 * Utilisation :
 *   Heatmap hm = new Heatmap();
 *   hm.mettreAJour(historiqueTirsAdverse);
 *   hm.afficher();
 */
public class Heatmap {

    // [NOUVEAU] : Grille 10x10 comptant le nombre de tirs par case
    private int[][] densite;
    
    // [NOUVEAU] : Valeur maximale dans la grille (pour normaliser l'affichage)
    private int maxDensite;

    /**
     * [NOUVEAU] : Constructeur - initialise une heatmap vide
     */
    public Heatmap() {
        this.densite = new int[10][10];
        this.maxDensite = 0;
        // Initialisation à 0 (pas de tirs)
        for (int i = 0; i < 10; i++) {
            for (int j = 0; j < 10; j++) {
                densite[i][j] = 0;
            }
        }
    }

    /**
     * [NOUVEAU] : Met à jour la heatmap à partir d'un historique de tirs
     * 
     * Parcourt tous les tirs de l'historique et incrémente le compteur
     * pour chaque case tirée.
     * 
     * @param historique l'historique des tirs de l'adversaire
     */
    public void mettreAJour(Historique historique) {
        // Réinitialiser la grille
        for (int i = 0; i < 10; i++) {
            for (int j = 0; j < 10; j++) {
                densite[i][j] = 0;
            }
        }
        maxDensite = 0;

        // Parcourir tous les tirs
        ArrayList<Historique.TirHistorique> tirs = historique.getTirs();
        for (Historique.TirHistorique tir : tirs) {
            int col = tir.getColonne() - 'A';  // Convertir 'A'-'J' en 0-9
            int lig = tir.getLigne();
            
            if (col >= 0 && col < 10 && lig >= 0 && lig < 10) {
                densite[lig][col]++;
                if (densite[lig][col] > maxDensite) {
                    maxDensite = densite[lig][col];
                }
            }
        }
    }

    /**
     * [NOUVEAU] : Enregistre un tir directement (sans passer par un historique)
     * 
     * @param colonne la colonne du tir (A-J)
     * @param ligne la ligne du tir (0-9)
     */
    public void enregistrerTir(char colonne, int ligne) {
        int col = colonne - 'A';
        if (col >= 0 && col < 10 && ligne >= 0 && ligne < 10) {
            densite[ligne][col]++;
            if (densite[ligne][col] > maxDensite) {
                maxDensite = densite[ligne][col];
            }
        }
    }

    /**
     * [NOUVEAU] : Affiche la heatmap en console avec des symboles graphiques.
     */
    public void afficher() {
        System.out.println("\n============ HEATMAP DES TIRS ADVERSES ============");
        System.out.println("Légende : · = 0 | 1 = faible | 2 = moyen | 3+ = élevé");
        System.out.println();
        
        // En-tête des colonnes
        System.out.print("    ");
        for (int j = 0; j < 10; j++) {
            System.out.print(" " + (char)('A' + j) + " ");
        }
        System.out.println();
        
        // Ligne de séparation
        System.out.print("   +");
        for (int j = 0; j < 10; j++) {
            System.out.print("---");
        }
        System.out.println("+");

        // Affichage de chaque ligne
        for (int i = 0; i < 10; i++) {
            // Numéro de ligne (1-10)
            System.out.printf("%2d |", (i + 1));
            
            for (int j = 0; j < 10; j++) {
                int valeur = densite[i][j];
                String symbole = getSymbole(valeur);
                System.out.print(" " + symbole + " ");
            }
            System.out.println("|");
        }

        // Ligne de séparation finale
        System.out.print("   +");
        for (int j = 0; j < 10; j++) {
            System.out.print("---");
        }
        System.out.println("+");
        System.out.println("===================================================\n");
    }

    /**
     * [NOUVEAU] : Affiche la heatmap avec les valeurs numériques.
     * Plus précis que l'affichage avec symboles.
     */
    public void afficherNumerique() {
        System.out.println("\n========== HEATMAP NUMERIQUE (nb de tirs) ==========");
        
        // En-tête des colonnes
        System.out.print("    ");
        for (int j = 0; j < 10; j++) {
            System.out.print(" " + (char)('A' + j) + " ");
        }
        System.out.println();
        
        // Ligne de séparation
        System.out.print("   +");
        for (int j = 0; j < 10; j++) {
            System.out.print("---");
        }
        System.out.println("+");

        // Affichage de chaque ligne
        for (int i = 0; i < 10; i++) {
            System.out.printf("%2d |", (i + 1));
            for (int j = 0; j < 10; j++) {
                if (densite[i][j] == 0) {
                    System.out.print(" · ");
                } else {
                    System.out.printf("%2d ", densite[i][j]);
                }
            }
            System.out.println("|");
        }

        // Ligne de séparation finale
        System.out.print("   +");
        for (int j = 0; j < 10; j++) {
            System.out.print("---");
        }
        System.out.println("+");
        System.out.println("====================================================\n");
    }

    /**
     * [NOUVEAU] : Retourne le symbole correspondant à une densité
     * 
     * @param valeur le nombre de tirs sur cette case
     * @return le symbole à afficher
     */
    private String getSymbole(int valeur) {
        if (valeur == 0) {
            return "·";  // Aucun tir
        } else if (valeur == 1) {
            return "1";  // Faible
        } else if (valeur == 2) {
            return "2";  // Moyen
        } else {
            return "X";  // Élevé (3+)
        }
    }

    /**
     * [NOUVEAU] : Retourne la densité d'une case spécifique
     * 
     * @param colonne la colonne (A-J)
     * @param ligne la ligne (0-9)
     * @return le nombre de tirs sur cette case
     */
    public int getDensite(char colonne, int ligne) {
        int col = colonne - 'A';
        if (col >= 0 && col < 10 && ligne >= 0 && ligne < 10) {
            return densite[ligne][col];
        }
        return 0;
    }

    /**
     * [NOUVEAU] : Retourne la grille de densité complète
     * @return tableau 2D des densités
     */
    public int[][] getGrilleDensite() {
        return densite;
    }

    /**
     * [NOUVEAU] : Trouve les zones les plus "chaudes" (plus tirées)
     * Utile pour savoir où l'adversaire concentre ses tirs
     * 
     * @param n le nombre de cases à retourner
     * @return une description des n cases les plus tirées
     */
    public String getZonesChaudes(int n) {
        StringBuilder sb = new StringBuilder();
        sb.append("Zones les plus visées par l'adversaire :\n");
        
        // Créer une liste de toutes les cases avec leur densité
        ArrayList<int[]> cases = new ArrayList<>();
        for (int i = 0; i < 10; i++) {
            for (int j = 0; j < 10; j++) {
                if (densite[i][j] > 0) {
                    cases.add(new int[]{i, j, densite[i][j]});
                }
            }
        }
        
        // Trier par densité décroissante (tri simple)
        cases.sort((a, b) -> b[2] - a[2]);
        
        // Afficher les n premières
        int count = Math.min(n, cases.size());
        for (int i = 0; i < count; i++) {
            int[] c = cases.get(i);
            char col = (char)('A' + c[1]);
            int lig = c[0] + 1;
            sb.append("  ").append(col).append(lig).append(" : ").append(c[2]).append(" tir(s)\n");
        }
        
        if (cases.isEmpty()) {
            sb.append("  (aucun tir enregistré)\n");
        }
        
        return sb.toString();
    }
}