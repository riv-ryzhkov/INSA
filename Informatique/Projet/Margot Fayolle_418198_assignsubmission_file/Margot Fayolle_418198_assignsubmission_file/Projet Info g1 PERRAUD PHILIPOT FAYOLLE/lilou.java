import java.io.File; 
import java.util.Scanner;

import java.io.FileWriter; 

public class lilou {
	
	//renvoit les carrés d'affectation
	public static int affectation(String ligne, int compteur, FileWriter fw ) throws Exception{
		//compteur est le numéro du carré tikz dessiné
		int Long = ligne.length();
		String dessin=lilou.copiecolle(ligne, Long); 
		fw.write ("\n"+"\\node[carre]("+compteur+")");
		margot.premier_carré(compteur, fw); 
		fw.write("{"+dessin+"};");  
		fw.flush();
	return (compteur);
	}		
	
	/* scanne le doc init.txt et le copie-colle sans prendre en compte 
	 * les anotations sur le "manuel" tikz déclaré par "**".*/
	public static void textedepart (FileWriter fw ) throws Exception  {
		File doc = new File ("init.txt"); 
		//doc texte qui contient les paramètres tikz
    	Scanner recherche = new Scanner(doc);
    	
    	while (recherche.hasNextLine()) {
			String ligne = recherche.nextLine();
			String infos;
			
			if (ligne.contains ("**")== false){ 
				int longueur = ligne.length(); 
				infos = ligne.substring(0,longueur);
				fw.write("\n"+infos);
				fw.flush();
			}
		}
		recherche.close();	
	}
	
	// écrit dans le fichier codetikz.txt
	public static FileWriter ecrivain()throws Exception{
		File f= new File("codetikz.txt"); 
		FileWriter fw = new FileWriter(f);
		return (fw);
		}
	
	/*écrit les derniers mots tikz	 permettant de prendre en compte le 
	 * programme dans overleaf*/
	public static void end(FileWriter fw)throws Exception{
		fw.write("\n"+"\\end{tikzpicture}");
		fw.write("\n"+"\\end{document}");
		fw.close();
	}
	
	// renvoit le losange selon"qc"
	public static int selon (String ligne, int compteur, FileWriter fw)throws Exception { 
		fw.write("\n"+"\\node[losange] ("+(compteur)+")");
		margot.premier_carré(compteur, fw);
		int Long = ligne.length();
		String dessin= lilou.copiecolle(ligne, Long);
		fw.write(" {"+dessin+ "};");
		fw.flush();
		return(compteur);
	}
	
	/*renvoit le premier carré cas du selon(numéro comptcasselon (numéro
	 *  négatif)) aligné en dessous du selon (non décalé sur la gauche) */
	public static int casselonpremier (String ligne, int compteur, FileWriter fw, int comptcasselon) throws Exception {
		//compteur= numéro du losange+1, comptcasselon=-1 (car premier)
		ligne= ju.supinf(ligne);
		int Long = ligne.length();
		String dessin=lilou.copiecolle((ligne), (Long));
		fw.write("\n"+"\\node[carre]("+(comptcasselon)+") [ below = of "+(compteur-1)+"]  {"+dessin+"};");
		fw.flush();
		return (comptcasselon); 
	} /*plus simple de faire la décrémentation de 100 dans le main plutôt
 qu'en retour, car nécessitait de repriser +100 souvent dans les écritures*/
	
	
//renvoit un autre carré cas selon décalé sur la droite du carré d'avant 
	public static int casselonautre (String ligne, int compteur, FileWriter fw, int comptcasselon) throws Exception {
		ligne= ju.supinf(ligne);
		int Long = ligne.length();
		String dessin=lilou.copiecolle((ligne), (Long)); 
		fw.write("\n"+"\\node[carre, right=of "+ (comptcasselon+100) +"] (" + (comptcasselon) +"){ " +dessin+"};");
		/*comme il y a une décrémentation de -100 entre chaque
		 *cas selon, le "+100" permet de retrouver le carré selon d'avant*/
		fw.flush();
		return (comptcasselon);
	}
	
	//détermine si c'est le premier cas du selon ou non
	public static void casselon(int comptcasselon, String ligne, int compteur, FileWriter fw)throws Exception{
		if (comptcasselon==-1){ //si c'est le premier cas selon
							comptcasselon=lilou.casselonpremier(ligne, compteur, fw, comptcasselon);
		//dessine le premier carré selon (numéro comptcasselon) en dessous du losange selon ( numéro compteur)
						}
						else{
							comptcasselon=lilou.casselonautre(ligne, compteur, fw, comptcasselon);
		//dessine un carré selon (numéro comptcasselon) à droite du carré selon précédent (numéro comptcasselon+100)
						}
					fw.write ("\n"+"\\draw[->] (" + (compteur-1) + ".south) to (" + (comptcasselon) + ".north) ;");
		// losange selon --> carré "selon" tout juste tracé
					fw.flush();
		}
	
	//dessine le carré "finselon" (rouge sur overleaf car c'est un carré)
	public static int finselon(String ligne, int comptcasselon, FileWriter fw, int compteur) throws Exception{
		int Long = ligne.length();		
		String dessin=lilou.copiecolle(ligne, Long); 
		fw.write ("\n"+"\\node[carre]("+compteur+")[below= of "+comptcasselon+"]"); 
		/*dessine un carré "fin selon" en dessous du premier carré 
		 *cas selon (stocké en première valeur du tableau tabcolonnesselon)
		***margot.premier_carré(comptcasselon, fw) ne peut pas être 
		utilisé ici car il aurait fallu que le compteur ne soit pas un 
		comptcasselon*/
		fw.write("{"+dessin+"};");
		fw.flush();
	return (compteur);
	/*renvoit le compteur, car de nouveau intégré dans les carrés alignés 
	 * (≃ tronc)*/
	}
	
	//copie la ligne scannée de l'algorithme sur la longueur Long entrée en paramètre	
	public static String copiecolle(String ligne, int Long){
		String dessin;
		dessin = ligne.substring(0,Long);
		return(dessin);
	}
		
	/*remplace le doc codetikz.txt par ""*/
	public static void videur (FileWriter fw) throws Exception{
		File doc = new File ("codetikz.txt");
		    	Scanner recherche = new Scanner(doc);
    	
    	while (recherche.hasNextLine()) {
			fw.write("");
		recherche.close();
	}	
	
}
}
 

