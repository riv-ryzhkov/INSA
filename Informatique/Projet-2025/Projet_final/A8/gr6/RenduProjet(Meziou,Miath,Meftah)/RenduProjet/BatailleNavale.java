import java.util.Random;
import java.util.Scanner;

public class BatailleNavale {

    // =================================================================
    // =========== PARTIE DE MIATH : STRUCTURE DE BASE ET AFFICHAGE ====
    // =================================================================

    // Classe utilitaire pour la lecture clavier (remplace la simulation)
    public static class Lire {
        private static final Scanner sc = new Scanner(System.in);

        public static int i() {
            while (true) {
                try {
                    String line = sc.nextLine().trim();
                    return Integer.parseInt(line);
                } catch (Exception e) {
                    System.out.println("Entrée invalide. Entrez un entier :");
                }
            }
        }

        public static char c() {
            while (true) {
                String s = sc.nextLine().trim().toUpperCase();
                if (s.length() > 0) {
                    return s.charAt(0);
                }
                System.out.println("Entrée invalide. Entrez H ou V :");
            }
        }

        public static String s() {
            while (true) {
                String s = sc.nextLine().trim().toUpperCase();
                if (!s.isEmpty()) return s;
                System.out.println("Entrée invalide. Entrez une coordonnée (ex: A1) :");
            }
        }
    }

    // Conventions et constantes
    public static final int TAILLE = 10;
    public static final char EAU = '~';
    public static final char NAVIRE = 'N';
    public static final char TIRE_RATE = 'O';
    public static final char TIRE_TOUCHE = 'X';
    public static final char NAVIRE_COULE = '#';

    // Les grilles des deux joueurs (Tableaux 2D)
    public static char[][] grilleJ1 = new char[TAILLE][TAILLE];
    public static char[][] grilleTirsJ1 = new char[TAILLE][TAILLE];
    public static char[][] grilleJ2 = new char[TAILLE][TAILLE];
    public static char[][] grilleTirsJ2 = new char[TAILLE][TAILLE];

    // Flotte
    public static final int[] TAILLES_NAVIRES = {4, 3, 3, 2, 2, 2, 1, 1, 1, 1};
    public static final String[] NOMS_NAVIRES = {"Cuirassé", "Croiseur 1", "Croiseur 2", "Destroyer 1", "Destroyer 2", "Destroyer 3", "Torpilleur 1", "Torpilleur 2", "Torpilleur 3", "Torpilleur 4"};

    // --- Initialisation des Grilles ---
    public static void initialiserGrilles(char[][] grille) {
        for (int i = 0; i < TAILLE; i++) {
            for (int j = 0; j < TAILLE; j++) {
                grille[i][j] = EAU;
            }
        }
    }

    // --- Affichage des Plateaux ---
    public static void afficherGrilleNavires(char[][] grille) {
        System.out.println("\n  A B C D E F G H I J");
        for (int i = 0; i < TAILLE; i++) {
            // Alignement pour les nombres à deux chiffres (10)
            System.out.print((i + 1 < 10 ? " " : "") + (i + 1) + " ");
            for (int j = 0; j < TAILLE; j++) {
                System.out.print(grille[i][j] + " ");
            }
            System.out.println();
        }
    }

    public static void afficherGrilleTirs(char[][] grilleTirs) {
        System.out.println("\n  A B C D E F G H I J (Votre grille de tirs sur l'adversaire)");
        for (int i = 0; i < TAILLE; i++) {
            System.out.print((i + 1 < 10 ? " " : "") + (i + 1) + " ");
            for (int j = 0; j < TAILLE; j++) {
                System.out.print(grilleTirs[i][j] + " ");
            }
            System.out.println();
        }
    }

    // --- Placement Manuel des Navires ---
    public static int charToIndex(char c) {
        return Character.toUpperCase(c) - 'A';
    }

