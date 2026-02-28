import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;



public class ModeLettre {

// Cette fonction permet d'afficher les lettres du tableau sous forme de chaine de caractères

    public String Afficher(char[] listeLettres) {
        String resultat = "| ";
        for (int i = 0; i < listeLettres.length; i++)
            resultat += listeLettres[i] + " | ";
        return resultat;
    }

// Cette procédure permet de calculer le score des deux joueurs. (Selon les règles du jeu de société)

    public void Score(String mot1, String mot2, int[] scores, char[] listeLettres) {
        boolean mot1Valide = valide(mot1, listeLettres);
        boolean mot2Valide = valide(mot2, listeLettres);
    
        if (mot1Valide && !mot2Valide) {
            scores[0] += mot1.length();
        } else if (!mot1Valide && mot2Valide) {
            scores[1] += mot2.length();
        } else if (mot1Valide && mot2Valide) {
            if (mot1.length() > mot2.length()) {
                scores[0] += mot1.length();
            } else if (mot2.length() > mot1.length()) {
                scores[1] += mot2.length();
            } else {
                scores[0] += mot1.length();
                scores[1] += mot2.length();
            }
        }
    }

// Cette fonction permet de générer la liste de lettres aléatoires

    public char[] genererLettres() {

        char[] lettres = new char[10];
        String VOYELLES = "aeiouy";
        String CONSONNES = "bcdfghjklmnpqrstvwxzç";

        for (int i = 0; i < 4; i++) {
            lettres[i] = VOYELLES.charAt((int) (Math.random() * 6));
        }
        for (int i = 4; i < 10; i++) {
            lettres[i] = CONSONNES.charAt((int) (Math.random() * 20));
        }
        return lettres;
    }




// Variante plus simple de la fonction validation (c'est celle-ci qui est utilisée dans le programme)

    public boolean validation(String mot, char[] listeLettres) {
    
        // On vérifie que le mot ne soit pas vide
        if (mot == null || mot.isEmpty()) {
            return false;
        }
        mot = mot.toLowerCase(); // On s'assure que le mot est en minuscule
        char[] tab_mot = mot.toCharArray(); // On convertit le mot en tableau de caractères
        char[] listeLettres_copie = new char[listeLettres.length]; // On crée une copie du tableau de lettres
        // On copie le tableau de lettres
        for (int i=0; i <  listeLettres.length; i++){ 
            listeLettres_copie[i] = listeLettres[i];
        }

        for (char c : tab_mot) { // Pour chaque caractère du mot
            boolean lettreTrouvée = false;
            for (int i = 0; i < listeLettres_copie.length; i++) {
                if (c == listeLettres_copie[i]) {
                    listeLettres_copie[i] = '\0'; // On retire la lettre du tableau de lettres
                    lettreTrouvée = true; 
                    break; // On sort de la boucle
                }
            }
            if (lettreTrouvée == false) {
                return false; // Si une lettre n'est pas trouvée, on retourne false
            }
        }
        return true; // Si toutes les lettres sont trouvées, on retourne vrai
    }


    // Cette fonction permet de vérifier si le mot est dans le dictionnaire. Elle utilise la classe BufferedReader pour lire le fichier dictionnaire.txt

    public static boolean estDansDictionnaire(String mot) {
        // Vérifie si le mot est nul ou vide
        if (mot == null || mot.isEmpty()) {
            return false; // Si le mot est invalide, retourne faux
        }
        // Met le mot en minuscules pour éviter les différences entre majuscules et minuscules
        mot = mot.toLowerCase();
        // Lecture du fichier dictionnaire.txt
        try (BufferedReader lecteur = new BufferedReader(new FileReader("dictionnaire.txt"))) {
            String ligne = "";
            // Parcours de chaque ligne du fichier
            while ((ligne = lecteur.readLine()) != null) {
                // Vérifie si le mot correspond à la ligne
                if (ligne.trim().equals(mot) == true) { // trim() retire les espaces en début et fin de mot car certains mots du dictionnaire en contiennent.
                    return true; // retourne vrai is le mot est trouvé dans le dictionnaire.
                }
            }
        } catch (IOException e) {
            // Affiche un message d'erreur si le fichier ne peut pas être lu.
            System.out.println("Impossible de lire le fichier dictionnaire.txt");
        }
        return false; // Mot non trouvé dans le dictionnaire
    }


// Cette fonction permet de vérifier si le mot est valide et s'il est dans le dictionnaire donc si il est élligible pour être joué

    public boolean valide(String mot, char [] listeLettres){
        return validation(mot, listeLettres) && estDansDictionnaire(mot) ;
    }


// Cette fonction permet de trouver la solution optimale (le mot le plus long) parmi les mots du dictionnaire

    public String solutionOptimale(char[] listeLettres){
        
        String solution = "";
        try (BufferedReader br = new BufferedReader(new FileReader("dictionnaire.txt"))) {
            String ligne;
            while ((ligne = br.readLine()) != null) {
                if (validation(ligne, listeLettres) && ligne.length() > solution.length()) {
                    solution = ligne;
                }
            }
        } catch (IOException e) {
            System.err.println("Erreur lors de la lecture du fichier : " + e.getMessage());
        }
        return solution;
    }
}

