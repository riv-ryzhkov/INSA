public class main {
	public static void main (String[] args) {
	String[] dictionnaire = Initialisationdictionnaire.Initialisationdictionnaire(); //initialise le dictionnaire
	//intro du jeu
	System.out.println("Bienvenue sur le jeu des chiffres et des lettres");
	try {Thread.sleep(1000);} catch (Exception e) {}
	System.out.println("Le jeu se passera en 10 manches :");
	try {Thread.sleep(1000);} catch (Exception e) {}
	System.out.println("Cinq manches de chiffres");
	try {Thread.sleep(1000);} catch (Exception e) {}
	System.out.println("Et cinq manches de lettres");
	try {Thread.sleep(1000);} catch (Exception e) {}
	System.out.println("Le jeu va commencer");
	try {Thread.sleep(1000);} catch (Exception e) {}
	String[] nomsjoueurs = new String[2]; //choix des noms
	System.out.println("Donnez le nom du joueur 1");
	nomsjoueurs[0] = Lire.S();
	System.out.println("Donnez le nom du joueur 2");
	nomsjoueurs[1] = Lire.S();
	int[] scoresjoueurs = new int[2]; //initialisation des scores
	scoresjoueurs[0] = 0;
	scoresjoueurs[1] = 0;
	for (int i = 0; i < 5; i++) { //fait cinq manche de chaque
		Affichescore.affichescore(scoresjoueurs, nomsjoueurs);
		scoresjoueurs = Modechiffre.modechiffre(scoresjoueurs, nomsjoueurs); //manche de chiffre
		Affichescore.affichescore(scoresjoueurs, nomsjoueurs);
		scoresjoueurs = Modelettre.Modelettre(scoresjoueurs, nomsjoueurs, dictionnaire, i); //manche de lettres
	}
	Affichescore.affichescore(scoresjoueurs, nomsjoueurs);
	if (scoresjoueurs[0] != scoresjoueurs[1]) { //vérifie que les deux joueurs ne sont pas a égalité
		if (scoresjoueurs[0] > scoresjoueurs[1]) { //determine le gagnant
			System.out.println(nomsjoueurs[0] + " a gagné la partie");
		} else {
			System.out.println(nomsjoueurs[1] + " a gagné la partie");
		}
	} else {
		System.out.println("\nLes deux joueurs sont a égalité match nul");
	}
}
}
