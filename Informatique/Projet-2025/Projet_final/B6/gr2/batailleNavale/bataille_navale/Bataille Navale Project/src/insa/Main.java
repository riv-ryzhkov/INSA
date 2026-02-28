package insa;

import insa.bataillenavale.Bateau;
import insa.bataillenavale.Case;
import insa.bataillenavale.Joueur;
import insa.bataillenavale.avance.Difficulte;
import insa.bataillenavale.avance.Heatmap;
import insa.bataillenavale.avance.Historique;
import insa.bataillenavale.avance.IA;
import insa.bataillenavale.avance.SuggesteurCoups;
import insa.util.Lire;
import insa.util.Lire2;

/**
 * [NOUVEAU] : Classe principale du jeu de Bataille Navale.
 * 
 * Cette classe gère le déroulement complet d'une partie : - Affichage du menu
 * principal - Choix du mode de jeu (JvJ ou JvIA) - Placement des bateaux -
 * Alternance des tours - Gestion des outils d'analyse (heatmap, suggestions) -
 * Détection de la victoire
 * 
 * Pour lancer le jeu : exécuter la méthode main() de cette classe.
 * 
 * Modes disponibles : 1. Joueur contre Joueur (local) 2. Joueur contre IA (3
 * niveaux de difficulté)
 */
public class Main {

	// [NOUVEAU] : Compteur de tours
	private int numeroTour;

	private int nbBateau = 10;

	// [NOUVEAU] : Outils d'analyse
	private SuggesteurCoups suggesteur; // Suggesteur pour aider le joueur humain

	/////////// CONSTRUCTEURS /////////////////
	/**
	 * [NOUVEAU] : Constructeur - initialise les outils d'analyse.
	 */
	public Main() {
		this.suggesteur = new SuggesteurCoups();
	}

	/////////// METHODES & FONCTIONS /////////////////
	/**
	 * [NOUVEAU] : Point d'entrée du programme.
	 */
	public static void main(String[] args) {
		Main jeu = new Main();
		jeu.demarrer();
	}

	/**
	 * [NOUVEAU] : Démarre le jeu et affiche le menu principal.
	 */
	public void demarrer() {
		afficherTitre();

		afficherMenuNbBateaux();
		nbBateau = Lire.entierCompris(2, 10);

		boolean continuer = true;
		while (continuer) {
			afficherMenuPrincipal();
			int choix = Lire.entierCompris(1, 4);

			switch (choix) {
			case 1:
				lancerPartieJvJ();
				break;
			case 2:
				lancerPartieJvIA();
				break;
			case 3:
				afficherRegles();
				break;
			case 4:
				continuer = false;
				System.out.println("\nMerci d'avoir joué !");
				break;
			case 5:
				lancerPartieIAvIA();
				break;
			}
		}
	}

	/**
	 * [NOUVEAU] : Affiche le titre du jeu
	 */
	private void afficherTitre() {
		System.out.println();
		System.out.println("╔══════════════════════════════════════════════════════════════╗");
		System.out.println("║                                                              ║");
		System.out.println("║                     BATAILLE NAVALE                          ║");
		System.out.println("║                                                              ║");
		System.out.println("╚══════════════════════════════════════════════════════════════╝");
		System.out.println();
	}

	/**
	 * [NOUVEAU] : Affiche le menu principal
	 */
	private void afficherMenuNbBateaux() {
		System.out.println("\n=============== CHOIX NOMBRE DE BATEAUX ==================");
		System.out.println("  Entrer le nombre de bateaux utilisé pour la partie.");
		System.out.println("==========================================================");
		System.out.print("Nombre de bateaux > ");
	}