    // Vérifie si un placement est valide (limites, chevauchement, sans contact)
    public static boolean estPlacementValide(char[][] grille, int ligne, int col, int taille, char orientation) {
        // 1. Limites
        if (col < 0 || col >= TAILLE || ligne < 0 || ligne >= TAILLE) return false;

        if (orientation == 'H' && (col + taille > TAILLE)) return false;
        if (orientation == 'V' && (ligne + taille > TAILLE)) return false;

        // 2. Chevauchement et Contact (règle des "sans contact" incluse)
        int maxLigne = ligne + (orientation == 'V' ? taille : 1);
        int maxCol = col + (orientation == 'H' ? taille : 1);

        for (int i = ligne - 1; i <= maxLigne; i++) {
            for (int j = col - 1; j <= maxCol; j++) {
                if (i >= 0 && i < TAILLE && j >= 0 && j < TAILLE) {
                    if (grille[i][j] == NAVIRE) {
                        return false;
                    }
                }
            }
        }
        return true;
    }

    public static void placerNavire(char[][] grille, int ligne, int col, int taille, char orientation) {
        if (orientation == 'H') {
            for (int j = 0; j < taille; j++) {
                grille[ligne][col + j] = NAVIRE;
            }
        } else { // 'V'
            for (int i = 0; i < taille; i++) {
                grille[ligne + i][col] = NAVIRE;
            }
        }
    }

    // Boucle de placement pour un joueur
    public static void placerTousLesNavires(char[][] grille, String nomJoueur) {
        initialiserGrilles(grille);

        for (int k = 0; k < TAILLES_NAVIRES.length; k++) {
            int taille = TAILLES_NAVIRES[k];
            String nom = NOMS_NAVIRES[k];
            boolean placementReussi = false;

            while (!placementReussi) {
                afficherGrilleNavires(grille);
                System.out.println("Placez le " + nom + " (Taille: " + taille + ")");
                System.out.println("Entrez les coordonnées (ex: A1):");
                String coord = Lire.s();
                System.out.println("Entrez l'orientation (H pour horizontal, V pour vertical):");
                char orientation = Lire.c();

                if (coord.length() < 2 || (orientation != 'H' && orientation != 'V')) {
                    afficherMessage("Erreur de format. Veuillez réessayer.");
                    continue;
                }

                int col = charToIndex(coord.charAt(0));
                int ligne;
                try {
                    ligne = Integer.parseInt(coord.substring(1)) - 1;
                } catch (NumberFormatException e) {
                    afficherMessage("Coordonnée de ligne invalide. Réessayez.");
                    continue;
                }

                if (estPlacementValide(grille, ligne, col, taille, orientation)) {
                    placerNavire(grille, ligne, col, taille, orientation);
                    placementReussi = true;
                } else {
                    afficherMessage("Placement invalide! Chevauchement ou contact non autorisé. Réessayez.");
                }
            }
        }
        afficherMessage("Tous les navires de " + nomJoueur + " sont placés!");
    }

    // --- Messages Simples de Jeu ---
    public static void afficherMessage(String message) {
        System.out.println(">>> " + message + " <<<");
    }

    // =================================================================
    // =========== PARTIE DE MEFTAH : GESTION DU JEU ET LOGIQUE ========
    // =================================================================

    // --- Robustesse (Validation des entrées) ---
    public static boolean verifierTir(char[][] grilleTirs, int ligne, int col) {
        if (ligne < 0 || ligne >= TAILLE || col < 0 || col >= TAILLE) {
            afficherMessage("Coordonnées hors grille !");
            return false;
        }
        if (grilleTirs[ligne][col] != EAU) {
            afficherMessage("Case déjà ciblée !");
            return false;
        }
        return true;
    }

    public static boolean verifierPlacement(char[][] grille, int ligne, int col, int taille, char orientation) {
        return estPlacementValide(grille, ligne, col, taille, orientation);
    }

