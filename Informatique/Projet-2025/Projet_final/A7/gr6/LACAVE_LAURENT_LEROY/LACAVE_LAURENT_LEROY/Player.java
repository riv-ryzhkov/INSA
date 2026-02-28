// Player.java
// Classe représentant un joueur (humain ou IA)

public abstract class Player {
    protected String name;     // nom du joueur
    protected Board board;     // son propre plateau (contient ses navires et les tirs reçus)
	protected int shotsFired = 0;
	protected int hits = 0;

    public Player(String name) {
        this.name = name;
        this.board = new Board(); // plateau 10x10 par défaut
    }

    // méthodes à implémenter : placement de tous les navires et jouer un tour
    public abstract void placeAllShips();
    // retourne true si le joueur rejoue (i.e., touche)
    public abstract boolean playTurn(Player opponent);

    public String getName() {
        return name;
    }

    public Board getBoard() {
        return board;
    }
        // Enregistre un tir
    public void registerShot(boolean hit) {
        shotsFired++;
        if (hit) {
            hits++;
        }
    }

    // Affiche les statistiques du joueur
    public void printStats() {
        double accuracy = shotsFired == 0 ? 0 : (100.0 * hits / shotsFired);

        System.out.println("Statistiques de " + name + " :");
        System.out.println("- Tirs effectués : " + shotsFired);
        System.out.println("- Touches : " + hits);
        System.out.printf("- Précision : %.1f %%\n", accuracy);
    }
}
