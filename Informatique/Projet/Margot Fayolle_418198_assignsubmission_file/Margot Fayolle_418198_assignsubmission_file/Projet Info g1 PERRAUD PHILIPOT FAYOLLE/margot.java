import java.io.FileWriter;



public class margot {
	// vérifie si l'instruction qu'on dessine est le prmier du prgm. Si non on doit dire en dessous dql on le dessine
	public static void premier_carré (int compteur, FileWriter fw)throws Exception{
		if (compteur !=0) {
			fw.write ("[below =of "+(compteur-1)+"]");}
			fw.flush();
		}
		
	//dessine la fleche. Sous compteur-1 jusqu'a au dessus de compteur
	public static void fleche (int compteur, FileWriter fw)throws Exception{
		fw.write ("\n"+"\\draw[->] (" + (compteur-1) + ".south) to (" + compteur + ".north) ;");
		fw.flush();
	}
	
	// renvoit le cercle final								
    public static int cercle (int compteur, FileWriter fw) throws Exception{ 
		fw.write("\n"+"\\node[cercle] ("+compteur+") ");
		margot.premier_carré (compteur, fw); 
		fw.write(" {\\textbullet};");
		fw.flush();
		return((compteur));	 
		}

	public static boolean fin_de_boucle (String ligne, int compteur, boolean fin_boucle, boolean retour_tantque, int carre_deb, FileWriter fw)throws Exception { 
		/* détecte lorsqu'on es tsorti d'une boucle lors de l'instruc precedente pour pouvoir dessiner la flèche mais que le nv carré existe */
		
		if (fin_boucle){ //fleche qui saute l'interieur de la boucle (instruc° précédente)
			aux(ligne, compteur, carre_deb, "right",fw);
			fw.write ("\n"+"\\draw [->](" + carre_deb +".east)|-(aux"+ carre_deb +".center)node[pos=1.3,align=center]{non}|-(aux" + compteur + ".center)|- (" + compteur + ".east);");
		}
		if (retour_tantque) { //fleche de retour du tant que utilise les flches auxtq
		fw.write ("\n"+"\\node (auxtq" + carre_deb + ") [ left= 4em of " + carre_deb + "]{};");
		fw.write ("\n"+"\\node (auxtq" + (compteur-1) + ") [left = 4em of " + (compteur-1) + "]{};");
		fw.write ("\n"+"\\draw [->](" + (compteur-1) +".west)|-(auxtq"+ (compteur-1) +".center)node[pos=1.3,align=center]{}|-(auxtq" + carre_deb + ".center)|- (" + carre_deb + ".west);");
		fw.flush();
		}
		if ((!retour_tantque)&& (compteur != 0)) {// il doit pas y avoir de fleche avant de début du prgm //
			margot.fleche(compteur,fw);
		} 
	fin_boucle = false;
	return( fin_boucle); // on remet tout a false pr pvr refaire des boucles
	}

	// dessine le losange du si/finsi
	public static int condition (String la_ligne_de_code, int compteur,FileWriter fw) throws Exception {
		int car_deb = compteur;
		fw.write ("\n"+"\\node[losange] (" + compteur + ") " );
		premier_carré(compteur,fw);
		la_ligne_de_code = ju.supinf(la_ligne_de_code);
		fw.write ("{"+ la_ligne_de_code +"};") ;
		fw.flush();
		return (car_deb);
	}


	 /*car_deb c'est la posit° du carré de départ et car_fin = celui de fin.
	Il faut 2 tournant (=> aux) : 1 au début et un à la fin la procédure dessine les 2 d'1 coup*/
	public static void aux (String line, int car_fin, int carre_deb, String cote, FileWriter fw)throws Exception { 
		fw.write ("\n"+"\\node (aux" + carre_deb + ") [" + cote + "= 4em of " + carre_deb + "]{};");
		fw.write ("\n"+"\\node (aux" + car_fin + ") [" + cote + "= 4em of " + car_fin + "]{};");
		fw.flush();
	}

	}
