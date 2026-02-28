
import java.util.ArrayList;
import java.util.Random;

/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */

/**
 *
 * @author marie
 */
public class Global_data {
    public static String Joueur1 = "";
    public static String Joueur2 = "";
    
    public static boolean start1 = false;
    public static boolean start2 = false;
    public static boolean next1 = true;
    public static boolean next2 = true;
    
    public static String reponseJ1 = "";
    public static String reponseJ2 = "";
    
    public static int tps = 30;
    
    public static String[] modes_jeu = {"Chiffres", "Lettres"};
    public static int tours = 0;
    
    public static void cpt_tours(boolean next1, boolean next2){
        if ((next1 == true)&&(next2 == true)){
            tours = tours+1;
        }
    }
    
    public static int ScoreJ1 = 0;
    public static int ScoreJ2 = 0;
    
    private static int size_lettres = 10;
    private static int size_chiffres = 6;
    public static ArrayList<Character> consonnes = new ArrayList<>(){{
    add('z'); add('r'); add('t'); add('p'); add('q'); add('s');
    add('d'); add('f'); add('g'); add('h'); add('j'); add('k');
    add('l'); add('m'); add('w'); add('x'); add('c'); add('v');
    add('b'); add('n');
    }};
    public static ArrayList<Character> voyelles = new ArrayList<>(){{
    add('a'); add('e'); add('i'); add('o'); add('u'); add('y');
    }};
		
    public static String lettres = "";
    public static String chiffres = "";
    
    // ------ Données Partie lettres ------
    
   public static String tirage_lettres (ArrayList<Character> voyelles ,ArrayList<Character> consonnes){
    	ArrayList<Character> lettresTirees = new ArrayList<>();
    	Random rand = new Random();
   	 
    	for (int i = 0;i<4;i++){
        	char voyelletiree = voyelles.get(rand.nextInt(voyelles.size()));
        	lettresTirees.add(voyelletiree);
    	}
    	for (int i = 0;i<6;i++){
        	char consonnetiree = consonnes.get(rand.nextInt(consonnes.size()));
        	lettresTirees.add(consonnetiree);
    	}
    	String lettres = lettresTirees.toString();
    	return lettres;
	}
    
    

    // ------ Données Partie chiffres ------
    public static int NombreCible = partie_chiffres2.GenererNombreCible();
    public static int [] ListeChiffres = partie_chiffres2.GenererListeChiffres();
    
    public static String tirage_chiffres(String chiffres){
	chiffres = "";
        for (int i=0; i<size_chiffres; i++) {
            chiffres += String.valueOf(ListeChiffres[i])+ "  ";
	}
	chiffres += " ->  " + String.valueOf(NombreCible);
        return chiffres;
    }
    
   public static String solution;
    
}


