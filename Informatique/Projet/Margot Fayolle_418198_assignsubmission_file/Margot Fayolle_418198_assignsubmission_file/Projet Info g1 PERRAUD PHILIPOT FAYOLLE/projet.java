import java.io.File;
import java.util.Scanner;
import java.io.FileWriter;


public class projet {
	public static void main (String[] args) throws Exception {
		FileWriter fw = lilou.ecrivain(); // permet d'écrire dans le doc doctikz.txt 
		lilou.videur(fw); //vide le document 
		lilou.textedepart(fw); //écrit les paramètres tikz
		int compteur = 0; //compteur des carrés => moyen de reperer sa position sur le logigramme
		int carre_deb = 0;
		int compt=0;//prend la valeur du compteur au losange "Si" pour positionner le "sinon" sur la droite
		int compto=0; /*prend la valeur du compteur au losange "sinon" qui correspondra au prochain carré/losange pas sur 
		la droite pour relier la derniere instruction du sinon au procahain par une fleche*/
		int comptcasselon=-1, i=0,n=0; //compteur des cas du selon; compteur pour boucle quelconque; compteur du maximum de cas selon
		int []tabcolonnesselon= new int[10]; //tableau qui stocke les cas du selon
		boolean fin_boucle = false;//utile pour si 
		boolean retour_tantque = false; // utile pour tant que
		boolean yasinon=false; //utile pour la fleche finale du sinon
    	File doc = new File ("algorithme test.txt");
    	Scanner recherche = new Scanner(doc); //scanne l'algo de départ 
   			while (recherche.hasNextLine()) {
				String ligne = recherche.nextLine(); 
				ligne = ligne.toLowerCase();
							
				if (ligne.contains("ecrire")) { // pour dessiner carré tikz d'affichage + flèche
					ju.conditionEcrire(ligne, compteur, fw);
					fin_boucle = margot.fin_de_boucle( ligne, compteur, fin_boucle, retour_tantque, carre_deb, fw);
					retour_tantque = false;
					compteur += 1;
				}

				else if (ligne.contains("lire")){ //pour dessiner carré tikz lecture + flèche
					ju.conditionLire(ligne, compteur, fw);
					fin_boucle = margot.fin_de_boucle( ligne, compteur, fin_boucle, retour_tantque, carre_deb, fw);
					retour_tantque = false;
					compteur += 1;
				}

				else if ((ligne.contains("si ")) && (ligne.contains("alors"))) { //losange tikz si
					carre_deb = margot.condition(ligne, compteur,fw);
					fin_boucle = margot.fin_de_boucle( ligne, compteur, fin_boucle, retour_tantque, carre_deb, fw);
					retour_tantque = false;
					compt=compteur;
					compteur += 1;
				}
				else if (ligne.contains("sinon")){ //losange TikZ "sinon"
					
					carre_deb=ju.sinon(ligne, compt, compteur, recherche,fw);
						compto=compteur;//position pour relier la derniere fleche
						ligne = recherche.nextLine(); //scanne ligne apres la ligne "sinon"
						
						while (!ligne.contains ("Finsi")){ //tant qu'on est dans les instruction du sinon on continue à aligner à droite
							ju.surlecote(ligne,compteur, recherche); 
							String dslaligne= ju.surlecote(ligne,compteur, recherche);//scanne les ligne et récupère le texte qu'on veut 
							fw.write("\n"+"\\node[carre, below=of " + (compt) + "b] (" + (compt+1) + "b) {"+dslaligne+"}; ");
							fw.write ("\n"+"\\draw[->] (" + (compt) + "b.south) to (" + (compt+1) +"b.north) ;");
							compt+=1;
							ligne = recherche.nextLine();
							
						} 
						yasinon=true;	
					}

				else if (ligne.contains("finsi")){
					fin_boucle = true; // servira à dessiner la fleche une fois que le carré suivant sera dessiné
				}

				else if ((ligne.contains("tant que"))|| (ligne.contains("tantque")) && (ligne.contains("faire"))){ 
					// losange tikz "tantque"+ flèche avec angle et sans flèche normale (doit pas y en avoir )
					carre_deb =ju.tantque(ligne,ligne, compteur, fw);
					fin_boucle = margot.fin_de_boucle( ligne, compteur, fin_boucle, retour_tantque, carre_deb, fw);
					retour_tantque = false;
					compteur+=1;
				}
				else if ((ligne.contains("fintantque"))||(ligne.contains("fin tantque"))){//comme le finsi
					fin_boucle = true;
					retour_tantque = true;
				}
				
				else if ((ligne.contains("fin selon"))||(ligne.contains("finselon"))){
					// carré tikz "fin selon" + flèche depuis chaque cas selon
					compteur= lilou.finselon(ligne, tabcolonnesselon[0], fw, compteur);
					for (i=0; i<n; i++){
						fw.write ("\n"+"\\draw[->] (" + tabcolonnesselon[i] + ".south) to (" + (compteur) + ".north) ;");
						retour_tantque= false;
					}
					compteur+=1;
					}
					
				else if (ligne.contains("selon")){ //losange tikz "selon"
					compteur=lilou.selon(ligne, compteur, fw);
					fin_boucle = margot.fin_de_boucle( ligne, compteur, fin_boucle, retour_tantque, carre_deb,fw);
					retour_tantque = false;
					compteur += 1;
					
				}
				 else if (ligne.contains ("=")){ //carré tikz affectation
					lilou.affectation(ligne, compteur, fw);
					fin_boucle = margot.fin_de_boucle( ligne, compteur, fin_boucle, retour_tantque, carre_deb,fw);
					retour_tantque = false;
					compteur += 1;
				}
				
				 else if (ligne.contains(":")){ //cas du selon en dessous losange selon et relié à selon par flèche
					 lilou.casselon (comptcasselon, ligne, compteur, fw);
					tabcolonnesselon[n]=comptcasselon;n+=1;
					retour_tantque= false;
					comptcasselon-=100;
				}
				
				else if (((ligne.contains("fin")))&&(!ligne.contains("si"))){ //cercle tikz de fin
					compteur = margot.cercle(compteur, fw);
					fin_boucle = margot.fin_de_boucle( ligne, compteur, fin_boucle, retour_tantque, carre_deb,fw);
					retour_tantque = false;
				}	
			 }
		recherche.close();
		if (yasinon==true){ //renvoyer cette flèche que si il y avait un sinon dans l'algo
			fw.write ("\n"+"\\draw[->] (" + (compt) + "b.south) to (" + (compto) +".north) ;"); 
			/*flèche reliant le dernier carré en dessous du sinon a l'instruction suivante alignée au milieu qui ne pouvait pas 
			 * être integrée au sinon car au moment ou le sinon est appelé, le carré suivant n'existe pas encore*/
		}
		lilou.end(fw);
		}	
	 }


