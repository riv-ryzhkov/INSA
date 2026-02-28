import java.util.Random;

public class AI {
	
	// constantes
    public static final int EASY = 1;
    public static final int MEDIUM = 2;

    private Grid enemyGrid;
    private Random random;
    private int difficulty;

    // Dernière case touchée 
    private int lastHitRow;
    private int lastHitCol;

// initialisation 

    public void init(Grid enemyGrid, int difficulty) {
        this.enemyGrid = enemyGrid;
        this.difficulty = difficulty;
        this.random = new Random();
        this.lastHitRow = -1;
        this.lastHitCol = -1;
    }

    // tour de l'IA

    public void playTurn() {

        boolean replay;

        do {
            if (difficulty == EASY) {
                replay = playRandomShot();
            } else {
                replay = playHuntShot();
            }
        } while (replay);
    }

    // niveau facile : tir aléatoire

    private boolean playRandomShot() {

        int row, col;

        do {
            row = random.nextInt(10);
            col = random.nextInt(10);
        } while (enemyGrid.alreadyShot(row, col));

        return shoot(row, col);
    }

    // niveau moyen : chasse ciblage

    private boolean playHuntShot() {

        int row, col;

        // Si on a déjà touché, on cible autour
        if (lastHitRow != -1) {

            int[][] directions = {
                {-1, 0}, // haut
                {1, 0},  // bas
                {0, -1}, // gauche
                {0, 1}   // droite
            };

            for (int i = 0; i < directions.length; i++) {

                row = lastHitRow + directions[i][0];
                col = lastHitCol + directions[i][1];

                if (isValidShot(row, col)) {
                    return shoot(row, col);
                }
            }

            //s'il n'y a plus rien autour, on oublie la cible
            lastHitRow = -1;
            lastHitCol = -1;
        }

        // sinon, tir aléatoire
        do {
            row = random.nextInt(10);
            col = random.nextInt(10);
        } while (enemyGrid.alreadyShot(row, col));

        return shoot(row, col);
    }

    // gestion du tir

    private boolean shoot(int row, int col) {

        boolean hit = enemyGrid.shoot(row, col);

        System.out.println("L'ordinateur tire en " + (char)('A' + col) + row);

        if (hit) {
            System.out.println("→ Touché !");
            lastHitRow = row;
            lastHitCol = col;
            return true; // rejoue
        } else {
            System.out.println("→ À l'eau.");
            return false;
        }
    }

    // vérification des coordonnées

    private boolean isValidShot(int row, int col) {
        return row >= 0 && row < 10 &&
               col >= 0 && col < 10 &&
               !enemyGrid.alreadyShot(row, col);
    }
}
