public class Calculjoueur {	
	public static int calculjoueur (int scorejoueur, String nomjoueur, int nombres[], int cible) {
		System.out.println("A " + nomjoueur + " de donner sa réponse");
		String reponse = "a";
		while (!reponse.equals("oui") && !reponse.equals("non")) { //vérifie que le joueur dit bien oui ou on
			System.out.println("Avez vous trouver une solution ? (répondre par oui ou non)(oui meme si c'est une valeur éloignée)");
			reponse = Lire.S();  
		}
		if (reponse.equals("oui")) { //le joueur souhaite donner une solution
			System.out.println("Quelle valeur avez vous trouvé ?"); //le joueur annonce une valeur qu il va devoir atteindre
			int valeuratteinte = Lire.i();
			int a, b, nombrevaleurs = 6, nouvellevaleurdispo = -999, positionA, positionB;
			boolean erreur, reussite = true;
			char operation;
			int[] nombresdispo = new int[6]; //clone le tableaux des valeurs dispos pour pouvoir le modifier
			for (int i = 0; i < 6; i++) {
 		    nombresdispo[i] = nombres[i];
			}
			while (nouvellevaleurdispo != valeuratteinte) { //tant que le joueur n a pas atteint sa valeur annoncée on continue
				positionA = -999;
				positionB = -999;
				erreur = true;
				System.out.println("les valeurs utilisables sont :");
				for (int i = 0; i < nombrevaleurs; i++) { //affiche les valeurs dispos
					System.out.print(nombresdispo[i] + " ");  
				}
				try {Thread.sleep(500);} catch (Exception e) {}
				System.out.println("\nDonnez la première valeur");
				a = Lire.i();
				System.out.println("Donnez l'opération (+ ou - ou x ou /)");
				operation = Lire.c();
				System.out.println("Donnez la deuxième valeur");
				b = Lire.i();
				for (int i = 0; i < nombrevaleurs; i++) { // verifie que a et b sont dans le tableau
					if (a == nombresdispo[i]) {
						if (positionA == -999) {
							positionA = i;
						}
					}
					if (b == nombresdispo[i]) {
						positionB = i;
					}  
				}
				/* si valeur existe en double dans le tableau et que a et b 
				prennent cette valeur alors a prendra la premiere position et b la dernière */
				if (positionA == -999 || positionB == -999 || positionA == positionB) {
					System.out.println("Au moins une des deux valeurs n'est pas dans celles disponiles, on recommence");
					erreur = false;
				}
				if (erreur) { // ne rien faire si les valeurs de a ou de b ne sont pas valable
					switch (operation) { //attribue la nouvelle valeur avec l'opération adaptée
						case '+': nouvellevaleurdispo = a + b;
						 break;
						case '-': 
							if (a - b >= 0) {
								nouvellevaleurdispo = a - b;
							} else {    
								System.out.println("Cette oprération n'est pas valable, on recommence");
							}
							break;
						case 'x': nouvellevaleurdispo = a * b;
						   break;
						case '/':
						   if (b != 0) {
							  if (a % b == 0) {
									nouvellevaleurdispo = a / b;
								} else {
									System.out.println("Cette oprération n'est pas valable, on recommence");
									erreur = false;
								}
							} else {
								System.out.println("Cette oprération n'est pas valable, on recommence");
								erreur = false;
							}
							break;
						default: //si le programme ne reconnais pas l'opération tapée
							System.out.println("Cette oprération n'est pas valable, on recommence");
							erreur = false;
					}
				}
				if (erreur) { // ne rien faire si il y a une erreur avant
					if (positionA > positionB) { // échange les position pour gérer en premier la plus petite
						int x = positionA;
						positionA = positionB;
						positionB = x;	
					}
					for (int i = positionA; i < nombrevaleurs-1; i++) { //supprime la première valeur utilisée et decale les autres
						nombresdispo[i] = nombresdispo[i+1];
					}
					for (int i = positionB-1; i < nombrevaleurs-1; i++) { //supprime la deuxième valeur utilisée et décale les autres
						nombresdispo[i] = nombresdispo[i+1];
					}
					nombrevaleurs--;//diminue le nombre de valeur dispo
					nombresdispo[nombrevaleurs-1] = nouvellevaleurdispo; //ajoute la nouvelle valeur que le joueur va pouvoir utiliser
				}
				if (nombrevaleurs == 1 && nouvellevaleurdispo != valeuratteinte) { // le joueur n'a pas pu atteindre la valeur qu'il a dit avoir trouvée
					nouvellevaleurdispo = valeuratteinte; //on termine la boucle while
					reussite = false;
				}
			}
			if (reussite) { //on vérifie que le joueur a atteint son nombre dit
				if (10 - (Math.abs(cible-valeuratteinte)) > 0 ) {
					scorejoueur += 10 - (Math.abs(cible-valeuratteinte)); //calcul du nouveau score (10 points moins 1 point par écart par rapport au nombre cible)
					System.out.println("Vous gagnez " + (10 - (Math.abs(cible-valeuratteinte))) + " points" );
				} else {
					System.out.println("Votre nombre était trop éloigné de la cible vous gagnez 0 point");
				}
			} else {
				System.out.println("Vous n'avez pas réussit a atteindre votre nombre");
		    }
		} 
	return scorejoueur;
	}
}
