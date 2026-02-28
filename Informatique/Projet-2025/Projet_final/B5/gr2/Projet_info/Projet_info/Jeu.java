import java.util.Random;

public class Jeu {
    
    // État IA difficile
    static boolean iaAUnCible = false;
    static int[][] iaFile = new int[BatailleNavalefinale.TAILLE * BatailleNavalefinale.TAILLE][2];
    static int iaDebutFile = 0, iaFinFile = 0;
    
    static Random random = new Random();

    static void iaReinitialiserCible() {
        iaAUnCible = false;
        iaDebutFile = 0;
        iaFinFile = 0;
    }

    // Affiche les statistiques du jeu
    static void afficherStatistiques(int joueur, char[][] plateauJoueur, char[][] plateauAdversaire,
                                     char[][] tirsJoueur, char[][] tirsAdversaire) {
        int casesRestantesJoueur = Plateau.compterCasesNavires(plateauJoueur);
        int casesToucheesParAdversaire = Plateau.compterCasesTouchees(tirsAdversaire);
        int casesRestantesAdversaire = Plateau.compterCasesNavires(plateauAdversaire);
        int casesToucheesParJoueur = Plateau.compterCasesTouchees(tirsJoueur);
       
        System.out.println("\n--- STATISTIQUES ---");
        System.out.println("VOS NAVIRES : " + casesRestantesJoueur + " cases restantes | " + casesToucheesParAdversaire + " touchées");
        System.out.println("ADVERSAIRE  : " + casesRestantesAdversaire + " cases restantes | " + casesToucheesParJoueur + " touchées\n");
        
				System.out.println("Détail VOS NAVIRES (restants / départ) :");
		int cuirassesRestants = Plateau.compterNaviresRestantsParTaille(plateauJoueur, 4, Plateau.NB_CUIRASSES);
		int croiseursRestants = Plateau.compterNaviresRestantsParTaille(plateauJoueur, 3, Plateau.NB_CROISEURS);
		int destroyersRestants = Plateau.compterNaviresRestantsParTaille(plateauJoueur, 2, Plateau.NB_DESTROYERS);
		int torpilleursRestants = Plateau.compterNaviresRestantsParTaille(plateauJoueur, 1, Plateau.NB_TORPILLEURS);

		System.out.println("  Cuirassé (4 cases) : " + cuirassesRestants + " / " + Plateau.NB_CUIRASSES);
		System.out.println("  Croiseurs (3 cases): " + croiseursRestants + " / " + Plateau.NB_CROISEURS);
		System.out.println("  Destroyers (2 cases): " + destroyersRestants + " / " + Plateau.NB_DESTROYERS);
		System.out.println("  Torpilleurs (1 case): " + torpilleursRestants + " / " + Plateau.NB_TORPILLEURS);

		System.out.println("Détail NAVIRES ADVERSAIRE (restants / départ) :");
		cuirassesRestants = Plateau.compterNaviresRestantsParTaille(plateauAdversaire, 4, Plateau.NB_CUIRASSES);
		croiseursRestants = Plateau.compterNaviresRestantsParTaille(plateauAdversaire, 3, Plateau.NB_CROISEURS);
		destroyersRestants = Plateau.compterNaviresRestantsParTaille(plateauAdversaire, 2, Plateau.NB_DESTROYERS);
		torpilleursRestants = Plateau.compterNaviresRestantsParTaille(plateauAdversaire, 1, Plateau.NB_TORPILLEURS);

		System.out.println("  Cuirassés (4 cases) : " + cuirassesRestants + " / " + Plateau.NB_CUIRASSES);
		System.out.println("  Croiseurs (3 cases) : " + croiseursRestants + " / " + Plateau.NB_CROISEURS);
		System.out.println("  Destroyers (2 cases) : " + destroyersRestants + " / " + Plateau.NB_DESTROYERS);
		System.out.println("  Torpilleurs (1 case) : " + torpilleursRestants + " / " + Plateau.NB_TORPILLEURS);

    }

