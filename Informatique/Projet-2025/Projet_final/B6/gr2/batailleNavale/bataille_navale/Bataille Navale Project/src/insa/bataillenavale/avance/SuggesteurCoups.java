package insa.bataillenavale.avance;

import java.util.ArrayList;

import insa.bataillenavale.Bateau;

/**
 * [NOUVEAU] : Classe d'aide à la décision pour suggérer les meilleurs coups.
 * 
 * Cette classe analyse l'état actuel de la partie pour estimer les cases
 * les plus probables de contenir des bateaux adverses. Elle prend en compte :
 * 
 * 1. Les cases déjà tirées (à exclure)
 * 2. Les bateaux adverses déjà coulés (pour connaître ceux qui restent)
 * 3. Les contraintes de placement (taille des bateaux restants)
 * 4. La heatmap inverse (zones moins tirées = plus probables)
 * 
 * L'algorithme calcule une "carte de probabilité" où chaque case reçoit
 * un score basé sur le nombre de façons d'y placer les bateaux restants.
 * 
 * Utilisation :
 *   SuggesteurCoups sg = new SuggesteurCoups();
 *   sg.mettreAJour(historiqueMesTirs, bateauxRestantsAdverse);
 *   sg.afficherSuggestions(3);  // Affiche les 3 meilleures cases
 */
public class SuggesteurCoups {

    // [NOUVEAU] : Carte de probabilité 10x10
    // Chaque case contient un score : plus le score est élevé, plus
    // il est probable qu'un bateau s'y trouve
    private double[][] probabilites;
    
    // [NOUVEAU] : Grille des cases déjà jouées (true = déjà tirée)
    private boolean[][] casesJouees;
    
    // [NOUVEAU] : Liste des tailles des bateaux restants à trouver
    private ArrayList<Integer> taillesBateauxRestants;

    /**
     * [NOUVEAU] : Constructeur - initialise les structures de données.
     */
    public SuggesteurCoups() {
        this.probabilites = new double[10][10];
        this.casesJouees = new boolean[10][10];
        this.taillesBateauxRestants = new ArrayList<>();
        reinitialiser();
    }

    /**
     * [NOUVEAU] : Réinitialise le suggesteur pour une nouvelle partie.
     */
    public void reinitialiser() {
        for (int i = 0; i < 10; i++) {
            for (int j = 0; j < 10; j++) {
                probabilites[i][j] = 0.0;
                casesJouees[i][j] = false;
            }
        }
        taillesBateauxRestants.clear();
        
        // [MODIF] : TEMPORAIRE - 1 seul bateau pour les tests
        taillesBateauxRestants.add(3);  // Le croiseur test
        
        /* VERSION FINALE - Flotte complète : 1×4, 2×3, 3×2, 4×1
        taillesBateauxRestants.add(4);
        taillesBateauxRestants.add(3);
        taillesBateauxRestants.add(3);
        taillesBateauxRestants.add(2);
        taillesBateauxRestants.add(2);
        taillesBateauxRestants.add(2);
        taillesBateauxRestants.add(1);
        taillesBateauxRestants.add(1);
        taillesBateauxRestants.add(1);
        taillesBateauxRestants.add(1);
        */
    }

    /**
     * [NOUVEAU] : Met à jour le suggesteur avec l'état actuel de la partie.
     * 
     * @param historique l'historique de MES tirs (pas ceux de l'adversaire)
     * @param bateauxCoules liste des bateaux adverses déjà coulés
     */
    public void mettreAJour(Historique historique, Bateau[] bateauxAdverse) {
        // 1. Marquer les cases déjà jouées
        for (int i = 0; i < 10; i++) {
            for (int j = 0; j < 10; j++) {
                casesJouees[i][j] = false;
            }
        }
        
        for (Historique.TirHistorique tir : historique.getTirs()) {
            int col = tir.getColonne() - 'A';
            int lig = tir.getLigne();
            if (col >= 0 && col < 10 && lig >= 0 && lig < 10) {
                casesJouees[lig][col] = true;
            }
        }

        // 2. Déterminer les bateaux restants (non coulés)
        taillesBateauxRestants.clear();
        if (bateauxAdverse != null) {
            for (Bateau b : bateauxAdverse) {
                if (!b.estCoule()) {
                    taillesBateauxRestants.add(b.getTaille());
                }
            }
        } else {
            // Si on n'a pas accès aux bateaux, on suppose la flotte complète
            reinitialiserFlotte();
        }

        // 3. Calculer les probabilités
        calculerProbabilites();
    }

