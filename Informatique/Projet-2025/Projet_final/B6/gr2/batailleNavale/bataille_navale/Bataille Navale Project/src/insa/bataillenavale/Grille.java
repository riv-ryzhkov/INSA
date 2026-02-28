package insa.bataillenavale;

public class Grille {

	/////////// VARIABLES /////////////////
	private Case[][] tableauDeCase = new Case[10][10];
	private Bateau[] bateaux;

	/////////// CONSTRUCTEURS /////////////////
	public Grille(int nbDeBateau) {
		super();
		bateaux = new Bateau[nbDeBateau];
		// création des bateaux, par exemple le bateau 1 est un cuirassier de taille 4
		// et de nom cuirassier 1
		for (int i = 0; i < bateaux.length; i++) {
			if (i == 0)
				bateaux[0] = new Bateau(4, "cuirassier 1");
			if (i == 1)
				bateaux[1] = new Bateau(1, "torpilleurs 3");
			if (i == 2)
				bateaux[2] = new Bateau(3, "croiseurs 2");
			if (i == 3)
				bateaux[3] = new Bateau(2, "destroyers 1");
			if (i == 4)
				bateaux[4] = new Bateau(2, "destroyers 2");
			if (i == 5)
				bateaux[5] = new Bateau(2, "destroyers 3");
			if (i == 6)
				bateaux[6] = new Bateau(1, "torpilleurs 1");
			if (i == 7)
				bateaux[7] = new Bateau(1, "torpilleurs 2");
			if (i == 8)
				bateaux[8] = new Bateau(3, "croiseurs 1");
			if (i == 9)
				bateaux[9] = new Bateau(1, "torpilleurs 4");
		}
	}

	/////////// GETTERS & SETTERS /////////////////
	/**
	 * @return the bateaux
	 */
	public Bateau[] getBateaux() {
		return bateaux;
	}

	public Case[][] getTableauDeCase() {
		return tableauDeCase;
	}

	public void setTableauDeCase(Case[][] tableauDeCase) {
		this.tableauDeCase = tableauDeCase;
	}

	/////////// METHODES (FONCTIONS)/////////////////
	/**
	 * Place un tir potentiel, verifie toutes les cases des différents bateaux pour
	 * savoir si le tir touche un bateau
	 * 
	 * @param abscisse
	 * @param ordonnee
	 * @return
	 */
	public Case placeTir(char abscisse, int ordonnee) {
		Case c = new Case(abscisse, ordonnee);
		for (int i = 0; i < bateaux.length; i++) {
			Bateau b = bateaux[i];
			Case caseResultatDuTir = b.verifieTir(c);
			b.metAjourEtatBateau(caseResultatDuTir);
//			System.out.println("ETAT DU BATEAU : "+ b.getNom() + " - Etat : " + b.getEtat());
			if (caseResultatDuTir != null && caseResultatDuTir.isTouche()) {
				// Si case du bateau , case marquée 'touche'
				return caseResultatDuTir;
			}
		}
		return c;
	}

	/**
	 * Place le bateau b sur la grille à partir de la case c et l'orientation o Pour
	 * chaque placement, on verifie que les cases sont disponibles. Si le bateau
	 * n'est pas placeable on re-initialise les cases du bateau déjà placées par
	 * appel de Bateau.retireBateau()
	 * 
	 * @param b
	 * @param c
	 * @param orientation
	 * @return
	 */
	public Bateau placeBateauSurGrille(Bateau b, Case c, char orientation) {
		b.place(c, orientation);
		boolean verif = verifieSiCasesDejaOccupees(b);

		// On retire le bateau si une case est déjà occupée
		if (verif == true) {
//			System.out.println("Le bateau '" + b.getNom() + "' ne peut pas être placé en : " + c + "\n");
			b.retireBateau();
		}
		return b;
	}

	/**
	 * @param bateauAPlacer
	 * @return
	 */
	private boolean verifieSiCasesDejaOccupees(Bateau bateauAPlacer) {
		Case[] cases = bateauAPlacer.getTableauDeCase();
		for (int i = 0; i < cases.length; i++) {
			Case caseDuBateauAPlacer = cases[i];
			for (int j = 0; j < bateaux.length; j++) {
				Bateau unBateauDejaPlace = bateaux[j];
				// On vérifie que la case n'est pas occupée par un autre bateau ni autour de ce
				// bateau
				if (unBateauDejaPlace != bateauAPlacer && (unBateauDejaPlace.estCeUneCaseDuBateau(caseDuBateauAPlacer)
						|| unBateauDejaPlace.estCeUneCaseAutourDuBateau(caseDuBateauAPlacer))) {
					return true;
				}
			}
		}
		return false;
	}

	/**
	 * procédure pour aider à placer de façon aléatoire les bateaux d'une grille
	 * Quand un bateau ne peut pas être placé sur une case et une orientation, on
	 * recommence le tirage du placement
	 * 
	 */
	public void placeTousLesBateauxSurGrilleAuHasard() {
		for (int i = 0; i < getBateaux().length; i++) {
			Bateau b = getBateaux()[i];
			// On tente de placer le bateau tant qu'il n'est pas placé (erreur de placement)
			while (!b.bateauEstPlace()) {

				char x = (char) ((Math.random() * 9) + 'A'); // Caractère aléatoire entre A et J
				int y = (int) (Math.random() * 9);
				char orientation = 'H';
				if (Math.random() >= 0.5) {
					orientation = 'V'; // sert à ce que la moitié des bateaux soient placés verticalement
				}

				Case c = new Case(x, y);
//				System.out.println("On tente de placer le bateau '" + b.getNom() + "' sur la position " + c
//						+ " avec l'orientation " + orientation);
				placeBateauSurGrille(b, c, orientation);
			}
		}
	}

	public Bateau getBateau(Case c) {
		Bateau resultat = null;
		for (Bateau b : bateaux) {
			if (b.estCeUneCaseDuBateau(c)) {
				return b;
			}
		}
		return resultat;
	}

}
