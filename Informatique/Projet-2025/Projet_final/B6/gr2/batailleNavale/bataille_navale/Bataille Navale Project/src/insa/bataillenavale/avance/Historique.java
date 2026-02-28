package insa.bataillenavale.avance;

import java.util.ArrayList;

import insa.bataillenavale.Case;

/**
 * [NOUVEAU] : Classe pour gérer l'historique des tirs d'un joueur
 * 
 * Cette classe enregistre tous les tirs effectués pendant une partie,
 * avec leur résultat (touché, coulé, à l'eau). Elle permet ensuite
 * d'analyser les habitudes de jeu pour la heatmap et les suggestions etc
 * 
 * Chaque tir est stocké comme un objet TirHistorique qui contient :
 * - Les coordonnées (colonne, ligne)
 * - Le résultat du tir
 * - Le numéro du tour
 * 
 * Utilisation :
 *   Historique hist = new Historique("Joueur1");
 *   hist.ajouterTir('A', 0, ResultatTir.TOUCHE, 1);
 *   hist.afficherHistorique();
 */
public class Historique {

    // [NOUVEAU] : Classe interne pour représenter un tir dans l'historique
    public static class TirHistorique {
        private char colonne;      // Colonne du tir (A-J)
        private int ligne;         // Ligne du tir (0-9)
        private String resultat;   // "TOUCHE", "COULE", "EAU"
        private int numeroTour;    // Numéro du tour où le tir a été effectué

        /**
         * Constructeur
         */
        public TirHistorique(char colonne, int ligne, String resultat, int numeroTour) {
            this.colonne = colonne;
            this.ligne = ligne;
            this.resultat = resultat;
            this.numeroTour = numeroTour;
        }

        // Getters
        public char getColonne() { return colonne; }
        public int getLigne() { return ligne; }
        public String getResultat() { return resultat; }
        public int getNumeroTour() { return numeroTour; }

        @Override
        public String toString() {
            return "Tour " + numeroTour + " : " + colonne + (ligne + 1) + " -> " + resultat;
        }
    }

    // [NOUVEAU] : Attributs de l'historique
    private String nomJoueur;                      // Nom du joueur propriétaire de cet historique
    private ArrayList<TirHistorique> tirs;         // Liste de tous les tirs
    private int nbTouche;                          // Compteur de tirs touchés
    private int nbCoule;                           // Compteur de bateaux coulés
    private int nbEau;                             // Compteur de tirs à l'eau
    private int nbTour;                             // Compteur de tirs à l'eau

    /**
     * [NOUVEAU] : Constructeur de l'historique
     * 
     * @param nomJoueur le nom du joueur (pour l'affichage)
     */
    public Historique(String nomJoueur) {
        this.nomJoueur = nomJoueur;
        this.tirs = new ArrayList<>();
        this.nbTouche = 0;
        this.nbCoule = 0;
        this.nbEau = 0;
    }

    /**
     * [NOUVEAU] : Ajoute un tir à l'historique
     * 
     * @param colonne la colonne visée (A-J)
     * @param ligne la ligne visée (0-9)
     * @param resultat le résultat : "TOUCHE", "COULE" ou "EAU"
     * @param numeroTour le numéro du tour actuel
     */
    public void ajouterTir(Case c, int numeroTour) {
        TirHistorique tir = new TirHistorique(c.getAbscisse(), c.getOrdonnee(), c.getStatut(), numeroTour);
        tirs.add(tir);

        // Mise à jour des compteurs
        switch (c.getStatut()) {
            case "TOUCHE":
                nbTouche++;
                break;
            case "COULE":
                nbCoule++;
                nbTouche++; // Un coulé est aussi un touché
                break;
            case "EAU":
                nbEau++;
                break;
        }
    }

    /**
     * [NOUVEAU] : Retourne le nombre total de tirs effectués
     * @return le nombre de tirs
     */
    public int getNombreTirs() {
        return tirs.size();
    }

    /**
     * [NOUVEAU] : Retourne la liste de tous les tirs
     * @return ArrayList des tirs historiques
     */
    public ArrayList<TirHistorique> getTirs() {
        return tirs;
    }

    /**
     * [NOUVEAU] : Calcule le pourcentage de précision (tirs touchés / total)
     * @return le pourcentage de précision (0-100)
     */
    public double getPrecision() {
        if (tirs.isEmpty()) {
            return 0.0;
        }
        return (double) nbTouche / tirs.size() * 100.0;
    }

    /**
     * [NOUVEAU] : Vérifie si une case a déjà été tirée
     * 
     * @param colonne la colonne à vérifier
     * @param ligne la ligne à vérifier
     * @return true si la case a déjà été tirée, false sinon
     */
    public boolean caseDejaJouee(char colonne, int ligne) {
        for (TirHistorique tir : tirs) {
            if (tir.getColonne() == colonne && tir.getLigne() == ligne) {
                return true;
            }
        }
        return false;
    }

    /**
     * [NOUVEAU] : Affiche l'historique complet des tirs (mais dans le terminal)
     */
    public void afficherHistorique() {
        System.out.println("\n========== HISTORIQUE DES TIRS DE " + nomJoueur.toUpperCase() + " ==========");
        if (tirs.isEmpty()) {
            System.out.println("Aucun tir effectué.");
        } else {
            for (TirHistorique tir : tirs) {
                System.out.println("  " + tir);
            }
        }
        System.out.println("--------------------------------------------");
        System.out.println("Total : " + tirs.size() + " tirs");
        System.out.println("Touchés : " + nbTouche + " | À l'eau : " + nbEau);
        System.out.println("Précision : " + String.format("%.1f", getPrecision()) + "%");
        System.out.println("============================================\n");
    }

    /**
     * [NOUVEAU] : Affiche un résumé court de l'historique (une ligne)
     */
    public void afficherResume() {
        System.out.println(nomJoueur + " : " + tirs.size() + " tirs, " 
            + nbTouche + " touchés, " + nbEau + " à l'eau (" 
            + String.format("%.1f", getPrecision()) + "% précision)");
    }

    /**
     * [NOUVEAU] : Retourne les 5 derniers tirs (pour affichage rapide)
     * @return une chaîne listant les derniers tirs
     */
    public String getDerniersTirs(int n) {
        StringBuilder sb = new StringBuilder();
        int debut = Math.max(0, tirs.size() - n);
        for (int i = debut; i < tirs.size(); i++) {
            sb.append("  ").append(tirs.get(i)).append("\n");
        }
        return sb.toString();
    }

    // Getters pour les statistiques
    public int getNbTouche() { return nbTouche; }
    public int getNbCoule() { return nbCoule; }
    public int getNbEau() { return nbEau; }
    public String getNomJoueur() { return nomJoueur; }

	/**
	 * [NOUVEAU] : Ajoute un tir à l'historique
	 * 
	 * @param colonne la colonne visée (A-J)
	 * @param ligne la ligne visée (0-9)
	 * @param resultat le résultat : "TOUCHE", "COULE" ou "EAU"
	 * @param numeroTour le numéro du tour actuel
	 */
	public void ajouterTir(char colonne, int ligne, String resultat, int numeroTour) {
	    TirHistorique tir = new TirHistorique(colonne, ligne, resultat, nbTour++);
	    tirs.add(tir);
	
	    // Mise à jour des compteurs
	    switch (resultat) {
	        case "TOUCHE":
	            nbTouche++;
	            break;
	        case "COULE":
	            nbCoule++;
	            nbTouche++; // Un coulé est aussi un touché
	            break;
	        case "EAU":
	            nbEau++;
	            break;
	    }
	}
}