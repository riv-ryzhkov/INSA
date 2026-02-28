import java.util.Scanner;

public class Game {

    private Player player1;
    private Player computer;
    private AI ai;
    private Scanner scanner;

    // initialisation

    public void init() {
        scanner = new Scanner(System.in);
    }

    // début du jeu

    public void start() {

        System.out.println("=== BATAILLE NAVALE ===");
        System.out.println("1 - Joueur contre Joueur");
        System.out.println("2 - Joueur contre Ordinateur");

        int choice = scanner.nextInt();
        
        while(choice!= 1 && choice !=2){
			System.out.println("Choisis 1 ou 2 uniquement");
			System.out.println("1 - Joueur contre Joueur");
			System.out.println("2 - Joueur contre Ordinateur");
			choice=scanner.nextInt();
		}
		
        if (choice == 1) {
            startPvP();
        } else {
            startPvE();
        } 
}
    // joueur vs joueur 
    
    private void startPvP() {

        Player player1 = new Player();
        player1.init("Joueur 1");

        Player player2 = new Player();
        player2.init("Joueur 2");

        player1.placeShips(scanner);
        clearScreen();

        player2.placeShips(scanner);
        clearScreen();

        Player current = player1;
        Player opponent = player2;

        while (true) {

            current.playTurn(opponent, scanner);

            if (opponent.hasLost()) {
                System.out.println(current.getName() + " a gagné !");
                break;
            }

            // Changement de joueur
            Player temp = current;
            current = opponent;
            opponent = temp;

            System.out.println("Passe l'ordinateur à l'autre joueur.");
            scanner.nextLine();
            scanner.nextLine();
            clearScreen();
        }
    }

    // joueur vs ia

    private void startPvE() {

        player1 = new Player();
        player1.init("Joueur");

        computer = new Player();
        computer.init("Ordinateur");

        int difficulty = chooseDifficulty(); // choix de la difficulté

        // placement des navires
        player1.placeShips(scanner);
        computer.getGrid().placeFleetRandomly();

        // initialisation de l'IA
        ai = new AI();
        ai.init(player1.getGrid(), difficulty);

        while (true) {

            System.out.println("\nTa grille :");
            player1.getGrid().display(true);

            System.out.println("\nGrille de l'ordinateur :");
            computer.getGrid().display(false);

            // tour du joueur
            player1.playTurn(computer, scanner);
            if (computer.hasLost()) {
                System.out.println("Tu as gagné !!!");
                break;
            }

            // tour de l'IA
            ai.playTurn();
            if (player1.hasLost()) {
                System.out.println("L'ordinateur a gagné :(");
                break;
            }
        }
    }

    // choix de la difficulté

    private int chooseDifficulty() { 

        System.out.println("\nChoisis la difficulté :");
        System.out.println("1 - Facile (tir aléatoire)");
        System.out.println("2 - Moyen (chasse-ciblage)");

        int choice = scanner.nextInt();
        
        while (choice!=1 && choice!=2){
			System.out.println("Choisis 1 ou 2 uniquement");
			System.out.println("1 - Facile (tir aléatoire)");
			System.out.println("2 - Moyen (chasse-ciblage)");
			choice= scanner.nextInt();
		}

        if (choice == 2) {
            return AI.MEDIUM;
        }

        return AI.EASY;
    }

    private void clearScreen() {
        for (int i = 0; i < 40; i++) {
            System.out.println();
        }
    }
}
