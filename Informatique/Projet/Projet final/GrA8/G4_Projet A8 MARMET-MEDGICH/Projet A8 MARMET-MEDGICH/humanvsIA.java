

import java.util.ArrayList;
import java.util.List;
import java.util.Random;
import java.util.concurrent.*;
import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.Random;
import java.util.Scanner;
import java.util.concurrent.*;
import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.Random;
import java.util.Scanner;
import java.util.concurrent.*;

public class humanvsIA {
	
	
	//mode chiffres

    public static int Chiffres_IA (String[] args){
	    // Génération des nombres et du nombre cible
        int points = 0;
		//tirage
		ArrayList<Integer> nombrespossibles = generation();
		affichage_nombres(nombrespossibles);
		//objectif
		int cible = nombre_cible();
        System.out.println("\nNombre cible : " + cible);
        //réponse du joueur + minuteur de 30 secondes
        
        ExecutorService executor = Executors.newSingleThreadExecutor();
        int reponse = -1; // Valeur par défaut
        try {
			Future<Integer> future = executor.submit(() -> {
				System.out.println("Veuillez entrer un nombre :");
				return Lire.i();
				});
				reponse = future.get(30, TimeUnit.SECONDS);
				System.out.println("Votre réponse : " + reponse);
				} catch (TimeoutException e) {
					System.out.println("Le temps imparti est écoulé. Vous n'avez pas répondu à temps.");
					} catch (InterruptedException | ExecutionException e) {
						System.out.println("Erreur lors de la saisie de la réponse.");
						} finally {
							executor.shutdown();
							}
		//vérification
        if (reponse != -1) {
			points += scorec(cible, reponse);
			System.out.println("Score : " + points);
			} else {
				System.out.println("Pas de score calculé, aucune réponse valide.");
				}
				
        
        System.out.println("\nSolutions possibles pour atteindre la cible :");
        List<String> solutions = trouver_solutions(nombrespossibles, cible);
        if (!solutions.isEmpty()) {
			for (String solution : solutions) {
				System.out.println(solution);
				}
				} else {
					System.out.println("Aucune solution trouvée.");
					}
		// Maintenant, l'IA tente de résoudre le problème avec les mêmes nombres et la même cible
        System.out.println("\nL'IA tente de résoudre le problème...");
        String solutionIA = resoudreProblemeIA(nombrespossibles, cible);
        System.out.println("Solution de l'IA : " + solutionIA);

        // Score de l'IA
        int scoreIA = scorec(cible, calculerReponseIA(solutionIA));
        System.out.println("Score de l'IA : " + scoreIA);

        // Comparaison des scores
        if (points > scoreIA) {
			System.out.println("Vous avez gagné !");
			} else if (points < scoreIA) {
				System.out.println("L'IA a gagné !");
				} else {
					System.out.println("Égalité !");
				}
				
				return points;
	}
			
	
		
	
	
        //création d'une liste de nombres aléatoires
        public static ArrayList<Integer> generation(){
			ArrayList<Integer> nombrespossibles = new ArrayList <> ();
			for (int i=1 ; i<=10 ; i++){
				nombrespossibles.add(i);
			}
		    nombrespossibles.add(25);
			nombrespossibles.add(50);
			nombrespossibles.add(75);
			nombrespossibles.add(100);
				
			Random aleatoire = new Random();
			ArrayList<Integer> tirage = new ArrayList<>();
		for (int i = 0; i < 6; i++) {
			int n = aleatoire.nextInt(nombrespossibles.size());  // Tirage d'un nombre au hasard
			tirage.add(nombrespossibles.get(n));
		}
		return tirage;
		}
	
	
	//définition des opérations possibles
	public static int calculs(int a, int b, char op) {
        switch (op) {
            case '+': return a + b;
            case '-': return a - b;
            case '*': return a * b;
            case '/': return b != 0 ? a / b : 0 ;
            default: throw new IllegalArgumentException("Operateur invalide : " + op);
        }
    }
		//tirage des nombres pour les joueurs
	public static void affichage_nombres(ArrayList<Integer> nombrespossibles){
		int[]nombres = new int[6];

        for (int i=0 ; i<6 ; i++) {
			nombres[i]=nombrespossibles.get(i);
            System.out.println(nombres[i]);
		}
	}
	
	//détermination du nombre cible entre 101 et 999
	public static int nombre_cible(){
		return(101) + new Random().nextInt(899);
	}
            
    
    // Recherche des solutions possibles avec plusieurs étapes (combinant plusieurs nombres)
    
