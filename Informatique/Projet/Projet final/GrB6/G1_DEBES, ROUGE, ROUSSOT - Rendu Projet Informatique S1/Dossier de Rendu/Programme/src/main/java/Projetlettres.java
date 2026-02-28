import java.util.*;
import java.io.*;
public class Projetlettres {
	
		// Fonction qui vérifie si un mot existe dans le dictionnaire
	public static boolean verification (String mot){
		 // Chemin vers le fichier contenant tous les mots français (un mot par ligne)
        String cheminFichier = "dictionnaire.txt";

        // Chargement des mots depuis le fichier dans un HashSet
        HashSet<String> dictionnaire = chargerDictionnaire(cheminFichier);

        // Vérification si le mot existe dans le dictionnaire
       return dictionnaire.contains(mot.toLowerCase());
       
	}

		// Méthode pour charger les mots depuis un fichier dans un HashSet
		public static HashSet<String> chargerDictionnaire(String cheminFichier) {
		HashSet<String> dictionnaire = new HashSet<>();
        
		try (BufferedReader reader = new BufferedReader(new FileReader(cheminFichier))) {
			String ligne;
            
			// Lecture du fichier ligne par ligne
			while ((ligne = reader.readLine()) != null) {
               // Ajouter chaque mot dans le HashSet (en le transformant en minuscule pour éviter la casse)
               dictionnaire.add(ligne.toLowerCase());
				}
			} catch (IOException e) {
				e.printStackTrace();
				System.out.println("Erreur lors de la lecture du fichier.");
			}

			return dictionnaire;
		}
		
		// Procédure pour afficher si le mot existe ou non
		public static void affichage (boolean dico){
			if (dico==true){
				System.out.println("Ce mot existe !");
			}else{
				System.out.println("Ce mot n'existe pas...");
			}
		}
		
		
	//Procédure pour donner la solution optimale
	public static String optimale(String lettresTirees){
        String cheminFichier = "dictionnaire.txt";
        
        HashSet<String> dictionnaire = chargerDictionnaire(cheminFichier);
        String longest = "";
        
        for (String word : dictionnaire) {
            if (canFormWord(word, lettresTirees) && word.length() > longest.length()) {
                longest = word;
            }
        }
        return longest;
    }
    
    //Fonction pour vérifier si chaque mot du dico peut être formé avec lettresTirees
    public static boolean canFormWord(String word, String lettresTirees) {
        for (char c : word.toCharArray()) {
            if (lettresTirees.indexOf(c) == -1) return false;  								// Vérifie si la lettre existe dans la chaîne
            lettresTirees = lettresTirees.replaceFirst(String.valueOf(c), ""); 			 // Supprime la lettre utilisée
        }
        return true;
    }
    
    public static String tirage_lettres (ArrayList<Character> voyelles ,ArrayList<Character> consonnes){
		List<Character> lettresTirees = new ArrayList<>();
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
}



       

       


