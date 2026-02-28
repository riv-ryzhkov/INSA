/*
 * Chiffres.java
 * 
 * Copyright 2024 zoeca <zoeca@BOOK-1J9P8DGHKI>
 * 
 * This program is free software; you can redistribute it and/or modify
 * it under the terms of the GNU General Public License as published by
 * the Free Software Foundation; either version 2 of the License, or
 * (at your option) any later version.
 * 
 * This program is distributed in the hope that it will be useful,
 * but WITHOUT ANY WARRANTY; without even the implied warranty of
 * MERCHANTABILITY or FITNESS FOR A PARTICULAR PURPOSE.  See the
 * GNU General Public License for more details.
 * 
 * You should have received a copy of the GNU General Public License
 * along with this program; if not, write to the Free Software
 * Foundation, Inc., 51 Franklin Street, Fifth Floor, Boston,
 * MA 02110-1301, USA.
 * 
 * 
 */
package Librairie;

import java.util.Random;

public class Chiffres {

	public void mode_Chiffres(int[] nb_vise, String[] tabOperateurs,int[] nb_aleatoire) {
		Chiffres chiffres = new Chiffres();
		Random random = new Random();
		int []nb_hasard = new int [14];
		nb_vise[0] = 101 + random.nextInt(899);
		double nb_visee = (double)nb_vise[0];
		for (int i = 0; i < 10; i++) {
			nb_hasard[i] = i + 1;
		}
		nb_hasard[10] = 25;
		nb_hasard[11] = 50;
		nb_hasard[12] = 75;
		nb_hasard[13] = 100;
		for (int i = 0; i < 6; i++) {
			Random r = new Random();
			int randomNumber = r.nextInt(14);
			nb_aleatoire[i] = nb_hasard[randomNumber];
		}
		if (chiffres.verification(nb_aleatoire, nb_visee, tabOperateurs) != true) {
			chiffres.mode_Chiffres(nb_vise, tabOperateurs,nb_aleatoire);
		} 
	}

	private double boucle1_verification(int i, int j, int k, int l, int m, int n,
			double courant, int[] nb_aleatoire, double nb_visee, String[] tabOperateurs) {
		double retour_nontrouve = 0;
		boolean trouvee = false;
		@SuppressWarnings("unused")
		double courant_precedant = courant;
		// Je vérifie que le n est différent de tout les precedents
		// J'ai déjà vérifiée tout les autres
		if ((i != n) && (j != n)
				&& (k != n) && (l != n)
				&& (m != n)) {

			if ( (courant * nb_aleatoire[n]) == nb_visee) {
				tabOperateurs[4] = "*";
				trouvee = true;
			} else if ( (courant / nb_aleatoire[n]) == nb_visee)  {
				tabOperateurs[4] = "/";
				trouvee = true;
			} else if ( (courant + nb_aleatoire[n]) == nb_visee) {
				tabOperateurs[4] = "+";
				trouvee = true;
			} else if ( (courant - nb_aleatoire[n]) == nb_visee) {
				tabOperateurs[4] = "-";
				trouvee = true;
			}
		}
		if (trouvee == true) {
			tabOperateurs[5] = "((((" + nb_aleatoire[i] + tabOperateurs[0] + nb_aleatoire[j] + ")" + tabOperateurs[1]
					+ nb_aleatoire[k] + ")" + tabOperateurs[2] + nb_aleatoire[l] + ")" + tabOperateurs[3]
					+ nb_aleatoire[m] + ")" + tabOperateurs[4] + nb_aleatoire[n];
			return nb_visee;
		}
		return retour_nontrouve;
	}

