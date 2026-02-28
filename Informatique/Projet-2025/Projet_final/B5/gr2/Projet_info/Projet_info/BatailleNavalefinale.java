import java.util.Random;

public class BatailleNavalefinale {
    static final int TAILLE = 10;
    static final char EAU = '~';
    static final char NAVIRE = 'N';
    static final char TOUCHE = 'X';
    static final char RATE = 'O';

    // Plateaux
    static char[][] plateauJ1 = new char[TAILLE][TAILLE];
    static char[][] plateauJ2 = new char[TAILLE][TAILLE];
    static char[][] tirsJ1 = new char[TAILLE][TAILLE];
    static char[][] tirsJ2 = new char[TAILLE][TAILLE];

    static Random random = new Random();

    public static void main(String[] args) {
        System.out.println("=== BATAILLE NAVALE ===\n");
        
        // Choix du mode de jeu
        System.out.println("Choisissez le mode de jeu :");
        System.out.println("1 - Joueur contre Joueur");
        System.out.println("2 - Joueur contre Ordinateur");
        System.out.print("Votre choix : ");
        int modeJeu = Lire.i();
        
        // Initialiser les plateaux
        Plateau.initialiserPlateau(plateauJ1);
        Plateau.initialiserPlateau(plateauJ2);
        Plateau.initialiserPlateau(tirsJ1);
        Plateau.initialiserPlateau(tirsJ2);
        
        if (modeJeu == 1) {
            System.out.println("\n=== MODE JOUEUR CONTRE JOUEUR ===\n");
            
            System.out.println("JOUEUR 1 - Placement des navires");
            Plateau.placerTousLesNavires(plateauJ1);
            
            System.out.println("\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n");
            
            System.out.println("JOUEUR 2 - Placement des navires");
            Plateau.placerTousLesNavires(plateauJ2);
            
            Jeu.jouerPartie(false, 1, plateauJ1, plateauJ2, tirsJ1, tirsJ2);
            
        } else if (modeJeu == 2) {
            System.out.println("\n=== MODE JOUEUR CONTRE ORDINATEUR ===\n");

            System.out.println("Choisissez la difficulté :");
            System.out.println("1 - Facile (coups aléatoires)");
            System.out.println("2 - Difficile (chasse-ciblage)");
            System.out.print("Votre choix : ");
            int difficulte = Lire.i();

            System.out.println("JOUEUR 1 - Placement des navires");
            Plateau.placerTousLesNavires(plateauJ1);

            System.out.println("\nL'ordinateur place ses navires...");
            Plateau.placerNaviresAleatoires(plateauJ2);
            System.out.println("Navires de l'ordinateur placés !\n");

            Jeu.jouerPartie(true, difficulte, plateauJ1, plateauJ2, tirsJ1, tirsJ2);
        } else {
            System.out.println("Choix invalide !");
        }
    }
}
