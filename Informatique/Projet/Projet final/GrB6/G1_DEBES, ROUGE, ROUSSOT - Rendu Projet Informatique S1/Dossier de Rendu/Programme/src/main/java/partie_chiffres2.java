

import java.util.*;

public class partie_chiffres2 {
	
    // ------ Génération et affichage des chiffres disponibles -----
    public static int[] GenererListeChiffres() {
        Random random = new Random();
        int equilibrage;

        if (random.nextInt(101) < 40) { // random.nextInt(101) génère entre 0 et 100 inclus
            equilibrage = 4;
        } else {
            equilibrage = 5;
        }

        int[] chiffres_donnes = new int[6];
        for (int i = 0; i < equilibrage; i++) {
            chiffres_donnes[i] = random.nextInt(10) + 1; // Petits nombres (1 à 10)
        }
        for (int i = equilibrage; i < 6; i++) {
            chiffres_donnes[i] = 25 * (random.nextInt(4) + 1); // Grands nombres (25, 50, 75, 100)
        }

        return chiffres_donnes;
    }

    // ------ Génération et affichage du nombre cible ------
    static int GenererNombreCible() {
        Random random = new Random();
        return random.nextInt(899) + 101; // Nombre cible entre 101 et 999 inclus
    }

       

	// ------ Vérification des calculs avec parenthèses ------ 
    static boolean VerifierCalcul(String expression, int[] chiffres) {
    String[] tokens = tokenizeExpression(expression);	// Découpe l'expression en tokens
    int[] chiffres_dispo = chiffres.clone(); // Clone pour ne pas modifier l'original

    // Vérifier les parenthèses
        if (!isValidParentheses(expression)) {
        System.err.println("Erreur : Parenthèses mal formées dans l'expression : " + expression);
        return false;
		}

		for (String token : tokens) {
			try {
				int nombre = Integer.parseInt(token); // Convertit le token en entier
				
				boolean dispovalide = false;
				for (int i = 0; i < chiffres_dispo.length; i++) {
					if (chiffres_dispo[i] == nombre) {
						chiffres_dispo[i] = -1; // Marque comme utilisé
						dispovalide = true;
						break;					// Stoppe la boucle (si la condition est respectée)
					}
				}

				if (!dispovalide) {
                System.err.println("Erreur : Nombre non disponible ou déjà utilisé : " + token);
                return false;
            }
			} catch (NumberFormatException e) {
				// Vérification de si le token est un opérateur valide
				if (token.equals("(") || token.equals(")")) {
					break;
				}
				
				else if (isOperator(token)==false) {
					System.err.println("Erreur : Opérateur non valide ou caractère inconnu : " + token);
					return false;
				}
			}
		}
		return true; // L'expression est valide
	}
    

		// Tokenisation de l'expression avec gestion des parenthèses
		private static String[] tokenizeExpression(String expression) {
			return expression.split("(?<=\\d)(?=[-+*/()])|(?<=[-+*/()])(?=\\d)|(?<=[()])(?=[-+*/()])|(?<=[-+*/()])(?=[()])");
			/*Découpe une chaîne au niveau des transitions suivantes :
				Après un chiffre (//d) et avant un opérateur ou une parenthèse ([-+/*()]).
				Après un opérateur ou une parenthèse ([-+/*()]), et avant un chiffre(//d).
				Entre une parenthèse fermante ) et une parenthèse ouvrante (.
				Entre une parenthèse ouvrante ( et une parenthèse fermante ).*/
		}

		// Vérification de la validité des parenthèses
		private static boolean isValidParentheses(String expression) {
			Stack<Character> stack = new Stack<>();
			for (char c : expression.toCharArray()) {		// .toCharArray() convertit une String en une séquence de char
				if (c == '(') {
					stack.push(c);
				} else if (c == ')') {
					if (stack.isEmpty() || stack.pop() != '(') {
						return false;
					}
				}
			}
			return stack.isEmpty();
		}

	// ------ Calcul de l'expression avec parenthèses et priorité des opérateurs ------
	static int CalculExpression(String expression) {
		String[] tokens = tokenizeExpression(expression);
		Stack<Double> values = new Stack<>(); // Déclaration des piles avec le type entre <>, analogue à celle d'un tableau qu'un tableau
		Stack<Character> ops = new Stack<>();

		for (String token : tokens) {
			if (isNumber(token)) {
				values.push(Double.parseDouble(token)); // Pousse le nombre dans la pile
			} else if (token.equals("(")) {
				ops.push('('); // Pousse l'ouverture de parenthèse dans la pile
			} else if (token.equals(")")) {
				// Résoudre l'expression jusqu'à la parenthèse ouverte
				while (ops.peek() != '(') {
					values.push(applyOperation(ops.pop(), values.pop(), values.pop()));
				}
				ops.pop(); // Enlève la parenthèse ouvrante
			} else if (isOperator(token)) {
				while (!ops.isEmpty() && precedence(ops.peek()) >= precedence(token.charAt(0))) {
					values.push(applyOperation(ops.pop(), values.pop(), values.pop()));
				}
				ops.push(token.charAt(0)); // Pousse l'opérateur dans la pile
			}
		}

		// Résoudre les opérations restantes
		while (!ops.isEmpty()) {
			values.push(applyOperation(ops.pop(), values.pop(), values.pop()));
		}

		return (int) Math.round(values.pop()); // Renvoie le résultat final
	}

		// Appliquer une opération binaire
		private static double applyOperation(char op, double b, double a) {
			switch (op) {				// Opérateur à appliquer
				case '+': return a + b;	// Valeurs possibles
				case '-': return a - b;
				case '*': return a * b;
				case '/': return a / b;
				default: throw new UnsupportedOperationException("Opérateur non supporté: " + op);	// default représente les cas où la valeur ne correspond à aucune des valeurs possibles
			}
		}

		// Définir la priorité des opérateurs
		private static int precedence(char op) {
			switch (op) {
				case '+':
				case '-':
					return 1;
				case '*':
				case '/':
					return 2;
				default:
					return -1;
			}
		}

		// Fonctions "auxiliaires" de vérification
		private static boolean isNumber(String token) {
			try {
				Double.parseDouble(token);
				return true;
			} catch (NumberFormatException e) {
				return false;
			}
		}

		private static boolean isOperator(String token) {
		return token.equals("+") || token.equals("-") || token.equals("*") || token.equals("/");
	}



    // ------ Comparaison du résultat avec le nombre cible ------
    static boolean ResultatValide(int resultat, int cible) {
        return resultat == cible;
    }

    static int CalculerEcart(int resultat, int cible) {
        return Math.abs(resultat - cible);
    }

}

