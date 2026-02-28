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
import java.util.ArrayList;

public class Chiffres {

	public Chiffres() {}

	private double boucle1_verification(int i, int j,int k,int l,int m,int n, double courant_precedant ,double courant,int[]nb_aleatoire,int nb_visee){
		double a = 0;
		if((nb_aleatoire[i]!=nb_aleatoire[n])&&(nb_aleatoire[j]!=nb_aleatoire[n])&&(nb_aleatoire[k]!=nb_aleatoire[n])&&(nb_aleatoire[l]!=nb_aleatoire[n])&&(nb_aleatoire[m]!=nb_aleatoire[n])){
		    courant_precedant = courant;
			courant = courant*nb_aleatoire[n];
			if(courant == nb_visee){
				return courant;
			}
			else{
				courant = courant_precedant;
				courant = courant /nb_aleatoire[n];
				if(courant == nb_visee){
					return courant;
				}
				else{
					courant = courant_precedant;
					courant = courant + nb_aleatoire[n];
					if(courant== nb_visee){
						return courant;
					}
					else{
					courant = courant_precedant;
					courant = courant - nb_aleatoire[n];
					return courant;
					}
				}
			}
		}
			return a;
	}
	private double boucle2_verification(int i, int j,int k,int l,int m,int n, double courant_precedant ,double courant, String operateur,int[]nb_aleatoire,int nb_visee,Chiffres chiffres){
		double a = 0;
		if((nb_aleatoire[i]!=nb_aleatoire[m])&&(nb_aleatoire[j]!=nb_aleatoire[m])&&(nb_aleatoire[k]!=nb_aleatoire[m])&&(nb_aleatoire[l]!=nb_aleatoire[m])){
			switch(operateur){
				case "*":
				    courant_precedant = courant;
					courant = courant*nb_aleatoire[m];
					break;
				case "/":
					courant_precedant = courant;
					courant = courant/nb_aleatoire[m];
					break;
				case "+":
					courant_precedant = courant;
					courant = courant+nb_aleatoire[m];
					break;
				case "-":
					courant_precedant = courant;
					courant = courant-nb_aleatoire[m];
					break;
				default:
					break;	
			}
			if(courant == nb_visee){
				return courant;
			}
			else{
				this.boucle1_verification(i, j, k, l, m, n, courant_precedant, courant, nb_aleatoire, nb_visee);
			}
		}
		return a;
	}
	private double boucle3_verification(int i, int j,int k,int l,int m,int n, double courant_precedant ,double courant, String operateur,int[]nb_aleatoire,int nb_visee,Chiffres chiffres){
		double a = 0;
		if((nb_aleatoire[i]!=nb_aleatoire[l])&&(nb_aleatoire[j]!=nb_aleatoire[l])&&(nb_aleatoire[k]!=nb_aleatoire[l])){
			switch(operateur){
				case "*":
					courant_precedant = courant;
					courant = courant*nb_aleatoire[l];
					break;
				case "/":
					courant_precedant = courant;
					courant = courant/nb_aleatoire[l];
					break;
				case "+":
					courant_precedant = courant;
					courant = courant+nb_aleatoire[l];
					break;
				case "-":
					courant_precedant = courant;
					courant = courant-nb_aleatoire[l];
					break;
				default:
					break;			
					
			}
			if(courant == nb_visee){
				return courant;
			}
			else if(this.boucle2_verification(i, j, k, l, m, n, courant_precedant, courant, "*", nb_aleatoire, nb_visee, this)==nb_visee){
				return this.boucle2_verification(i, j, k, l, m, n, courant_precedant, courant, "*", nb_aleatoire, nb_visee, chiffres);
			}
			else if(this.boucle2_verification(i, j, k,l,m,n, courant_precedant, courant,"/", nb_aleatoire, nb_visee,this)==nb_visee){
				return this.boucle2_verification(i, j, k, l, m, n, courant_precedant, courant,"/", nb_aleatoire, nb_visee, chiffres);
			}
			else if(this.boucle2_verification(i, j, k,l,m,n, courant_precedant, courant,"+", nb_aleatoire, nb_visee,this)==nb_visee){
				return this.boucle2_verification(i, j, k, l, m, n, courant_precedant, courant,"+", nb_aleatoire, nb_visee, this);
			}
			else if(this.boucle2_verification(i, j, k,l,m,n, courant_precedant, courant,"-", nb_aleatoire, nb_visee,this)==nb_visee){
				return this.boucle2_verification(i, j, k, l, m, n, courant_precedant, courant,"-", nb_aleatoire, nb_visee, this);
			}
	    }
			return a;
	}
	private double boucle4_verification(int i, int j,int k,int l,int m,int n, double courant_precedant ,double courant, String operateur,int[]nb_aleatoire,int nb_visee,Chiffres chiffres){
		double a = 0;
		if((nb_aleatoire[i]!=nb_aleatoire[k])&&(nb_aleatoire[j]!=nb_aleatoire[k])){
			switch(operateur){
				case "*":
					courant_precedant = courant;
					courant = courant*nb_aleatoire[k];
					break;
				case "/":
					courant_precedant = courant;
					courant = courant/nb_aleatoire[k];
					break;
				case "+":
					courant_precedant = courant;
					courant = courant+nb_aleatoire[k];
					break;
				case "-":
					courant_precedant = courant;
					courant = courant-nb_aleatoire[k];
					break;
				default:
					break;			
					
			}
			if(courant == nb_visee){
				return courant;
			}
			else if(this.boucle3_verification(i, j, k, l, m, n, courant_precedant, courant, "*", nb_aleatoire, nb_visee, this)==nb_visee){
				return this.boucle3_verification(i, j, k, l, m, n, courant_precedant, courant, "*", nb_aleatoire, nb_visee, this);
			}
			else if(this.boucle3_verification(i, j, k,l,m,n, courant_precedant, courant,"/", nb_aleatoire, nb_visee,this)==nb_visee){
				return this.boucle3_verification(i, j, k, l, m, n, courant_precedant, courant,"/", nb_aleatoire, nb_visee, this);
			}
			else if(this.boucle3_verification(i, j, k,l,m,n, courant_precedant, courant,"+", nb_aleatoire, nb_visee,this)==nb_visee){
				return this.boucle3_verification(i, j, k, l, m, n, courant_precedant, courant,"+", nb_aleatoire, nb_visee, this);
			}
			else if(this.boucle3_verification(i, j, k,l,m,n, courant_precedant, courant,"-", nb_aleatoire, nb_visee,this)==nb_visee){
				return this.boucle3_verification(i, j, k, l, m, n, courant_precedant, courant,"-", nb_aleatoire, nb_visee, this);
			}
		}
			return a;
	}
	private double boucle5_verification(int i, int j,int k,int l,int m,int n, double courant_precedant ,double courant, String operateur,int[]nb_aleatoire,int nb_visee,Chiffres chiffres){
		double a = 0;
		if(nb_aleatoire[i]!=nb_aleatoire[j]){
			switch(operateur){
				case "*":
					courant_precedant = courant;
					courant = courant*nb_aleatoire[j];
					break;
				case "/":
					courant_precedant = courant;
					courant = courant/nb_aleatoire[j];
					
				case "+":
					courant_precedant = courant;
					courant = courant+nb_aleatoire[j];
				case "-":
					courant_precedant = courant;
					courant = courant-nb_aleatoire[j];
					break;
				default:
					break;		
					
			}
			if(courant == nb_visee){
				return courant;
			}
			else if(this.boucle4_verification(i, j, k, l, m, n, courant_precedant, courant, "*", nb_aleatoire, nb_visee, this)==nb_visee){
				return this.boucle4_verification(i, j, k, l, m, n, courant_precedant, courant, "*", nb_aleatoire, nb_visee, this);
			}
			else if(this.boucle4_verification(i, j, k,l,m,n, courant_precedant, courant,"/", nb_aleatoire, nb_visee,this)==nb_visee){
				return this.boucle4_verification(i, j, k, l, m, n, courant_precedant, courant,"/", nb_aleatoire, nb_visee, this);
			}
			else if(this.boucle4_verification(i, j, k,l,m,n, courant_precedant, courant,"+", nb_aleatoire, nb_visee,this)==nb_visee){
				return this.boucle4_verification(i, j, k, l, m, n, courant_precedant, courant,"+", nb_aleatoire, nb_visee, this);
			}
			else if(this.boucle4_verification(i, j, k,l,m,n, courant_precedant, courant,"-", nb_aleatoire, nb_visee,this)==nb_visee){
				return this.boucle4_verification(i, j, k, l, m, n, courant_precedant, courant,"-", nb_aleatoire, nb_visee, this);
			}
	    }
			return a;
	}
	
    public boolean verification (int[]nb_aleatoire,int nb_visee){
		double courant,courant_precedant ;
		boolean resultat = false;
		for(int i=0;i<6;i++){
			for(int j=0;j<6;j++){
				for(int k=0;k<6;k++){
					for(int l=0;l<6;l++){
						for(int m=0;m<6;m++){
							for(int n=0;n<6;n++){
								courant = i;
								courant_precedant = courant;
								Chiffres chiffres = new Chiffres();
								if(this.boucle5_verification(i, j, k, l, m, n, courant_precedant, courant, "*", nb_aleatoire, nb_visee, chiffres)==nb_visee){
                                    resultat=true;
                                }
								else if(this.boucle5_verification(i, j, k, l, m, n, courant_precedant, courant, "/", nb_aleatoire, nb_visee, chiffres)==nb_visee){
									resultat=true;
								}
								else if(this.boucle5_verification(i, j, k, l, m, n, courant_precedant, courant, "+", nb_aleatoire, nb_visee, chiffres)==nb_visee){
									resultat=true;
								}
								else if(this.boucle5_verification(i, j, k, l, m, n, courant_precedant, courant, "-", nb_aleatoire, nb_visee, chiffres)==nb_visee){
									resultat=true;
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
