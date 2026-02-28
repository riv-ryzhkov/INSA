import java.awt.*;
import java.io.*;
import java.applet.*;
import javax.swing.*;
import java.awt.event.*;
import java.awt.TextField;
import java.awt.Font;
import javax.swing.JTextArea;
import javax.swing.JFrame;
import javax.swing.JButton;
import javax.swing.JPanel;
import javax.swing.JLabel;
import java.util.Random ;
import java.util.Scanner;
import java.util.Arrays;


public class des_chiffres_et_des_lettres {
	
	/*public static void CreationFenetre (String nomframe){
		JFrame nomframe = new JFrame();
		nomframe.setSize(1200,700);
		nomframe.setLocationRelativeTo(null);
		nomframe.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
	}
	public class CreationPanel(nompanel){
		JPanel nompanel = new JPanel();
	}*/
	
class Globalvar {
	static int longueur_mot_user1;
	static int longueur_mot_user2;
	static int nb_clic1_player_1;
	static int nb_clic2_player_1;
	static int nb_inter_player1;
	static String lettres_pr_composer;
  }	
	
	
	public static char[] generation_aleatoire_lettre (int nombre) {  // fonction qui génère aléatoirement un nombre de voyelles choisi par l'utilisateur gagnant et le nombre de consonne associé à partir de 2 tableaux
		
			int nb_consonne;
			int nb_voyelle;
			int i;
			int nombrealeatoire1;
			int j;
			int nombrealeatoire2;
			int h ; 
			char [] lettres = new char[10];
			
			nb_voyelle = nombre;
			nb_consonne = 10-nb_voyelle ; 
		
			char [] tab_voy = {'a' , 'e' , 'i' , 'o' , 'u' , 'y'} ;
		
			// boucle pour générer aléatoirement les voyelles
			for (i=0; i<nb_voyelle; i++) {
				nombrealeatoire1 = new Random().nextInt(6) ; 
				lettres[i] = tab_voy[nombrealeatoire1] ;
			}
		
			char [] tab_consonne = {'b' , 'c' , 'd' , 'f' , 'g' , 'h' , 'j' , 'k' , 'l' , 'm' , 'n' , 'p' , 'q' , 'r' , 's' , 't' , 'v' , 'w' , 'x' , 'z' } ;
		
			// boucle pour générer aléatoirement les consonnes
			for (j=0; j<nb_consonne; j++) {
				nombrealeatoire2 = new Random().nextInt(20) ;
				lettres[nb_voyelle+j] = tab_consonne[nombrealeatoire2] ;
			}
		
		
			// affichage du tableau qui contient les 10 lettres tirées aléatoirement
			for (h=0; h<10; h++) {
				System.out.print("/ " + lettres[h] + " /") ;
			}
		return lettres ;
		}
		
		//test pour savoir si c'est l'utilisateur 1 qui a remporté la manche
		public static boolean user1_gagnant(int lght_user1,int lght_user2){
			
			boolean test_gagnant = false;
			
			if (lght_user1>lght_user2) {
				test_gagnant = true;
			} else if (lght_user2>lght_user1) {
				test_gagnant = false;
			} else if (lght_user2==lght_user1) {
				test_gagnant = true;
			}
			return test_gagnant;
		}
		
		//test pour savoir si c'est l'utilisateur 2 qui a remporté la manche
		public static boolean user2_gagnant(int lght_user1,int lght_user2){
			
			boolean test_gagnant2 = false;
			
			if (lght_user1>lght_user2) {
				test_gagnant2 = false;
			} else if (lght_user2>lght_user1) {
				test_gagnant2 = true;
			} else if (lght_user2==lght_user1) {
				test_gagnant2 = true;
			}
			return test_gagnant2;
		}	
		
