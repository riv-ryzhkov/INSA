package insa.bataillenavale;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.List;

/**
 * 
 */
public class Bateau {
	
	/////////// VARIABLES /////////////////
	
	private int taille;
	private String nom;
	private Case[] tableauDeCaseDuBateau;
	private String etat;

	/////////// CONSTRUCTEURS /////////////////
	public Bateau() {
		super();
	}
	public Bateau(int taille, String nom) {
		this();
		this.taille = taille;
		this.nom = nom;
		tableauDeCaseDuBateau = new Case[taille];
		for (int i = 0; i < tableauDeCaseDuBateau.length; i++) {
			tableauDeCaseDuBateau[i] = new Case('Z', -1);
		}
		setEtat("NON_TOUCHE");
	}

	/////////// GETTER & SETTER /////////////////

	public int getTaille() {
		return taille;
	}

	public void setTaille(int taille) {
		this.taille = taille;
	}

	public String getNom() {
		return nom;
	}

	public void setNom(String nom) {
		this.nom = nom;
	}

	public Case[] getTableauDeCase() {
		return tableauDeCaseDuBateau;
	}

	public void setTableauDeCase(Case[] tableauDeCase) {
		this.tableauDeCaseDuBateau = tableauDeCase;
	}

	public String getEtat() {
		return etat;
	}
	public void setEtat(String nouvelEtat) {
		this.etat = nouvelEtat;
	}
	/////////// METHODES (FONCTIONS) /////////////////
	@Override
	public String toString() {
		return "Bateau [taille=" + taille + ", nom=" + nom + ", tableauDeCaseDuBateau="
				+ Arrays.toString(tableauDeCaseDuBateau) + "]";
	}

	/**
	 * @param c   Case initiale à partir de laquelle le bateau est placé sur
	 *                    une grille
	 * 
	 * @param orientation Horizontale / Vertical (H/V)
	 * @return TODO
	 */
	public Bateau place(Case c, char orientation) {

		// La case initiale du bateau (1er élément du tableau Case[])
		tableauDeCaseDuBateau[0] = c;

		//Si le bateau n'occupe qu'une seule case, on n'a pas besoin de demander l'orientation
		if (tableauDeCaseDuBateau.length==1) {
			return this;
		}
		
		if (orientation == 'H') {
			for (int i = 1; i < tableauDeCaseDuBateau.length; i++) {
				char abscisse = tableauDeCaseDuBateau[i - 1].abscisseSuivant();
				int ordonnee = c.getOrdonnee();
				if(isAbscisseValide(abscisse) && isOrdonneeValide(ordonnee)) {
					tableauDeCaseDuBateau[i].setAbscisse(abscisse);
					tableauDeCaseDuBateau[i].setOrdonnee(ordonnee);
				}
				else {
					return null;
				}
			}
			return this;
		}
		if (orientation == 'V') {
			for (int i = 1; i < tableauDeCaseDuBateau.length; i++) {
				char abscisse = c.getAbscisse();
				int ordonnee = tableauDeCaseDuBateau[i - 1].getOrdonnee() + 1;
				
				if(isAbscisseValide(abscisse) && isOrdonneeValide(ordonnee)) {
					tableauDeCaseDuBateau[i].setAbscisse(abscisse);
					tableauDeCaseDuBateau[i].setOrdonnee(ordonnee);
				}
				else {
					return null;
				}				
			}
			return this;			
		}
		System.out.println("Erreur ! Il faut rentrer H ou V\n");
		return null;
	}
	
		
	
	public static boolean isOrdonneeValide(int ordonnee) {
		if (ordonnee >= 0 && ordonnee<=9) {
			return true;
		}
		return false;
	}
		
	public static boolean isAbscisseValide(char abscisse) {
		if (abscisse== 'A' || abscisse== 'B' || abscisse== 'C' || abscisse== 'D' || abscisse== 'E' || abscisse== 'F' || abscisse== 'G' || abscisse== 'H' || abscisse== 'I' || abscisse== 'J') {
			return true;
		}
		return false;
	}
	


