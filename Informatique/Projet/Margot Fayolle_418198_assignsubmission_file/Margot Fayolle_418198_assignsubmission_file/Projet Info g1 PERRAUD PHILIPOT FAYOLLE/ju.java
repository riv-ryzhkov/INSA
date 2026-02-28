import java.io.FileWriter;
import java.util.Scanner;

public class ju {
	 //renvoit les carrés avec le contenu des "ecrire()"
	 public static void conditionEcrire(String ligne, int compteur, FileWriter fw)throws Exception {
        String entreparentheses = enleverecrire(ligne);
        fw.write("\n"+"\\node[carre] (" + compteur + ")");
        margot.premier_carré(compteur,fw);
         fw.write(" {" + entreparentheses + "};");
         fw.flush();
    }

	//renvoit les carrés avec le contenu des "Lire()"
    public static void conditionLire(String ligne, int compteur, FileWriter fw)throws Exception {
		String dsparentheses = enleverecrire(ligne);
        fw.write("\n"+"\\node[carre] (" + compteur + ")");
        margot.premier_carré(compteur, fw);
        fw.write("{" + dsparentheses + "};");
        fw.flush();
    }
     
    //supprime les parenthèses et les "ecrire" et "lire" ne laissant que le contenu devant etre ecrit ou lu dans la ligne
    public static String enleverecrire (String ligne){
		String[] tab = new String [] {"ecrire", "lire", "(", ")"};
		int i;
		String enlever;
		for (i=0; i<4; i++){
			enlever = tab[i];
			ligne = ligne.replace(enlever, "");
		}
        
        return ligne;
    }
    
	//renvoit les losanges tant que et la condition allant avec ecrite dedans
	public static int tantque (String ligne, String newligne, int compteur, FileWriter fw)throws Exception {
		fw.write("\n"+"\\node[losange] (" + compteur + ") " );
		margot.premier_carré(compteur, fw);
		newligne=ju.supinf(ligne);
		fw.write("{" + enleverecrire(newligne) +"};") ;
		fw.flush();
		return (compteur);
		
	}
	//remplace les > et < par leur équivalent en code TikZ pour éviter les erreurs sur le logigramme
	public static String supinf (String ligne){
		if ((ligne.contains(">"))||(ligne.contains("<"))) {
			ligne=ligne.replaceAll("([<>])", "\\$$1\\$");
		}
		
		return ligne;
	}
	//créé et renvoit le losange sinon et le positionne a droite du losange si, et cree la fleche qui relie le si au sinon
	public static int sinon (String ligne, int compt, int compteur, Scanner recherche,FileWriter fw)throws Exception {
		fw.write("\n"+"\\node[losange, right=of "+ (compt) +"] (" + (compt) +"b) " );
		fw.write("{Sinon};") ;
		fw.write ("\n"+"\\draw[->] (" + (compt) + ".east) to (" + (compt) +"b.west) ;");
	 return (compteur);
	}
	 
	//permet de récuperer les instructions entre le sinon et le finsi de l'algo et les renvoie dans la ligne pour pouvoir l'aligner sous le sinon ds le main
	public static String surlecote (String ligne, int compteur, Scanner recherche){
		String dslaligne ="";
		
			  dslaligne=ligne;
			if (ligne.contains("ecrire")) {
					String entreparentheses = enleverecrire(ligne);
					dslaligne=entreparentheses;
					
				}
			else if (ligne.contains("lire")){
					String dsparentheses = enleverecrire(ligne);
					dslaligne=  dsparentheses ;
				}
			else if (ligne.contains ("=")){
					String dessin;
					int Long = ligne.length();
					dessin = ligne.substring(0,Long);
					dslaligne=dessin;
				
			}
			
		
			
		return (dslaligne);
	} 

}