	/**
	 * [NOUVEAU] : Affiche le menu principal
	 */
	private void afficherMenuPrincipal() {
		System.out.println("\n=============== MENU PRINCIPAL ===============");
		System.out.println("  1. Joueur contre Joueur (local)");
		System.out.println("  2. Joueur contre Ordinateur (IA)");
		System.out.println("  3. Règles du jeu");
		System.out.println("  4. Quitter");
		System.out.println("==============================================");
		System.out.print("Votre choix : ");
	}

	/**
	 * [NOUVEAU] : Affiche les règles du jeu
	 */
	private void afficherRegles() {
		System.out.println("\n=============== RÈGLES DU JEU ===============");
		System.out.println();
		System.out.println("OBJECTIF :");
		System.out.println("  Couler tous les navires de l'adversaire avant qu'il");
		System.out.println("  ne coule les vôtres !");
		System.out.println();
		System.out.println("FLOTTE (10 navires) :");
		System.out.println("  • 1 Cuirassé     (4 cases) ████");
		System.out.println("  • 2 Croiseurs    (3 cases) ███");
		System.out.println("  • 3 Destroyers   (2 cases) ██");
		System.out.println("  • 4 Torpilleurs  (1 case)  █");
		System.out.println();
		System.out.println("PLACEMENT :");
		System.out.println("  • Les navires sont placés horizontalement ou verticalement");
		System.out.println("  • Les navires ne peuvent pas se toucher (même en diagonale)");
		System.out.println("  • Les navires ne peuvent pas sortir de la grille");
		System.out.println();
		System.out.println("DÉROULEMENT :");
		System.out.println("  • Chaque joueur tire à tour de rôle");
		System.out.println("  • Si le tir TOUCHE, le joueur rejoue");
		System.out.println("  • Si le tir est À L'EAU, c'est à l'adversaire");
		System.out.println("  • Un navire est COULÉ quand toutes ses cases sont touchées");
		System.out.println();
		System.out.println("OUTILS D'AIDE :");
		System.out.println("  • Historique : voir tous vos tirs passés");
		System.out.println("  • Heatmap : visualiser où l'adversaire tire le plus");
		System.out.println("  • Suggestions : cases les plus probables à tirer");
		System.out.println("==============================================\n");

		System.out.println("Appuyez sur Entrée pour revenir au menu...");
		Lire2.attendreEntree();
	}

	// ========== MODE JOUEUR VS JOUEUR ==========

	/**
	 * [NOUVEAU] : Lance une partie Joueur contre Joueur.
	 */
	private void lancerPartieJvJ() {
		numeroTour = 0;

		// Demander les noms des joueurs
		System.out.print("\nNom du Joueur 1 : ");
		String nom1 = Lire2.s();
		if (nom1.isEmpty())
			nom1 = "Joueur 1";

		System.out.print("Nom du Joueur 2 : ");
		String nom2 = Lire2.s();
		if (nom2.isEmpty())
			nom2 = "Joueur 2";

		// Créer les joueurs
		Joueur joueur1 = new Joueur(nom1, nbBateau);
		Joueur joueur2 = new Joueur(nom2, nbBateau);

		// Initialiser les outils d'analyse

		// Phase de placement
		System.out.println("\n====== PHASE DE PLACEMENT ======\n");

		// Joueur 1 place ses bateaux
		System.out.println(">>> " + nom1 + ", c'est à vous de placer vos bateaux !");
		placerBateauxManuellement(joueur1);

		// Transition vers Joueur 2
		System.out.println("\n" + nom1 + " a terminé son placement.");
		System.out.println("Passez l'écran à " + nom2 + ".");
		Lire2.attendreEntree();
		effacerEcran();

		// Joueur 2 place ses bateaux
		System.out.println(">>> " + nom2 + ", c'est à vous de placer vos bateaux !");
		placerBateauxManuellement(joueur2);

		System.out.println("\n" + nom2 + " a terminé son placement.");
		System.out.println("La partie va commencer !");
		Lire2.attendreEntree();
		effacerEcran();

		// Phase de combat
		combatJvJ(joueur1, joueur2);
	}