    /**
     * [NOUVEAU] : Version simplifiée qui prend juste l'historique.
     * Utile quand on n'a pas accès aux bateaux adverses.
     * 
     * @param historique l'historique de mes tirs
     */
    public void mettreAJourSimple(Historique historique) {
        // Marquer les cases déjà jouées
        for (int i = 0; i < 10; i++) {
            for (int j = 0; j < 10; j++) {
                casesJouees[i][j] = false;
            }
        }
        
        for (Historique.TirHistorique tir : historique.getTirs()) {
            int col = tir.getColonne() - 'A';
            int lig = tir.getLigne();
            if (col >= 0 && col < 10 && lig >= 0 && lig < 10) {
                casesJouees[lig][col] = true;
            }
        }

        // Calculer les probabilités avec la flotte supposée
        calculerProbabilites();
    }

    /**
     * [NOUVEAU] : Réinitialise la liste des bateaux à la flotte standard.
     */
    private void reinitialiserFlotte() {
        taillesBateauxRestants.clear();
        // [MODIF] : TEMPORAIRE - 1 seul bateau pour les tests
        // Pour la version finale, décommenter la flotte complète
        taillesBateauxRestants.add(3);  // Le croiseur test
        
        /* VERSION FINALE - Flotte complète :
        taillesBateauxRestants.add(4);
        taillesBateauxRestants.add(3);
        taillesBateauxRestants.add(3);
        taillesBateauxRestants.add(2);
        taillesBateauxRestants.add(2);
        taillesBateauxRestants.add(2);
        taillesBateauxRestants.add(1);
        taillesBateauxRestants.add(1);
        taillesBateauxRestants.add(1);
        taillesBateauxRestants.add(1);
        */
    }

    /**
     * [NOUVEAU] : Signale qu'un bateau de taille donnée a été coulé.
     * 
     * @param taille la taille du bateau coulé
     */
    public void bateauCoule(int taille) {
        taillesBateauxRestants.remove(Integer.valueOf(taille));
    }

    /**
     * [NOUVEAU] : Calcule la carte de probabilité.
     * 
     * Pour chaque case non jouée, on compte le nombre de façons
     * d'y placer chaque bateau restant (horizontalement ou verticalement).
     * Plus il y a de façons, plus la probabilité est élevée.
     */
    private void calculerProbabilites() {
        // Réinitialiser les probabilités
        for (int i = 0; i < 10; i++) {
            for (int j = 0; j < 10; j++) {
                probabilites[i][j] = 0.0;
            }
        }

        // Pour chaque taille de bateau restant
        for (int taille : taillesBateauxRestants) {
            
            // Essayer de placer horizontalement
            for (int i = 0; i < 10; i++) {
                for (int j = 0; j <= 10 - taille; j++) {
                    if (peutPlacerHorizontal(i, j, taille)) {
                        // Incrémenter le score de toutes les cases occupées
                        for (int k = 0; k < taille; k++) {
                            probabilites[i][j + k] += 1.0;
                        }
                    }
                }
            }

            // Essayer de placer verticalement
            for (int i = 0; i <= 10 - taille; i++) {
                for (int j = 0; j < 10; j++) {
                    if (peutPlacerVertical(i, j, taille)) {
                        // Incrémenter le score de toutes les cases occupées
                        for (int k = 0; k < taille; k++) {
                            probabilites[i + k][j] += 1.0;
                        }
                    }
                }
            }
        }

        // Les cases déjà jouées ont une probabilité de 0
        for (int i = 0; i < 10; i++) {
            for (int j = 0; j < 10; j++) {
                if (casesJouees[i][j]) {
                    probabilites[i][j] = 0.0;
                }
            }
        }
    }

    /**
     * [NOUVEAU] : Vérifie si on peut placer un bateau horizontalement.
     */
    private boolean peutPlacerHorizontal(int ligne, int colDebut, int taille) {
        for (int k = 0; k < taille; k++) {
            if (casesJouees[ligne][colDebut + k]) {
                return false;
            }
        }
        return true;
    }

    /**
     * [NOUVEAU] : Vérifie si on peut placer un bateau verticalement.
     */
    private boolean peutPlacerVertical(int ligDebut, int colonne, int taille) {
        for (int k = 0; k < taille; k++) {
            if (casesJouees[ligDebut + k][colonne]) {
                return false;
            }
        }
        return true;
    }

