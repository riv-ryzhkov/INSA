package player;


import grid.Position;
import ship.Ship;
import ship.ShipType;
import utils.ConsoleDisplay;
import utils.InputReader;
import java.util.HashSet;
// Implémentation de Set pour stocker les positions sans doublons
import java.util.Set;
// Interface Set pour regrouper les positions d’un navire

public class HumanPlayer extends Player {
// Joueur contrôlé par un humain via la console

    public HumanPlayer(String name) {
        // Constructeur du joueur humain

        super(name);
        // Appelle le constructeur de la classe Player
    }

    @Override
    public void placeShips() {
        // Permet au joueur de placer manuellement ses navires

        System.out.println("\nPlacement des navires pour " + name);
        // Message indiquant le début du placement

        for (ShipType type : ShipType.values()) {
            // Parcourt tous les types de navires

            int count = getCount(type);
            // Récupère le nombre de navires à placer pour ce type

            for (int i = 0; i < count; i++) {
                // Place chaque navire un par un

                placeOneShip(type);
            }
        }
    }

    private int getCount(ShipType type) {
        // Retourne le nombre de navires à placer pour chaque type

        switch (type) {
            case BATTLESHIP: return 1;
            case CRUISER: return 2;
            case DESTROYER: return 3;
            case TORPEDO: return 4;
        }
        return 0;
        // Cas de sécurité (normalement jamais atteint)
    }

    private void placeOneShip(ShipType type) {
        // Gère le placement interactif d’un navire

        while (true) {
            // Boucle jusqu’à ce que le navire soit correctement placé

            System.out.println("\nVotre grille actuelle :");
            // Affiche la grille du joueur

            ConsoleDisplay.printGrid(grid, false);
            // false → n’affiche pas les tirs ennemis

            System.out.println("\nPlacer un " + type + " (taille " + type.size + ")");
            // Indique le type et la taille du navire à placer

            //  Orientation sécurisée
            String orientation;
            while (true) {
                // Boucle tant que l’orientation n’est pas valide

                System.out.print("Orientation (H/V) : ");
                // Demande l’orientation du navire

                orientation = InputReader.readLine().trim().toUpperCase();
                // Lit l’entrée utilisateur et la normalise

                if (orientation.equals("H") || orientation.equals("V")) {
                    // Vérifie que l’orientation est valide

                    break;
                }
                System.out.println("❌ Entrée invalide. Tapez H ou V.");
                // Message d’erreur si l’entrée est incorrecte
            }

            boolean horizontal = orientation.equals("H");
            // Détermine si le navire est horizontal

            //  Position sécurisée
            Position start = InputReader.readPosition();
            // Lit la position de départ du navire

            Set<Position> positions = new HashSet<>();
            // Ensemble des positions occupées par le navire

            for (int i = 0; i < type.size; i++) {
                // Calcule toutes les positions du navire

                int r = start.row + (horizontal ? 0 : i);
                // Ligne selon l’orientation

                int c = start.col + (horizontal ? i : 0);
                // Colonne selon l’orientation

                positions.add(new Position(r, c));
                // Ajoute la position calculée
            }

            Ship ship = new Ship(type, positions);
            // Crée le navire avec son type et ses positions

            if (grid.placeShip(ship)) {
                // Tente de placer le navire sur la grille

                System.out.println("✅ Navire placé avec succès.");
                // Confirmation du placement

                break;
                // Sort de la boucle
            } else {
                System.out.println("❌ Placement invalide (collision, contact ou hors grille).");
                // Message d’erreur si le placement échoue
            }
        }
    }

    @Override
    public Position chooseShot() {
        // Demande au joueur de choisir une position de tir

        while (true) {
            // Boucle jusqu’à ce qu’un tir valide soit choisi

            Position p = InputReader.readPosition();
            // Lit la position choisie par le joueur

            if (shotsTaken.contains(p)) {
                // Vérifie si la position a déjà été jouée

                System.out.println("❌ Vous avez déjà tiré sur cette case. Choisissez-en une autre.");
                // Message d’erreur
            } else {
                return p;
                // Position valide → tir accepté
            }
        }
    }

}