	// ========== MODE JOUEUR VS IA ==========

	/**
	 * [NOUVEAU] : Lance une partie IA contre IA.
	 */
	private void lancerPartieIAvIA() {
		numeroTour = 0;

		// Choisir la difficulté
		int choixDiff = choixDifficulte();
		Difficulte difficulte = Difficulte.depuisChoix(choixDiff);

		IA ia1 = new IA(difficulte);

		IA ia2 = new IA(difficulte);

		// Créer les joueurs
		Joueur joueur1 = new Joueur("Ordinateur 1 ( IA " + difficulte.getNom() + ")", nbBateau);
		joueur1.setIa(ia1);
		Joueur joueur2 = new Joueur("Ordinateur 2 ( IA " + difficulte.getNom() + ")", nbBateau);
		joueur2.setIa(ia2);

		// Phase de placement
		System.out.println("\n====== PHASE DE PLACEMENT ======\n");

		// L'IA 1 place ses bateaux automatiquement
		System.out.println("\nL'ordinateur 1 place ses bateaux...");
		joueur1.getMaGrille().placeTousLesBateauxSurGrilleAuHasard();
		System.out.println("L'ordinateur 1 a placé ses bateaux !");

		// L'IA 2 place ses bateaux automatiquement
		System.out.println("\nL'ordinateur 2 place ses bateaux...");
		joueur2.getMaGrille().placeTousLesBateauxSurGrilleAuHasard();
		System.out.println("L'ordinateur 2 a placé ses bateaux !");

		System.out.println("\nLa partie va commencer !");
		Lire2.attendreEntree();

		// Phase de combat
		combatJvJ(joueur1, joueur2);
	}

	/**
	 * Gère la phase de combat entre 2 joueurs qu'ils soient IA ou non. Affiche
	 * maintenant les deux grilles côte à côte automatiquement.
	 */
	private void combatJvJ(Joueur joueurA, Joueur joueurB) {

		Joueur joueurQuiJoue = joueurA;
		Joueur joueurQuiNeJouePas = joueurB;

		while (!joueurA.flotteCoule() && !joueurB.flotteCoule()) {
			numeroTour++;

			// Nouveau tour
			System.out.println(
					"\n==============================================================================================");
			System.out.println(
					"==============================================================================================");
			System.out.println(">>> Joueur : " + joueurQuiJoue.getNom());
			System.out.println(">>> Nouveau Tour Numéro : " + numeroTour);
			System.out.println(">>> " + joueurQuiJoue.getNom() + " réfléchit...");
			pause(1);

			boolean joueurContinue = true;
			while (joueurContinue && !joueurA.flotteCoule() && !joueurB.flotteCoule()) {

				// Afficher les deux grilles côte à côte automatiquement
				afficherDeuxGrilles(joueurQuiJoue, joueurQuiNeJouePas, joueurQuiJoue.getHeatMapDesTirsAdverses(),
						joueurQuiJoue.getMonHistoriqueDeTir());

				Case caseTir = determineCaseTir(joueurQuiJoue, joueurQuiNeJouePas);
				char colChar = caseTir.getAbscisse();
				int ligne = caseTir.getOrdonnee();
				System.out.println(joueurQuiJoue.getNom() + " tire en " + colChar + (ligne + 1) + "...");
				pause(1);

				// Effectuer le tir
				Case caseResultatTir = joueurQuiJoue.placeTirSur(colChar, ligne, joueurQuiNeJouePas);

				// Le joueur rejoue si touché
				if (caseResultatTir.isTouche()) {
					System.out.println("\n💥 TOUCHÉ !");
					System.out.println(joueurQuiJoue.getNom() + " rejoue...");
					pause(500);
				}
				if (caseResultatTir.isCoule()) {
					Bateau b = joueurQuiNeJouePas.getMaGrille().getBateau(caseResultatTir);
					System.out.println("\n💥💥 TOUCHÉ COULÉ ! " + joueurQuiJoue.getNom()
							+ ", vous avez coulé le bateau adverse : " + b.getNom() + " !");
					System.out.println(joueurQuiJoue.getNom() + " rejoue...");
					pause(500);
				}
				if (caseResultatTir.isEau()) {
					System.out.println("\n💧 À l'eau !");
					joueurContinue = false;
				}
			}
			// On passe à l'autre joueur
			if (joueurQuiJoue != joueurA) {
				joueurQuiJoue = joueurA;
				joueurQuiNeJouePas = joueurB;
			} else {
				joueurQuiJoue = joueurB;
				joueurQuiNeJouePas = joueurA;
			}
		}

		// Fin de partie
		if (joueurA.flotteCoule()) {
			afficherVictoire(joueurB, joueurA);
		} else {
			afficherVictoire(joueurA, joueurB);
		}

	}

