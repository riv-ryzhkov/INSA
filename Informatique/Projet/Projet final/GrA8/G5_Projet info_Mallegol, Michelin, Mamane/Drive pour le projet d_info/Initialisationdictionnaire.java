import java.io.File;
import java.io.FileNotFoundException;
import java.util.Scanner;
public class Initialisationdictionnaire {
    public static String[] Initialisationdictionnaire() {
    File dictionnaire = new File("dictionnaire.txt"); //crée un fichier a partir du fichier dictionnaire existant
    String[] listedictionnaire = new String[22740]; //crée le tableau qui va acceuillir le dictionnaire
    try (Scanner dico = new Scanner(dictionnaire)) { //essaye de lire le fichier dictionnaire qui a été donné
        for (int i = 0; i < 22740; i++) {
        listedictionnaire[i] = dico.nextLine(); //remplace les valeurs du tableaux avec chaque mots du dictionnaires
        }
        
    }catch (FileNotFoundException e) { //si jamais le programme n'a pas reussit a ouvrir le fiichier dictionnaire
        System.err.println("Le fichier n'a pas été trouvé");
    }
    return listedictionnaire; //retourne le tableau avec tous les mots
}
}