	private double boucle2_verification(int i, int j, int k, int l, int m, int n,
			double courant, char operateur, int[] nb_aleatoire,
			double nb_visee, Chiffres chiffres, String[] tabOperateurs) {
		double retour_nontrouve = 0;
		tabOperateurs[3] = ""+operateur;
		// Je vérifie que le m est différent de tout les precedents
		// J'ai déjà vérifiée tout les autres
		if ((i != m) && (j != m) && (k != m) && (l != m)) {
			
			switch (operateur) {
				case '*':
					courant = courant * nb_aleatoire[m];
					break;
				case '/':
					courant = courant / nb_aleatoire[m];
					break;
				case '+':
					courant = courant + nb_aleatoire[m];
					break;
				case '-':
					courant = courant - nb_aleatoire[m];
					break;
				default:
					break;
			}
			if (courant == nb_visee) {
				tabOperateurs[5] = "(((" + nb_aleatoire[i] + tabOperateurs[0] + nb_aleatoire[j] + ")" + tabOperateurs[1]
						+ nb_aleatoire[k] + ")" + tabOperateurs[2] + nb_aleatoire[l] + ")" + tabOperateurs[3]
						+ nb_aleatoire[m];
				return nb_visee;
			} else {
				this.boucle1_verification(i, j, k, l, m, n, courant, nb_aleatoire, nb_visee,
						tabOperateurs);
			}

		}
		return retour_nontrouve;
	}

	private double boucle3_verification(int i, int j, int k, int l, int m, int n,
			double courant, char operateur,
			int[] nb_aleatoire, double nb_visee, Chiffres chiffres,
			String[] tabOperateurs) {
		double retour_nontrouve = 0;
		tabOperateurs[2] = ""+operateur;
		// Je vérifie que le l est différent de tout les precedents
		// J'ai déjà vérifiée tout les autres
		if ((i != l) && (j != l) && (k != l)) {
			
			switch (operateur) {
				case '*':
					courant = courant * nb_aleatoire[l];
					break;
				case '/':
					courant = courant / nb_aleatoire[l];
					break;
				case '+':
					courant = courant + nb_aleatoire[l];
					break;
				case '-':
					courant = courant - nb_aleatoire[l];
					break;
				default:
					break;
			}
			if (courant == nb_visee) {
				tabOperateurs[5] = "((" + nb_aleatoire[i] + tabOperateurs[0] + nb_aleatoire[j] + ")" + tabOperateurs[1]
						+ nb_aleatoire[k] + ")" + tabOperateurs[2] + nb_aleatoire[l];
				return nb_visee;
			} else if (this.boucle2_verification(i, j, k, l, m, n, courant, '*', nb_aleatoire,
					nb_visee, this, tabOperateurs) == nb_visee) {
				return nb_visee;
			} else if (this.boucle2_verification(i, j, k, l, m, n, courant, '/', nb_aleatoire,
					nb_visee, this, tabOperateurs) == nb_visee) {
				return nb_visee;
			} else if (this.boucle2_verification(i, j, k, l, m, n, courant, '+', nb_aleatoire,
					nb_visee, this, tabOperateurs) == nb_visee) {
				return nb_visee;
			} else if (this.boucle2_verification(i, j, k, l, m, n, courant, '-', nb_aleatoire,
					nb_visee, this, tabOperateurs) == nb_visee) {
				return nb_visee;
			}
		}
		return retour_nontrouve;
	}

	private double boucle4_verification(int i, int j, int k, int l, int m, int n,
			double courant, char operateur,
			int[] nb_aleatoire, double nb_visee, Chiffres chiffres,
			String[] tabOperateurs) {
		double retour_nontrouve = 0;
		tabOperateurs[1] = ""+operateur;
		// Je vérifie que le k est différent de tout les precedents
		// J'ai déjà vérifiée tout les autres
		if ((i != k) && (j != k)) {
			
			switch (operateur) {
				case '*':
					courant = courant * nb_aleatoire[k];
					break;
				case '/':
					courant = courant / nb_aleatoire[k];
					break;
				case '+':
					courant = courant + nb_aleatoire[k];
					break;
				case '-':
					courant = courant - nb_aleatoire[k];
					break;
				default:
					break;
			}

			if (courant == nb_visee) {
				tabOperateurs[5] = "(" + nb_aleatoire[i] + tabOperateurs[0] + nb_aleatoire[j] + ")"
						+ tabOperateurs[1] + nb_aleatoire[k];
				return nb_visee;
			} else if (this.boucle3_verification(i, j, k, l, m, n, courant, '*', nb_aleatoire,
					nb_visee, this, tabOperateurs) == nb_visee) {
				return nb_visee;
			} else if (this.boucle3_verification(i, j, k, l, m, n, courant, '/', nb_aleatoire,
					nb_visee, this, tabOperateurs) == nb_visee) {
				return nb_visee;
			} else if (this.boucle3_verification(i, j, k, l, m, n, courant, '+', nb_aleatoire,
					nb_visee, this, tabOperateurs) == nb_visee) {
				return nb_visee;
			} else if (this.boucle3_verification(i, j, k, l, m, n, courant, '-', nb_aleatoire,
					nb_visee, this, tabOperateurs) == nb_visee) {
				return nb_visee;
			}
		}
		return retour_nontrouve;
	}