    // Gère un tir et met à jour les deux grilles
    // Retourne 1 (Touché), 0 (Raté), 2 (Coulé/Victoire), -1 (Invalide)
    public static int executerTir(char[][] grilleAdversaire, char[][] grilleTirs, int ligne, int col, boolean isIA) {

        if (!verifierTir(grilleTirs, ligne, col)) {
            return -1;
        }

        // Met à jour l'historique des tirs de l'IA sur le joueur (Heatmap)
        if (isIA && grilleAdversaire == grilleJ1) {
            mettreAJourHistoriqueTir(ligne, col);
        }

        if (grilleAdversaire[ligne][col] == NAVIRE) {
            // Touché
            grilleAdversaire[ligne][col] = TIRE_TOUCHE;
            grilleTirs[ligne][col] = TIRE_TOUCHE;

            // Est-ce que le navire est coulé (autour du point touché) ?
            if (estCoule(grilleAdversaire, ligne, col)) {
                // Si la victoire s'en suit :
                if (verifierVictoire(grilleAdversaire)) {
                    afficherMessage("VICTOIRE !");
                    return 2;
                } else {
                    afficherMessage("Touché et COULÉ !");
                    return 1;
                }
            } else {
                // Si touché mais pas coulé
                if (verifierVictoire(grilleAdversaire)) {
                    afficherMessage("VICTOIRE !");
                    return 2;
                } else {
                    afficherMessage("TOUCHÉ !");
                    return 1;
                }
            }

        } else {
            // Raté (À l'eau)
            grilleAdversaire[ligne][col] = TIRE_RATE;
            grilleTirs[ligne][col] = TIRE_RATE;
            afficherMessage("À l'EAU ! (Raté)");
            return 0;
        }
    }

    // Vérifie si un navire est coulé (en regardant les segments possibles contenant la case touchée)
    public static boolean estCoule(char[][] grille, int ligneTouchee, int colTouchee) {
        for (int taille : TAILLES_NAVIRES) {
            for (int dir = 0; dir < 2; dir++) { // 0: Horizontal, 1: Vertical
                for (int offset = -(taille - 1); offset <= 0; offset++) {
                    int startLigne = ligneTouchee + (dir == 1 ? offset : 0);
                    int startCol = colTouchee + (dir == 0 ? offset : 0);

                    if (startLigne < 0 || startCol < 0) continue;
                    if (dir == 0 && startCol + taille > TAILLE) continue;
                    if (dir == 1 && startLigne + taille > TAILLE) continue;

                    boolean contientLaCase = false;
                    boolean auMoinsUnIntact = false;
                    boolean segmentPossible = true;

                    for (int k = 0; k < taille; k++) {
                        int currLigne = startLigne + (dir == 1 ? k : 0);
                        int currCol = startCol + (dir == 0 ? k : 0);
                        char val = grille[currLigne][currCol];

                        if (currLigne == ligneTouchee && currCol == colTouchee) contientLaCase = true;

                        // On considère qu'un segment est un navire potentiel si ses cases sont NAVIRE, TIRE_TOUCHE ou NAVIRE_COULE
                        if (val != NAVIRE && val != TIRE_TOUCHE && val != NAVIRE_COULE) {
                            segmentPossible = false;
                            break;
                        }
                        // Si une case est encore NAVIRE (intact), le segment n'est pas entièrement touché
                        if (val == NAVIRE) {
                            auMoinsUnIntact = true;
                        }
                    }

                    if (segmentPossible && contientLaCase && !auMoinsUnIntact) {
                        // Marquer le navire comme coulé
                        for (int k = 0; k < taille; k++) {
                            int currLigne = startLigne + (dir == 1 ? k : 0);
                            int currCol = startCol + (dir == 0 ? k : 0);
                            grille[currLigne][currCol] = NAVIRE_COULE;
                        }
                        return true;
                    }
                }
            }
        }
        return false;
    }