	// ========== MÉTHODES UTILITAIRES ==========

	/**
	 * [MODIF] : Affiche le menu des actions possibles pendant un tour (simplifié).
	 */
	private void afficherMenuTour(Joueur joueur) {
		System.out.println("\n--- Que voulez-vous faire ? ---");
		System.out.println("  1. Tirer");
		System.out.println("  2. Voir les suggestions de tir");
		System.out.println("  3. Voir l'historique détaillé");
		System.out.print("Votre choix : ");
	}

	/**
	 * [MODIF] : Affiche les deux grilles CÔTE À CÔTE. Gauche : Ma grille avec mes
	 * bateaux et la heatmap des tirs adverses Droite : Grille adverse avec mes tirs
	 */
	private void afficherDeuxGrilles(Joueur moi, Joueur adversaire, Heatmap heatmapAdverse, Historique monHistorique) {
		System.out.println(
				"\n╔════════════════════════════════════════════════════════════════════════════════════════╗");
		System.out
				.println("║     🚢 MA GRILLE (+ heatmap adverse)              🎯 GRILLE ADVERSE (mes tirs)         ║");
		System.out
				.println("╚════════════════════════════════════════════════════════════════════════════════════════╝");
		System.out.println("     █=bateau X=touché ≋=coulé 1-9=densité          ·=non tiré O=raté X=touché ≋=coulé");
		System.out.println();

		// Préparer les données de la grille adverse
		int[][] resultatsAdverse = new int[10][10];
		if (monHistorique != null) {
			for (Historique.TirHistorique tir : monHistorique.getTirs()) {
				int col = tir.getColonne() - 'A';
				int lig = tir.getLigne();
				if (col >= 0 && col < 10 && lig >= 0 && lig < 10) {
					switch (tir.getResultat()) {
					case "EAU":
						resultatsAdverse[lig][col] = 1;
						break;
					case "TOUCHE":
						resultatsAdverse[lig][col] = 2;
						break;
					case "COULE":
						resultatsAdverse[lig][col] = 3;
						break;
					}
				}
			}
		}
		// Marquer les bateaux coulés
		for (Bateau b : adversaire.getFlotte()) {
			if (b.estCoule()) {
				for (Case c : b.getTableauDeCase()) {
					int col = c.getAbscisse() - 'A';
					int lig = c.getOrdonnee();
					if (col >= 0 && col < 10 && lig >= 0 && lig < 10) {
						resultatsAdverse[lig][col] = 3;
					}
				}
			}
		}

		// En-tête des colonnes (côte à côte)
		System.out.print("       ");
		for (int j = 0; j < 10; j++)
			System.out.print(" " + (char) ('A' + j) + " ");
		System.out.print("          ");
		for (int j = 0; j < 10; j++)
			System.out.print(" " + (char) ('A' + j) + " ");
		System.out.println();

		// Ligne de séparation
		System.out.print("      +");
		for (int j = 0; j < 10; j++)
			System.out.print("---");
		System.out.print("+        +");
		for (int j = 0; j < 10; j++)
			System.out.print("---");
		System.out.println("+");

		// Afficher chaque ligne côte à côte
		for (int i = 0; i < 10; i++) {
			// === GRILLE GAUCHE (ma grille + heatmap) ===
			System.out.printf("   %2d |", (i + 1));
			for (int j = 0; j < 10; j++) {
				char col = (char) ('A' + j);
				Case c = new Case(col, i);
				String symbole = " · ";

				boolean estBateau = false, estTouche = false, estCoule = false;
				for (Bateau b : moi.getFlotte()) {
					if (b.estCeUneCaseDuBateau(c)) {
						estBateau = true;
						Case caseBateau = b.trouverCaseBateau(c);
						if (caseBateau != null && caseBateau.isTouche()) {
							estTouche = true;
							if (b.estCoule())
								estCoule = true;
						}
						break;
					}
				}

				if (estCoule)
					symbole = " ≋ ";
				else if (estTouche)
					symbole = " X ";
				else if (estBateau)
					symbole = " █ ";
				else if (heatmapAdverse != null) {
					int densite = heatmapAdverse.getDensite(col, i);
					if (densite > 0)
						symbole = " " + Math.min(densite, 9) + " ";
				}
				System.out.print(symbole);
			}
			System.out.print("|");

			// Espacement entre les deux grilles
			System.out.print("     ");

			// === GRILLE DROITE (grille adverse + mes tirs) ===
			System.out.printf("%2d |", (i + 1));
			for (int j = 0; j < 10; j++) {
				String symbole;
				switch (resultatsAdverse[i][j]) {
				case 1:
					symbole = " O ";
					break; // Manqué
				case 2:
					symbole = " X ";
					break; // Touché
				case 3:
					symbole = " ≋ ";
					break; // Coulé
				default:
					symbole = " · "; // Non tiré
				}
				System.out.print(symbole);
			}
			System.out.println("|");
		}

		// Ligne de séparation finale
		System.out.print("      +");
		for (int j = 0; j < 10; j++)
			System.out.print("---");
		System.out.print("+        +");
		for (int j = 0; j < 10; j++)
			System.out.print("---");
		System.out.println("+");

		// Afficher les bateaux coulés de l'adversaire
		System.out.print("\nBateaux adverses coulés : ");
		boolean premier = true;
		for (Bateau b : adversaire.getFlotte()) {
			if (b.estCoule()) {
				if (!premier)
					System.out.print(", ");
				System.out.print(b.getNom());
				premier = false;
			}
		}
		if (premier)
			System.out.print("(aucun)");
		System.out.println();
	}