    // Gère la partie complète
    static void jouerPartie(boolean contreOrdinateur, int difficulte, 
                           char[][] plateauJ1, char[][] plateauJ2,
                           char[][] tirsJ1, char[][] tirsJ2) {
        int joueurActuel = 1;
        boolean partieTerminee = false;
       
        while (!partieTerminee) {
            System.out.println("\n\n=== TOUR DU JOUEUR " + joueurActuel + " ===");
           
            if (joueurActuel == 1) {
                // Tour du joueur 1
                afficherStatistiques(1, plateauJ1, plateauJ2, tirsJ1, tirsJ2);
                System.out.println("\nVos tirs sur l'adversaire:");
                Plateau.afficherPlateau(tirsJ1);

                boolean rejoue = tirerCoup(plateauJ2, tirsJ1);

                if (Plateau.tousNaviresCoulés(plateauJ2)) {
                    System.out.println("\n JOUEUR 1 GAGNE !");
                    partieTerminee = true;
                } else if (!rejoue) {
                    joueurActuel = 2;
                }

            } else { // joueurActuel == 2
                if (contreOrdinateur) {
                    // Tour de l'ordinateur
                    System.out.println("\n\n--- TOUR DE L'ORDINATEUR ---\n");
                    afficherStatistiques(1, plateauJ1, plateauJ2, tirsJ1, tirsJ2);
                    System.out.println("\nL'ordinateur joue...");

                    boolean rejoue;
                    if (difficulte == 1) {
                        rejoue = tirerCoupOrdinateurFacile(plateauJ1, tirsJ2);
                    } else {
                        rejoue = tirerCoupOrdinateurDifficile(plateauJ1, tirsJ2);
                    }

                    System.out.println("\nAprès le tir de l'ordinateur : ");
                    Plateau.afficherPlateau(tirsJ2);
                    
                    if (Plateau.tousNaviresCoulés(plateauJ1)) {
                        System.out.println("\n L'ORDINATEUR GAGNE !");
                        partieTerminee = true;
                    } else if (!rejoue) {
                        joueurActuel = 1;
                    }

                } else {
                    // Tour du joueur 2 (mode Joueur vs Joueur)
                    afficherStatistiques(2, plateauJ2, plateauJ1, tirsJ2, tirsJ1);
                    System.out.println("\nVos tirs sur l'adversaire:");
                    Plateau.afficherPlateau(tirsJ2);

                    boolean rejoue = tirerCoup(plateauJ1, tirsJ2);

                    if (Plateau.tousNaviresCoulés(plateauJ1)) {
                        System.out.println("\n JOUEUR 2 GAGNE !");
                        partieTerminee = true;
                    } else if (!rejoue) {
                        joueurActuel = 1;
                    }
                }
            }
        }

        // Afficher les statistiques finales
        System.out.println("\n=== STATISTIQUES FINALES ===");
        if (joueurActuel == 1) {
            afficherStatistiques(1, plateauJ1, plateauJ2, tirsJ1, tirsJ2);
        } else {
            afficherStatistiques(2, plateauJ2, plateauJ1, tirsJ2, tirsJ1);
        }
    }

    // Effectue un tir (joueur humain)
    static boolean tirerCoup(char[][] plateauAdverse, char[][] grilleTirs) {
        System.out.print("\nLigne de tir (0-9): ");
        int ligne = Lire.i();
        System.out.print("Colonne de tir (0-9): ");
        int colonne = Lire.i();

        if (ligne < 0 || ligne >= BatailleNavalefinale.TAILLE || colonne < 0 || colonne >= BatailleNavalefinale.TAILLE) {
            System.out.println("Coordonnées invalides !");
            return true;
        }

        if (grilleTirs[ligne][colonne] != BatailleNavalefinale.EAU) {
            System.out.println("Vous avez déjà tiré ici !");
            return true;
        }

        if (plateauAdverse[ligne][colonne] == BatailleNavalefinale.NAVIRE) {
            System.out.println("TOUCHÉ !");
            plateauAdverse[ligne][colonne] = BatailleNavalefinale.TOUCHE;
            grilleTirs[ligne][colonne] = BatailleNavalefinale.TOUCHE;

            if (Plateau.bateauCoule(plateauAdverse, ligne, colonne)) {
                System.out.println("BATEAU COULÉ !");
                Plateau.entourerBateauDeZeros(plateauAdverse, grilleTirs, ligne, colonne);
            }

            return true;
        } else {
            System.out.println("À l'eau...");
            grilleTirs[ligne][colonne] = BatailleNavalefinale.RATE;
            return false;
        }
    }

