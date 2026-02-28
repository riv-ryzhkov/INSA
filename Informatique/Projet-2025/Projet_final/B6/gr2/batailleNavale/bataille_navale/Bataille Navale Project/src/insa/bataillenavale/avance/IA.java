package insa.bataillenavale.avance;

import java.util.ArrayList;
import java.util.Random;

import insa.bataillenavale.Case;

/**
 * [NOUVEAU] : Classe IA complète pour jouer contre l'ordinateur
 * 
 * Cette classe implémente l'intelligence artificielle du jeu avec un niveau de
 * difficulté
 * 
 * - FACILE : Tirs purement aléatoires - MOYEN : Stratégie chasse-ciblage
 * basique - DIFFICILE : Chasse-ciblage optimisé avec patterns
 * 
 * === STRATÉGIE CHASSE-CIBLAGE ===
 * 
 * L'IA alterne entre deux modes :
 * 
 * 1. MODE CHASSE : L'IA tire au hasard jusqu'à toucher un bateau. En mode
 * difficile, elle utilise un pattern "damier" pour optimiser la recherche
 * 
 * 2. MODE CIBLAGE : Après avoir touché, l'IA tire autour de la case touchée
 * pour couler le bateau. Elle teste les 4 directions (haut, bas, gauche,
 * droite) et continue dans une direction tant qu'elle touche
 * 
 * Utilisation : IAComplete ia = new IAComplete(Difficulte.MOYEN); int[] tir =
 * ia.choisirTir(); // Retourne {ligne, colonne} ia.resultatTir(tir[0], tir[1],
 * "TOUCHE");
 */
public class IA {

	// [NOUVEAU] : Générateur de nombres aléatoires
	private Random aleatoire;

	// [NOUVEAU] : Niveau de difficulté de l'IA
	private Difficulte difficulte;

	// [NOUVEAU] : Grille mémorisant les cases déjà tirées
	// 0 = non tirée, 1 = tirée (eau), 2 = tirée (touché)
	private int[][] memoireTirs;

	// [NOUVEAU] : Mode actuel de l'IA
	private enum ModeIA {
		CHASSE, CIBLAGE
	}

	private ModeIA mode;

	// [NOUVEAU] : Variables pour le mode CIBLAGE
	private int[] premierTouche; // Coordonnées du premier touché {ligne, col}
	private int[] dernierTouche; // Coordonnées du dernier touché
	private boolean orientationTrouvee; // true si on a trouvé H ou V
	private int directionActuelle; // 0=haut, 1=droite, 2=bas, 3=gauche

	// [NOUVEAU] : Directions possibles (haut, droite, bas, gauche)
	private final int[][] DIRECTIONS = { { -1, 0 }, // Haut
			{ 0, 1 }, // Droite
			{ 1, 0 }, // Bas
			{ 0, -1 } // Gauche
	};

	// [NOUVEAU] : Liste des cases touchées du bateau en cours
	private ArrayList<int[]> casesTouchees;

	/**
	 * [NOUVEAU] : Constructeur de l'IA.
	 * 
	 * @param difficulte le niveau de difficulté choisi
	 */
	public IA(Difficulte difficulte) {
		this.aleatoire = new Random();
		this.difficulte = difficulte;
		this.memoireTirs = new int[10][10];
		this.mode = ModeIA.CHASSE;
		this.casesTouchees = new ArrayList<>();
		reinitialiser();
	}

	/**
	 * [NOUVEAU] : Réinitialise l'IA pour une nouvelle partie.
	 */
	public void reinitialiser() {
		for (int i = 0; i < 10; i++) {
			for (int j = 0; j < 10; j++) {
				memoireTirs[i][j] = 0;
			}
		}
		mode = ModeIA.CHASSE;
		premierTouche = null;
		dernierTouche = null;
		orientationTrouvee = false;
		directionActuelle = 0;
		casesTouchees.clear();
	}

	/**
	 * [NOUVEAU] : Choisit la prochaine case à tirer.
	 * 
	 * @return un tableau {ligne, colonne} de la case à tirer (0-9)
	 */
	public int[] choisirTir() {
		switch (difficulte) {
		case FACILE_SANS_DEDOUBLONNAGE_TIR:
			return tirAleatoireSansDedoublonnage();
		case FACILE:
			return tirAleatoire();
		case MOYEN:
			return tirChasseCiblage();
		case DIFFICILE:
			return tirChasseCiblageOptimise();
		default:
			return tirAleatoire();
		}
	}

