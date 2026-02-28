
public class Devin {
//public class Devin.java {

	//cette fonction permer à l'utilisateur de jouer et permet de retourner le nombre de fois qu'il a fallut à l'utilisateur pour trouver le nombre
	public static int jouer(int nombre_ordi) {
		
		int coup,tentative;
		coup=1;
		System.out.println("donnez votre tentative n°"+coup);
		tentative=Lire.i();
			while(tentative!=nombre_ordi) {
				if(tentative<nombre_ordi)
					System.out.println("donnez une valeur plus grande");
				else
					System.out.println("donnez une valeur plus petite");
				
				coup++;
				System.out.println("donnez votre tentative n°"+coup);
				tentative=Lire.i();
			}
			
			System.out.println("Bravo vous l'avez trouvé en "+coup+ " fois");
		return(coup);
		
	}
	
	// cette fonction permet au joueur de jouer une manche 
	public static int manche_user_ordi() {
		int nb_correct=0;
		int nombre_ordi,score=0;
		while (nb_correct<10) {
		nombre_ordi=(int)(Math.random()*100);
		System.out.println(nombre_ordi);
		
			score+=jouer(nombre_ordi);	
			nb_correct++;
		}
		return(score);
	}
	

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		System.out.println("==========================");
		System.out.println("Bienvenu au jeu du Devin");
		System.out.println("==========================\n \n");
		System.out.println("donnez le nombre de manche :");
		int nb_manche=Lire.i();
		while (nb_manche%2!=0) {
			System.out.println("donnez le nombre de manche paire:");
			nb_manche=Lire.i();	
			
		}
		int score_user=0,score_bot=0;
		int manche=1;
		while (manche<=nb_manche) {
		
		score_bot+=manche_ordi_user();
		System.out.println("votre score est de: "+score_bot);
		
		score_user+=manche_user_ordi();
		System.out.println("votre score est de: "+score_user);
		manche++;
		
		}
		
		if(score_bot>score_user) 
			System.out.println("Le AI a gagné par un score de"+score_bot+" à "+ score_user+ ", vous êtes nuls!");
			
		else if(score_bot<score_user) 
			System.out.println("Vous avez gagné par un score de"+score_user+" à "+ score_bot+ ", félicitations!");
		
		else 
				System.out.println("Match nul! score :" +score_bot+ " partout");
		
		
	}

	public static int manche_ordi_user() {
		// TODO Auto-generated method stub
		int nb_correct=0;
		int nombre_user,score=0;
		while (nb_correct<10) {
		System.out.println("Donnez une valeur à deviner");	
		nombre_user=Lire.i();
		System.out.println(nombre_user);
		
			score+=jouer2(nombre_user);	
			nb_correct++;
		}
		return(score);

	}

	public static int jouer2(int nombre_user) {
		// TODO Auto-generated method stub
		int coup,tentative;
		coup=1;
		
		int min=0,max=100;
		tentative=50;
		System.out.println("IA votre tentative n°"+coup+" est "+ tentative);
			while(tentative!=nombre_user) {
				if(tentative<nombre_user) {
					System.out.println("donnez une valeur plus grande");
					min=tentative+1;
					
				}
				else {
					System.out.println("donnez une valeur plus petite");
					max=tentative-1;
				}
				 tentative = min + (int)(Math.random() * ((max - min) + 1));
				coup++;
				System.out.println("IA votre tentative n°"+coup+" est "+ tentative);
			}
			
			System.out.println("Bravo vous l'avez trouvé en "+coup+ " fois");
		return(coup);
	}

}
