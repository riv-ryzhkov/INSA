package insa.bataillenavale;

import insa.bataillenavale.avance.Heatmap;
import insa.bataillenavale.avance.Historique;
import insa.bataillenavale.avance.IA;

public class Joueur {
	/////////// VARIABLES /////////////////
	String nom;
	Grille maGrille;
	Historique monHistoriqueDeTir;
	Heatmap heatMap;
	IA ia;

	/////////// CONSTRUCTEURS /////////////////
	public Joueur(int nbBateau) {
		super();
		this.maGrille = new Grille(nbBateau);
		this.heatMap = new Heatmap();
	}
	
	public Joueur(String nom, int nbBateau) {
		this(nbBateau);
		this.nom = nom;
		this.monHistoriqueDeTir = new Historique(this.getNom());
	}

	/////////// GETTERS & SETTERS /////////////////	
	/**
	 * @return the nom
	 */
	public String getNom() {
		return nom;
	}
	/**
	 * @param nom the nom to set
	 */
	public void setNom(String nom) {
		this.nom = nom;
	}
	/**
	 * @return the bateaux
	 */
	public Bateau[] getFlotte() {
		return getMaGrille().getBateaux();
	}
	/**
	 * @return the maGrille
	 */
	public Grille getMaGrille() {
		return maGrille;
	}
	/**
	 * @param maGrille the maGrille to set
	 */
	public void setMaGrille(Grille ma_grille) {
		this.maGrille = ma_grille;
	}

	public Historique getMonHistoriqueDeTir() {
		return monHistoriqueDeTir;
	}

	public Heatmap getHeatMapDesTirsAdverses() {
		return heatMap;
	}
	public IA getIa() {
		return ia;
	}

	public void setIa(IA ia) {
		this.ia = ia;
	}
	public boolean isIA() {
		return ia!=null;
	}	

	/////////// METHODES (FONCTIONS) /////////////////	
	/**
	 * Verifie que la flotte du joueur (bateaux de la grille du joueur) est totallement coulé ou pas
	 * @return true or false
	 */
	public boolean flotteCoule() {
		
		for (int i = 0; i < getMaGrille().getBateaux().length; i++) {
			if(!getMaGrille().getBateaux()[i].estCoule()) {
				//Le bateau n'est pas coulé donc la flotte n'est pas coulé
				return false;
			}
		}
		//Si on est là c'est parce que tous les bateaux sont coulés
		return true;
	}

	public Case placeTirSur(char colChar, int ligne, Joueur joueurAdverse) {

		Case caseResultatTir = joueurAdverse.getMaGrille().placeTir(colChar, ligne);

		// Mettre à jour l'historique et la heatmap
		getMonHistoriqueDeTir().ajouterTir(colChar, ligne, caseResultatTir.getStatut(), 0);
		joueurAdverse.getHeatMapDesTirsAdverses().enregistrerTir(colChar, ligne);

		if (isIA()) {
			this.getIa().resultatTir(caseResultatTir);			
		}
		return caseResultatTir;
	}

	@Override
	public String toString() {
		return "Joueur [nom=" + nom + ", ia=" + isIA() + "]";
	}
	
}

