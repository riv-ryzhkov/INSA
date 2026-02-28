

import java.util.Arrays;
import java.util.Random;

public class Test2 {
	
	static boolean trouve = false;//sert à arrêter les opération si le nombre cible est atteint
	
	static String[] calcul= new String[5];//sert à noter les opérations réalisées
	
	static int min=1000;
	
	static int meilleur=2000;
	
	static String[] calcul_meilleur= new String[5];
	
	static int indice_meilleur=0;

    public static void main(String[] args) { 
       
        int[] nombresTires = new int[6];
        int[] values = {1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 25, 50, 75, 100}; 
        Random random = new Random(); 
       
        for (int i = 0; i < 6; i++) {
            nombresTires[i] = values[random.nextInt(values.length)];
            System.out.print(nombresTires[i] + " "); 
        }
// On génère aléatoirement un nombreCible  : 
        
        int nombreCible = random.nextInt(899) + 101 ;
        System.out.println("			" + nombreCible);

	
		operation(nombresTires,nombreCible);
		if(!trouve) {
			System.out.println("impossible");
			System.out.println(meilleur);
			System.out.println(indice_meilleur);
			System.out.println(Arrays.toString(nettoyage(calcul_meilleur,indice_meilleur)));
			}
		
		
			// TODO Auto-generated method stub
	
	}
	
	public static int combinaison(int n) {
		int compteur=0;
		for(int i=0;i<(n-1);i++) {
			for(int j=i+1;j<n;j++) {
				compteur=compteur+1;
			}
		}
		return compteur;
	}
	
	public static int[][] choix_deux_nombres(int[] liste){
		int n=combinaison(liste.length);//on calcul le nombre de combinaisons à deux éléments parmi la longueur de la liste
		int[][] couples=new int[n][2];//On crée pour accueillir tous ces couples
		int indice=0;
		for(int i=0;i<(liste.length-1);i++) {for(int j=i+1;j<liste.length;j++) {//on remplit le tableau
			int[] tab= {liste[i],liste[j]};
			couples[indice]=tab;
			indice=indice+1;}}
		return couples;	// retourne le tableau des couples
	}
	
	public static int[] remove(int[] liste,int elmt) {
		int[] newtab=new int[liste.length-1];
		int indice=0;
		for (int i=0;i<liste.length;i++) {
			
			if (liste[i]==elmt) {indice=i;break;	
			}
		}
		for (int j=0;j<liste.length-1;j++) {
			if(j>=indice) {
				newtab[j]=liste[j+1];
				}
			else {
				newtab[j]=liste[j];
			}
		}
		return newtab;
	}
	public static int[] add(int[] liste,int elmt) {
		int[] newtab=new int[liste.length+1];
		for(int i=0;i<liste.length;i++) {
			newtab[i]=liste[i];
		}
		newtab[liste.length]=elmt;
		return newtab;
	}
					
	public static String[] nettoyage(String[]  tab, int indice) {
		String[] newtab= new String[indice+1];
		for (int i=0;i<indice+1;i++) {newtab[i]=tab[i];}
		return newtab;
		
	}
	

			
	public static void operation(int[] liste,int cible) {
		
		//mettre dans l'ordre décroissant
		ordreDecroissant(liste);
		

		int indice_du_calcul=6-liste.length;                //sert à savoir à quel niveau de l'arbre récursif on est
		if(!trouve) {            //on déroule la fonction uniquement si le nombre cible n'a pas été trouvé
			if (liste.length!=1) { // on vérifie qu'il reste au moins deux nombres dans le tableau
				int[][] couples_possibles=choix_deux_nombres(liste); 	//On génére tous les couples possibles ( double tableau 
																	 	//avec le tableau fourni en paramètre 
			
				for ( int i=0; i<couples_possibles.length; i++ ) {// on boucle sur tous les couples
					int [] newtab;
					int nb1=couples_possibles[i][0];//1er nombre du couple en cours
					int nb2=couples_possibles[i][1];//2eme nombre du couple en cours
					newtab=remove(remove(liste,nb1),nb2);//On cree un tableau auxiliaire sans les deux nombres du couple en cours
									
					testSomme(nb1,nb2,cible,newtab,indice_du_calcul);
					if (trouve) break;
					testProduit(nb1,nb2,cible,newtab,indice_du_calcul);
					if (trouve) break;
					testDifference(nb1,nb2,cible,newtab,indice_du_calcul);
					if (trouve) break;
					testDivision(nb1,nb2,cible,newtab,indice_du_calcul);
					if (trouve) break;
					
					
				}
			}
		}
					
					}
			
			

			
			public static void testSomme(int nb1,int nb2,int cible,int[] newtab,int indice) {
				calcul[indice]=String.valueOf(nb1)+"+"+String.valueOf(nb2);// on note le calcul fait au niveau où on est
				if(nb1+nb2==cible) {
					trouve=true;
					System.out.println("gagne");
					
					System.out.println(Arrays.toString(nettoyage(calcul,indice)));//on affiche le tableau des calculs nettoyé de ceux qui sont au delà du niveau où on est dans l'arbre
					
	
				}
				else {
					if (Math.abs(nb1+nb2-cible)<min) {
						indice_meilleur=indice;
						meilleur=nb1+nb2;
						min=Math.abs(nb1+nb2-cible);
						calcul_meilleur=calcul.clone();
					}
					
					operation(add(newtab,nb1+nb2),cible);
					}
			}
			
