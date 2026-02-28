/*
 * bataille_navale_finalle_6.java
 * 
 * Copyright 2026 Eleve <Eleve@DESKTOP-ID6NRIM>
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


import java.util.Random;
public class bataille_navale_finalle_6 {
    Random rand = new Random();
        public static int [][] entree( int a, int langue, String nom){
        int B , i , j , n , k, x , y, ok, OK, p;
        boolean b;
        int [][] tableau = new int[11][11];
        p=2;
        while(p != 1 && p != 0){
           traduire("Si vous voulez placer les bateaux vous-mêmes entrez 1, sinon entrez 0", langue);
           p=Lire.i();
       }
       if(p==1){
        for (i=0 ; i<10 ; i++) {
            for(j=0 ; j<10 ; j++) {
                tableau [i][j] = 0;
            }
        }
            for( n=1;n<=10;n++){
                affichage_entree(tableau);
                k = boat_size(n);
                String texte="entrez la coordonnée en haut à gauche du bateau n°";
                texte=traduire2(texte,langue);
                String texte2=" de taille ";
				texte2 = traduire2 (texte2,langue);
           System.out.println(nom+" "+texte + n + texte2 + k );
           y=entree_colone(n,langue);
           x=entree_ligne(n,langue);
           ok=courone_verif1(tableau,n,k,x,y,langue);
            while (((x>10-k))&&(y>10-k)||!(tableau[x][y]==0)||(ok==1)){
				texte="impossible de mettre votre bateau ici,il sort du tableau, entrez la nouvelle coordonnée en haut à gauche du bateau n°";
				texte = traduire2 (texte,langue);
				texte2 =" de taille ";
				texte2 = traduire2 (texte2,langue);
                System.out.println(nom+" "+texte + n + texte2 + k );
               y=entree_colone(n,langue);
               x=entree_ligne(n,langue);
               ok=courone_verif1(tableau,n,k,x,y,langue);
           }
           if (k!=1){
               b=to_the_right(langue);
               ok=courone_verif2 (tableau,b,n,k,x,y,langue);
               OK=0;
               while (OK==0){
               if (ok==0){
               if (b==true){


                       for(i=1;i<=k;i++){
                        tableau[x][y+i-1]=n;
                    }
               
               }
               else {

 
                       for(i=1;i<=k;i++){
                        tableau[x+i-1][y]=n;
                    }
                   
               }
               tableau=courone2(tableau,b,n,k,x,y);
               OK=1;
           }
       else {
		   texte = "entrez la coordonnée en haut à gauche du bateau n°";
			texte = traduire2 (texte,langue);
			texte2 =" de taille ";
			texte2 = traduire2 (texte2,langue);
           System.out.println(nom+" "+texte + n + texte2+ k );
           y=entree_colone(n, langue);
           x=entree_ligne(n, langue);
            while (((x>10-k))&&(y>10-k)||!(tableau[x][y]==0)){
               y=entree_colone(n, langue);
               x=entree_ligne(n, langue);
           }
           b=to_the_right(langue);
           ok=courone_verif2 (tableau,b,k,n,x,y,langue);
       }
       }
   }
   else {
       tableau[x][y]=n;
       tableau=courone1(tableau,n,k,x,y);
   }
       }
   }
   else {
	   int satisfait=3;
	   while (satisfait!=1){
		   tableau=entree_IA(1);
		   affichage_entree(tableau);
		   traduire("Etes vous satisfait du placement, entrez 1 si oui, entrez un autre entier sinon",langue);
		   satisfait=Lire.i();
	   }
   }
       return tableau;
   }
  public static void traduire(String texte, int langue){
	  if (langue == 2){
		  switch (texte){
			  case "Si vous voulez, d'une aide pour votre choix de tir entrez X pour la colone de tir, et si vous voulez revoir votre tableau de tir entrez T": texte="If you would like help choosing your shot, enter X for the shot column, and if you want to review your shooting chart, enter T";break;
			  case "Je n'ai pas de conseils pertinent à vous proposer.": texte="I have no relevant advice to offer you.";break;
			  case "Voulez vous jouer contre un autre joueur ou contre une IA? Entrez 1 pour jouer contre l'IA et 0 sinon." : texte= "Do you want to play against another player or against an AI? Enter 1 to play against the AI and 0 otherwise.";break;
			  case "Erreure: vous ne pouvez qu'entrez 1 pour jouer contre l'IA et 0 pour jouer contre un autre joueur." : texte= "Error: You can only enter 1 to play against the AI ​​and 0 to play against another player.";break;
			  case "Quel niveau d'IA voulez vous ? Entrez 1 pour facile, 2 pour difficile, 3 très difficile, 4 très très difficile.": texte= "What level of AI do you want? Enter 1 for easy, 2 for difficult, 3 very difficult, 4 very very difficult." ;break;
			  case "Erreure, vous ne pouvez entrer que 1,2,3 ou 4, Entrez à nouveau la difficulté, 1 pour facile, 2 pour difficile,  3 pour très difficile": texte="Error, you can only enter 1,2, 3 or 4, Enter the difficulty again, 1 for easy, 2 for difficult, 3 for very difficult, 4 very very difficult.";break;
			  case "A l'eau !": texte= "To the water!";break;
			  case "Touché !": texte= "Touch !";break;
			  case "Coulé!": texte= "Sank!";break;
			  case "T'es mal": texte="It's hard";break;
			  case "ça va aller, tu va te reprendre ": texte="It'll be alright, you'll pull yourself together.";break;
			  case "La procainne fois peut etre ": texte="The next time maybe";break;
			  case "Joli coup ": texte="Nice shot";break;
			  case "T'est sur la bonne voie ": texte="You're on the right track";break;
			  case "continue comme ça ": texte="Keep it up!";break;
			  case "Tu l'ecrase ": texte="You crush it";break;
			  case "Entrez votre nom joueur 1:": texte="Enter your player name 1";break;
			  case "Entrez votre nom joueur 2:": texte="Enter your player name 2";break;
			  case "Perdu !!!": texte= "Lost !!!";break;
			  case " a remporté la partie !!!": texte= " wins!!!";break;
			  case "points IA : ": texte= "point IA : ";break;
			  case "points: ": texte= "points: ";break;
			  case "joueur": texte= "player";break;
			  case " de taille ": texte= " of size";break;
			  case "Erreur, le bateau que vous voulez placer sort du tableau, veuillez poser le bateau dans la zone": texte= "Error, please land the boat in the zone";break;
			  case "lettre:": texte= "letter:";break;
			  case "chiffre:": texte="figure:";break;
			  case "Direction du bateau: D pour droite ou B pour bas": texte= "Boat direction: D for right or B for down";break;
			  case ", entrez la colone sur laquelle vous voulez tirer, A,B,C,D,E,F,G,H,I ou J": texte= ", enter the column you want to drag, A,B,C,D,E,F,G,H,I or J";break;
			  case "Erreure,vous ne pouvez entrer que A,B,C,D,E,F,G,H,I ou J, tirez à nouveau": texte= "Error, you can only enter A,B,C,D,E,F,G,H,I or J, pull again";break;
			  case ", entrez la ligne sur laquelle vous voulez tirer,de 1 à 10": texte= ", enter the line you want to draw on, from 1 to 10";break;
			  case "Erreure,vous ne pouvez entrer qu'un entier entre 1 et 10 tirez à nouveau": texte= "Error, you can only enter an integer between 1 and 10, pull again";break;
			  default:texte=texte;
		  }
	  }
		  else if (langue == 3){
		  switch (texte){
			  case "Si vous voulez, d'une aide pour votre choix de tir entrez X pour la colone de tir, et si vous voulez revoir votre tableau de tir entrez T": texte="Якщо вам потрібна допомога з вибором пострілу, поставте X у стовпці постріл, а якщо ви хочете переглянути свою таблицю стрільби, введіть T";break;
			  case "Je n'ai pas de conseils pertinent à vous proposer.": texte="У мене немає жодної відповідної поради, яку я можу вам запропонувати";break;
			  case "Voulez vous jouer contre un autre joueur ou contre une IA? Entrez 1 pour jouer contre l'IA et 0 sinon." : texte= "Ви хочете грати проти іншого гравця чи проти ШІ? Введіть 1, щоб грати проти ШІ, і 0 в іншому випадку.";break;
			  case "Erreure: vous ne pouvez qu'entrez 1 pour jouer contre l'IA et 0 pour jouer contre un autre joueur." : texte= "Помилка: ви можете ввести лише 1, щоб грати проти ШІ, і 0, щоб грати проти іншого гравця.";break;
			  case "Quel niveau d'IA voulez vous ? Entrez 1 pour facile, 2 pour difficile, 3 très difficile, 4 très très difficile.": texte= "Який рівень ШІ ви хочете? Введіть 1 для легкого, 2 для складного, 3 для дуже складного, 4 для дуже дуже складного." ;break;
			  case "Erreure, vous ne pouvez entrer que 1,2,3 ou 4, Entrez à nouveau la difficulté, 1 pour facile, 2 pour difficile,  3 pour très difficile": texte= "Помилка, ви можете ввести лише 1, 2, 3 або 4. Введіть складність ще раз, 1 для легкого, 2 для складного, 3 для дуже складного";break;
			  case "A l'eau !": texte= "У воду!";break;
			  case "Touché !": texte="Торкніться !";break;
			  case "Coulé!": texte= "Затонув!";break;
			  case "Entrez votre nom joueur 1:": texte="Введіть своє ім'я гравця 1";break;
			  case "Entrez votre nom joueur 2:": texte="Введіть своє ім'я гравця 2";break;
			  case "Perdu !!!": texte= "Загублений!!!";break;
			  case " a remporté la partie !!!": texte= " перемагає!!!";break;
			  case "points IA : ": texte= "Бали ШІ: ";break;
			  case "points: ": texte="бали: ";break;
			  case "joueur": texte="гравець";break;
			  case " de taille ": texte= " розмір";break;
			  case "Erreur, le bateau que vous voulez placer sort du tableau, veuillez poser le bateau dans la zone": texte= "Помилка, човен, який ви хочете розмістити, знаходиться за межами дошки, будь ласка, розмістіть човен у цій зоні.";break;
			  case "lettre:": texte= "лист:";break;
			  case "chiffre:": texte= "фігура:";break;
			  case "ça va aller, tu va te reprendre ": texte="Все буде добре, ти візьмеш себе в руки.";break;
			  case "T'es mal": texte="У тебе проблеми";break;
			  case "Joli coup ": texte="Гарний кадр";break;
			  case "T'est sur la bonne voie ": texte="Ви на правильному шляху";break;
			  case "continue comme ça ": texte="Так тримати!";break;
			  case "Tu l'ecrase ": texte="Ти розчавлюєш це.";break;
			  case "Direction du bateau: D pour droite ou B pour bas": texte= "Напрям човна: D праворуч або B вниз";break;
			  case ", entrez la colone sur laquelle vous voulez tirer, A,B,C,D,E,F,G,H,I ou J": texte= ", введіть стовпець, який потрібно перетягнути, A, B, C, D, E, F, G, H, I або J";break;
			  case "Erreure,vous ne pouvez entrer que A,B,C,D,E,F,G,H,I ou J, tirez à nouveau": texte= "Помилка. Ви можете ввести лише A, B, C, D, E, F, G, H, I або J, потягніть ще раз";break;
			  case ", entrez la ligne sur laquelle vous voulez tirer,de 1 à 10": texte= ", введіть лінію, яку ви хочете малювати, від 1 до 10";break;
			  case "Erreure,vous ne pouvez entrer qu'un entier entre 1 et 10 tirez à nouveau": texte= "Помилка. Ви можете ввести лише ціле число від 1 до 10. Витягніть знову";break;
			  default:texte=texte;
		  }
	  }
	  if (langue>=1){
		  System.out.println(texte);
	  }
  }
  
    public static String traduire2(String texte2, int langue){
	  if (langue == 2){
		  switch (texte2){
			  case "entrez la coordonnée en haut à gauche du bateau n°": return "enter the coordinate at the top left of boat number";
			  case "impossible de mettre votre bateau ici,il sort du tableau, entrez la nouvelle coordonnée en haut à gauche du bateau n°": return "Error, the boat you want to place is outside the board, please place the boat in the area";
			  case " de taille ": return " of size";
			  case "joueur": return"player";
			  case "Je vous conseil de tirer en": return"I advise you to shoot in";
			  default: return texte2;
	  }
  }
  else if (langue == 3){
		  switch (texte2){
			  case "entrez la coordonnée en haut à gauche du bateau n°": return "введіть координати у верхній лівій частині номера човна";
			  case "impossible de mettre votre bateau ici,il sort du tableau, entrez la nouvelle coordonnée en haut à gauche du bateau n°": return"неможливо поставити свій човен тут, введіть нові координати у верхньому лівому куті човна №.";
			  case " de taille ": return " розмір";
			  case "joueur": return "гравець";
			  case "Je vous conseil de tirer en": return "Раджу тобі стріляти";
			  default: return texte2;
	  }
  }
  else if (langue==1){
	  return texte2;
  }
  else{
	  return "";
  }
}
  public static int [][] entree_IA( int a){
        int  i , j , n , k, x , y, ok, OK, B;
        boolean b;
        int [][] tableau = new int[10][10];
        for (i=0 ; i<10 ; i++) {
            for(j=0 ; j<10 ; j++) {
                tableau [i][j] = 0;
            }
        }
            for( n=1;n<=10;n++){
                k = boat_size(n);
           y= (int)(Math.random()*10);
           x=(int)(Math.random()*10);
           ok=courone_verif1(tableau,n,k,x,y,0);
            while (((x>=10-k))&&(y>=10-k)||!(tableau[x][y]==0)||(ok==1)){
               y=(int)(Math.random()*10);
               x=(int)(Math.random()*10);
               ok=courone_verif1(tableau,n,k,x,y,0);
           }
           if (k!=1){
               B=(int)(Math.random()*2);
               if (B==0){
                   b=true;
               }
               else {
                   b=false;
               }
               ok=courone_verif2 (tableau,b,n,k,x,y,0);
               OK=0;
               while (OK==0){
               if (ok==0){
               if (b==true){
				   for(i=0;i<k;i++){
                        tableau[x][y+i]=n;
                   }
               }
               else {
                       for(i=0;i<k;i++){
                        tableau[x+i][y]=n;
                    }
                   
               }
               tableau=courone2(tableau,b,n,k,x,y);
               OK=1;
           }
       else {
           y=(int)(Math.random()*10);
           x=(int)(Math.random()*10);
            while (((x>10-k))&&(y>10-k)||!(tableau[x][y]==0)){
               y=(int)(Math.random()*10);
               x=(int)(Math.random()*10);
           }
            B=(int)(Math.random()*2);
               if (B==0){
                   b=true;
               }
               else {
                   b=false;
               }
           ok=courone_verif2 (tableau,b,n,k,x,y,0);
       }
       }
   }
   else {
       tableau[x][y]=n;
       tableau=courone1(tableau,n,k,x,y);
   }
       }

       return tableau;
   } 
   
   public static int  courone_verif1 (int [][] tab, int n,int k, int x, int y, int langue){
       int i , j , ok;
       ok=0;
       if ((tab[x][y]<=11)&&(tab[x][y]!=0)){
		   ok=1;
	   }
       for (i=y-1;i<y+2;i++){
           for (j=x-1;j<x+2;j++){
               if ((j<=9)&&(j>=0)&&(i>=0)&&(i<=9)){
               if ((tab[j][i]!=0)&&(tab[j][i]<11)){
				   traduire("Erreur, ce bateau est à cote d'un autre ou en chevauche un autre, veuillez le replacer",langue);
                    ok=1;
        }   
   }
}
}
return ok;
}
   
   
public static int  courone_verif2 (int [][] tab, boolean b , int n,int k, int x, int y, int langue){
       int ok;
       int j,i;
       ok=0;
       if (b==true){
           if (y>(10-k)){
			   traduire("Erreur, veuillez poser le bateau dans la zone",langue);
			   ok=1;
          }
          else{
			  for (i=y;i<y+k;i++){
				  if ((tab[x][i]<=11)&&(tab[x][i]!=0)){
					  ok=1;
				  }
			  }
       for (i=y-1;i<(y+k+1);i++){
           for (j=x-1;j<x+2;j++){
               if ((j<=9)&&(j>=0)&&(i>=0)&&(i<=9)){
               if ((tab[j][i]!=0)&&(tab[j][i]<11)){
				   traduire("Erreur, ce bateau est à cote d'un autre ou en chevauche un autre, veuillez le replacer",langue);
                   ok=1;
        }
   }
}
}
}
}
else {
    if (x>(10-k)){
		traduire("Erreur, veuillez poser le bateau dans la zone",langue);
           ok=1;
}
else{
	for (j=x;j<x+k;j++){
		if ((tab[j][y]<=11)&&(tab[j][y]!=0)){
			ok=1;
		}
	}
    for (i=y-1;i<y+2;i++){
           for (j=x-1;j<x+k+1;j++){
               if ((j<=9)&&(j>=0)&&(i>=0)&&(i<=9)){
               if ((tab[j][i]!=0)&&(tab[j][i]<11)){
				   traduire("Erreur, ce bateau est à cote d'un autre ou en chevauche un autre, veuillez le replacer",langue);
                    ok=1;
                }
            }
        }
    }
}
}
return ok;
}




public static int entree_colone( int n, int langue){
        int  y;
        char lettre;
        lettre='a';
        while ((lettre!='A')&&(lettre!='B')&&(lettre!='C')&&(lettre!='D')&&(lettre!='E')&&(lettre!='F')&&(lettre!='G')&&(lettre!='H')&&(lettre!='I')&&(lettre!='J')){
           traduire("lettre:",langue);        
           lettre=Lire.c();
       }
           y=chartoInt(lettre, langue);
           return y;
       }
public static int entree_ligne( int n, int langue ){
    int x;
    traduire("chiffre:",langue);
           x=Lire.i();
           x=x-1;
           return x;
       }

public static void affichage_entree (int[][] a) {
            int L,C;
            System.out.println("    A  B  C  D  E  F  G  H  I  J ");
            for (L=0;L<=9;L++){
                if (L<9){
                System.out.print(" "+(L+1)+" ");
            }
            else {
                System.out.print((L+1)+" ");
            }
                for (C=0;C<=9;C++){
                    if (a[L][C]==0){
                        System.out.print("[ ]");
                    }
                    else if (a[L][C]==11){
                        System.out.print("[X]");
                    }
                    else{
                        System.out.print("["+a[L][C]+"]");
                    }
                }
                System.out.println("");
            }
}



public static int [][] courone1 (int [][] tab , int n,int k, int x, int y){
    int i, j;
    for (i=y-1;i<y+2;i++){
    for (j=x-1;j<x+k+1;j++){
        if (!((i<0)||(j<0)||(i>9)||(j>9))&&(!((i==y)&&(j==x)))){
            tab[j][i]=11;
            }
        }
    }
    return tab;
}



   public static int [][] courone2 (int [][] tab, boolean b , int n,int k, int x, int y){
       int i, j;
       if (b==true){
for (i=y-1;i<y+k+1;i++){
    for (j=x-1;j<x+2;j++){
        if (!((i<0)||(j<0)||(i>9)||(j>9))){
            if(tab[j][i]!=n){
                tab[j][i]=11;
            }
            }
        }
    }
    }
else if(b==false){
for (i=y-1;i<y+2;i++){
    for (j=x-1;j<x+k+1;j++){
        if (!((i<0)||(j<0)||(i>9)||(j>9))){    
            if(tab[j][i]!=n){
tab[j][i]=11;
}
}
            
        }
    }
}
return tab;
}

   public static int chartoInt(char lettre, int langue){
       return lettre-'A';
   }
       static boolean to_the_right(int langue){
           char dir;
           boolean c;
           dir='a';
           c=true;
           while ((dir!='D')&&(dir!='B')) {
			   traduire("Direction du bateau: D pour droite ou B pour bas",langue);
               dir = Lire.c();
           }
               if (dir == 'D' ){
                   c= true;
               }
               else if (dir == 'B' ){
                   c= false;
               }
               return c;
           }
       
       public static int boat_size(int n){
           if (n==1){
               return 4;
           }
           else if (n<=3){
               return 3;
           }
           else if (n<=6){
               return 2;
           }
           else if (n<=10){
               return 1;
           }
           else{
			   return 1;
		   }
       }

    
    public static char conversion (int a){
            char resultat;
            switch (a){
                case 1 : resultat='A'; break;
                case 2 : resultat='B'; break;
                case 3 : resultat='C'; break;
                case 4 : resultat='D'; break;
                case 5 : resultat='E'; break;
                case 6 : resultat='F'; break;
                case 7 : resultat='G'; break;
                case 8 : resultat='H'; break;
                case 9 : resultat='I'; break;
                case 10 : resultat='J'; break;
                default:resultat='X';
            }
            return resultat;
        }

		public static int[] commande_de_tir_IA (int[][] Tab1_jeu) {
			int colone_entiere,ligne;
			int[] tir = new int[3];
			colone_entiere=(int)(Math.random()*10);
			ligne=(int)(Math.random()*10);
			if (ligne==10 || colone_entiere==10) {
				commande_de_tir_IA(Tab1_jeu);
			}
			while (Tab1_jeu[ligne][colone_entiere]!=0){
				tir=commande_de_tir_IA(Tab1_jeu);
				ligne=tir[0];
				colone_entiere=tir[1];
			}
			tir[0]=ligne;
			tir[1]=colone_entiere;
			tir[2]=0;
			return tir;
		}
		public static int[] commande_de_tir_IA2 (int[][] tab1_jeu) {
			int colone_entiere,ligne;
			int[] tir = new int[3];
			int i , j , fin ;
			fin=0;
			ligne=0;
			tir[2]=1;
			colone_entiere=0;
			i=0;
			j=0;
			while ((fin==0)&&(i<=9)) {
				j=0;
				while ((fin==0)&&(j<=9)) {
					if (tab1_jeu[i][j]==2){
						if (i!=9){
						if ((tab1_jeu[i+1][j]==0)&&(fin==0)){
							ligne=i+1;
							colone_entiere=j;
							fin=1;
						}
					}
					if (i!=0){
						if ((tab1_jeu[i-1][j]==0)&&(fin==0)) {
							ligne=i-1;
							colone_entiere=j;
							fin=1;
						}
					}
					if(j!=9){
						 if ((tab1_jeu[i][j+1]==0)&&(fin==0)){
							ligne=i;
							colone_entiere=j+1;
							fin=1;
						}
					}
					if(j!=0){
					 if ((tab1_jeu[i][j-1]==0)&&(fin==0)){
							ligne=i;
							colone_entiere=j-
							1;
							fin=1;
						}
					}
					}
					j=j+1;
				}
				i=i+1;
			}
			if (fin==0) {
				tir=commande_de_tir_IA(tab1_jeu);
				ligne=tir[0];
				colone_entiere=tir[1];
			}
			else{
			tir[0]=ligne;
			tir[1]=colone_entiere;
		}
			return tir;
		}
		public static int conv(int a){
			if (a<20){
				a=5;
			}
			return a;
		}
public static int[][] chasse_horizon (int a, int b, int[][] tab){
			if ((a<=9)&&(a>=0)&&(b<=9)&&(b>=0)){
			if (tab[a][b]==0){
				tab[a][b]=3;
			}
			else if (tab[a][b]>20){
					if (a<=8){
						tab[a+1][b]=conv(tab[a+1][b]);
						if (b>0){tab[a+1][b-1]=conv(tab[a+1][b-1]);}
					}
					if (a>=1){
						tab[a-1][b]=conv(tab[a-1][b]);
	     			    if (b>0){tab[a-1][b-1]=conv(tab[a-1][b-1]);}
					}
					if (b!=9){
					tab=chasse_horizon(a,(b+1),tab);
				}
			}
			else if ((tab[a][b]==1)||(tab[a][b]==5)){
				if (a<=8){
						tab[a+1][b]=conv(tab[a+1][b]);
					}
					if (a>=1){
						tab[a-1][b]=conv(tab[a-1][b]);
					}
			}
		}
		return tab;
	}
			public static int[][] chasse_verticale (int a, int b, int[][] tab){
			if ((a<=9)&&(a>=0)&&(b<=9)&&(b>=0)){
			if (tab[a][b]==0){
				tab[a][b]=3;
			}
			else if (tab[a][b]>20){
					if (b<=8){
						tab[a][b+1]=conv(tab[a][b+1]);
						if(a>0){tab[a-1][b+1]=conv(tab[a-1][b+1]);}
					}
					if (b>=1){
						tab[a][b-1]=conv(tab[a][b-1]);
						if(a>0){tab[a-1][b-1]=conv(tab[a-1][b-1]);}
					}
					if (a!=9){
					tab=chasse_horizon((a+1),b,tab);
				}
			}
			else if ((tab[a][b]==1)||(tab[a][b]==5)){
				if (b<=8){
					tab[a][b+1]=conv(tab[a][b+1]);
				}
				if (b>=1){
					tab[a][b-1]=conv(tab[a][b-1]);
				}
			}
		}
		return tab;
	}
	public static int[][] chasse_horizon2 (int a, int b, int[][] tab){
			if ((a<=9)&&(a>=0)&&(b<=9)&&(b>=0)){
			if (tab[a][b]==0){
				tab[a][b]=3;
			}
			else if (tab[a][b]>20){
					if (a<=8){
						tab[a+1][b]=conv(tab[a+1][b]);
						if(b<10){tab[a+1][b+1]=5;}
					}
					if (a>=1){
						tab[a-1][b]=conv(tab[a-1][b]);
						if(b<10){tab[a-1][b+1]=5;}
					}
					if (b!=0){
					tab=chasse_horizon2(a,(b-1),tab);
				}
			}
			else if ((tab[a][b]==1)||(tab[a][b]==5)){
				if (a!=9){
						tab[a+1][b]=conv(tab[a+1][b]);
					}
					if (a!=0){
						tab[a-1][b]=conv(tab[a-1][b]);
					}
			}
		}
		return tab;
	}
			public static int[][] chasse_verticale2 (int a, int b, int[][] tab){
			if ((a<=9)&&(a>=0)&&(b<=9)&&(b>=0)){
			if (tab[a][b]==0){
				tab[a][b]=3;
			}
			else if (tab[a][b]>20){
					if (b!=0){
						tab[a][b-1]=conv(tab[a][b-1]);
						if(a<10){tab[a+1][b-1]=5;}
					}
					if (b!=9){
						tab[a][b+1]=conv(tab[a][b+1]);
						if(a<10){tab[a+1][b+1]=conv(tab[a+1][b+1]);}
					}
					if (a!=0){
					tab=chasse_horizon((a-1),b,tab);
				}
			}
			else if ((tab[a][b]==1)||(tab[a][b]==5)){
				if (b<=8){
						tab[a][b+1]=conv(tab[a][b+1]);
					}
					if (b>=1){
						tab[a][b-1]=conv(tab[a][b-1]);
					}
			}
		}
		return tab;
	}
	public static int[][] efface (int[][] tab,int nb){
		int i,j;
		for (i=0;i<=9;i++){
			for (j=0;j<=9;j++){
				if (tab[i][j]==nb){
					if(i>0){if(tab[i-1][j]!=nb){
						tab[i-1][j]=5;
						if(j<9){
							tab[i-1][j+1]=5;
						}
						if(j>0){
							tab[i-1][j-1]=5;
						}
					}}
					if(i<9){if(tab[i+1][j]!=nb){
						tab[i+1][j]=5;
						if(j<9){
							tab[i+1][j+1]=5;
						}
						if(j>0){
							tab[i+1][j-1]=5;
						}
					}}
					if(j>0){if(tab[i][j-1]!=nb){
						tab[i][j-1]=5;
					}}
					if(j<9){if(tab[i][j+1]!=nb){
						tab[i][j+1]=5;
					}}
				}
			}
		}
		return tab;
	}
	public static int[] commande_de_tir_IA3 (int[][] Tab1_jeu) {
		int m,compt,n,i,j,fin;
		boolean STOP;
			int[] tir = new int[3];
			int[] stop=new int[6];
			tir[2]=1;
			fin=0;
			m=0;
			for(n=21;n<=30;n++){
				if(n<27){
				compt=0;
				for (i=0;i<=9;i++){
					for (j=0;j<=9;j++){
						if (Tab1_jeu[i][j]==n){
							compt=compt+1;
						}
					}
				}
				if(compt==boat_size(n-20)){
					stop[m]=n;
					m=m+1;
					Tab1_jeu=efface(Tab1_jeu,n);
				}
			}
			else{
				Tab1_jeu=efface(Tab1_jeu,n);
			}
		}
			for (i=0;i<=9;i++){
				for (j=0;j<=9;j++){
					if ((Tab1_jeu[i][j]>20)&&(Tab1_jeu[i][j]<27)){
						STOP=false;
						for(n=0;n<m;n++){
							if(stop[n]==Tab1_jeu[i][j]){
								STOP=true;
							}
						}
						if (STOP==false){
					if (j!=9){
						Tab1_jeu=chasse_horizon(i,(j+1),Tab1_jeu);
					}
					if (i!=9){
						Tab1_jeu=chasse_verticale((i+1),j,Tab1_jeu);
					}
					if (j!=0){
						Tab1_jeu=chasse_horizon2(i,(j-1),Tab1_jeu);
					}
					if (i!=0){
						Tab1_jeu=chasse_verticale2((i-1),j,Tab1_jeu);
					}
				}
			}
			}
		}
		for (i=0;i<=9;i++){
				for (j=0;j<=9;j++){
					if (Tab1_jeu[i][j]==3){
						tir[0]=i;
						tir[1]=j;
						fin=1;
					}
				}
			}
			if (fin==0){
				tir=commande_de_tir_IA(Tab1_jeu);
				tir[2]=0;
			}
		return tir;
	}
	public static int[] commande_de_tir_IA4 (int[][]tab){
		int [] tir=new int[3];
		tir=commande_de_tir_IA3(tab);
		tir=proba(tab,0);
		return tir;
	}
		public static void affichage (int[][] a) {
            int L,C;
            System.out.println("    A  B  C  D  E  F  G  H  I  J ");
            for (L=0 ; L<=9 ; L++){
                if (L==9){
                    System.out.print((L+1)+" ");
                }
                else{
                System.out.print(" "+(L+1)+" ");
            }
                for (C=0 ; C<=9 ; C++){
                    if (a[L][C]==0){
                        System.out.print("[ ]");
                    }
                     if (a[L][C]==5){
                        System.out.print("[.]");
                    }
                    else if (a[L][C]==1){
                        System.out.print("[O]");
                    }
                    else if ((a[L][C]==2)||(a[L][C]>20)){
                        System.out.print("[X]");
                    }
                    else if (a[L][C]==3){
                        System.out.print("[3]");
                    }
                }
                System.out.println("");
            }
        }
        public static int calcul_des_points(int[][] b){
            int N , L, C , A,point;
            point=0;
            for (N=1 ; N<=10 ; N++){
                A=0;
                for (L=0 ; L<=9 ; L++){
                    for (C=0 ; C<=9 ; C++){
                        if(b[L][C]==N){
                            A=A+1;
                        }
                    }
                }
                if (A==0){
                    point=point+1;
                }
            }
            return point ;
        }
        public static int commande_de_tir_colone (int a, int langue, String nom) {
            char colone;
            int colone_entiere;
            System.out.print(nom);
            traduire(", entrez la colone sur laquelle vous voulez tirer, A,B,C,D,E,F,G,H,I ou J",langue);
            colone=Lire.c();
            while (!((colone=='A')||(colone=='B')||(colone=='C')||(colone=='D')||(colone=='E')||(colone=='F')||(colone=='G')||(colone=='H')||(colone=='I')||(colone=='J')||(colone=='X')||(colone=='T'))){
                traduire("Erreure,vous ne pouvez entrer que A,B,C,D,E,F,G,H,I ou J, tirez à nouveau",langue);
                colone=Lire.c();
            }
            colone_entiere=chartoInt(colone,langue);
            return colone_entiere;
        }
        public static void remarque_touche(int langue){
			int alea=(int)(Math.random()*4);
			switch (alea) {
				case 0: traduire("Joli coup ",langue);break;
				case 1: traduire("T'est sur la bonne voie ",langue);break;
				case 2: traduire("continue comme ça ",langue);break;
				case 3: traduire("Tu l'ecrase ",langue);break;
			}
		}
		public static void remarque_loupe(int langue){
			int alea=(int)(Math.random()*4);
			switch (alea) {
				case 0: traduire("Ai! Ai! Ai!",langue);break;
				case 1: traduire("T'es mal ",langue);break;
				case 2: traduire("ça va aller, tu va te reprendre ",langue);break;
				case 3: traduire("La procainne fois peut etre ",langue);break;
			}
		}
        public static int commande_de_tir_ligne (int a, int langue, String nom) {
            int ligne;
            System.out.print(nom);
            traduire(", entrez la ligne sur laquelle vous voulez tirer,de 1 à 10",langue);
            ligne=Lire.i();
            while ((ligne > 10)||(ligne==0)){
				traduire("Erreure,vous ne pouvez entrer qu'un entier entre 1 et 10 tirez à nouveau",langue);
                ligne=Lire.i();
            }
            return ligne-1;
        }
        public static int[] proba(int[][] Tab1_jeu, int langue){
			int i,j,m,n,compt,compteur,imax,jmax,max,x;
			int[][] tab_proba=new int[10][10];
			int[][] tab_temp=new int[10][10];
			int[] bateau_coule=new int[10];
			int[] conseil= new int [3];
			boolean suite=true;
			m=0;
				compteur=0;
				for (i=0;i<=9;i++){
					for (j=0;j<=9;j++){
						if (Tab1_jeu[i][j]!=0){
							compteur=compteur+1;
						}
					}
				}
			for (i=0;i<10;i++){
				for(j=0;j<10;j++){
					tab_proba[i][j]=Tab1_jeu[i][j];
				}
			}
			conseil=commande_de_tir_IA3(tab_proba);
			if ((conseil[2]==0)&&(compteur>10)){
			for(n=22;n<=30;n++){
				if(n<27){
				compt=0;
				for (i=0;i<=9;i++){
					for (j=0;j<=9;j++){
						if (Tab1_jeu[i][j]==n){
							tab_proba[i][j]=n-20;
							compt=compt+1;
						}
					}
				}
				tab_proba=efface(tab_proba,n-20);
				if(compt==boat_size(n-20)){
					bateau_coule[m]=n;
					m=m+1;
				}
			}
			else{
				for (i=0;i<=9;i++){
					for (j=0;j<=9;j++){
						if (Tab1_jeu[i][j]==n){
							tab_proba[i][j]=n-20;
							bateau_coule[m]=n;
							m=m+1;
							tab_proba=efface(tab_proba,n-20);
						}
					}
				}
			}
	}
			for (i=0;i<=9;i++){
				for (j=0;j<=9;j++){
						if (Tab1_jeu[i][j]==1){
							tab_proba[i][j]=11;
						}
						else if (Tab1_jeu[i][j]==0){
							tab_proba[i][j]=12;
						}
						else if (Tab1_jeu[i][j]==21){
							tab_proba[i][j]=1;
					}
				}
			}
	if (suite==true){
	for (n=1;n<=10;n++){
		compt=0;
		for (i=0;i<=m;i++){
			if (bateau_coule[i]==n+20){
				compt=1;
			}
		}
			if (compt==0){
				tab_proba=entre_bateau(tab_proba,n);
			}
		}
	max=tab_proba[0][0];
	imax=0;
	jmax=0;
	for (i=0;i<=9;i++){
			for (j=0;j<=9;j++){
				if (max<tab_proba[i][j]){
					max=tab_proba[i][j];
					imax=i;
					jmax=j;
				}
			}
		}
		conseil[0]=imax;
		conseil[1]=jmax;
	}
}
if ((compteur>10)||(conseil[2]==1)){
	String texte="Je vous conseil de tirer en";
	texte=traduire2(texte,langue);
		System.out.println(texte+conversion(conseil[1]+1)+(conseil[0]+1));
	}
	else {
		traduire("Je n'ai pas de conseils pertinent a vous proposer.",langue);
	}
		return conseil; 
	}
	public static int[][] entre_bateau (int[][] tab, int n){
		int k=boat_size(n);
		int i,j,z,ok;
		for (i=0;i<=9;i++){
			for (j=0;j<=9;j++){
				if (tab[i][j]>11){
				if (k==1){
					ok=courone_verif1(tab,n,k,i,j,0);
					if (ok==0){
						tab[i][j]=tab[i][j]+1;
					}
				}
				else{
					ok=courone_verif1(tab,n,k,i,j,0);
					if (ok==0){
					ok=courone_verif2(tab,true,n,k,i,j,0);
					if (ok==0){
						for (z=0;z<k;z++){
							tab[i][j+z]=tab[i][j+z]+1;
						}
					}
					ok=courone_verif2(tab,false,n,k,i,j,0);
					if (ok==0){
						for (z=0;z<k;z++){
							tab[i+z][j]=tab[i+z][j]+1;
						}
					}
				}
			}
			}
		}
		}
		return tab;
	}
        public static void main (String[]args){
        int i,j,point1 , point2 , colone_entiere, ligne , n , difficulte,ok, point1_temp, point2_temp, langue;
        char colone;
        String nom1,nom2;
        boolean fin_partie ;
        int [] conseil=new int [3];
        int [] tir_IA =new int [3];
        int [][] Tab1 = new int [10][10];
        int [][] Tab2 = new int [10][10];
        int [][] Tab1_jeu = new int [10][10];
        int[][] Tab_temp=new int[10][10];
        int [][] Tab2_jeu = new int [10][10];
        point1=0;
        point2=0;
        
        System.out.println ("dans quelle langue souhaitez-vous jouer ? entrer 1 pour francais, 2 pour englais et 3 pour ukrainien");
        langue=Lire.i();
        nom2="IA";
        while ((langue!=1)&&(langue!=2)&&(langue!=3)){
			System.out.println ("Erreur vous ne pouvez que jouer dans ces trois langues, entrer entrer 1 pour francais, 2 pour anglais et 3 pour ukrainien");
			langue=Lire.i();
		}
		traduire("Voulez vous jouer contre un autre joueur ou contre une IA? Entrez 1 pour jouer contre l'IA et 0 sinon.",langue);
        ok=Lire.i();
        difficulte=1;
        while ((ok!=0)&&(ok!=1)){
			traduire("Erreure: vous ne pouvez qu'entrez 1 pour jouer contre l'IA et 0 pour jouer contre un autre joueur.",langue);
            ok=Lire.i();
        }
        if(ok==1){
			traduire("Quel niveau d'IA voulez vous ? Entrez 1 pour facile, 2 pour difficile, 3 très difficile, 4 très très difficile.",langue);
            difficulte=Lire.i();
            while (!(( difficulte==1)||(difficulte==2)||(difficulte==3)||(difficulte==4))){
				traduire("Erreure, vous ne pouvez entrer que 1,2,3 ou 4, Entrez à nouveau la difficulté, 1 pour facile, 2 pour difficile,  3 pour très difficile",langue);
				difficulte=Lire.i();
            }
        }
            traduire("Entrez votre nom joueur 1:",langue);
            nom1=Lire.S();
            Tab1=entree(1, langue,nom1);
            for (i=0;i<30;i++){
				System.out.println("");
			}
            if (ok==1){
            Tab2=entree_IA(1);
            }
            else{
				traduire("Entrez votre nom joueur 2:",langue);
				nom2=Lire.S();
                Tab2=entree(2, langue,nom2);
                for (i=0;i<30;i++){
					System.out.println("");
				}
            }
            fin_partie=false;
            traduire("Si vous voulez, d'une aide pour votre choix de tir entrez X pour la colone de tir, et si vous voulez revoir votre tableau de tir entrez T",langue);
            while (fin_partie==false) {
				boolean touche=true;
				while ((touche==true)&&(fin_partie==false)){
                colone_entiere=commande_de_tir_colone (1, langue,nom1);
                while (colone_entiere>9){
                if (colone_entiere==19){
					affichage(Tab2_jeu);
					colone_entiere=commande_de_tir_colone (1, langue,nom1);
				}
                if (colone_entiere==23){
					conseil=proba(Tab2_jeu,langue);
					colone_entiere=commande_de_tir_colone (1, langue,nom1);
				}
			}
                ligne=commande_de_tir_ligne (1, langue,nom1);
                while (Tab2_jeu[ligne][colone_entiere]!=0){
                    colone_entiere=commande_de_tir_colone (1, langue,nom1);
                    ligne=commande_de_tir_ligne (1, langue,nom1);
                    if (colone_entiere>9){
						colone_entiere=commande_de_tir_colone (1, langue,nom1);
					}
                }
                if ((Tab2[ligne][colone_entiere]==0)||(Tab2[ligne][colone_entiere]==11)){
					traduire("A l'eau !",langue);
					remarque_loupe(langue);
                    Tab2_jeu[ligne][colone_entiere]=1;
                    touche=false;
                }
                else {
					traduire("Touché !",langue);
					remarque_touche(langue);
					Tab2_jeu[ligne][colone_entiere]=Tab2[ligne][colone_entiere]+20;
                    Tab2[ligne][colone_entiere]=12;
                    touche=true;
                }
                System.out.println("tab "+nom1);
                affichage(Tab2_jeu);
                point1_temp=point1;
                point1=calcul_des_points(Tab2);
                if (point1!=point1_temp){
					traduire("Coulé!",langue);
                }
                if (point1==10){
					traduire(" a remporté la partie !!!",langue);
					System.out.println(nom1);
                    fin_partie=true;
                }
                else {
					System.out.println(nom1+" ");
					traduire("point:",langue);
					System.out.println(point1);
				}
			}
			        touche=true;
					while ((touche==true)&&(fin_partie==false)){
                    if (ok==1){
                    if (difficulte==1){
                        tir_IA=commande_de_tir_IA(Tab1_jeu);
                    }
                    else if(difficulte==2){
                        tir_IA=commande_de_tir_IA2(Tab1_jeu);
                    }
                    else if (difficulte==3){
                        tir_IA=commande_de_tir_IA3(Tab1_jeu);
                    }
                    else if (difficulte==4){
                        tir_IA=commande_de_tir_IA4(Tab1_jeu);
                    }
                    ligne=tir_IA[0];
                    colone_entiere=tir_IA[1];
                }
                else{
                colone_entiere=commande_de_tir_colone (2, langue,nom2);
                while (colone_entiere>9){
               if (colone_entiere==19){
					affichage(Tab1_jeu);
					colone_entiere=commande_de_tir_colone (1, langue,nom1);
				}
                if (colone_entiere==23){
					conseil=proba(Tab1_jeu,langue);
					colone_entiere=commande_de_tir_colone (1, langue,nom1);
				}
			}
                ligne=commande_de_tir_ligne (2, langue,nom2);
                while (Tab1_jeu[ligne][colone_entiere]!=0){
                    colone_entiere=commande_de_tir_colone (2, langue,nom2);
                    ligne=commande_de_tir_ligne (2, langue,nom2);
                    if (colone_entiere>9){
						colone_entiere=commande_de_tir_colone (1, langue,nom1);
					}
                    }
				}
                    if ((Tab1[ligne][colone_entiere]==0)||(Tab1[ligne][colone_entiere]==11)){
						traduire("A l'eau !",langue);
						remarque_loupe(langue);
                        Tab1_jeu[ligne][colone_entiere]=1;
                        touche=false;
                    }
                    else{
						traduire("Touché !",langue);
						remarque_touche(langue);
                        Tab1_jeu[ligne][colone_entiere]=Tab1[ligne][colone_entiere]+20;
                        Tab1[ligne][colone_entiere]=12;
                        touche=true;
                    }
                    System.out.println("tab "+nom2);
                    affichage(Tab1_jeu);
                    point2_temp=point2;
                    point2=calcul_des_points(Tab1);
                    if(point2!=point2_temp){
						traduire("coulé!",langue);
                    }
                    if (point2==10){
                        if (ok==1){
							traduire("Perdu !!!",langue);
                        }
                        else{
							System.out.print(nom2);
							traduire(" a remporté la partie !!!",langue);
                        }
                        fin_partie=true;
                    }
                    else{
                        if (ok==1){
							traduire("points IA : ",langue);
							System.out.println(point2);
                        }
                        else{
							System.out.println(nom2+" ");
							traduire("points : ",langue);
							System.out.println(point2);
                    }
				}
            }
        }
    }
}
