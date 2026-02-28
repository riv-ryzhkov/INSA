package app;

import java.io.*;
import java.util.HashMap;
import java.util.Map;

public class Joueur {
	
	String nom;
	int score_courant;
	int best_score;
	boolean new_record;
	
	Joueur() { //Par défaut (constructeur)
		best_score = 0;
		score_courant = 0;
		new_record = false;
	}
	
	public void getBestScore() throws IOException {
		BufferedReader in = new BufferedReader(new FileReader("score.txt"));
        String ligne;
        
        while ((ligne = in.readLine()) != null) {
            // Sépare la clé et la valeur
            String[] parts = ligne.split(" ");
            if (parts.length == 2) {
                String key = parts[0];
                int value = Integer.parseInt(parts[1]);

                // Si la clé correspond à j1 ou/et j2 => on met à jour les meilleurs scores
                if (key.equals(nom)) {
                	best_score = value;
                }
            }
        }
		in.close();
	}
	
	public void saveNewBestScore() throws IOException {
		if (score_courant > best_score) {
            best_score = score_courant;
            new_record = true;//booelean inutile normalement

            // Chargement des scores existants dans une map
            Map<String, Integer> scores = new HashMap<>();
            BufferedReader in = new BufferedReader(new FileReader("score.txt"));
            String ligne;

            while ((ligne = in.readLine()) != null) {
                String[] parts = ligne.split(" ");
                if (parts.length == 2) {
                    String key = parts[0];
                    int value = Integer.parseInt(parts[1]);
                    scores.put(key, value);
                }
            }
            in.close();

            // Mise à jour du score du joueur actuel
            scores.put(nom, best_score); 

            // Écriture des scores mis à jour dans le fichier
            BufferedWriter out = new BufferedWriter(new FileWriter("score.txt"));
            for (Map.Entry<String, Integer> entry : scores.entrySet()) {
                out.write(entry.getKey() + " " + entry.getValue());
                out.newLine();
            }
            out.close();
        }
	}

}
