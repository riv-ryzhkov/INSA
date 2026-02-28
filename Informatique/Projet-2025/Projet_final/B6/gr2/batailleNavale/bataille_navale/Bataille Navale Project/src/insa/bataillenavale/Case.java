package insa.bataillenavale;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

public class Case {

	/////////// VARIABLES /////////////////
	char abscisse = 'Z'; // (de A à J)
	int ordonnee = -1; // (de 0 à 9)
	String statut = null;
	
	/////////// CONSTRUCTEUR /////////////////	
	public Case() {
		super();
	}
	public Case(char abscisse, int ordonnee) {
		this();
		this.abscisse = abscisse;
		this.ordonnee = ordonnee;
		this.statut = "OCCUPE"; // par defaut une case est de statu OCCUPE
	}
	
	/////////// GETTERS & SETTERS /////////////////
	public char getAbscisse() {
		return abscisse;
	}
	public void setAbscisse(char abscisse) {
		this.abscisse = abscisse;
	}
	public int getOrdonnee() {
		return ordonnee;
	}
	public void setOrdonnee(int ordonnee) {
		this.ordonnee = ordonnee;
	}
	public String getStatut() {
		return statut;
	}
	public void setStatut(String statut) {
		this.statut = statut;
	}
	public boolean isTouche() {
		return getStatut().equals("TOUCHE")||getStatut().equals("COULE");
	}
	public void setTouche() {
		this.statut = "TOUCHE";
	}
	public boolean isEau() {
		return getStatut().equals("EAU");
	}
	public void setEau() {
		this.statut = "EAU";
	}
	public boolean isCoule() {
		return getStatut().equals("COULE");
	}
	public void setCoule() {
		this.statut = "COULE";
	}
	
	/////////// METHODES (FONCTIONS) /////////////////	
	/**
	 * Aide a placer un bateau en donnant l'abscisse de la case suivante 
	 * @return char
	 */
	public char abscisseSuivant() {
		switch (getAbscisse()) {
		case 'A':
			return 'B';
		case 'B':
			return 'C';
		case 'C':
			return 'D';
		case 'D':
			return 'E';
		case 'E':
			return 'F';
		case 'F':
			return 'G';
		case 'G':
			return 'H';
		case 'H':
			return 'I';
		case 'I':
			return 'J';		
		default: 
			return 'Z';

		}
	}
	
	private char abscissePrecedent() {
		switch (getAbscisse()) {
		case 'A':
			return 'Z';
		case 'B':
			return 'A';
		case 'C':
			return 'B';
		case 'D':
			return 'C';
		case 'E':
			return 'D';
		case 'F':
			return 'E';
		case 'G':
			return 'F';
		case 'H':
			return 'G';
		case 'I':
			return 'H';	
		case 'J' :
			return 'I';
		default: 
			return 'Z';

		}
	}
	
	
	@Override
	public String toString() {
		return "Case [abscisse=" + abscisse + ", ordonnee=" + ordonnee + ", statut=" + getStatut() + "]";
	}
	
	public List<Case> donneMoiLesCasesAutour(){
		List<Case> listeDesCaseAutour = new ArrayList<Case>();
		Case tempCase; 
		char abscisse;
		int ordonnee;
		// 
		abscisse = this.abscisseSuivant();
		ordonnee = this.getOrdonnee();
		if (Bateau.isAbscisseValide(abscisse)&&Bateau.isOrdonneeValide(ordonnee)) {
			tempCase = new Case(abscisse, ordonnee);
			listeDesCaseAutour.add(tempCase);			
		}
		//
		abscisse = this.abscisseSuivant();
		ordonnee = this.getOrdonnee()-1;
		if (Bateau.isAbscisseValide(abscisse)&&Bateau.isOrdonneeValide(ordonnee)) {
			tempCase = new Case(abscisse, ordonnee);
			listeDesCaseAutour.add(tempCase);			
		}
		//
		abscisse = this.getAbscisse();
		ordonnee = this.getOrdonnee()-1;
		if (Bateau.isAbscisseValide(abscisse)&&Bateau.isOrdonneeValide(ordonnee)) {
			tempCase = new Case(abscisse, ordonnee);
			listeDesCaseAutour.add(tempCase);			
		}
		//
		abscisse = this.abscissePrecedent();
		ordonnee = this.getOrdonnee()-1;
		if (Bateau.isAbscisseValide(abscisse)&&Bateau.isOrdonneeValide(ordonnee)) {
			tempCase = new Case(abscisse, ordonnee);
			listeDesCaseAutour.add(tempCase);			
		}
		//
		abscisse = this.abscissePrecedent();
		ordonnee = this.getOrdonnee();
		if (Bateau.isAbscisseValide(abscisse)&&Bateau.isOrdonneeValide(ordonnee)) {
			tempCase = new Case(abscisse, ordonnee);
			listeDesCaseAutour.add(tempCase);
		}
		//
		abscisse = this.abscissePrecedent();
		ordonnee = this.getOrdonnee()+1;
		if (Bateau.isAbscisseValide(abscisse)&&Bateau.isOrdonneeValide(ordonnee)) {
			tempCase = new Case(abscisse, ordonnee);
			listeDesCaseAutour.add(tempCase);
		}
		//
		abscisse = this.getAbscisse();
		ordonnee = this.getOrdonnee()+1;
		if (Bateau.isAbscisseValide(abscisse)&&Bateau.isOrdonneeValide(ordonnee)) {
			tempCase = new Case(abscisse, ordonnee);
			listeDesCaseAutour.add(tempCase);
		}
		//
		abscisse = this.abscisseSuivant();
		ordonnee = this.getOrdonnee()+1;
		if (Bateau.isAbscisseValide(abscisse)&&Bateau.isOrdonneeValide(ordonnee)) {
			tempCase = new Case(abscisse, ordonnee);
			listeDesCaseAutour.add(tempCase);
		}
		
		return listeDesCaseAutour;
	}
	@Override
	public int hashCode() {
		return Objects.hash(abscisse, ordonnee);
	}
	@Override
	public boolean equals(Object obj) {
		if (this == obj)
			return true;
		if (obj == null)
			return false;
		if (getClass() != obj.getClass())
			return false;
		Case other = (Case) obj;
		return abscisse == other.abscisse && ordonnee == other.ordonnee;
	}

	

}