	/**
	 * [NOUVEAU] : Informe l'IA du résultat de son tir. Cette méthode DOIT être
	 * appelée après chaque tir pour que l'IA puisse mettre à jour sa stratégie.
	 * 
	 * @param ligne    la ligne tirée (0-9)
	 * @param colonne  la colonne tirée (0-9)
	 * @param resultat "TOUCHE", "COULE" ou "EAU"
	 */
	public void resultatTir(int ligne, int colonne, String resultat) {
		// Enregistrer le tir dans la mémoire
		if (resultat.equals("EAU")) {
			memoireTirs[ligne][colonne] = 1;
		} else {
			memoireTirs[ligne][colonne] = 2; // Touché ou Coulé
		}

		// En mode facile, pas de logique supplémentaire
		if (difficulte == Difficulte.FACILE || difficulte == Difficulte.FACILE_SANS_DEDOUBLONNAGE_TIR) {
			return;
		}

		// Traitement selon le résultat
		switch (resultat) {
		case "TOUCHE":
			gererTouche(ligne, colonne);
			break;
		case "COULE":
			gererCoule(ligne, colonne);
			break;
		case "EAU":
			gererEau();
			break;
		}
	}

	/**
	 * [NOUVEAU] : Gère un tir qui a touché.
	 */
	private void gererTouche(int ligne, int colonne) {
		casesTouchees.add(new int[] { ligne, colonne });

		if (mode == ModeIA.CHASSE) {
			// On vient de toucher pour la première fois
			mode = ModeIA.CIBLAGE;
			premierTouche = new int[] { ligne, colonne };
			dernierTouche = new int[] { ligne, colonne };
			orientationTrouvee = false;
			directionActuelle = 0;
		} else {
			// On était déjà en mode ciblage
			dernierTouche = new int[] { ligne, colonne };
			if (!orientationTrouvee && casesTouchees.size() >= 2) {
				// On a trouvé l'orientation du bateau
				orientationTrouvee = true;
			}
		}
	}

	/**
	 * [NOUVEAU] : Gère un tir qui a coulé un bateau.
	 */
	private void gererCoule(int ligne, int colonne) {
		// Le bateau est coulé, on retourne en mode chasse
		mode = ModeIA.CHASSE;
		premierTouche = null;
		dernierTouche = null;
		orientationTrouvee = false;
		directionActuelle = 0;
		casesTouchees.clear();
	}

	/**
	 * [NOUVEAU] : Gère un tir à l'eau en mode ciblage.
	 */
	private void gererEau() {
		if (mode == ModeIA.CIBLAGE) {
			if (!orientationTrouvee) {
				// On n'a pas encore trouvé l'orientation, essayer la direction suivante
				directionActuelle++;
				if (directionActuelle >= 4) {
					// On a essayé toutes les directions sans succès
					// Cas anormal, retour en mode chasse
					mode = ModeIA.CHASSE;
					casesTouchees.clear();
				}
			} else {
				// L'orientation est trouvée mais on a raté
				// On inverse la direction (si on allait à droite, on va à gauche)
				directionActuelle = (directionActuelle + 2) % 4;
				dernierTouche = premierTouche; // Repartir du premier touché
			}
		}
	}

	// ========== MÉTHODES DE TIR ==========

	/**
	 * [NOUVEAU] : Tir purement aléatoire (mode FACILE).
	 */
	private int[] tirAleatoire() {
		int ligne, colonne;
		int tentatives = 0;
		do {
			ligne = aleatoire.nextInt(10);
			colonne = aleatoire.nextInt(10);
			tentatives++;
		} while (memoireTirs[ligne][colonne] != 0 && tentatives < 200);

		return new int[] { ligne, colonne };
	}

	/**
	 * [NOUVEAU] : Tir avec stratégie chasse-ciblage (mode MOYEN).
	 */
	private int[] tirChasseCiblage() {
		if (mode == ModeIA.CHASSE) {
			int[] result = tirAleatoire();
			System.out.println(">> IA mode Chasse : tir aléatoire en : " + coordToString(result));			
			return result;
		} else {
			int[] result = tirCiblage();
			System.out.println(">> IA mode Ciblage : tir ciblage en : " + coordToString(result));
			return result;
		}
	}

	/**
	 * [NOUVEAU] : Tir optimisé avec pattern damier (mode DIFFICILE).
	 */
	private int[] tirChasseCiblageOptimise() {
		if (mode == ModeIA.CHASSE) {
			int[] result = tirDamier();
			System.out.println(">> IA mode Chasse optimisé : tir damier en : "  + coordToString(result));			
			return result;
		} else {
			int[] result = tirCiblage();
			System.out.println(">> IA mode Ciblage optimisé : tir ciblage en : " + coordToString(result));			
			return result;
		}
	}

	/**
	 * [NOUVEAU] : Tir en pattern damier.
	 * 
	 * En mode difficile, au lieu de tirer au hasard, l'IA utilise un pattern en
	 * damier car un bateau de taille 2+ touchera forcément une case du damier.
	 */
	private int[] tirDamier() {
		ArrayList<int[]> casesDamier = new ArrayList<>();

		// Collecter les cases du damier non encore tirées
		for (int i = 0; i < 10; i++) {
			for (int j = 0; j < 10; j++) {
				// Pattern damier : (i + j) % 2 == 0
				if ((i + j) % 2 == 0 && memoireTirs[i][j] == 0) {
					casesDamier.add(new int[] { i, j });
				}
			}
		}

		// S'il reste des cases du damier, en choisir une au hasard
		if (!casesDamier.isEmpty()) {
			return casesDamier.get(aleatoire.nextInt(casesDamier.size()));
		}

		// Sinon, tirer dans les cases restantes
		return tirAleatoire();
	}

