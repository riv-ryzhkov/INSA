package ship;


public enum ShipType {
// Enumération représentant les différents types de navires du jeu

    BATTLESHIP(4),
    // Navire le plus grand, occupe 4 cases

    CRUISER(3),
    // Navire de taille moyenne, occupe 3 cases

    DESTROYER(2),
    // Navire plus petit, occupe 2 cases

    TORPEDO(1);
    // Navire le plus petit, occupe 1 case

    public final int size;
    // Taille du navire (nombre de cases occupées)

    ShipType(int size) {
        // Constructeur de l'énumération

        this.size = size;
        // Initialise la taille associée au type de navire
    }
}