    // Effectue un tir aléatoire (ordinateur facile)
    static boolean tirerCoupOrdinateurFacile(char[][] plateauAdverse, char[][] grilleTirs) {
        int ligne, colonne;
        do {
            ligne = random.nextInt(BatailleNavalefinale.TAILLE);
            colonne = random.nextInt(BatailleNavalefinale.TAILLE);
        } while (grilleTirs[ligne][colonne] != BatailleNavalefinale.EAU);

        System.out.println("L'ordinateur (facile) tire en [" + ligne + ", " + colonne + "]");

        if (plateauAdverse[ligne][colonne] == BatailleNavalefinale.NAVIRE) {
            System.out.println("L'ordinateur vous a TOUCHÉ !");
            plateauAdverse[ligne][colonne] = BatailleNavalefinale.TOUCHE;
            grilleTirs[ligne][colonne] = BatailleNavalefinale.TOUCHE;

            if (Plateau.bateauCoule(plateauAdverse, ligne, colonne)) {
                System.out.println("BATEAU COULÉ !");
                Plateau.entourerBateauDeZeros(plateauAdverse, grilleTirs, ligne, colonne);
            }
            return true;
        } else {
            System.out.println("L'ordinateur a raté...");
            grilleTirs[ligne][colonne] = BatailleNavalefinale.RATE;
            return false;
        }
    }

    // Effectue un tir ciblé (ordinateur difficile)
    static boolean tirerCoupOrdinateurDifficile(char[][] plateauAdverse, char[][] grilleTirs) {
        int ligne, colonne;

        // Si on a une cible, on pioche dans la file des cases à essayer
        while (iaAUnCible && iaDebutFile < iaFinFile) {
            ligne = iaFile[iaDebutFile][0];
            colonne = iaFile[iaDebutFile][1];
            iaDebutFile++;

            if (ligne >= 0 && ligne < BatailleNavalefinale.TAILLE &&
                colonne >= 0 && colonne < BatailleNavalefinale.TAILLE &&
                grilleTirs[ligne][colonne] == BatailleNavalefinale.EAU) {
                return iaTirerSurCase(plateauAdverse, grilleTirs, ligne, colonne, true);
            }
        }

        // Plus de cases en file ou pas de cible : tirer aléatoirement (phase chasse)
        iaReinitialiserCible();
        do {
            ligne = random.nextInt(BatailleNavalefinale.TAILLE);
            colonne = random.nextInt(BatailleNavalefinale.TAILLE);
        } while (grilleTirs[ligne][colonne] != BatailleNavalefinale.EAU);

        return iaTirerSurCase(plateauAdverse, grilleTirs, ligne, colonne, false);
    }

    // L'ordinateur tire sur une case
    static boolean iaTirerSurCase(char[][] plateauAdverse, char[][] grilleTirs, int ligne, int colonne, boolean depuisCiblage) {
        System.out.println("L'ordinateur (difficile) tire en [" + ligne + ", " + colonne + "]");

        if (plateauAdverse[ligne][colonne] == BatailleNavalefinale.NAVIRE) {
            System.out.println("L'ordinateur vous a TOUCHÉ !");
            plateauAdverse[ligne][colonne] = BatailleNavalefinale.TOUCHE;
            grilleTirs[ligne][colonne] = BatailleNavalefinale.TOUCHE;

            if (Plateau.bateauCoule(plateauAdverse, ligne, colonne)) {
                System.out.println("BATEAU COULÉ !");
                Plateau.entourerBateauDeZeros(plateauAdverse, grilleTirs, ligne, colonne);
                iaReinitialiserCible();
            } else {
                // Bateau non coulé : activer / continuer le ciblage
                iaAUnCible = true;

                // Ajouter les 4 cases adjacentes dans la file
                ajouterCaseCible(ligne - 1, colonne);
                ajouterCaseCible(ligne + 1, colonne);
                ajouterCaseCible(ligne, colonne - 1);
                ajouterCaseCible(ligne, colonne + 1);
            }

            return true;
        } else {
            System.out.println("L'ordinateur a raté...");
            grilleTirs[ligne][colonne] = BatailleNavalefinale.RATE;
            return false;
        }
    }

    // Ajoute une case à cibler dans la file
    static void ajouterCaseCible(int l, int c) {
        if (l >= 0 && l < BatailleNavalefinale.TAILLE && c >= 0 && c < BatailleNavalefinale.TAILLE) {
            iaFile[iaFinFile][0] = l;
            iaFile[iaFinFile][1] = c;
            iaFinFile++;
        }
    }
}