    // --- Gestion de la Fin de Partie ---
    public static boolean verifierVictoire(char[][] grilleAdversaire) {
        for (int i = 0; i < TAILLE; i++) {
            for (int j = 0; j < TAILLE; j++) {
                // Si il reste une case navire intact ou touchée -> pas encore victoire
                if (grilleAdversaire[i][j] == NAVIRE || grilleAdversaire[i][j] == TIRE_TOUCHE) {
                    return false;
                }
            }
        }
        return true;
    }

    // --- Mode Joueur contre Joueur (JcJ Local) ---
    public static void jouerCoupHumain(char[][] grilleAdversaire, char[][] grilleTirs, String nomJoueur) {
        boolean continuer = true;
        while (continuer) {
            afficherGrilleTirs(grilleTirs);
            System.out.println(nomJoueur + ", où voulez-vous tirer (ex: A1) ?");
            String coord = Lire.s();

            if (coord.length() < 2) {
                System.out.println("Format invalide.");
                continue;
            }

            int col = charToIndex(coord.charAt(0));
            int ligne;
            try {
                ligne = Integer.parseInt(coord.substring(1)) - 1;
            } catch (NumberFormatException e) {
                afficherMessage("Coordonnée de ligne invalide. Réessayez.");
                continue;
            }

            int resultat = executerTir(grilleAdversaire, grilleTirs, ligne, col, false);
            if (resultat == -1) {
                // invalide -> rejouer
                continue;
            } else if (resultat == 1) {
                // touché -> le joueur rejoue (boucle continue)
                if (verifierVictoire(grilleAdversaire)) {
                    continuer = false;
                } else {
                    afficherMessage(nomJoueur + " rejoue !");
                    // boucle continue ; on laisse le joueur saisir une nouvelle coordonnée
                }
            } else if (resultat == 2) {
                // victoire
                continuer = false;
            } else { // resultat == 0 : raté -> fin du tour
                continuer = false;
            }
        }
    }

    // Boucle Principale du Jeu (Mode JcJ)
    public static void modeJoueurContreJoueur() {
        System.out.println("--- MODE JOUEUR CONTRE JOUEUR LOCAL ---");

        initialiserGrilles(grilleTirsJ1);
        initialiserGrilles(grilleTirsJ2);

        placerTousLesNavires(grilleJ1, "Joueur 1");
        placerTousLesNavires(grilleJ2, "Joueur 2");

        boolean jeuFini = false;
        int tour = 1;

        while (!jeuFini) {
            System.out.println("\n===== TOUR " + tour + " =====");

            // Tour du Joueur 1
            afficherMessage("Au tour de Joueur 1.");
            jouerCoupHumain(grilleJ2, grilleTirsJ1, "Joueur 1");
            if (verifierVictoire(grilleJ2)) {
                afficherMessage("Joueur 1 a gagné !");
                jeuFini = true;
                break;
            }

            System.out.println("\nAppuyez sur Entrée pour passer au Joueur 2...");
            Lire.s();

            // Tour du Joueur 2
            afficherMessage("Au tour de Joueur 2.");
            jouerCoupHumain(grilleJ1, grilleTirsJ2, "Joueur 2");
            if (verifierVictoire(grilleJ1)) {
                afficherMessage("Joueur 2 a gagné !");
                jeuFini = true;
                break;
            }

            System.out.println("\nAppuyez sur Entrée pour passer au Joueur 1...");
            Lire.s();

            tour++;
        }

        afficherMessage("--- FIN DE PARTIE ---");
    }

    // =================================================================
    // =========== PARTIE DE MEZIOU : IA, HEATMAP ET AIDE À LA DÉCISION =
    // =================================================================

    private static Random rand = new Random();

    // Historique des tirs de l'IA sur le joueur (pour la heatmap)
    public static int[][] historiqueTirsJoueur = new int[TAILLE][TAILLE];

    // Variables pour l'IA Chasse-Ciblage
    private static int derniereLigneTouchee = -1;
    private static int derniereColTouchee = -1;
    private static boolean estEnChasse = false;

