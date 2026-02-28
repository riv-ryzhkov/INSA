/**
 * Représente un navire de la flotte.
 */
public class Navire {
    private String nom;
    private int taille;
    private int pointsDeVie;

    public Navire(String nom, int taille) {
        this.nom = nom;
        this.taille = taille;
        // Au début, un navire a autant de PV que de cases occupées
        this.pointsDeVie = taille;
    }

    /**
     * Appelé lorsque le navire est touché par un tir.
     */
    public void enregistrerTouche() {
        if (pointsDeVie > 0) {
            pointsDeVie--;
        }
    } 

    /**
     * Vérifie si le navire est coulé (0 PV).
     */
    public boolean estCoule() {
        return pointsDeVie == 0;
    }

    // Getters
    public String getNom() { return nom; }
    public int getTaille() { return taille; }
    public int getPointsDeVie() { return pointsDeVie; }
}