			public static void testProduit(int nb1,int nb2,int cible,int[] newtab,int indice) {
				calcul[indice]=String.valueOf(nb1)+"*"+String.valueOf(nb2);// on note le calcul fait au niveau où on est
				if(nb1*nb2==cible) {
					trouve=true;
					System.out.println("gagne");
					
					System.out.println(Arrays.toString(nettoyage(calcul,indice)));//on affiche le tableau des calculs nettoyé de ceux qui sont au delà du niveau où on est dans l'arbre
					
	
				}
				else {
					if (Math.abs(nb1*nb2-cible)<min) {
						indice_meilleur=indice;
						meilleur=nb1*nb2;
						min=Math.abs(nb1*nb2-cible);
						calcul_meilleur=calcul.clone();
					}
					operation(add(newtab,nb1*nb2),cible);
					}
			}
			
			public static void testDifference(int nb1,int nb2,int cible,int[] newtab,int indice) {
				
				if(nb1-nb2>0) {
					calcul[indice]=String.valueOf(nb1)+"-"+String.valueOf(nb2);// on note le calcul fait au niveau où on est
					if(nb1-nb2==cible) {
					trouve=true;
					System.out.println("gagne");
					System.out.println(Arrays.toString(nettoyage(calcul,indice)));//on affiche le tableau des calculs nettoyé de ceux qui sont au delà du niveau où on est dans l'arbre
					
	
					}
					else {
						if (Math.abs(nb1-nb2-cible)<min) {
							indice_meilleur=indice;
							meilleur=nb1-nb2;
							
							min=Math.abs(nb1-nb2-cible);
							calcul_meilleur=calcul.clone();
						}
						operation(add(newtab,nb1-nb2),cible);
					}
				}
			}
			
			public static void testDivision(int nb1,int nb2,int cible,int[] newtab,int indice) {
				if(nb1%nb2==0) {
					calcul[indice]=String.valueOf(nb1)+"/"+String.valueOf(nb2);// on note le calcul fait au niveau où on est
					if(nb1/nb2==cible) {
					trouve=true;
					System.out.println("gagne");
					calcul[indice]=String.valueOf(nb1)+"/"+String.valueOf(nb2);// on note le calcul fait au niveau où on est
					System.out.println(Arrays.toString(nettoyage(calcul,indice)));//on affiche le tableau des calculs nettoyé de ceux qui sont au delà du niveau où on est dans l'arbre
					
	
					}
					else {
						if (Math.abs(nb1/nb2-cible)<min) {
							indice_meilleur=indice;
							meilleur=nb1/nb2;
							min=Math.abs(nb1/nb2-cible);
							calcul_meilleur=calcul.clone();
						}
						operation(add(newtab,nb1/nb2),cible);
					}
				}
			}
	
		    public static void ordreDecroissant(int[]tableau){
		        int temp=0;
		        int echange=1;
		        while (echange!=0) {
		            echange=0;
		            for (int i=0; i<tableau.length-1; i++){    
		              if (tableau[i+1]>tableau[i]){
		                    temp=tableau[i+1];
		                    tableau[i+1]=tableau[i];
		                    tableau[i]=temp;
		                    echange=echange+1;
		              }
		            }
		        }
		   
		        

			
				
			}


}