    public static List<String> trouver_solutions(ArrayList<Integer> nombres, int cible) {
        List<String> solutions = new ArrayList<>();
        char[] operations = {'+', '-', '*', '/'};

        trouver_recursif(nombres, cible, "", solutions);
        return solutions;
    }

    private static void trouver_recursif(List<Integer> nombres, int cible, String expression, List<String> solutions) {
        if (nombres.size() == 1) {
            if (nombres.get(0) == cible) {
                solutions.add(expression + " = " + cible);
            }
            return;
        }

        for (int i = 0; i < nombres.size(); i++) {
            for (int j = i + 1; j < nombres.size(); j++) {
                for (char op : new char[]{'+', '-', '*', '/'}) {
                    List<Integer> next = new ArrayList<>(nombres);
                    int a = next.remove(j);
                    int b = next.remove(i);

                    try {
                        int result = calculs(a, b, op);
                        next.add(result);
                        trouver_recursif(next, cible, expression.isEmpty() ? (a + " " + op + " " + b) : ("(" + expression + ") " + op + " " + b), solutions);
                    } catch (ArithmeticException ignored) {
                    }
                }
            }
        }
    }
    
    
    //score
    public static int scorec(int cible, int reponse) {
        int difference = Math.abs(cible - reponse);

        if (difference == 0) {
            return 10; // Exact
        } else if (difference <= 10) {
            return 7; // Proche (±10)
        } else if (difference <= 20) {
            return 5; // Assez proche (±20)
        } else {
            return 0; // Trop éloigné
        }
	}


        
 // Résolution par l'IA
    public static String resoudreProblemeIA(List<Integer> nombrespossibles, int cible) {
        List<String> solutions = trouver_solutions(new ArrayList<>(nombrespossibles), cible);
        if (!solutions.isEmpty()) {
            return solutions.get(0); // L'IA choisit la première solution trouvée
        }
        return "Aucune solution trouvée.";
    }

    // Calcul de la réponse de l'IA
    public static int calculerReponseIA(String solutionIA) {
        try {
            if (solutionIA == null || !solutionIA.contains(" = ")) {
                return -1;
            }
            String[] parts = solutionIA.split(" = ");
            return Integer.parseInt(parts[1].trim());
        } catch (NumberFormatException e) {
            return -1;
        }
        
    }
    
    
    
    //mode Lettres
    public static boolean verifdict(String m) {
		BufferedReader reader = null;
		try {
			// Ouvrir le fichier 'dict' en mode lecture
            reader = new BufferedReader(new FileReader("dict"));
            String line;

            // Convertir le mot m en majuscules pour ignorer la casse
            String mUpper = m.toUpperCase();

            // Lire chaque ligne du fichier
            while ((line = reader.readLine()) != null) {
                // Convertir chaque ligne du fichier en majuscules pour ignorer la casse
                if (line.trim().toUpperCase().equals(mUpper)) {
                    return true;  // Mot trouvé, retourner true
                }
            }

        } catch (IOException e) {
            System.err.println("Erreur lors de la lecture du fichier : " + e.getMessage());
        } finally {
            // Fermer le BufferedReader
            try {
                if (reader != null) {
                    reader.close();
                }
            } catch (IOException e) {
                System.err.println("Erreur lors de la fermeture du fichier : " + e.getMessage());
            }
        }

        // Si le mot n'est pas trouvé, retourner false
        return false;
    }
    
    public static int rec( String ch, char a){
		int s=0;
		for (int i = 0; i < ch.length(); i++) {
			if (a== ch.charAt(i)){
				s=s+1;
			}
		}
	return (s);
	}
	
	public static boolean verif( String ch, String n){
		boolean test=true;
		int i;
		for (i = 0; i < n.length(); i++) {
			if ((rec(ch, Character.toUpperCase(n.charAt(i))) < rec(n.toUpperCase(), Character.toUpperCase(n.charAt(i)))) || (ch.indexOf(Character.toUpperCase(n.charAt(i))) == -1)){
				test=false;
			}
		}
	 return(test);
	 }
	 
	 public static String lettresalea (){
		 
		 Random random = new Random();
		 String randomString = "";
		 
		 for (int i = 0; i < 10; i++) {	
			 char randomChar = (char) ('A' + random.nextInt(26));
			 randomString += randomChar;  
		}
			
			return randomString;
	}
	
