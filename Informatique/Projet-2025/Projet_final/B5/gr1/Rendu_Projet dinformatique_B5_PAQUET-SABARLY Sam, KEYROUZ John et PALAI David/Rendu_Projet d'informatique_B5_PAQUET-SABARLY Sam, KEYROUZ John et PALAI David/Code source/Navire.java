// Classe qui représente un seul bateau
public class Navire {

    // --- ATTRIBUTS  ---

    // Le nom du bateau
    private String nom;

    // La taille du bateau
    private int taille;

    // Compteur de dégâts : C'est la mémoire du bateau. Chaque fois qu'il est touché, on augmente ce nombre. Si touches == taille, le bateau est mort.
    private int touches;

    // --- CONSTRUCTEUR ---
    public Navire(String nom, int taille) {
        this.nom = nom;
        this.taille = taille;
        this.touches = 0; // Important : Un bateau neuf a 0 dégât au début
    }

    // --- Pour lire les infos sans les modifier ---

    public String getNom() {
        return nom;
    }

    public int getTaille() {
        return taille;
    }

    // --- MÉTHODES D'ACTION ---

    // Cette méthode est appelée par le Plateau quand un tir touche une case occupée par ce navire. Elle ajoute +1 au compteur de dégâts.
    public void estTouche() {
        this.touches++;
    }

    // On contrôle chaque tir pour savoir si on doit afficher "COULÉ".
    //  VRAI si le bateau a reçu autant de coups qu'il a de cases.
    public boolean estCoule() {
        return this.touches >= this.taille;
    }
}
