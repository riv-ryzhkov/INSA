public class Humain extends Joueur {

    public Humain(String nom) {
        super(nom);
    }

    /**
     * Demande au joueur où il veut tirer.
     */
    @Override
    public Coordonnee choisirCible() {
        System.out.println("\nC'est à votre tour de tirer, " + nom);
        System.out.print("Entrez la ligne (0-9) : ");
        int x = Lire.entierCompris(0, 9);
        System.out.print("Entrez la colonne (0-9) : ");
        int y = Lire.entierCompris(0, 9);
        
        return new Coordonnee(x, y);
    }

    /**
     * Gère la phase de placement initiale pour toute la flotte.
     */
    @Override
    public void placerNavires() {
        System.out.println("\n-------------------------------------------");
        System.out.println(nom + ", placez vos navires !");
        System.out.println("Règle : Aucun contact entre navires (même en diagonale).");
        
        for (Navire n : flotte) {
            boolean place = false;
            while (!place) {
                grille.afficher(false); // Affiche la grille AVEC les navires déjà placés
                System.out.println("\nPlacement du navire : " + n.getNom() + " (Taille : " + n.getTaille() + ")");
                
                System.out.print("Ligne de départ (0-9) : ");
                int x = Lire.entierCompris(0, 9);
                System.out.print("Colonne de départ (0-9) : ");
                int y = Lire.entierCompris(0, 9);
                
                System.out.print("Orientation (1: Horizontal, 2: Vertical) : ");
                int orientation = Lire.choix(2);
                boolean horizontal = (orientation == 1);

                if (grille.peutPlacer(x, y, n.getTaille(), horizontal)) {
                    grille.placer(n, x, y, horizontal);
                    place = true;
                    System.out.println("Navire placé avec succès !");
                } else {
                    System.out.println("Erreur : Placement impossible (hors grille ou contact avec un autre navire).");
                }
            }
        }
        System.out.println("\nTous vos navires sont placés !");
        grille.afficher(false);
    }
}