    // --- IA Simple (Tir Aléatoire) ---
    public static int[] tirerAleatoirement(char[][] grilleTirs) {
        int ligne, col;
        do {
            ligne = rand.nextInt(TAILLE);
            col = rand.nextInt(TAILLE);
        } while (grilleTirs[ligne][col] != EAU);
        return new int[]{ligne, col};
    }

    // --- IA Avancée (Chasse-Ciblage) ---
    public static int[] tirerChasseCiblage(char[][] grilleTirs) {
        if (estEnChasse && derniereLigneTouchee >= 0) {
            int[][] directions = {{0, 1}, {0, -1}, {1, 0}, {-1, 0}};

            for (int[] dir : directions) {
                int ligne = derniereLigneTouchee + dir[0];
                int col = derniereColTouchee + dir[1];

                if (ligne >= 0 && ligne < TAILLE && col >= 0 && col < TAILLE && grilleTirs[ligne][col] == EAU) {
                    return new int[]{ligne, col};
                }
            }
            // Si on ne trouve rien, on sort du mode chasse
            estEnChasse = false;
        }

        return tirerAleatoirement(grilleTirs);
    }

    public static void mettreAJourEtatIA(int resultatTir, int ligne, int col) {
        if (resultatTir == 1) { // Touché
            derniereLigneTouchee = ligne;
            derniereColTouchee = col;
            estEnChasse = true;
        } else if (resultatTir == 0 || resultatTir == 2) {
            estEnChasse = false;
        }
    }

    // --- Mode Joueur contre Ordinateur (JcO) ---
    public static void modeJoueurContreOrdinateur() {
        System.out.println("--- MODE JOUEUR CONTRE ORDINATEUR ---");

        System.out.println("Choisissez le niveau d'IA : 1 (Aléatoire), 2 (Chasse-Ciblage)");
        int niveauIA = Lire.i();
        if (niveauIA != 1 && niveauIA != 2) niveauIA = 1;

        placerTousLesNavires(grilleJ1, "Joueur Humain");
        placerNaviresAleatoirement(grilleJ2);

        initialiserGrilles(grilleTirsJ1);
        initialiserGrilles(grilleTirsJ2);

        afficherMessage("Les navires de l'IA sont placés. Le jeu commence !");

        boolean jeuFini = false;
        int tour = 1;

        while (!jeuFini) {
            System.out.println("\n===== TOUR " + tour + " =====");

            // Tour du Joueur Humain (J1)
            afficherMessage("Au tour de VOUS. Tirs sur l'IA:");
            jouerCoupHumain(grilleJ2, grilleTirsJ1, "Joueur Humain");
            if (verifierVictoire(grilleJ2)) {
                afficherMessage("Vous avez gagné !");
                jeuFini = true;
                break;
            }

            // Affichage de l'analyse et de l'aide à la décision
            afficherHeatmap();
            suggererCoup();

            // Tour de l'Ordinateur (J2/IA)
            afficherMessage("\nAu tour de l'ORDINATEUR.");
            jouerCoupIA(grilleJ1, grilleTirsJ2, niveauIA);
            if (verifierVictoire(grilleJ1)) {
                afficherMessage("L'ordinateur a gagné !");
                jeuFini = true;
                break;
            }

            tour++;
        }
    }

    // Exécute le coup de l'IA (boucle pour gérer les rejoues)
    public static void jouerCoupIA(char[][] grilleAdversaire, char[][] grilleTirs, int niveauIA) {
        boolean continuer = true;
        while (continuer) {
            int[] coup;
            if (niveauIA == 2) coup = tirerChasseCiblage(grilleTirs);
            else coup = tirerAleatoirement(grilleTirs);

            int ligne = coup[0];
            int col = coup[1];

            afficherMessage("L'ordinateur tire en " + (char)('A' + col) + (ligne + 1));

            int resultat = executerTir(grilleAdversaire, grilleTirs, ligne, col, true);
            mettreAJourEtatIA(resultat, ligne, col);

            if (resultat == -1) {
                // improbable car IA choisit case libre, mais continue si invalide
                continue;
            } else if (resultat == 1) {
                // touché -> IA rejoue (boucle continue)
                if (verifierVictoire(grilleAdversaire)) {
                    continuer = false;
                } else {
                    afficherMessage("L'IA rejoue !");
                }
            } else if (resultat == 2) {
                // victoire
                continuer = false;
            } else { // 0: raté
                continuer = false;
            }
        }
    }

