package app;

import java.util.Random;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import net.objecthunter.exp4j.Expression;
import net.objecthunter.exp4j.ExpressionBuilder;

public class Chiffres {
	
	public int tab_flashcard[] = new int[6];
	public int nb_a_trouve;
	public int nb_le_plus_proche;
	public String expression_la_plus_proche;
	
	Chiffres() { //Init le set
		for (int i = 0; i < tab_flashcard.length; i++) {
			Random random = new Random();

            int[] valeurs = {1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 25, 50, 75, 100};
            int index = random.nextInt(valeurs.length); // Tirage au sort d'un index
            tab_flashcard[i] = valeurs[index];
		}
		
		Random random2 = new Random();
		nb_a_trouve = random2.nextInt(899) + 101; // 899 = 999 - 101 + 1
		
		this.actualiserNbLePlusProche();
	}
	
	
	//Les méthodes
	public void actualiserNbLePlusProche() {
        nb_le_plus_proche = Integer.MAX_VALUE;
        expression_la_plus_proche = "";
        boolean[] used = new boolean[tab_flashcard.length];

        // Démarrer la recherche de toutes les combinaisons
        explorerCombinations(tab_flashcard, used, 0, 0, "", nb_a_trouve);
    }

    private void explorerCombinations(int[] numbers, boolean[] used, int profondeur, int currentResult, String currentExpr, int target) {
        // Vérifier si on a un meilleur résultat proche
        int ecart = Math.abs(target - currentResult);
        if (ecart < Math.abs(target - nb_le_plus_proche)) {
            nb_le_plus_proche = currentResult;
            expression_la_plus_proche = currentExpr;
        }

        // Essayer chaque nombre encore non utilisé dans les calculs
        for (int i = 0; i < numbers.length; i++) {
            if (!used[i]) { // Si le nombre n'a pas été utilisé
                used[i] = true; 

                // Essayer toutes les opérations avec ce nombre
                if (profondeur == 0) { 
                    explorerCombinations(numbers, used, profondeur + 1, numbers[i], String.valueOf(numbers[i]), target);
                } else {
                    explorerCombinations(numbers, used, profondeur + 1, currentResult + numbers[i],
                            "(" + currentExpr + " + " + numbers[i] + ")", target);
                    explorerCombinations(numbers, used, profondeur + 1, currentResult - numbers[i],
                            "(" + currentExpr + " - " + numbers[i] + ")", target);
                    explorerCombinations(numbers, used, profondeur + 1, currentResult * numbers[i],
                            "(" + currentExpr + " * " + numbers[i] + ")", target);

                    if (numbers[i] != 0) { 
                        explorerCombinations(numbers, used, profondeur + 1, currentResult / numbers[i],
                                "(" + currentExpr + " / " + numbers[i] + ")", target);
                    }
                }

                used[i] = false; // Annuler le marquage
            }
        }
    }
    
    // Fonction qui renvoit vrai si il n'y pas eu de fraude (utilisation de chiffres non proposés)
    public boolean verifierLegalite(String expression) {
    	boolean res = true;
    	int tab_flashcard_copie[] = tab_flashcard;
    	
        Pattern pattern = Pattern.compile("\\d+"); // 
        Matcher matcher = pattern.matcher(expression);

        // Vérifier chaque nombre extrait
        while (matcher.find() && res == true) {
            int nombre = Integer.parseInt(matcher.group());
            boolean trouve = false;
            int i = 0;
            while (i < tab_flashcard_copie.length && trouve == false) { 
            	if (nombre == tab_flashcard_copie[i]) {
            		trouve = true;
            		tab_flashcard_copie[i] = Integer.MAX_VALUE; 
            	}
            	i++;
            }
            if (trouve == false) { 
            	res = false;
            }
        }

        // Tous les nombres sont autorisés
        return res;
    }
    
    
    // Fonction qui convertit une expression mathématique (une String) en son résultat entier
    public static int expressionStrToInt(String expression) {
    	double res = 0.0;
    	try {
            Expression exp = new ExpressionBuilder(expression).build();
            res = exp.evaluate();
            //System.out.println("Rés de l'expression : " + res);
        } catch (Exception e) {
            System.out.println("Erreur dans la détection du nombre tapé à partir de l'expression : " + e.getMessage());
        }
    	return (int)res;
    }

}
