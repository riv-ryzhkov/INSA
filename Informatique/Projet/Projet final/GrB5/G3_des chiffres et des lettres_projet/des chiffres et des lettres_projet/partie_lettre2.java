import java.util.Random ;
import java.io.*;
import java.util.Scanner;
	
public class partie_lettre2 {
		
		public static char[] generation_aleatoire_lettre (char[] lettres) {          // fonction qui génère aléatoirement un nombre de voyelles choisi par l'utilisateur gagnant et le nombre de consonne associé à partir de 2 tableaux
		
			int nb_voyelle, nb_consonne, i, nombrealéatoire1, j, nombrealéatoire2, h ; 
			System.out.println("Entrez le nombre entre 0 et 10 correspondant au nombre de voyelles avec lequel vous souhaitez jouer.") ; 
		
			nb_voyelle = Lire.i() ; 
			nb_consonne = 10 - nb_voyelle ; 
		
			char [] tab_voy = {'a' , 'e' , 'i' , 'o' , 'u' , 'y'} ;
		
			// boucle pouyr générer aléatoirement les voyelles
			for (i=0; i<nb_voyelle; i++) {
				nombrealéatoire1 = new Random().nextInt(6) ; 
				lettres[i] = tab_voy[nombrealéatoire1] ;
			}
		
			char [] tab_consonne = {'b' , 'c' , 'd' , 'f' , 'g' , 'h' , 'j' , 'k' , 'l' , 'm' , 'n' , 'p' , 'q' , 'r' , 's' , 't' , 'v' , 'w' , 'x' , 'z' } ;
		
			// boucle pour générer aléatoirement les consonnes
			for (j=0; j<nb_consonne; j++) {
				nombrealéatoire2 = new Random().nextInt(20) ;
				lettres[nb_voyelle+j] = tab_consonne[nombrealéatoire2] ;
			}
		
		
			// affichage du tableau qui contient les 10 lettres tirées aléatoirement
			for (h=0; h<10; h++) {
				System.out.print("/ " + lettres[h] + " /") ;
			}
		return lettres ;
		}

		public static boolean verification_mot (String reponse_utilisateur) {           // fonction qui vérifie si les mots trouvés par les utilisateurs existe à partir d'un fichier de texte
	
			boolean verification = false ;
			try
				{
					// Le fichier d'entrée qui doit être lu
					File file = new File("/Users/elea/dictionnaire-2.txt");    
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
		
	public static void main(String[] args) { // algorithme principal du mode lettres
		System.out.println("Nous sommes maintenant en mode lettres. Le but de ce mode est de former le long le plus long possible à partir de 10 lettres tirées aléatoirement. Chaque lettre devra être utilisée qu'une seule fois. L'utilisateur en tête actuellement doit décidé combien de voyelles souhait-il posséder pour la partie. Le premier a avoir trouvé le mot qu'il estime le plus long arrête le temps de recherche et donne sa réponse en premier. L'utilisateur qui rempiorte la partie est celui qui a le nom le plus long qui existe avec les lettres proposées.") ;
		char [] tirage_lettres = new char [10] ;
		tirage_lettres = generation_aleatoire_lettre(tirage_lettres) ;
		
		System.out.println("Veuillez rentrer chacun votre tour votre mot trouvé pour qu'on puisse le vérifier.") ;
		String reponse_utilisateur1 = Lire.S() ;
		String reponse_utilisateur2 = Lire.S() ;
		boolean verification1 = verification_mot(reponse_utilisateur1) ;
		boolean verification2 = verification_mot(reponse_utilisateur2) ;
		
		// boucle qui affiche si les mots trouvés existent à partir de l'utilisation de la fonction verification_mot juste haut-dessus
		if (verification1==true) {
			System.out.println("L'utilisteur 1 a proposé un mot valide, sa réponse est donc acceptée. ") ;
		} else { 
			System.out.println("L'utilisteur 1 a proposé un mot invalide, sa réponse n'est donc pas acceptée.") ;
		} 
		
		if (verification2==true) {
			System.out.println("L'utilisteur 2 a proposé un mot valide, sa réponse est donc acceptée. ") ;
		} else { 
			System.out.println("L'utilisteur 2 a proposé un mot invalide, sa réponse n'est donc pas accpectée. ") ;
		} 
		
		// calcul de la longueur du mot pour savoir qui remporte la manche et pour le décompte des points
		int longueur_mot1 = reponse_utilisateur1.length() ;
		int longueur_mot2 = reponse_utilisateur2.length() ;
		if ((longueur_mot1>longueur_mot2) && (verification1==true)) {
			System.out.println("L'utilisateur 1 remporte la manche pour avoir trouvé un mot de "+ longueur_mot1 + " lettres.") ;
		} else if ((longueur_mot2>longueur_mot1) && (verification2==true)) {
			System.out.println("L'utilisateur 2 remporte la manche pour avoir trouvé un mot de "+ longueur_mot2 + " lettres.") ;
		} else if (longueur_mot2==longueur_mot1) {
			System.out.println("Les deux utilisateurs finissent exequo sur cette manche et gagne le même nombre de points.") ;
		}
	}
}