	/**
	 * [NOUVEAU] : Affiche l'écran de victoire.
	 */
	private void afficherVictoire(Joueur gagnant, Joueur perdant) {
		System.out.println();
		System.out.println("╔══════════════════════════════════════════════════════════════╗");
		System.out.println("║                    🎉 VICTOIRE ! 🎉                          ║");
		System.out.println("╚══════════════════════════════════════════════════════════════╝");
		System.out.println();
		System.out.println("   " + gagnant.getNom() + " a coulé toute la flotte de " + perdant.getNom() + " !");
		System.out.println();

		// Afficher les statistiques
		System.out.println("═══════════════ STATISTIQUES ═══════════════");
		System.out.println("Nombre de tours : " + numeroTour);
		System.out.println();
		gagnant.getMonHistoriqueDeTir().afficherResume();
		perdant.getMonHistoriqueDeTir().afficherResume();
		System.out.println("═════════════════════════════════════════════");

		System.out.println("\nAppuyez sur Entrée pour revenir au menu...");
		Lire2.attendreEntree();
	}

	/**
	 * [NOUVEAU] : Simule l'effacement de l'écran (affiche des lignes vides).
	 */
	private void effacerEcran() {
		for (int i = 0; i < 50; i++) {
			System.out.println();
		}
	}