	private double boucle5_verification(int i, int j, int k, int l, int m, int n,
			char operateur, int[] nb_aleatoire,
			double nb_visee,
			String[] tabOperateurs) {
		double courant = nb_aleatoire[i];
		double retour_nontrouve = 0;
		tabOperateurs[0] = ""+operateur;
		if (i != j) {
			// on a pas de resultats avec un seul chiffre car ce qui est rescherché est > 101 
			// et le plus grand nombre aléatoire possible est 100
			switch (operateur) {
				case '*':
					courant = courant * nb_aleatoire[j];
					break;
				case '/':
					courant = courant / nb_aleatoire[j];
					break;
				case '+':
					courant = courant + nb_aleatoire[j];
					break;
				case '-':
					courant = courant - nb_aleatoire[j];
					break;
				default:
					break;
			}
			if (courant == nb_visee) {
				tabOperateurs[5] = nb_aleatoire[i] + tabOperateurs[0] + nb_aleatoire[j];
				return nb_visee;
			} else if (this.boucle4_verification(i, j, k, l, m, n, courant, '*', nb_aleatoire,
					nb_visee, this, tabOperateurs) == nb_visee) {
				return nb_visee;
			} else if (this.boucle4_verification(i, j, k, l, m, n, courant, '/', nb_aleatoire,
					nb_visee, this, tabOperateurs) == nb_visee) {
				return nb_visee;
			} else if (this.boucle4_verification(i, j, k, l, m, n, courant, '+', nb_aleatoire,
					nb_visee, this, tabOperateurs) == nb_visee) {
				return nb_visee;
			} else if (this.boucle4_verification(i, j, k, l, m, n, courant, '-', nb_aleatoire,
					nb_visee, this, tabOperateurs) == nb_visee) {
				return nb_visee;
			}
		}
		return retour_nontrouve;
	}

	public boolean verification(int[] nb_aleatoire, double nb_visee, String[] tabOperateurs) {

		boolean resultat = false;
		for (int i = 0; i < 6; i++) {

			for (int j = 0; j < 6; j++) {
				for (int k = 0; k < 6; k++) {
					for (int l = 0; l < 6; l++) {
						for (int m = 0; m < 6; m++) {
							for (int n = 0; n < 6; n++) {
								
								
								if (this.boucle5_verification(i, j, k, l, m, n, '*',
										nb_aleatoire, nb_visee, tabOperateurs) == nb_visee) {
									resultat = true;
								} else if (this.boucle5_verification(i, j, k, l, m, n, '/',
										nb_aleatoire, nb_visee, tabOperateurs) == nb_visee) {
									resultat = true;
								} else if (this.boucle5_verification(i, j, k, l, m, n, '+',
										nb_aleatoire, nb_visee, tabOperateurs) == nb_visee) {
									resultat = true;
								} else if (this.boucle5_verification(i, j, k, l, m, n, '-',
										nb_aleatoire, nb_visee, tabOperateurs) == nb_visee) {
									resultat = true;
								}
							}
						}

					}
				}
			}
		}
		return resultat;
	}
}