    // Placement aléatoire pour l'ordinateur
    public static void placerNaviresAleatoirement(char[][] grille) {
        initialiserGrilles(grille);
        for (int taille : TAILLES_NAVIRES) {
            boolean placementReussi = false;
            int essais = 0;
            while (!placementReussi && essais < 1000) { // limite de sauvegarde
                essais++;
                int ligne = rand.nextInt(TAILLE);
                int col = rand.nextInt(TAILLE);
                char orientation = rand.nextBoolean() ? 'H' : 'V';

                if (verifierPlacement(grille, ligne, col, taille, orientation)) {
                    placerNavire(grille, ligne, col, taille, orientation);
                    placementReussi = true;
                }
            }
            if (!placementReussi) {
                throw new RuntimeException("Impossible de placer un navire aléatoirement après plusieurs essais.");
            }
        }
    }

    // --- Outils d'Analyse ---
    public static void mettreAJourHistoriqueTir(int ligne, int col) {
        if (ligne >= 0 && ligne < TAILLE && col >= 0 && col < TAILLE) {
            historiqueTirsJoueur[ligne][col]++;
        }
    }

    // Affiche la Heatmap
    public static void afficherHeatmap() {
        System.out.println("\n--- HEATMAP (Densité de tirs de l'IA sur votre plateau) ---");
        System.out.println("  A B C D E F G H I J");
        for (int i = 0; i < TAILLE; i++) {
            System.out.print((i + 1 < 10 ? " " : "") + (i + 1) + " ");
            for (int j = 0; j < TAILLE; j++) {
                System.out.print(historiqueTirsJoueur[i][j] + " ");
            }
            System.out.println();
        }
    }

    // Outil de suggestion de coups
    public static void suggererCoup() {
        afficherMessage("--- SUGGESTION DE COUP ---");

        // Logique simplifiée : cibler autour d'un hit non coulé
        for (int i = 0; i < TAILLE; i++) {
            for (int j = 0; j < TAILLE; j++) {
                if (grilleTirsJ1[i][j] == TIRE_TOUCHE) {
                    int[][] directions = {{0, 1}, {0, -1}, {1, 0}, {-1, 0}};
                    for (int[] dir : directions) {
                        int ligne = i + dir[0];
                        int col = j + dir[1];
                        if (ligne >= 0 && ligne < TAILLE && col >= 0 && col < TAILLE && grilleTirsJ1[ligne][col] == EAU) {
                            afficherMessage("Suggestion : Tirez en " + (char)('A' + col) + (ligne + 1) + " (Vise un navire touché)");
                            return;
                        }
                    }
                }
            }
        }

        int[] suggestion = tirerAleatoirement(grilleTirsJ1);
        afficherMessage("Suggestion : Tirez en " + (char)('A' + suggestion[1]) + (suggestion[0] + 1) + " (Tir aléatoire dans une zone vierge)");
    }

    // =================================================================
    // =========== POINT D'ENTRÉE PRINCIPAL (CLASSE PRINCIPALE) ========
    // =================================================================

    public static void main(String[] args) {
        System.out.println("Démarrage du projet de Bataille Navale.");
        System.out.println("Veuillez choisir votre mode de jeu : ");
        System.out.println("1. Joueur contre Joueur (local)");
        System.out.println("2. Joueur contre Ordinateur (IA)");

        int choix = Lire.i();

        if (choix == 1) {
            modeJoueurContreJoueur();
        } else if (choix == 2) {
            modeJoueurContreOrdinateur();
        } else {
            afficherMessage("Choix invalide. Le jeu se termine.");
        }
    }
}