		public static boolean verification_mot (String reponse_utilisateur) {           // fonction qui vérifie si les mots trouvés par les utilisateurs existe à partir d'un fichier de texte
	
			boolean verification = false ;
			try
				{
					// Le fichier d'entrée qui doit être lu
					File file = new File("dictionnaire-2.txt");    
					// Créer l'objet File Reader
					FileReader fr = new FileReader(file);  
					// Créer l'objet BufferedReader qui va permettre de lire entièrement le fichier texte   
					BufferedReader br = new BufferedReader(fr);     
					String line;
					while ((line = br.readLine()) != null) { 
						if (line.equals(reponse_utilisateur)) {
							verification = true ;
						}
						    
					}
					fr.close();    

				}
			catch(IOException e) {
				e.printStackTrace();
				}
			
			return verification ;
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
	static boolean trouve = false;//sert à arrêter les opérations si le nombre cible est atteint
	
	static String[] calcul= new String[5]; //sert à noter les opérations réalisées
	
	static int max=1000;
	
	static int meilleur=2000;
	
	static String[] calcul_meilleur= new String[5];
	
	static int indice_meilleur=0;
	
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
					
	
	
	
	public static String[]	nettoyage(int indice) {
		String[] newtab= new String[indice+1];
		for (int i=0;i<indice+1;i++) {newtab[i]=calcul[i];}
		return newtab;
			
		}
	
	public static String[]	nettoyage_meilleur(int indice) {
		String[] newtab= new String[indice+1];
		for (int i=0;i<indice+1;i++) {newtab[i]=calcul_meilleur[i];}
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
				if(nb1+nb2==cible) {
					trouve=true;
					System.out.println("gagne");
					calcul[indice]=String.valueOf(nb1)+"+"+String.valueOf(nb2);// on note le calcul fait au niveau où on est
					System.out.println(Arrays.toString(nettoyage(indice)));//on affiche le tableau des calculs nettoyé de ceux qui sont au delà du niveau où on est dans l'arbre
					
	
				}
				else {
					if (Math.abs(nb1+nb2-cible)<max) {
						indice_meilleur=indice;
						meilleur=nb1+nb2;
						max=Math.abs(nb1+nb2-cible);
						calcul_meilleur[indice]=String.valueOf(nb1)+"+"+String.valueOf(nb2);
					}
					calcul[indice]=String.valueOf(nb1)+"+"+String.valueOf(nb2);// on note le calcul fait au niveau où on est
					operation(add(newtab,nb1+nb2),cible);
				}
			}
			
			public static void testProduit(int nb1,int nb2,int cible,int[] newtab,int indice) {
				if(nb1*nb2==cible) {
					trouve=true;
					System.out.println("gagne");
					calcul[indice]=String.valueOf(nb1)+"*"+String.valueOf(nb2);// on note le calcul fait au niveau où on est
					System.out.println(Arrays.toString(nettoyage(indice)));//on affiche le tableau des calculs nettoyé de ceux qui sont au delà du niveau où on est dans l'arbre
					
	
				}
				else {
					if (Math.abs(nb1*nb2-cible)<max) {
						indice_meilleur=indice;
						meilleur=nb1*nb2;
						max=Math.abs(nb1*nb2-cible);
						calcul_meilleur[indice]=String.valueOf(nb1)+"*"+String.valueOf(nb2);
					}
					calcul[indice]=String.valueOf(nb1)+"*"+String.valueOf(nb2);// on note le calcul fait au niveau où on est
					operation(add(newtab,nb1*nb2),cible);
					}
			}
			
			public static void testDifference(int nb1,int nb2,int cible,int[] newtab,int indice) {
				if(nb1-nb2>0) {
					if(nb1-nb2==cible) {
					trouve=true;
					System.out.println("gagne");
					calcul[indice]=String.valueOf(nb1)+"-"+String.valueOf(nb2);// on note le calcul fait au niveau où on est
					System.out.println(Arrays.toString(nettoyage(indice)));//on affiche le tableau des calculs nettoyé de ceux qui sont au delà du niveau où on est dans l'arbre
					
	
					}
					else {
						if (Math.abs(nb1-nb2-cible)<max) {
							indice_meilleur=indice;
							meilleur=nb1-nb2;
							max=Math.abs(nb1-nb2-cible);
							calcul_meilleur[indice]=String.valueOf(nb1)+"-"+String.valueOf(nb2);
						}
						calcul[indice]=String.valueOf(nb1)+"-"+String.valueOf(nb2);// on note le calcul fait au niveau où on est
						operation(add(newtab,nb1-nb2),cible);
					}
				}
			}
			
			public static void testDivision(int nb1,int nb2,int cible,int[] newtab,int indice) {
				if(nb1%nb2==0) {
					if(nb1/nb2==cible) {
					trouve=true;
					System.out.println("gagne");
					calcul[indice]=String.valueOf(nb1)+"/"+String.valueOf(nb2);// on note le calcul fait au niveau où on est
					System.out.println(Arrays.toString(nettoyage(indice)));//on affiche le tableau des calculs nettoyé de ceux qui sont au delà du niveau où on est dans l'arbre
					
	
					}
					else {
						if (Math.abs(nb1/nb2-cible)<max) {
							indice_meilleur=indice;
							meilleur=nb1/nb2;
							max=Math.abs(nb1/nb2-cible);
							calcul_meilleur[indice]=String.valueOf(nb1)+"/"+String.valueOf(nb2);
						}
						calcul[indice]=String.valueOf(nb1)+"/"+String.valueOf(nb2);// on note le calcul fait au niveau où on est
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
	public static void main (String[] args) {
		
		//Création de la fenêtre
		JFrame table_jeu = new JFrame();
		
		//Changement du titre de la fenêtre
		table_jeu.setTitle("Des Chiffres et des Lettres");
		
		//Changement du taille et position de la fenêtre
		table_jeu.setSize(1200,700);
		table_jeu.setLocationRelativeTo(null);
		table_jeu.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		
		//Configuration du Panel principal
		JPanel panelw = new JPanel();
		panelw.setBackground(Color.lightGray);
		table_jeu.getContentPane().add(panelw);
		JPanel paneli = new JPanel();
		table_jeu.getContentPane().add(paneli,"South");
		
		//Création du label contenant le texte de bienvenue
		JLabel welcome = new JLabel(" Bienvenue dans Des Chiffres et des Lettres par Roxane, Elea et Mathilde.");
		
		//Création du label contenant les indications
		JLabel nb_partie = new JLabel(" Veuillez indiquer votre nombre de partie (1 partie = 1 manche lettre et 1 manche chiffre) : ");
		
		//Ajout des lablels à la au panel correspondant 
		panelw.add(welcome,"Center");
		paneli.add(nb_partie);
		
		//Création du champs de saisie du nombre de partie
		JTextField enter_nb_partie = new JTextField(3);
		paneli.add(enter_nb_partie);
			
		//Ajout du bouton permettant de démarrer le jeu
		JButton okstart = new JButton("Ok");
		okstart.setBackground(Color.lightGray);
		okstart.setSize(10,2);
		paneli.add(okstart);
		
		//Creation et Remplissage de la Fenêtre du joueur 2
		JFrame table_jeu_player2 = new JFrame();
		table_jeu_player2.setTitle("Des Chiffres et des lettres player 2");
		table_jeu_player2.setSize(1200,700);
		table_jeu_player2.setLocationRelativeTo(null);
		table_jeu_player2.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
	
		
		//Creation panel chiffre player1
		JPanel panel_chiffre = new JPanel();
		JLabel explications_mode_chiffre = new JLabel("Nous sommes maintenant en mode chiffre. Le but du compte est bon est de se rapprocher le plus possible d'un nombre dit cible générer aléatoirement à l'aide de 6 chiffres tirés eux aussi aléatoirement et des opérations élémentaire.");
		JLabel mode_player1 = new JLabel(" Mode Human VS Human");
		panel_chiffre.add(mode_player1);
		panel_chiffre.add(explications_mode_chiffre);
		int nombreCible = new Random().nextInt(899) + 101 ;
		JLabel nombre_cible = new JLabel("Vous devez vous rapprocher le plus possible du nombre cible : "+ nombreCible);
		panel_chiffre.add(nombre_cible);
		JLabel affichage_nb = new JLabel("\n Vous avez les nombres :\n");
		panel_chiffre.add(affichage_nb);
		int[] nombresTires = new int[6];
        int[] values = {1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 25, 50, 75, 100}; 
        Random random = new Random();
        for (int i = 0; i < 6; i++) {
            nombresTires[i] = values[random.nextInt(values.length)];
            int nb_tire_int = nombresTires[i];
            String nb_tire= String.valueOf(nombresTires[i]);
            JButton nombre_i = new JButton (nb_tire);
            panel_chiffre.add(nombre_i);
            nombre_i.addActionListener(new ActionListener() {
				public void actionPerformed (ActionEvent e) {
					System.out.println(nb_tire_int);
					Globalvar.nb_clic1_player_1 = nb_tire_int;
					panel_chiffre.remove(nombre_i);
				}
			});
			if (Globalvar.nb_clic1_player_1 == nb_tire_int) {
			}
			else {
				nombre_i.addActionListener(new ActionListener() {
					public void actionPerformed (ActionEvent e) {
						String nb_clic2 = nombre_i.getText();
						int nb_clic_int_i2= Integer.parseInt(nb_clic2);
						System.out.println(nb_clic_int_i2);
						Globalvar.nb_clic2_player_1 =nb_clic_int_i2;
					}
				});
			}
		}
		JButton operat_addi = new JButton("+");
		panel_chiffre.add(operat_addi);
		operat_addi.addActionListener(new ActionListener() {
			public void actionPerformed (ActionEvent e){
				Globalvar.nb_inter_player1=Globalvar.nb_clic1_player_1+Globalvar.nb_clic2_player_1;
				String nb_inter_player1_str = String.valueOf(Globalvar.nb_inter_player1);
				JButton nb_toclic_inter_player1 = new JButton(nb_inter_player1_str);
				panel_chiffre.add(nb_toclic_inter_player1);
			}
		});
		JButton operat_sous = new JButton("-");
		panel_chiffre.add(operat_sous);
		operat_sous.addActionListener(new ActionListener() {
			public void actionPerformed (ActionEvent e){
			}
		});
		JButton operat_div = new JButton("/");
		panel_chiffre.add(operat_div);
		operat_div.addActionListener(new ActionListener() {
			public void actionPerformed (ActionEvent e){
			}
		});
		JButton operat_mult = new JButton("x");
		panel_chiffre.add(operat_mult);
		operat_mult.addActionListener(new ActionListener() {
			public void actionPerformed (ActionEvent e){
			}
		});
		
		JButton solution_optimale = new JButton("Voir la solution optimale");
		solution_optimale.setBackground(Color.lightGray);
		panel_chiffre.add(solution_optimale,"South");
		solution_optimale.addActionListener(new ActionListener() {
			public void actionPerformed (ActionEvent e){
				operation(nombresTires,nombreCible);
				if(!trouve) {
					JLabel impossible = new JLabel("Impossible d'atteindre exactement le nombre cible");
					panel_chiffre.add(impossible);
					String meilleur_str = String.valueOf(meilleur);
					JLabel meilleur_l = new JLabel(meilleur_str);
					panel_chiffre.add(meilleur_l);
					Arrays.toString(nettoyage_meilleur(indice_meilleur));
					panel_chiffre.revalidate();
					panel_chiffre.repaint();
				}
			}
		});
		//Creation panel chiffre player 2
		JPanel panel_chiffre_player2 = new JPanel();
		JLabel explications_mode_chiffre_player2 = new JLabel("Nous sommes maintenant en mode chiffre. Le but du compte est bon est de se rapprocher le plus possible d'un nombre dit cible générer aléatoirement à l'aide de 6 chiffres tirés eux aussi aléatoirement et des opérations élémentaire.");
		JLabel mode_player2 = new JLabel(" Mode Human VS Human");
		JLabel nombre_cible_player2 = new JLabel("Vous devez vous rapprocher le plus possible du nombre cible : "+ nombreCible);
		JLabel affichage_nb_player2 = new JLabel("\n Vous avez les nombres :\n");
		
		panel_chiffre_player2.add(mode_player2);
		panel_chiffre_player2.add(explications_mode_chiffre_player2);
		panel_chiffre_player2.add(nombre_cible_player2);
		panel_chiffre_player2.add(affichage_nb_player2);
		
        for (int i = 0; i < 6; i++) {
            int nb_tire_int_player2 = nombresTires[i];
            String nb_tire_player2 = String.valueOf(nombresTires[i]);
            JButton nombre_i_player2 = new JButton (nb_tire_player2);
            panel_chiffre_player2.add(nombre_i_player2);
            nombre_i_player2.addActionListener(new ActionListener() {
				public void actionPerformed (ActionEvent e) {
					String nb_clic_player2 = nombre_i_player2.getText();
					int nb_clic_int_player2 = Integer.parseInt(nb_clic_player2);
					System.out.println(nb_clic_int_player2);
				}
			}); 
		}
		/*JButton operat_addi_player2 = new JButton("+");
		panel_chiffre_player2.add(operat_addi_player2);
		operat_addi_player2.addActionListener(new ActionListener() {
			public void actionPerformed (ActionEvent e){
				Scanner sc_addi = new Scanner(System.in);
				int nb_1_addi = sc_addi.nextInt();
				int nb_2_addi = sc_addi.nextInt();
			}
		});
		JButton operat_sous_player2 = new JButton("-");
		panel_chiffre_player2.add(operat_sous_player2);
		operat_sous_player2.addActionListener(new ActionListener() {
			public void actionPerformed (ActionEvent e){
				Scanner sc_sous = new Scanner(System.in);
				int nb_1_sous = sc_sous.nextInt();
				int nb_2_sous = sc_sous.nextInt();
			}
		});
		JButton operat_div_player2 = new JButton("/");
		panel_chiffre_player2.add(operat_div_player2);
		operat_div_player2.addActionListener(new ActionListener() {
			public void actionPerformed (ActionEvent e){
				Scanner sc_div = new Scanner(System.in);
				System.out.println("Veuillez entrer le premier facteur");
				int nb_1_div = sc_div.nextInt();
				System.out.println("veuillez entrer le second facteur");
				int nb_2_div = sc_div.nextInt();
			}
		});
		JButton operat_mult_player2 = new JButton("x");
		panel_chiffre_player2.add(operat_mult_player2);
		operat_mult_player2.addActionListener(new ActionListener() {
			public void actionPerformed (ActionEvent e){
				Scanner sc_mult = new Scanner(System.in);
				int nb_1_mult = sc_mult.nextInt();
				int nb_2_mult = sc_mult.nextInt();
			}
		});*/
		
		JButton solution_optimale_player2 = new JButton("Voir la solution optimale");
		solution_optimale_player2.setBackground(Color.lightGray);
		panel_chiffre_player2.add(solution_optimale_player2,"South");
		solution_optimale_player2.addActionListener(new ActionListener() {
			public void actionPerformed (ActionEvent e){
				operation(nombresTires,nombreCible);
				if(!trouve) {
					JLabel impossible_player2 = new JLabel("Impossible d'atteindre exactement le nombre cible");
					panel_chiffre_player2.add(impossible_player2);
					String meilleur_str_player2 = String.valueOf(meilleur);
					JLabel meilleur_l_player2 = new JLabel(meilleur_str_player2);
					panel_chiffre_player2.add(meilleur_l_player2);
					//Arrays.toString(nettoyage_meilleur(indice_meilleur));
					panel_chiffre_player2.revalidate();
					panel_chiffre_player2.repaint();
				}
			}
		});
		//Creation Panel lettre player 2
		JPanel panel_instruction_player2 = new JPanel();
		
		//Creation et remplissage Panel lettre player 1
		JPanel panel_instruction = new JPanel();
		JLabel explications_mode_lettre = new JLabel("\n Nous sommes maintenant en mode lettres. Le but de ce mode est de former le mot le plus long possible à partir de 10 lettres tirées aléatoirement.Chaque lettre devra être utilisée qu'une seule fois. L'utilisateur en tête actuellement doit décidé combien de voyelles souhaite_t-il posséder pour la partie. Le premier à avoir trouvé le mot qu'il estime le plus long arrête le temps de recherche et donne sa réponse en premier. L'utilisateur qui remporte la partie est celui qui a le nom le plus long qui existe avec les lettres proposées.");
		//explications_mode_lettre.setLineWrap(true);
		JLabel indication_voyelle = new JLabel("\n Entrez le nombre entre 0 et 10 correspondant au nombre de voyelles avec lequel vous souhaitez jouer.");
		JLabel indication2 = new JLabel("\n Vous devez composer avec les lettres :");
		JTextField enter_nb_voyelle = new JTextField(3);
		JButton valider_nb_voyelle = new JButton("Entrer");
		valider_nb_voyelle.setBackground(Color.lightGray);
		valider_nb_voyelle.setSize(10,2);
		JLabel indication_mot_user1 = new JLabel("\n Entrez votre mot : ");
		JTextField champ_saisie_mot_user1 = new JTextField(20);
		JButton valider_mot_user1 = new JButton("Entrer");
		JLabel mot_valide1 = new JLabel("Vous avez proposez un mot valide. Votre réponse est donc acceptée.");
		JLabel mot_invalide1 = new JLabel("Vous avez proposé un mot non-valide. Votre réponse n'est donc pas acceptée. Vous ne remportez pas de points.");
		JButton lancer_score1 = new JButton("Affichage des points");
		JButton passage_panel_chiffre = new JButton("Suivant");
		
		valider_nb_voyelle.addActionListener(new ActionListener(){
			public void actionPerformed (ActionEvent e) {
				
				String chaine_nb_voyelle = enter_nb_voyelle.getText();
				int nombre = Integer.parseInt(chaine_nb_voyelle);
				System.out.println(nombre);
				JLabel indication1 = new JLabel("\n Le joueur en tête a choisi "+ nombre +" voyelles pour cette manche.");
				JLabel indication1_player2 = new JLabel("\n Le joueur en tête a choisi "+nombre+" voyelles pour cette manche.");
				JLabel indication2_player2 = new JLabel("\n Vous devez composer avec les lettres :");
				JLabel indication_mot_user2 = new JLabel("\n Entrez votre mot : ");
				panel_instruction.add(indication1);
				panel_instruction.add(indication2);
				panel_instruction_player2.add(indication1_player2);
				table_jeu_player2.setVisible(true);
				table_jeu_player2.getContentPane().add(panel_instruction_player2);	
				panel_instruction.revalidate();
				panel_instruction.repaint();
				panel_instruction_player2.revalidate();
				panel_instruction_player2.repaint();
				char [] tirage_lettres = new char [10] ;
				tirage_lettres = generation_aleatoire_lettre(nombre);//génération aléatoire des lettres tableau char
				String tirage_lettres_str = String.valueOf(tirage_lettres);//génération de lettres en string
				Globalvar.lettres_pr_composer = tirage_lettres_str;
				System.out.print(tirage_lettres_str);
				JLabel indication3 = new JLabel(tirage_lettres_str);
				JLabel indication3_player2 = new JLabel(Globalvar.lettres_pr_composer);
				//indication3.setFont(new Font("Serif",15));
				panel_instruction.add(indication3);
				panel_instruction_player2.add(indication2_player2);
				panel_instruction_player2.add(indication3_player2);
				panel_instruction.add(indication_mot_user1);
				panel_instruction.add(champ_saisie_mot_user1);
				panel_instruction.add(valider_mot_user1);
				panel_instruction.revalidate();
				panel_instruction.repaint();
				/*valider_mot_user1.addActionListener (new ActionListener(){
					public void actionPerformed (ActionEvent e) {
						String reponse_user1 = champ_saisie_mot_user1.getText();
						int longueur_mot1 = reponse_user1.length();
						//Globalvar.longueur_mot_user1= longueur_mot1;
						boolean verification_user1 = verification_mot(reponse_user1) ;
						if(verification_user1==true) /*&&(Globalvar.longueur_mot_user1>Globalvar.longueur_mot_user2)) {
						panel_instruction.add(mot_valide1);
						panel_instruction.add(lancer_score1);
						lancer_score1.addActionListener (new ActionListener() {
							public void actionPerformed (ActionEvent e) {
								Globalvar.longueur_mot_user1= longueur_mot1;
								boolean verif_gagnant1 = user1_gagnant(Globalvar.longueur_mot_user1,Globalvar.longueur_mot_user2);
								if (verif_gagnant1 == true) {
									JLabel gagnant1 = new JLabel("Vous remportez la manche et gagnez "+Globalvar.longueur_mot_user1+" points.");
									panel_instruction.add(gagnant1);
									panel_instruction.add(passage_panel_chiffre);
									panel_instruction.revalidate();
									panel_instruction.repaint();
									passage_panel_chiffre.addActionListener(new ActionListener() {
										public void actionPerformed (ActionEvent e) {
											table_jeu.getContentPane().remove(panel_instruction);
											table_jeu.getContentPane().add(panel_chiffre);
											panel_chiffre.revalidate();
											panel_chiffre.repaint();
										}
									});
								}
								else {
									JLabel perdant1 = new JLabel("Vous perdez la manche et ne gagnez pas de points.");
									panel_instruction.add(perdant1);
									panel_instruction.add(passage_panel_chiffre);
									panel_instruction.revalidate();
									panel_instruction.repaint();
									passage_panel_chiffre.addActionListener(new ActionListener() {
										public void actionPerformed (ActionEvent e) {
											table_jeu.getContentPane().remove(panel_instruction);
											table_jeu.getContentPane().add(panel_chiffre);
											panel_chiffre.revalidate();
											panel_chiffre.repaint();
										}
									});
								}
							}
						});
						//JLabel point_gagne1 = new JLabel("Vous remportez la manche et gagnez "+longueur_mot1+" points.");
						//panel_instruction.add(point_gagne1);
						} else { 
							panel_instruction.add(mot_invalide1);
							panel_instruction.add(lancer_score1);
							lancer_score1.addActionListener (new ActionListener() {
								public void actionPerformed (ActionEvent e) {
									Globalvar.longueur_mot_user1= longueur_mot1;
									boolean verif_gagnant1 = user1_gagnant(Globalvar.longueur_mot_user1,Globalvar.longueur_mot_user2);
									if (verif_gagnant1 == true) {
										JLabel gagnant1 = new JLabel("Vous remportez la manche et gagnez "+Globalvar.longueur_mot_user1+" points.");
										panel_instruction.add(gagnant1);
										panel_instruction.add(passage_panel_chiffre);
										panel_instruction.revalidate();
										panel_instruction.repaint();
										passage_panel_chiffre.addActionListener(new ActionListener() {
											public void actionPerformed (ActionEvent e) {
												table_jeu.getContentPane().remove(panel_instruction);
												table_jeu.getContentPane().add(panel_chiffre);
												panel_chiffre.revalidate();
												panel_chiffre.repaint();
											}
										});
									}
									else {
										JLabel perdant1 = new JLabel("Vous perdez la manche et ne gagnez pas de points.");
										panel_instruction.add(perdant1);
										panel_instruction.add(passage_panel_chiffre);
										panel_instruction.revalidate();
										panel_instruction.repaint();
										passage_panel_chiffre.addActionListener(new ActionListener() {
											public void actionPerformed (ActionEvent e) {
												table_jeu.getContentPane().remove(panel_instruction);
												table_jeu.getContentPane().add(panel_chiffre);
												panel_chiffre.revalidate();
												panel_chiffre.repaint();
											}
										});
									}
								}
							});
						}
					}
				});*/
				valider_mot_user1.addActionListener (new ActionListener(){
					public void actionPerformed (ActionEvent e) {
						String reponse_user1 = champ_saisie_mot_user1.getText();
						int longueur_mot1 = reponse_user1.length();
						Globalvar.longueur_mot_user1= longueur_mot1;
						boolean verification_user1 = verification_mot(reponse_user1) ;
						if ((verification_user1==true)&&(Globalvar.longueur_mot_user1>Globalvar.longueur_mot_user2)) {
						panel_instruction.add(mot_valide1);
						JLabel point_gagne1 = new JLabel("Vous remportez la manche et gagnez "+longueur_mot1+" points.");
						panel_instruction.add(point_gagne1);
						} else { 
							panel_instruction.add(mot_invalide1);
						}
						panel_instruction.add(passage_panel_chiffre);
						panel_instruction.revalidate();
						panel_instruction.repaint();
						passage_panel_chiffre.addActionListener(new ActionListener() {
						public void actionPerformed (ActionEvent e) {
							table_jeu.getContentPane().remove(panel_instruction);
							table_jeu.getContentPane().add(panel_chiffre);
							panel_chiffre.revalidate();
							panel_chiffre.repaint();
							}
						});
					}
				});
			}
		});
		panel_instruction.add(mode_player1);
		panel_instruction.add(explications_mode_lettre);
		panel_instruction.add(indication_voyelle);
		panel_instruction.add(enter_nb_voyelle);
		panel_instruction.add(valider_nb_voyelle);						
						/*panel_instruction.add(passage_panel_chiffre);
						panel_instruction.revalidate();
						panel_instruction.repaint();
						passage_panel_chiffre.addActionListener(new ActionListener() {
						public void actionPerformed (ActionEvent e) {
							table_jeu.getContentPane().remove(panel_instruction);
							table_jeu.getContentPane().add(panel_chiffre);
							panel_chiffre.revalidate();
							panel_chiffre.repaint();
							}
						});*/
						
						/*boolean verif_gagnant1 = user1_gagnant(Globalvar.longueur_mot_user1,Globalvar.longueur_mot_user2);
						if (verif_gagnant1 == true) {
							JLabel gagnant1 = new JLabel("Vous remportez la manche et gagnez "+Globalvar.longueur_mot_user1+" points.");
							panel_instruction.add(gagnant1);
							panel_instruction.add(passage_panel_chiffre);
							passage_panel_chiffre.addActionListener(new ActionListener() {
								public void actionPerformed (ActionEvent e) {
									table_jeu.getContentPane().remove(panel_instruction);
									table_jeu.getContentPane().add(panel_chiffre);
									panel_chiffre.revalidate();
									panel_chiffre.repaint();
								}
							});
						} else {
						JLabel perdant1 = new JLabel("Vous perdez la manche et ne gagnez pas de points.");
						panel_instruction.add(perdant1);
						panel_instruction.add(passage_panel_chiffre);
						passage_panel_chiffre.addActionListener(new ActionListener() {
							public void actionPerformed (ActionEvent e) {
								table_jeu.getContentPane().remove(panel_instruction);
								table_jeu.getContentPane().add(panel_chiffre);
								panel_chiffre.revalidate();
								panel_chiffre.repaint();
							}
						});
						}*/

		
		//Remplissage Panel lettre player 2
		
		//JPanel panel_instruction_player2 = new JPanel();	
		JLabel explications_mode_lettre_player2 = new JLabel("\n Nous sommes maintenant en mode lettres. Le but de ce mode est de former le mot le plus long possible à partir de 10 lettres tirées aléatoirement.Chaque lettre devra être utilisée qu'une seule fois. L'utilisateur en tête actuellement doit décidé combien de voyelles souhaite_t-il posséder pour la partie. Le premier à avoir trouvé le mot qu'il estime le plus long arrête le temps de recherche et donne sa réponse en premier. L'utilisateur qui remporte la partie est celui qui a le nom le plus long qui existe avec les lettres proposées.");
		//JLabel indication1_player2 = new JLabel("\n Le joueur en tête a choisi "+ Globalvar.nb_var_voyelles +" voyelles pour cette manche.");
		//JLabel indication2_player2 = new JLabel("\n Vous devez composer avec les lettres :");
		//JLabel indication3_player2 = new JLabel(Globalvar.lettres_pr_composer);
		//JLabel indication_mot_user2 = new JLabel("\n Entrez votre mot : ");
		JLabel mot_valide2 = new JLabel("Vous avez proposez un mot valide. Votre réponse est donc acceptée.");
		JLabel mot_invalide2 = new JLabel("Vous avez proposé un mot non-valide. Votre réponse n'est donc pas acceptée.Vous perdez cette manche.");
		JTextField champ_saisie_mot_user2 = new JTextField(20);
		JButton passage_panel_chiffre_player2 = new JButton("Suivant");
		JButton valider_mot_user2 = new JButton("Entrer");
		JButton lancer_score2 = new JButton("Affichage des points");
		
		panel_instruction_player2.add(mode_player2);
		panel_instruction_player2.add(explications_mode_lettre_player2);
		//panel_instruction_player2.add(indication1_player2);
		//panel_instruction_player2.add(indication2_player2);
		//panel_instruction_player2.add(indication3_player2);
		//panel_instruction_player2.add(indication_mot_user2);
		panel_instruction_player2.add(champ_saisie_mot_user2);
		panel_instruction_player2.add(valider_mot_user2);
		panel_instruction_player2.revalidate();
		panel_instruction_player2.repaint();
		
		/*valider_mot_user2.addActionListener (new ActionListener(){
			public void actionPerformed (ActionEvent e) {
				String reponse_user2 = champ_saisie_mot_user2.getText();
				int longueur_mot2 = reponse_user2.length();
				boolean verification_user2 = verification_mot(reponse_user2) ;
				if (verification_user2==true) /*&&(Globalvar.longueur_mot_user1<Globalvar.longueur_mot_user2)) {
					panel_instruction_player2.add(mot_valide2);
					//JLabel point_gagne2 = new JLabel("Vous remportez la manche et gagnez "+Globalvar.longueur_mot_user2+" points.");
					//panel_instruction_player2.add(point_gagne2);
					panel_instruction_player2.add(lancer_score2);
					lancer_score2.addActionListener (new ActionListener() {
						public void actionPerformed (ActionEvent e) {
							Globalvar.longueur_mot_user2=longueur_mot2;
							boolean verif_gagnant2 = user2_gagnant(Globalvar.longueur_mot_user1,Globalvar.longueur_mot_user2);
							if (verif_gagnant2 == true) {
								JLabel gagnant2 = new JLabel("Vous remportez la manche et gagnez "+Globalvar.longueur_mot_user2+" points.");
								panel_instruction_player2.add(gagnant2);
								panel_instruction_player2.add(passage_panel_chiffre_player2);
								panel_instruction_player2.revalidate();
								panel_instruction_player2.repaint();
								passage_panel_chiffre_player2.addActionListener(new ActionListener() {
									public void actionPerformed (ActionEvent e) {
										table_jeu_player2.getContentPane().remove(panel_instruction_player2);
										table_jeu_player2.getContentPane().add(panel_chiffre_player2);
										panel_chiffre_player2.revalidate();
										panel_chiffre_player2.repaint();
									}
								});
							} else {
								JLabel perdant2 = new JLabel("Vous perdez la manche et ne remportez pas de points.");
								panel_instruction_player2.add(perdant2);
								panel_instruction_player2.add(passage_panel_chiffre_player2);
								panel_instruction_player2.revalidate();
								panel_instruction_player2.repaint();
								passage_panel_chiffre_player2.addActionListener(new ActionListener() {
									public void actionPerformed (ActionEvent e) {
										table_jeu_player2.getContentPane().remove(panel_instruction_player2);
										table_jeu_player2.getContentPane().add(panel_chiffre_player2);
										panel_chiffre_player2.revalidate();
										panel_chiffre_player2.repaint();
									}
								});
							}
						}
					});
				} else { 
					panel_instruction_player2.add(mot_invalide2);
					panel_instruction_player2.add(lancer_score2);
					lancer_score2.addActionListener (new ActionListener() {
						public void actionPerformed (ActionEvent e) {
							Globalvar.longueur_mot_user2=longueur_mot2;
							boolean verif_gagnant2 = user2_gagnant(Globalvar.longueur_mot_user1,Globalvar.longueur_mot_user2);
							if (verif_gagnant2 == true) {
								JLabel gagnant2 = new JLabel("Vous remportez la manche et gagnez "+Globalvar.longueur_mot_user2+" points.");
								panel_instruction_player2.add(gagnant2);
								panel_instruction_player2.add(passage_panel_chiffre_player2);
								panel_instruction_player2.revalidate();
								panel_instruction_player2.repaint();
								passage_panel_chiffre_player2.addActionListener(new ActionListener() {
									public void actionPerformed (ActionEvent e) {
										table_jeu_player2.getContentPane().remove(panel_instruction_player2);
										table_jeu_player2.getContentPane().add(panel_chiffre_player2);
										panel_chiffre_player2.revalidate();
										panel_chiffre_player2.repaint();
									}
								});
							} else {
								JLabel perdant2 = new JLabel("Vous perdez la manche et ne remportez pas de points.");
								panel_instruction_player2.add(perdant2);
								panel_instruction_player2.add(passage_panel_chiffre_player2);
								panel_instruction_player2.revalidate();
								panel_instruction_player2.repaint();
								passage_panel_chiffre_player2.addActionListener(new ActionListener() {
									public void actionPerformed (ActionEvent e) {
										table_jeu_player2.getContentPane().remove(panel_instruction_player2);
										table_jeu_player2.getContentPane().add(panel_chiffre_player2);
										panel_chiffre_player2.revalidate();
										panel_chiffre_player2.repaint();
									}
								});
							}
						}
					});
				}	
			}
		});*/
		valider_mot_user2.addActionListener (new ActionListener(){
			public void actionPerformed (ActionEvent e) {
				String reponse_user2 = champ_saisie_mot_user2.getText();
				int longueur_mot2 = reponse_user2.length();
				Globalvar.longueur_mot_user2=longueur_mot2;
				boolean verification_user2 = verification_mot(reponse_user2) ;
				if ((verification_user2==true)&&(Globalvar.longueur_mot_user1<Globalvar.longueur_mot_user2)) {
					panel_instruction_player2.add(mot_valide2);
					JLabel point_gagne2 = new JLabel("Vous remportez la manche et gagnez "+Globalvar.longueur_mot_user2+" points.");
					panel_instruction_player2.add(point_gagne2);
				} else { 
					panel_instruction_player2.add(mot_invalide2);
				}
				panel_instruction_player2.add(passage_panel_chiffre_player2);
				panel_instruction_player2.revalidate();
				panel_instruction_player2.repaint();
				passage_panel_chiffre_player2.addActionListener(new ActionListener() {
					public void actionPerformed (ActionEvent e) {
						table_jeu_player2.getContentPane().remove(panel_instruction_player2);
						table_jeu_player2.getContentPane().add(panel_chiffre_player2);
						panel_chiffre_player2.revalidate();
						panel_chiffre_player2.repaint();
					}
				});
			}
		});
				
				
				/*panel_instruction_player2.add(passage_panel_chiffre_player2);
				panel_instruction_player2.revalidate();
				panel_instruction_player2.repaint();
				passage_panel_chiffre_player2.addActionListener(new ActionListener() {
					public void actionPerformed (ActionEvent e) {
						table_jeu_player2.getContentPane().remove(panel_instruction_player2);
						table_jeu_player2.getContentPane().add(panel_chiffre_player2);
						panel_chiffre_player2.revalidate();
						panel_chiffre_player2.repaint();
							}
						});
					}
				});*/
		
		//explications_mode_lettre.setLineWrap(true);
		//JTextField enter_nb_voyelle_player2 = new JTextField(3);
		//JButton valider_nb_voyelle_player2 = new JButton("Entrer");
		//valider_nb_voyelle_player2.setBackground(Color.lightGray);
		//valider_nb_voyelle_player2.setSize(10,2);
		//valider_nb_voyelle_player2.addActionListener(new ActionListener(){
			//public void actionPerformed (ActionEvent e) {
				//String chaine_nb_voyelle_player2 = enter_nb_voyelle_player2.getText();
				//int nombre2 = Integer.parseInt(chaine_nb_voyelle_player2);
				//System.out.println(nombre2);
				
				
				/*char [] tirage_lettres = new char [10] ;
				tirage_lettres = generation_aleatoire_lettre(nombre);//génération aléatoire des lettres tableau char
				String tirage_lettres_str = String.valueOf(tirage_lettres);//génération de lettres en string
				System.out.print(tirage_lettres_str);*/
				//String tirage_lettres_player2 = lettres_pr_composer;
				
				//indication3.setFont(new Font("Serif",15));
				
				
			//}
		//});
		
		//panel_instruction_player2.add(indication_voyelle_player2);
		//panel_instruction_player2.add(enter_nb_voyelle_player2);
		//panel_instruction_player2.add(valider_nb_voyelle_player2);		
		
		//passage au panel chiffre avec les test gagnant
	
		
		/*boolean verif_gagnant2 = user2_gagnant(Globalvar.longueur_mot_user1,Globalvar.longueur_mot_user2);
		if (verif_gagnant2 == true) {
			JLabel gagnant2 = new JLabel("Vous remportez la manche et gagnez "+Globalvar.longueur_mot_user2+" points.");
			panel_instruction_player2.add(gagnant2);
			panel_instruction_player2.add(passage_panel_chiffre_player2);
			panel_instruction_player2.revalidate();
			panel_instruction_player2.repaint();
			passage_panel_chiffre_player2.addActionListener(new ActionListener() {
				public void actionPerformed (ActionEvent e) {
					table_jeu_player2.getContentPane().remove(panel_instruction_player2);
					table_jeu_player2.getContentPane().add(panel_chiffre_player2);
					panel_chiffre_player2.revalidate();
					panel_chiffre_player2.repaint();
				}
			});
		} else {
			JLabel perdant2 = new JLabel("Vous perdez la manchee et ne remportez pas de points.");
			panel_instruction_player2.add(perdant2);
			panel_instruction_player2.add(passage_panel_chiffre_player2);
			panel_instruction_player2.revalidate();
			panel_instruction_player2.repaint();
			passage_panel_chiffre_player2.addActionListener(new ActionListener() {
				public void actionPerformed (ActionEvent e) {
					table_jeu_player2.getContentPane().remove(panel_instruction_player2);
					table_jeu_player2.getContentPane().add(panel_chiffre_player2);
					panel_chiffre_player2.revalidate();
					panel_chiffre_player2.repaint();
				}
			});
		}*/
	
		//Action du bouton de démarrage du jeu
		okstart.addActionListener(new ActionListener() {
			public void actionPerformed (ActionEvent e) {
				String chaine = enter_nb_partie.getText();
				int n = Integer.parseInt(chaine);
				System.out.println(n);
				table_jeu.getContentPane().remove(panelw);
				table_jeu.getContentPane().remove(paneli);
				table_jeu.getContentPane().add(panel_instruction);
				//table_jeu_player2.setVisible(true);
				//table_jeu_player2.getContentPane().add(panel_instruction_player2);	
				panel_instruction.revalidate();
				panel_instruction.repaint();
				//panel_instruction_player2.revalidate();
				//panel_instruction_player2.repaint();
				
				}
			});
		
		//Affichage de la fenêtre principale
		table_jeu.setVisible(true);
	}
}

