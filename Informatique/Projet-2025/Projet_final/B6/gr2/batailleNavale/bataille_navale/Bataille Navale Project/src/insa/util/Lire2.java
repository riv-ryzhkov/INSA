package insa.util;

import java.util.Scanner;

/**
 * [NOUVEAU] : Classe utilitaire pour la lecture des entrées utilisateur.
 * 
 * Cette classe remplace/implémente la classe "Lire" utilisée dans les cours
 * INSA. Elle fournit des méthodes simples pour lire différents types de données
 * depuis le clavier avec gestion des erreurs.
 * 
 * Utilisation typique : char lettre = Lire.c(); // lit un caractère int nombre
 * = Lire.i(); // lit un entier char col = Lire.caractereEntreAetJ(); // lit une
 * colonne de A à J int lig = Lire.entierCompris(0, 9); // lit un entier entre 0
 * et 9
 */
public class Lire2 {

	// [NOUVEAU] : Scanner partagé pour toutes les méthodes de lecture
	// On utilise un seul Scanner pour éviter les problèmes de buffer
	private static Scanner scanner = new Scanner(System.in);

	/**
	 * [NOUVEAU] : Lit un caractère depuis le clavier. Prend le premier caractère de
	 * la ligne saisie.
	 * 
	 * @return le caractère lu
	 */
	public static char c() {
		String ligne = scanner.nextLine();
		// Si l'utilisateur appuie juste sur Entrée, on redemande
		while (ligne.isEmpty()) {
			System.out.print("Veuillez entrer un caractère : ");
			ligne = scanner.nextLine();
		}
		return ligne.charAt(0);
	}

	/**
	 * [NOUVEAU] : Lit un entier depuis le clavier. Redemande tant que l'entrée
	 * n'est pas un entier valide.
	 * 
	 * @return l'entier lu
	 */
	public static int i() {
		while (true) {
			try {
				String ligne = scanner.nextLine();
				return Integer.parseInt(ligne.trim());
			} catch (NumberFormatException e) {
				System.out.print("Entrée invalide. Veuillez entrer un nombre entier : ");
			}
		}
	}

	/**
	 * [NOUVEAU] : Lit une chaîne de caractères depuis le clavier.
	 * 
	 * @return la chaîne lue
	 */
	public static String s() {
		return scanner.nextLine();
	}

	/**
	 * [NOUVEAU] : Lit un caractère compris entre 'A' et 'J' (pour les colonnes).
	 * Accepte aussi les minuscules et les convertit en majuscules. Redemande tant
	 * que le caractère n'est pas valide.
	 * 
	 * @return un caractère entre 'A' et 'J'
	 */
	public static char caractereEntreAetJ() {
		while (true) {
			String ligne = scanner.nextLine().trim().toUpperCase();
			if (ligne.length() >= 1) {
				char c = ligne.charAt(0);
				if (c >= 'A' && c <= 'J') {
					return c;
				}
			}
			System.out.print("Entrée invalide. Veuillez entrer une lettre entre A et J : ");
		}
	}

	/**
	 * [NOUVEAU] : Lit un entier compris entre min et max (inclus). Redemande tant
	 * que l'entier n'est pas dans l'intervalle.
	 * 
	 * @param min la valeur minimale acceptée
	 * @param max la valeur maximale acceptée
	 * @return un entier compris entre min et max
	 */
	public static int entierCompris(int min, int max) {
		while (true) {
			try {
				String ligne = scanner.nextLine();
				int valeur = Integer.parseInt(ligne.trim());
				if (valeur >= min && valeur <= max) {
					return valeur;
				}
				System.out.print("Veuillez entrer un nombre entre " + min + " et " + max + " : ");
			} catch (NumberFormatException e) {
				System.out.print("Entrée invalide. Veuillez entrer un nombre entre " + min + " et " + max + " : ");
			}
		}
	}

	/**
	 * [NOUVEAU] : Lit un caractère H ou V (pour l'orientation des bateaux). Accepte
	 * aussi les minuscules.
	 * 
	 * @return 'H' pour horizontal ou 'V' pour vertical
	 */
	public static char lireOrientation() {
		while (true) {
			String ligne = scanner.nextLine().trim().toUpperCase();
			if (ligne.length() >= 1) {
				char c = ligne.charAt(0);
				if (c == 'H' || c == 'V') {
					return c;
				}
			}
			System.out.print("Entrée invalide. Veuillez entrer H (horizontal) ou V (vertical) : ");
		}
	}

	/**
	 * [NOUVEAU] : Lit un entier correspondant à un choix de menu. Utile pour les
	 * menus avec plusieurs options numérotées.
	 * 
	 * @param nbChoix le nombre de choix possibles (de 1 à nbChoix)
	 * @return le numéro du choix (entre 1 et nbChoix)
	 */
	public static int choixMenu(int nbChoix) {
		return entierCompris(1, nbChoix);
	}

	/**
	 * [NOUVEAU] : Attend que l'utilisateur appuie sur Entrée. Utile pour faire des
	 * pauses dans l'affichage (ex: changement de joueur).
	 */
	public static void attendreEntree() {
		System.out.println("\n>>> Appuyez sur Entrée pour continuer <<<");
		scanner.nextLine();
	}

	/**
	 * [NOUVEAU] : Demande une confirmation Oui/Non à l'utilisateur.
	 * 
	 * @return true si l'utilisateur répond Oui (O/o/Y/y), false sinon
	 */
	public static boolean confirmer() {
		while (true) {
			String ligne = scanner.nextLine().trim().toUpperCase();
			if (ligne.length() >= 1) {
				char c = ligne.charAt(0);
				if (c == 'O' || c == 'Y') {
					return true;
				} else if (c == 'N') {
					return false;
				}
			}
			System.out.print("Veuillez répondre par O (oui) ou N (non) : ");
		}
	}
}