    /**
     * [NOUVEAU] : Affiche les n meilleures suggestions de tir.
     * 
     * @param n le nombre de suggestions à afficher
     */
    public void afficherSuggestions(int n) {
        System.out.println("\n========== SUGGESTIONS DE TIRS ==========");
        System.out.println("Cases les plus probables pour toucher :");
        
        ArrayList<int[]> meilleures = getMeilleuresCases(n);
        
        if (meilleures.isEmpty()) {
            System.out.println("  Aucune suggestion disponible.");
        } else {
            int rang = 1;
            for (int[] c : meilleures) {
                char col = (char)('A' + c[1]);
                int lig = c[0] + 1;
                double score = probabilites[c[0]][c[1]];
                System.out.printf("  %d. %c%d (score: %.0f)\n", rang, col, lig, score);
                rang++;
            }
        }
        System.out.println("==========================================\n");
    }

    /**
     * [NOUVEAU] : Retourne la meilleure case à jouer.
     * 
     * @return un tableau {ligne, colonne} de la meilleure case,
     *         ou null si aucune case disponible
     */
    public int[] getMeilleureCaseCoord() {
        ArrayList<int[]> meilleures = getMeilleuresCases(1);
        if (meilleures.isEmpty()) {
            return null;
        }
        return meilleures.get(0);
    }

    /**
     * [NOUVEAU] : Retourne la meilleure case sous forme de chaîne (ex: "A5").
     */
    public String getMeilleureCaseStr() {
        int[] coord = getMeilleureCaseCoord();
        if (coord == null) {
            return "?";
        }
        char col = (char)('A' + coord[1]);
        int lig = coord[0] + 1;
        return "" + col + lig;
    }

    /**
     * [NOUVEAU] : Retourne les n meilleures cases triées par score décroissant.
     */
    private ArrayList<int[]> getMeilleuresCases(int n) {
        ArrayList<int[]> cases = new ArrayList<>();
        
        // Collecter toutes les cases non jouées avec leur score
        for (int i = 0; i < 10; i++) {
            for (int j = 0; j < 10; j++) {
                if (!casesJouees[i][j] && probabilites[i][j] > 0) {
                    cases.add(new int[]{i, j});
                }
            }
        }
        
        // Trier par probabilité décroissante
        cases.sort((a, b) -> Double.compare(probabilites[b[0]][b[1]], probabilites[a[0]][a[1]]));
        
        // Retourner les n premières
        ArrayList<int[]> resultat = new ArrayList<>();
        for (int i = 0; i < Math.min(n, cases.size()); i++) {
            resultat.add(cases.get(i));
        }
        return resultat;
    }

    /**
     * [NOUVEAU] : Affiche la carte de probabilité complète.
     */
    public void afficherCarteProbabilite() {
        System.out.println("\n======= CARTE DE PROBABILITÉ (scores) =======");
        
        // En-tête des colonnes
        System.out.print("    ");
        for (int j = 0; j < 10; j++) {
            System.out.print("  " + (char)('A' + j) + " ");
        }
        System.out.println();
        
        // Ligne de séparation
        System.out.print("   +");
        for (int j = 0; j < 10; j++) {
            System.out.print("----");
        }
        System.out.println("+");

        // Affichage de chaque ligne
        for (int i = 0; i < 10; i++) {
            System.out.printf("%2d |", (i + 1));
            for (int j = 0; j < 10; j++) {
                if (casesJouees[i][j]) {
                    System.out.print("  X ");  // Case déjà jouée
                } else if (probabilites[i][j] == 0) {
                    System.out.print("  · ");  // Aucune probabilité
                } else {
                    System.out.printf("%3.0f ", probabilites[i][j]);
                }
            }
            System.out.println("|");
        }

        // Ligne de séparation finale
        System.out.print("   +");
        for (int j = 0; j < 10; j++) {
            System.out.print("----");
        }
        System.out.println("+");
        System.out.println("==============================================\n");
    }

    /**
     * [NOUVEAU] : Retourne le score de probabilité d'une case.
     */
    public double getScore(int ligne, int colonne) {
        if (ligne >= 0 && ligne < 10 && colonne >= 0 && colonne < 10) {
            return probabilites[ligne][colonne];
        }
        return 0.0;
    }

    /**
     * [NOUVEAU] : Retourne le nombre de bateaux restants à trouver.
     */
    public int getNbBateauxRestants() {
        return taillesBateauxRestants.size();
    }
}