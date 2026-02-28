import java.util.ArrayList;
import java.util.List;

public abstract class Joueur {
    // on utilise protected pour que les classes enfants (Humain et IA)
    //  puissent accéder directement au nom ou à la grille.
    protected String nom;
    protected Grille grille;
    public List<Navire> flotte;

    public Joueur(String nom) {
        this.nom = nom;
        this.grille = new Grille();
        this.flotte = new ArrayList<>();
        initialiserFlotte();
    }

    private void initialiserFlotte() {
        flotte.add(new Navire("Cuirassé", 4));
        flotte.add(new Navire("Croiseur", 3));
        flotte.add(new Navire("Croiseur", 3));
        flotte.add(new Navire("Destroyer", 2));
        flotte.add(new Navire("Destroyer", 2));
        flotte.add(new Navire("Destroyer", 2));
        flotte.add(new Navire("Torpilleur", 1));
        flotte.add(new Navire("Torpilleur", 1));
        flotte.add(new Navire("Torpilleur", 1));
        flotte.add(new Navire("Torpilleur", 1));
    }

    public void analyserResultat(Coordonnee cible, String resultat) {
    // Vide par défaut, sera redéfinie dans IA
}

    // Méthode abstraite : l'implémentation sera différente pour l'Humain et l'IA
    public abstract Coordonnee choisirCible();

    // Méthode abstraite : le placement des navires diffère aussi
    public abstract void placerNavires();

    /**
     * Transmet un tir à la grille et vérifie si un navire est touché.
     */
    public String recevoirTir(Coordonnee cible) {
        return grille.enregistrerTir(cible);
    }

    /**
     * Vérifie si tous les navires du joueur sont coulés.
     */
    public boolean aPerdu() {
        return grille.tousLesNaviresCoulés();
    }

    // Getters
    public String getNom() { return nom; }
    public Grille getGrille() { return grille; }
}