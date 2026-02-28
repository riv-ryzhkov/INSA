public class Affichescore {
	public static void affichescore (int[] scoresjoueurs, String[] nomsjoueurs) {
		try {Thread.sleep(1000);} catch (Exception e) {} //Attends 1 sec pour le dynamisme du programme
		System.out.println("\nLes scores sont");
		for (int i = 0; i < 2; i++) {
			try {Thread.sleep(500);} catch (Exception e) {}//attends 0,5 sec
			System.out.println(scoresjoueurs[i] + " pour " + nomsjoueurs[i]);
		}
	}
}