	/**
	 * Verifie si la case en paramètre c est une case occupée par le bateau
	 * @param c
	 * @return true ou false
	 */
	public boolean estCeUneCaseDuBateau(Case c) {
		for (int i = 0; i < tableauDeCaseDuBateau.length; i++) {
			if (tableauDeCaseDuBateau[i].getAbscisse() == c.getAbscisse()
					&& tableauDeCaseDuBateau[i].getOrdonnee() == c.getOrdonnee()) {
				return true;
			}
		}
		return false;
	}
	
	
	/**
	 * Verifie si la case en paramètre est une case autour du bateau 
	 * @param caseDuBateaauAPlacer
	 * @return true ou false
	 */
	public boolean estCeUneCaseAutourDuBateau(Case caseDuBateauAPlacer) {
		Collection<Case> casesAutour = this.donneLesCasesAutourDuBateau();
//		System.out.println(casesAutour);
//		System.out.println(caseDuBateauAPlacer);
		return casesAutour.contains(caseDuBateauAPlacer);
	}
	
	
	/**
	 * Donne les cases autour du bateau
	 * @param c
	 * @return true ou false
	 */
	public List<Case> donneLesCasesAutourDuBateau() {
		List<Case> casesAutourDuBateau = new ArrayList<>();
		
		for (int i = 0; i < tableauDeCaseDuBateau.length; i++) {
			for (int j = 0; j < tableauDeCaseDuBateau[i].donneMoiLesCasesAutour().size(); j++) {
				Case c = tableauDeCaseDuBateau[i].donneMoiLesCasesAutour().get(j);
				if (!casesAutourDuBateau.contains(c)) {
					casesAutourDuBateau.add(c);	
				}	
			}			
		}
		for (int i = 0; i < tableauDeCaseDuBateau.length; i++) {
			casesAutourDuBateau.remove(tableauDeCaseDuBateau[i]);
		}
		return casesAutourDuBateau;
	}


	/**
	 * Permet de ré-initiliser les Cases (Abscisse & Ordonnée) du Bateau
	 */
	public void retireBateau() {
		for (int i = 0; i < tableauDeCaseDuBateau.length; i++) {
			tableauDeCaseDuBateau[i].setAbscisse('Z');
			tableauDeCaseDuBateau[i].setOrdonnee(-1);
			tableauDeCaseDuBateau[i].setStatut("NON OCCUPéE");
		}
	}

	/**
	 * Permet de savoir si un bateau occupe une case de la grille
	 * @return true ou false
	 */
	public boolean bateauEstPlace() {
		for (int i = 0; i < tableauDeCaseDuBateau.length; i++) {
			if (tableauDeCaseDuBateau[i].getAbscisse() == 'Z') {
				return false;
			}
		}
		return true;
	}

	/**
	 * Lors d'un tir on verifie que la case en paramêtre "c" est une Case du bateau.
	 * Si cela est le cas on dit que la Case est occupé
	 * @param c
	 * @return la case en la marquant comme touche (occupé) si c'est une case du bateau
	 * Sinon on renvoie null
	 */
	public Case verifieTir(Case c) {
		for (int i = 0; i < tableauDeCaseDuBateau.length; i++) {
			Case maCase = tableauDeCaseDuBateau[i];
			if (maCase.getAbscisse() == c.getAbscisse() && maCase.getOrdonnee() == c.getOrdonnee()) {
				//Le tir touche la case
				maCase.setTouche();
				return maCase;
			}
		}
		c.setEau();
		return c;
	}

	/**
	 * Donne l'état du bateau durant le jeu
	 * @param c TODO
	 * 
	 * @return String (Touché, Non Touché, Coulé)
	 */
	public String metAjourEtatBateau(Case c) {
		//Si case à l'EAU pas de changement d'etat du bateau
		if (c.isEau()) {
			return getEtat();
		}
		
		for (int i = 0; i < taille; i++) {
			if (!tableauDeCaseDuBateau[i].isTouche()) {
				setEtat("TOUCHE");
				return getEtat();
			}
		}
		setEtat("COULE");
		for (int i = 0; i < taille; i++) {
			tableauDeCaseDuBateau[i].setCoule();
		}
		return getEtat();

	}

	/**
	 * Répond TRUE si le bateau est coulé *
	 * 
	 * @return true or false
	 */
	public boolean estCoule() {
		return getEtat().equals("COULE");
	}

	/**
	 * Répond TRUE si le bateau est touche *
	 * 
	 * @return true or false
	 */
	public boolean estTouche() {
		return getEtat().equals("TOUCHE");	}
	
	/**
	 * Répond TRUE si le bateau est touche *
	 * 
	 * @return true or false
	 */
	public boolean estNonTouche() {
		return getEtat().equals("NON_TOUCHE");	}
	/**
	 * Trouve la case du bateau correspondant à des coordonnées.
	 */
	public Case trouverCaseBateau(Case coord) {
		for (Case c : getTableauDeCase()) {
			if (c.getAbscisse() == coord.getAbscisse() && c.getOrdonnee() == coord.getOrdonnee()) {
				return c;
			}
		}
		return null;
	}
}