	/**
	 * [NOUVEAU] : Fait une pause de quelques millisecondes.
	 */
	private void pause(int ms) {
		try {
			Thread.sleep(ms);
		} catch (InterruptedException e) {
			// Ignoré
		}
	}

	// ========== MODE JOUEUR VS IA ==========

	/**
	 * [NOUVEAU] : Lance une partie Joueur contre IA.
	 */
	private void lancerPartieJvIA() {
		numeroTour = 0;

		// Demander le nom du joueur
		System.out.print("\nVotre nom : ");
		String nom = Lire2.s();
		if (nom.isEmpty()) {
			nom = "Joueur";
		}
		// Créer le joueur Humain
		Joueur joueur1 = new Joueur(nom, nbBateau);

		// Choisir la difficulté
		int choixDiff = choixDifficulte();
		Difficulte difficulte = Difficulte.depuisChoix(choixDiff);

		// Créer le joueur IA
		Joueur joueur2 = new Joueur("Ordinateur ( IA " + difficulte.getNom() + ")", nbBateau);
		joueur2.setIa(new IA(difficulte));

		// Initialiser les outils d'analyse

		// Phase de placement
		System.out.println("\n====== PHASE DE PLACEMENT ======\n");

		// Le joueur Humain place ses bateaux
		System.out.println(">>> " + nom + ", placez vos bateaux !");
		placerBateauxManuellement(joueur1);

		// L'IA place ses bateaux automatiquement
		System.out.println("\nL'ordinateur place ses bateaux...");
		joueur2.getMaGrille().placeTousLesBateauxSurGrilleAuHasard();
		System.out.println("L'ordinateur a placé ses bateaux !");

		System.out.println("\nLa partie va commencer !");
		Lire2.attendreEntree();

		// Phase de combat
		combatJvJ(joueur1, joueur2);
	}

	private int choixDifficulte() {
		System.out.println("\nChoisissez le niveau de difficulté :");
		Difficulte.afficherNiveaux();
		System.out.print("Votre choix (0-3) : ");
		return Lire2.entierCompris(0, 3);
	}

	/**
	 * [NOUVEAU] : Effectue un tir et retourne true si touché.
	 */
	private Case determineCaseTir(Joueur tireur, Joueur joueurCible) {

		char colonne = 'Z';
		int ligne = -1;
		if (!tireur.isIA()) {
			boolean finChoixMenuTir = false;
			// Le joueur n'est pas une IA donc on fait apparaitre le dialogue de choix de
			// tir
			// tant que le choix n'est pas un tir
			while (!finChoixMenuTir) {
				afficherMenuTour(tireur);
				int choix = Lire.entierCompris(1, 3);

				switch (choix) {
				case 1: // Tirer
					System.out.println("\nEntrez les coordonnées du tir :");
					System.out.print("  Colonne (A-J) : ");
					colonne = Lire.caractereEntreAetJ();
					System.out.print("  Ligne (1-10) : ");
					ligne = Lire.entierCompris(1, 10) - 1; // Convertir 1-10 en 0-9
					finChoixMenuTir = true;
					break;
				case 2: // Suggestions
					suggesteur.mettreAJour(tireur.getMonHistoriqueDeTir(), joueurCible.getFlotte());
					suggesteur.afficherSuggestions(5);
					suggesteur.afficherCarteProbabilite();
					break;
				case 3: // Historique détaillé
					tireur.getMonHistoriqueDeTir().afficherHistorique();
					break;
				}
			}

		} else {
			// L'IA choisit sa case
			int[] tir = tireur.getIa().choisirTir();
			ligne = tir[0];
			colonne = (char) ('A' + tir[1]);
		}

		// Le tir a été choisit par un joueur humain ou l'IA
		// On Vérifier si ce tir a déjà été effectué en regardant dans l'historique
		// Sauf pour l'IA de niveau "FACILE SANS DEDOUBLONNAGE DES TIRS (NIVEAU 0)"
		Historique hist = tireur.getMonHistoriqueDeTir();
		if (!tireur.isIA() || !tireur.getIa().getDifficulte().equals(Difficulte.FACILE_SANS_DEDOUBLONNAGE_TIR)) {
			if (hist.caseDejaJouee(colonne, ligne)) {
				System.out.println("⚠️  Vous avez déjà tiré sur la case : " + colonne + (ligne + 1) + " !");
				return determineCaseTir(tireur, joueurCible); // Redemander
			}
		}

		// Effectuer le tir
		return new Case(colonne, ligne);
	}