	public static String opt(String ch,String filePath) {
		String longestWord = "";  // Initialisation du mot le plus long
		int maxLength = 0;        // Longueur du mot le plus long (initialement 0)
		boolean foundValidWord = false;  // Indicateur pour savoir si un mot valide a été trouvé
		
		// Utilisation de BufferedReader pour lire le fichier ligne par ligne
		try (BufferedReader reader = new BufferedReader(new FileReader(filePath))) {
			String line;
			
			// Lire chaque ligne du fichier
			while ((line = reader.readLine()) != null) {
				line = line.trim();  // Supprimer les espaces inutiles au début et à la fin de la ligne
				
				// Vérifier si le mot est valide
				if (verif(ch,line)) {
					foundValidWord = true;  // Un mot valide a été trouvé
					// Si la longueur du mot actuel est plus grande que la longueur maximale actuelle
					if (line.length() > maxLength) {
						maxLength = line.length();  // Mettre à jour la longueur maximale
						longestWord = line;         // Mettre à jour le mot le plus long
				    }
			    }
		    }
		} catch (IOException e) {
			System.err.println("Erreur lors de la lecture du fichier : " + e.getMessage());
			}
			if (!foundValidWord) {
				return "Il n'y a pas de solution";  // Aucun mot valide trouvé
				}
				return longestWord;  // Retourner le mot le plus long trouvé
	}
	
	public static int Lettres_IA(String[] args) {
		int scoreIA = 0;
		int score = 0;  // Initialisation du score
		
        String ch = lettresalea();  // Mot aléatoire
       
        String m="";  // Variable pour le mot de l'utilisateur
       
        System.out.println("Le mot à deviner contient ces lettres : " + ch);  // Affichage du mot aléatoire

        ExecutorService executor = Executors.newSingleThreadExecutor();

        // Créer une tâche pour demander à l'utilisateur d'entrer un mot
        Callable<String> tâcheDemandeMot = () -> {
            Scanner scanner = new Scanner(System.in);
            System.out.println("Veuillez entrer un mot : ");
            return scanner.nextLine();  // Attente de l'entrée de l'utilisateur
        };

        // Soumettre la tâche à l'exécuteur et obtenir un Future
        Future<String> future = executor.submit(tâcheDemandeMot);

        try {
            // Attendre la réponse pendant un délai de 30 secondes
            m = future.get(30, TimeUnit.SECONDS);  // Stocker le mot entré dans 'm'
            System.out.println("Vous avez entré le mot : " + m);
        } catch (TimeoutException e) {
            // Si le temps est écoulé sans réponse
            System.out.println("Le temps imparti est écoulé. Vous n'avez pas répondu à temps.");
            future.cancel(true);  // Annuler la tâche si le délai est dépassé
        } catch (InterruptedException | ExecutionException e) {
            // Si une erreur se produit dans l'exécution de la tâche
            System.out.println("Une erreur s'est produite : " + e.getMessage());
        } finally {
            // Fermer l'exécuteur après utilisation
            executor.shutdownNow();  // Arrêter immédiatement tous les threads
        }

        // Si un mot a été entré et validé, mettre à jour le score
        if (!m.isEmpty() && verif(ch, m) && verifdict(m)) {
            score += m.length();  // Ajouter la longueur du mot au score
            System.out.println("Votre score est : " + score);
        } else if (m.isEmpty()) {
            // Si l'utilisateur n'a pas répondu dans le temps imparti, on garde le score inchangé
            System.out.println("Vous n'avez pas répondu à temps. Votre score reste : " + score);
        } else {
            // Si le mot est invalide, afficher un message d'erreur
            System.out.println("Le mot est invalide");
            System.out.println("Votre score est : " + score);
        }

        // Calcul du mot le plus long dans le fichier 'dict'
        String filePath = "dict";  // Remplacer par le chemin de votre fichier dict
        String result = opt(ch, filePath);  // Appel de la fonction pour obtenir le mot le plus long

        // Affichage de la solution optimale
        System.out.println("Le mot que je propose est : " + result);
        scoreIA=scoreIA+result.length();
        System.out.println("Mon score est : " + scoreIA);
        
        return score ;
	}
	
    
    
    //jeu entier
    public static void main(String[] args) {
		int manches = 10; // Nombre total de manches
		int scoreTotal = 0; // Score global pour les deux modes
		for (int i = 1; i <= manches; i++) {
			System.out.println("Manche " + i + " :");
			int points = 0; // Score pour cette manche
			if (i % 2 == 0) {
				System.out.println("Mode Chiffres :");
				points = Chiffres_IA(args); // Appel au mode chiffres et récupération du score
				} else {
					System.out.println("Mode Lettres :");
					points = Lettres_IA(args); // Appel au mode lettres et récupération du score
					}
					scoreTotal += points; // Ajouter le score de cette manche au score total
					System.out.println("Score de cette manche : " + points);
					System.out.println("------------------------");
					}
					System.out.println("Fin du jeu !");
					System.out.println("Votre score total : " + scoreTotal);
	}
}


    
     

