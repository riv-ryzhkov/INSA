package app;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.Random;
import java.util.ArrayList;
import java.util.List;
import java.util.HashMap;
import java.util.Map;

public class Lettres {
	
	char tab_flashcard[] = new char[10];
	String mot_le_plus_long;
			
	Lettres() {
		Random rand = new Random();
        char[] voyelles = {'A', 'E', 'I', 'O', 'U', 'Y'};
        char[] consonnes = {'B', 'C', 'D', 'F', 'G', 'H', 'J', 'K', 'L', 'M', 'N', 'P', 'Q', 'R', 'S', 'T', 'V', 'W', 'X', 'Z'};

        // Placer au moins quatre voyelles au début du tableau
        for (int i = 0; i < 4; i++) {
        	tab_flashcard[i] = voyelles[rand.nextInt(voyelles.length)];
        }

        // Remplir le reste du tableau
        for (int i = 4; i < tab_flashcard.length; i++) {
            tab_flashcard[i] = consonnes[rand.nextInt(consonnes.length)];;
        }
        
        
        try {
			mot_le_plus_long = chercherMotLePlusLong();
		} catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}
	
	//Les méthodes
	
	public static boolean estVoyelle(char c) {
        return "AEIOUY".indexOf(c) != -1;
    }
	
	public static boolean estUnMot(String mot) throws IOException {
		boolean res = false;
		
		BufferedReader in = new BufferedReader(new FileReader("dico.txt"));
        String ligne;
        
        while ((ligne = in.readLine()) != null && res != true) {
            // Si la clé correspond à j1 ou/et j2 => on met à jour les meilleurs scores
            if (ligne.equals(mot)) {
                res = true;
            }
        }
		in.close();
		
		return res;
	}
	
	public boolean tousCaracteresDansFlashcards(String mot) {
		 mot = mot.toUpperCase();
		    
		    // Compter les occurrences de chaque lettre dans tab_flashcard
		    Map<Character, Integer> flashcardCounts = new HashMap<>();
		    for (char flashcard : tab_flashcard) {
		        flashcardCounts.put(flashcard, flashcardCounts.getOrDefault(flashcard, 0) + 1);
		    }

		    // Compter les occurrences de chaque lettre dans mot et vérifier les disponibilités
		    for (char c : mot.toCharArray()) {
		        int countInMot = flashcardCounts.getOrDefault(c, 0);
		        if (countInMot == 0) {
		            return false; 
		        }
		        flashcardCounts.put(c, countInMot - 1); 
		    }

		    return true;
    }
	
	private String chercherMotLePlusLong() throws IOException {
        List<String> motsValides = new ArrayList<>();

        // Charger tous les mots du fichier dictionnaire
        BufferedReader reader = new BufferedReader(new FileReader("dico.txt"));
        String mot;
        while ((mot = reader.readLine()) != null) {
            mot = mot.trim().toLowerCase(); 
            if (peutFormerMot(mot)) {
                motsValides.add(mot);
            }
        }
        reader.close();

        // Trouver le mot le plus long dans la liste
        String motLePlusLong = "";
        for (String motValide : motsValides) {
            if (motValide.length() > motLePlusLong.length()) {
                motLePlusLong = motValide;
            }
        }

        return motLePlusLong; // Retourne le mot le plus long trouvé
    }

    // Fonction pour vérifier si un mot peut être formé avec les caractères du tableau
    private boolean peutFormerMot(String mot) {
        List<Character> flashcardList = new ArrayList<>();
        for (char c : tab_flashcard) {
            flashcardList.add(Character.toLowerCase(c)); 
        }

        for (char c : mot.toCharArray()) {
            if (!flashcardList.remove((Character) c)) {
                return false; 
            }
        }
        return true;
    }
	

}