	/**
	 * [NOUVEAU] : Permet au joueur de placer ses bateaux manuellement.
	 */
	private void placerBateauxManuellement(Joueur joueur) {
		Bateau[] bateaux = joueur.getFlotte();

		for (int i = 0; i < bateaux.length; i++) {
			Bateau b = bateaux[i];
			boolean place = false;

			while (!place) {
				System.out.println("\n-----------------------------------------");
				System.out.println("Bateau " + (i + 1) + "/" + bateaux.length + " : " + b.getNom() + " (taille "
						+ b.getTaille() + ")");
				afficherGrille(joueur, true);

				System.out.print("Colonne de départ (A-J) : ");
				char col = Lire.caractereEntreAetJ();
				System.out.print("Ligne de départ (1-10) : ");
				int lig = Lire.entierCompris(1, 10) - 1;

				char orient = 'H';
				if (b.getTableauDeCase().length > 1) {
					System.out.print("Orientation (H=horizontal, V=vertical) : ");
					orient = Lire2.lireOrientation();
				}

				Case c = new Case(col, lig);
				Bateau resultat = joueur.getMaGrille().placeBateauSurGrille(b, c, orient);

				if (resultat.bateauEstPlace()) {
					place = true;
					System.out.println("OK : " + b.getNom() + " placé avec succès !");
				} else {
					System.out.println("ERREUR : Impossible de placer le bateau ici. Réessayez.");
				}
			}
		}

		System.out.println("\n=== Tous vos bateaux sont placés ! ===");
		afficherGrille(joueur, true);
	}

	/**
	 * [ANCIEN] : Affiche la grille d'un joueur (version simple pour le placement).
	 * 
	 * @param joueur         le joueur dont on affiche la grille
	 * @param montrerBateaux true pour montrer les bateaux (sa propre grille)
	 */
	private void afficherGrille(Joueur joueur, boolean montrerBateaux) {
		System.out.println();
		System.out.print("    ");
		for (int j = 0; j < 10; j++) {
			System.out.print(" " + (char) ('A' + j) + " ");
		}
		System.out.println();

		System.out.print("   +");
		for (int j = 0; j < 10; j++) {
			System.out.print("---");
		}
		System.out.println("+");

		for (int i = 0; i < 10; i++) {
			System.out.printf("%2d |", (i + 1));
			for (int j = 0; j < 10; j++) {
				char col = (char) ('A' + j);
				Case c = new Case(col, i);
				String symbole = " · ";

				// Vérifier si un bateau est sur cette case
				if (montrerBateaux) {
					for (Bateau b : joueur.getFlotte()) {
						if (b.estCeUneCaseDuBateau(c)) {
							// Vérifier si touché
							Case caseBateau = b.trouverCaseBateau(c);
							if (caseBateau != null && caseBateau.isTouche()) {
								symbole = " X "; // Touché
							} else {
								symbole = " █ "; // Bateau non touché
							}
							break;
						}
					}
				}
				System.out.print(symbole);
			}
			System.out.println("|");
		}

		System.out.print("   +");
		for (int j = 0; j < 10; j++) {
			System.out.print("---");
		}
		System.out.println("+");
	}
}