	/**
	 * [NOUVEAU] : Tir en mode ciblage (après avoir touché).
	 */
	private int[] tirCiblage() {
		// Point de départ : le dernier touché
		int[] depart = dernierTouche;
		if (depart == null) {
			depart = premierTouche;
		}
		if (depart == null) {
			// Cas anormal, retour au tir aléatoire
			mode = ModeIA.CHASSE;
			System.out.println(">> IA mode Chasse");
			return tirAleatoire();
		}

		// Si l'orientation n'est pas trouvée, essayer les 4 directions
		if (!orientationTrouvee) {
			System.out.println(">> IA Ciblage - Orientation non trouvée");
			for (int i = 0; i < 4; i++) {
				int dir = (directionActuelle + i) % 4;
				int[] cible = calculerCible(premierTouche, dir);
				if (cible != null) {
					directionActuelle = dir;
					return cible;
				}
			}
		} else {
			// L'orientation est trouvée, continuer dans cette direction
			int[] cible = calculerCible(dernierTouche, directionActuelle);
			if (cible != null) {
				return cible;
			}

			// Si on ne peut pas continuer, inverser la direction
			directionActuelle = (directionActuelle + 2) % 4;
			dernierTouche = premierTouche;
			cible = calculerCible(premierTouche, directionActuelle);
			if (cible != null) {
				return cible;
			}
		}

		// Aucune cible valide trouvée, retour en mode chasse
		mode = ModeIA.CHASSE;
		casesTouchees.clear();
		return tirAleatoire();
	}

	/**
	 * [NOUVEAU] : Calcule la case cible dans une direction donnée.
	 * 
	 * @param depart    les coordonnées de départ {ligne, colonne}
	 * @param direction l'index de direction (0=haut, 1=droite, 2=bas, 3=gauche)
	 * @return les coordonnées de la cible, ou null si invalide
	 */
	private int[] calculerCible(int[] depart, int direction) {
		int nouvLigne = depart[0] + DIRECTIONS[direction][0];
		int nouvColonne = depart[1] + DIRECTIONS[direction][1];

		// Vérifier que la case est valide et non tirée
		if (nouvLigne >= 0 && nouvLigne < 10 && nouvColonne >= 0 && nouvColonne < 10
				&& memoireTirs[nouvLigne][nouvColonne] == 0) {
			return new int[] { nouvLigne, nouvColonne };
		}

		return null;
	}

	// ========== MÉTHODES UTILITAIRES ==========

	/**
	 * [NOUVEAU] : Retourne le niveau de difficulté actuel.
	 */
	public Difficulte getDifficulte() {
		return difficulte;
	}

	/**
	 * [NOUVEAU] : Change le niveau de difficulté.
	 */
	public void setDifficulte(Difficulte difficulte) {
		this.difficulte = difficulte;
	}

	/**
	 * [NOUVEAU] : Retourne le mode actuel (pour debug/affichage).
	 */
	public String getModeActuel() {
		return mode.toString();
	}

	/**
	 * [NOUVEAU] : Affiche l'état interne de l'IA (pour debug).
	 */
	public void afficherEtat() {
		System.out.println("=== État de l'IA ===");
		System.out.println("Difficulté : " + difficulte.getNom());
		System.out.println("Mode : " + mode);
		if (premierTouche != null) {
			System.out.println("Premier touché : " + (char) ('A' + premierTouche[1]) + (premierTouche[0] + 1));
		}
		if (dernierTouche != null) {
			System.out.println("Dernier touché : " + (char) ('A' + dernierTouche[1]) + (dernierTouche[0] + 1));
		}
		System.out.println("Direction : " + directionActuelle);
		System.out.println("Orientation trouvée : " + orientationTrouvee);
	}

	/**
	 * [NOUVEAU] : Informe l'IA du résultat de son tir. Cette méthode DOIT être
	 * appelée après chaque tir pour que l'IA puisse mettre à jour sa stratégie.
	 * 
	 * @param ligne    la ligne tirée (0-9)
	 * @param colonne  la colonne tirée (0-9)
	 * @param resultat "TOUCHE", "COULE" ou "EAU"
	 */
	public void resultatTir(Case c) {
		resultatTir(c.getOrdonnee(), c.getAbscisse() - 65, c.getStatut());
	}

	// ========== MÉTHODES DE TIR ==========
	
	/**
	 * [NOUVEAU] : Tir purement aléatoire (mode FACILE).
	 */
	private int[] tirAleatoireSansDedoublonnage() {
		int ligne, colonne;
		ligne = aleatoire.nextInt(10);
		colonne = aleatoire.nextInt(10);	
		return new int[] { ligne, colonne };
	}

	/**
	 * [NOUVEAU] : Convertit les coordonnées en format lisible (ex: "A5").
	 */
	public static String coordToString(int[] coord) {
		if (coord == null)
			return "?";
		char col = (char) ('A' + coord[1]);
		int lig = coord[0] + 1;
		return "" + col + lig;
	}
}