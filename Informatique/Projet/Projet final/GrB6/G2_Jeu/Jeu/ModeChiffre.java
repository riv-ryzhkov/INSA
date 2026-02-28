/*
 * ModeChiffre.java
 * 
 * 
 * 
 * This program is free software; you can redistribute it and/or modify
 * it under the terms of the GNU General Public License as published by
 * the Free Software Foundation; either version 2 of the License, or
 * (at your option) any later version.
 * 
 * This program is distributed in the hope that it will be useful,
 * but WITHOUT ANY WARRANTY; without even the implied warranty of
 * MERCHANTABILITY or FITNESS FOR A PARTICULAR PURPOSE.  See the
 * GNU General Public License for more details.
 * 
 * You should have received a copy of the GNU General Public License
 * along with this program; if not, write to the Free Software
 * Foundation, Inc., 51 Franklin Street, Fifth Floor, Boston,
 * MA 02110-1301, USA.
 * 
 * 
 */
import java.util.ArrayList;
import java.util.List;
import java.util.Random;
import java.util.Scanner;
import java.util.Timer;
import java.util.TimerTask;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStreamReader;


public class ModeChiffre {
	
	////////////////////////////////////// Déclaration d'un tableau d'opérations disponibles pour les calculs.////////////////////////////////////////////
    private static final char[] OPERATIONS = {'+', '-', '*', '/'};

    // ////////////////////////🎯 Méthode principale pour évaluer une expression sous forme de chaîne
    public static int evaluateExpression(String expression) {
        // Retirer tous les espaces inutiles pour simplifier l'analyse
        expression = expression.replaceAll("\\s+", "");
        // Appeler la méthode récursive pour évaluer l'expression
        return evaluate(expression);
    }

    // 🧠 Fonction récursive pour évaluer une expression mathématique
    private static int evaluate(String expression) {
        // 📌 Cas de base : Si l'expression est un nombre entier positif, on le retourne directement
        if (isPositiveInteger(expression)) {
            return Integer.parseInt(expression);
        }

        // ➕➖ Traiter les additions et soustractions (faible priorité)
        int lastLowPriorityOp = findLastOperator(expression, '+', '-');
        if (lastLowPriorityOp != -1) {
            char operator = expression.charAt(lastLowPriorityOp);
            String left = expression.substring(0, lastLowPriorityOp);
            String right = expression.substring(lastLowPriorityOp + 1);
            return applyOperator(operator, evaluate(left), evaluate(right));
        }

        // ✖️➗ Traiter les multiplications et divisions (haute priorité)
        int lastHighPriorityOp = findLastOperator(expression, '*', '/');
        if (lastHighPriorityOp != -1) {
            char operator = expression.charAt(lastHighPriorityOp);
            String left = expression.substring(0, lastHighPriorityOp);
            String right = expression.substring(lastHighPriorityOp + 1);
            return applyOperator(operator, evaluate(left), evaluate(right));
        }

        // 🧩 Gérer les parenthèses
        if (expression.startsWith("(") && expression.endsWith(")")) {
            return evaluate(expression.substring(1, expression.length() - 1));
        }

        throw new IllegalArgumentException("Expression invalide : " + expression);
    }

    // 🔍 Trouver le dernier opérateur donné (+, -, *, /) en respectant les parenthèses
    private static int findLastOperator(String expression, char op1, char op2) {
        int parentheses = 0;
        for (int i = expression.length() - 1; i >= 0; i--) {
            char c = expression.charAt(i);
            if (c == ')') parentheses++;
            if (c == '(') parentheses--;
            if (parentheses == 0 && (c == op1 || c == op2)) {
                return i;
            }
        }
        return -1;
    }

    // 🧮 Appliquer un opérateur (+, -, *, /) entre deux valeurs
    private static int applyOperator(char operator, int left, int right) {
        switch (operator) {
            case '+': 
                return left + right; // Addition
            case '-': 
                if (left - right < 0) {
                    throw new IllegalArgumentException("Résultat négatif interdit : " + left + " - " + right);
                }
                return left - right; // Soustraction
            case '*': 
                return left * right; // Multiplication
            case '/': 
                if (right == 0) {
                    throw new IllegalArgumentException("Division par zéro interdite !");
                }
                if (left % right != 0) {
                    throw new IllegalArgumentException("Division non entière interdite : " + left + " / " + right);
                }
                return left / right; // Division entière uniquement
            default:
                throw new IllegalArgumentException("Opérateur inconnu : " + operator);
        }
    }

    // ✅ Vérifier si une chaîne est un nombre entier positif valide
    private static boolean isPositiveInteger(String str) {
        try {
            int value = Integer.parseInt(str);
            return value >= 0;
        } catch (NumberFormatException e) {
            return false;
        }
    }

    ////////////////////////////// 🎯Fonction pour tirer les nombres aléatoires////////////////////////////////////////////////////
    public static List<Integer> tirerNombres() {
        List<Integer> nombres = new ArrayList<>();
        int[] valeursPossibles = {1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 25, 50, 75, 100};
        Random random = new Random();
        for (int i = 0; i < 6; i++) {
            nombres.add(valeursPossibles[random.nextInt(valeursPossibles.length)]);
        }
        return nombres;
    }

    /////////////////////////////////////////////////// 🎯 Fonction pour Tirer le nombre cible//////////////////////////////////////////////
    public static int tirerCible() {
        return (int) (Math.random() * 899) + 101; // Nombre entre 101 et 999
    }


    //////////////////////////////////////////Méthode principale pour valider une expression avec des nombres autorisés
    public static boolean validateExpressionNumbers(String expression, List<Integer> allowedValues) {
        List<Integer> numbers = new ArrayList<>(allowedValues); // Copie modifiable de la liste des valeurs autorisées

        // Extraire les composants de l'expression (nombres uniquement) en appelant la méthode extractComponents
        List<String> components = extractComponents(expression);

        // Parcourir chaque composant extrait de l'expression
        for (String component : components) {
            try {
                // 📊 Vérifier si le composant est un nombre entier en essayant de le convertir en entier
                int num = Integer.parseInt(component);

                // ✅ Vérifier si le nombre fait partie des valeurs autorisées
                if (numbers.contains(num)) {
                    numbers.remove(Integer.valueOf(num)); // 🗑️ Retirer ce nombre de la liste pour éviter de le réutiliser
                } else {
                    return false; // ❌ Si le nombre n'est pas autorisé ou déjà utilisé, l'expression est invalide
                }
            } catch (NumberFormatException e) {
                // Si ce n'est pas un nombre, alors c'est probablement un opérateur (comme +, -, *, /)
                // On ne fait rien ici et on passe au composant suivant
            }
        }

        return true; // ✅ Si tous les nombres sont valides et ont été correctement utilisés, l'expression est valide
    }

    // 🛠 Méthode pour extraire les composants de l'expression (nombres uniquement)
    private static List<String> extractComponents(String expression) {
        List<String> components = new ArrayList<>(); // Liste des composants (nombres uniquement)
        String currentNumber = ""; // Variable pour accumuler les chiffres d'un nombre

        // Parcourir chaque caractère de l'expression
        for (int i = 0; i < expression.length(); i++) {
            char c = expression.charAt(i); // Récupérer le caractère actuel

            // Si c'est un chiffre, l'ajouter au nombre courant
            if (Character.isDigit(c)) {
                currentNumber += c; // Ajouter le chiffre à currentNumber
            } else {
                // Si un nombre a été accumulé, on l'ajoute à la liste des composants
                if (!currentNumber.isEmpty()) {
                    components.add(currentNumber); // Ajouter le nombre à la liste
                    currentNumber = ""; // Réinitialiser currentNumber pour le prochain nombre
                }
            }
        }

        // Ajouter le dernier nombre s'il existe
        if (!currentNumber.isEmpty()) {
            components.add(currentNumber); // Ajouter le dernier nombre
        }

        return components; // Retourner la liste des nombres extraits
    }


////////////////// EVALUER TOUR///////////////////////////////
public static int evaluerTour(int cible, List<Integer> nombresAleatoires, String joueur, String nombreSaisi, String expJoueur) {
    // Vérifier si les saisies sont vides
    if (nombreSaisi.isEmpty() || expJoueur.isEmpty()) {
        System.out.println("🚨 " + joueur + ", vous n'avez pas saisi correctement un nombre ou une expression.");
        return 9999; // Indiquer une absence de participation
    }

    int nbJoueur;
    try {
        // 🧾 Convertir le nombre saisi en entier
        nbJoueur = Integer.parseInt(nombreSaisi);
    } catch (NumberFormatException e) {
        System.out.println("❌ " + joueur + ", votre saisie du nombre est invalide.");
        return 9999; // Retourner écart maximal en cas de saisie invalide
    }

    // ✅ Vérifier si l'expression utilise uniquement des nombres autorisés
    boolean isValid = validateExpressionNumbers(expJoueur, nombresAleatoires);
    int ecartJoueur = 0;

    try {
        if (isValid) {
            // 🧮 Évaluer l'expression
            int resultexpJoueur = evaluateExpression(expJoueur);

            // ⚖️ Vérifier si le résultat de l'expression correspond au nombre déclaré
            if (resultexpJoueur == nbJoueur) {
                ecartJoueur = Math.abs(cible - nbJoueur); // Calculer l'écart
                System.out.println(joueur + ", votre écart est : " + ecartJoueur);
            } else {
                System.out.println(joueur + ", le résultat de votre expression ne correspond pas au nombre déclaré.");
                ecartJoueur = Math.abs(cible - 0); // Considérer un écart basé sur 0
            }
        } else {
            System.out.println(joueur + ", votre expression n'est pas valide.");
            ecartJoueur = Math.abs(cible - 0); // Considérer un écart basé sur 0
        }
    } catch (IllegalArgumentException e) {
        System.out.println("Erreur lors de l'évaluation : " + e.getMessage());
        ecartJoueur = 9999; // Retourner écart maximal en cas d'erreur dans l'expression
    }

    return ecartJoueur;
}


// 🎯 Fonction pour calculer les scores des joueurs
public static void calculerScores(int epreuve, int cible, int ecartJoueur1, int ecartJoueur2, int[] scores, String prenomJoueur1, String prenomJoueur2) {
    // Variables pour stocker les points gagnés dans cette épreuve
    int scoreJoueur1 = 0;
    int scoreJoueur2 = 0;

    // Si un joueur n'a pas participé ou a fait une saisie invalide
    if (ecartJoueur1 == 9999 && ecartJoueur2 != 9999) {
        System.out.println(prenomJoueur1 + " n'a pas participé ou sa saisie est invalide.");
        System.out.println(prenomJoueur2 + " est le plus proche du nombre cible. Il gagne 7 points.");
        scoreJoueur2 = 7;  // Le joueur 2 gagne 7 points
        scores[1] += 7;    // Mettre à jour le score global du joueur 2
    }
    if (ecartJoueur2 == 9999 && ecartJoueur1 != 9999) {
        System.out.println(prenomJoueur2 + " n'a pas participé ou sa saisie est invalide.");
        System.out.println(prenomJoueur1 + " est le plus proche du nombre cible. Il gagne 7 points.");
        scoreJoueur1 = 7;  // Le joueur 1 gagne 7 points
        scores[0] += 7;    // Mettre à jour le score global du joueur 1
    }

    // Si un joueur a trouvé le nombre cible
    if (ecartJoueur1 != 9999 && ecartJoueur1 == 0) {
        System.out.println(prenomJoueur1 + " a trouvé le nombre cible ! Il gagne 10 points.");
        scoreJoueur1 = 10; // Le joueur 1 gagne 10 points
        scores[0] += 10;   // Mettre à jour le score global du joueur 1
    }
    if (ecartJoueur2 != 9999 && ecartJoueur2 == 0) {
        System.out.println(prenomJoueur2 + " a trouvé le nombre cible ! Il gagne 10 points.");
        scoreJoueur2 = 10; // Le joueur 2 gagne 10 points
        scores[1] += 10;   // Mettre à jour le score global du joueur 2
    }

    // Si les deux joueurs ont donné une réponse valide et l'un des deux est plus proche
    if (ecartJoueur1 != 9999 && ecartJoueur2 != 9999) {
        if (ecartJoueur1 < ecartJoueur2) {
            System.out.println(prenomJoueur1 + " est le plus proche du nombre cible. Il gagne 7 points.");
            scoreJoueur1 = 7; // Le joueur 1 gagne 7 points
            scores[0] += 7;   // Mettre à jour le score global du joueur 1
        } else if (ecartJoueur2 < ecartJoueur1) {
            System.out.println(prenomJoueur2 + " est le plus proche du nombre cible. Il gagne 7 points.");
            scoreJoueur2 = 7; // Le joueur 2 gagne 7 points
            scores[1] += 7;   // Mettre à jour le score global du joueur 2
        } else {
            System.out.println("Les deux joueurs sont à égale distance du nombre cible.");
            scoreJoueur1 = 7; // Les deux joueurs gagnent 7 points
            scoreJoueur2 = 7;
            scores[0] += 7;   // Mettre à jour le score global du joueur 1
            scores[1] += 7;   // Mettre à jour le score global du joueur 2
        }
    }

    // Afficher le score de l'épreuve
    System.out.println("\n======SCORE DE LA PARTIE CHIFFRE " + epreuve + "=======");
    System.out.println(prenomJoueur1 + " a gagné " + scoreJoueur1 + " points pour cette épreuve.");
    System.out.println(prenomJoueur2 + " a gagné " + scoreJoueur2 + " points pour cette épreuve.");
}



/////////////////////////////SAISIE DU NOMBRE DANS UN DELAI/////////////////////////////////////////////////////////////////
public static String[] saisirTourAvecDelai(int cible, List<Integer> nombresAleatoires, String joueur) { 
	System.out.println("🎯 Cible : " + cible);
    System.out.println("🎲 Nombres disponibles : " + nombresAleatoires);
    Scanner scanner = new Scanner(System.in); 
    String nombreSaisi = ""; 
    String expressionSaisie = "";
    final boolean[] tempsEcoule = {false};
    Timer timer = new Timer();

    // 🕒 Définir un TimerTask qui annule la saisie lorsque le temps est écoulé
    TimerTask task = new TimerTask() {
        @Override
        public void run() {
            System.out.println("⏰ Temps écoulé ! Fin de la saisie pour " + joueur);
            tempsEcoule[0] = true;
            timer.cancel();
        }
    };

    // ⏳ Délai défini (10 secondes ici, mais tu peux ajuster)
    timer.schedule(task, 45000);

    System.out.println("⏳ " + joueur + ", vous avez 45 secondes pour entrer un nombre et une expression.");

    long startTime = System.currentTimeMillis();

    // 🖊️ Lire les entrées du joueur dans le délai imparti
    while (!tempsEcoule[0]) {
        if ((System.currentTimeMillis() - startTime) < 45000) {
            try {
                // 🔢 Saisie du nombre calculé
                System.out.print("👉 Entrez le nombre calculé : ");
                if (scanner.hasNextLine() && !tempsEcoule[0]) { 
                    nombreSaisi = scanner.nextLine().trim();
                }

                // 🧠 Saisie de l'expression
                System.out.print("🧠 Entrez l'expression utilisée pour atteindre le nombre : ");
                if (scanner.hasNextLine() && !tempsEcoule[0]) { 
                    expressionSaisie = scanner.nextLine().trim();
                }

                // Fin de saisie si tout est correct
                tempsEcoule[0] = true;
                timer.cancel();
                break; 
            } catch (Exception e) {
                System.out.println("❌ Erreur de saisie, veuillez réessayer.");
            }
        } else {
            tempsEcoule[0] = true;
            timer.cancel();
        }
    }

    // Si aucune saisie n'est faite dans le délai imparti
    if (tempsEcoule[0] && (nombreSaisi.isEmpty() || expressionSaisie.isEmpty())) {
        System.out.println("⚠️ Aucune saisie valide n'a été effectuée dans le délai imparti.");
        return new String[]{"", ""};
    }

    // Retourner les saisies effectuées
    return new String[]{nombreSaisi, expressionSaisie};
}



 ////////////////DEMANDER JOUEUR S'IL PRET///////////////////////////////////////
    private static boolean JoueurPrêt (String prenom) {
    Scanner scanner = new Scanner(System.in);
    System.out.print(prenom + ", êtes-vous prêt à commencer la saisie des nombres avec délai ? (oui/non) : ");
    
    // Correction de la condition et du return
    if (scanner.nextLine().trim().equalsIgnoreCase("oui")) {
    return true;
    }
    return false;
}    




//////////////////// MÉTHODE POUR GÉRER LA SAISIE DES CHIFFRES PAR UN JOUEUR //////////////////
public static String[] jouerTourChiffre(String prenom, int cible, List<Integer> nombresAleatoires) {
    System.out.println("🔢 Tour de : " + prenom);
    //System.out.println("🎯 Cible : " + cible);
    //System.out.println("🎲 Nombres disponibles : " + nombresAleatoires);

    if (JoueurPrêt(prenom)) {
        //System.out.println(prenom + ", entrez un nombre calculé et l'expression mathématique utilisée : ");
        String[] saisieJoueur = saisirTourAvecDelai(cible, nombresAleatoires, prenom);

        if (!saisieJoueur[0].isEmpty() && !saisieJoueur[1].isEmpty()) {
            System.out.println("✅ " + prenom + ", vous avez saisi :");
            System.out.println("🔢 Nombre calculé : " + saisieJoueur[0]);
            System.out.println("🧠 Expression : " + saisieJoueur[1]);
            return saisieJoueur;
        } else {
            System.out.println("🚨 " + prenom + ", vous n'avez pas saisi correctement un nombre ou une expression !");
        }
    } else {
        System.out.println("👋 D'accord " + prenom + ", revenez quand vous serez prêt !");
    }

    return new String[]{"", ""};
}



////////////////////////////////////////////////////Recherche récursive d'une solution exacte pour atteindre la cible//////////////////////////////////
public static List<String> rechercherSolution(List<Integer> nombres, int cible) {
    // Cas de base : si un seul nombre reste dans la liste.
    if (nombres.size() == 1) {
        if (nombres.get(0) == cible) {
            // Retourne une liste contenant ce nombre comme solution.
            return new ArrayList<>(List.of(String.valueOf(nombres.get(0))));
        } else {
            // Retourne null si le nombre ne correspond pas à la cible.
            return null;
        }
    }

    // Boucle sur chaque paire de nombres dans la liste.
    for (int i = 0; i < nombres.size(); i++) {
        for (int j = 0; j < nombres.size(); j++) {
            if (i == j) continue; // Évite de comparer un nombre avec lui-même.

            int a = nombres.get(i); // Récupère le premier nombre.
            int b = nombres.get(j); // Récupère le second nombre.

            // Crée une nouvelle liste sans les deux nombres sélectionnés.
            List<Integer> reste = new ArrayList<>(nombres);
            reste.remove(Integer.valueOf(a));
            reste.remove(Integer.valueOf(b));

            // Boucle sur chaque opération possible.
            for (char operation : OPERATIONS) {
                try {
                    // Applique l'opération à l'aide de applyOperator.
                    int resultat = applyOperator(operation, a, b);

                    // Crée une nouvelle liste incluant le résultat.
                    List<Integer> nouvelleListe = new ArrayList<>(reste);
                    nouvelleListe.add(resultat);

                    // Appel récursif pour vérifier si cette opération mène à une solution.
                    List<String> solutionPartielle = rechercherSolution(nouvelleListe, cible);
                    if (solutionPartielle != null) {
                        // Ajoute l'étape actuelle au début de la solution partielle.
                        solutionPartielle.add(0, a + " " + operation + " " + b + " = " + resultat);
                        return solutionPartielle; // Retourne la solution complète.
                    }
                } catch (IllegalArgumentException e) {
                    // Log léger pour déboguer les opérations invalides
                    //System.out.println("⚠️ Opération invalide : " + a + " " + operation + " " + b + " (" + e.getMessage() + ")");
                    continue; // Passe à l'opération suivante.
                }
            }
        }
    }

    // Retourne null si aucune solution n'est trouvée.
    return null;
}
 //////Recherche une solution en ajustant légèrement la cible.
    public static List<String> rechercherSolutionAvecVariation(List<Integer> nombres, int cible) {
        int delta = 0; // Initialise le décalage.
        int derniereCibleAffichee = cible; // Stocke la dernière cible affichée.

        // Boucle pour tester des cibles proches (delta +/- 5).
        while (delta <= 5) {
            // Alterne entre ajouter et soustraire pour ajuster la cible.
            int nouvelleCible = (delta % 2 == 0) ? cible + (delta / 2) : cible - ((delta + 1) / 2);

            // Affiche uniquement si la cible a changé.
            if (nouvelleCible != derniereCibleAffichee) {
                System.out.println("\n Nouvelle cible testée : " + nouvelleCible);
                derniereCibleAffichee = nouvelleCible; // Met à jour la dernière cible affichée.
            }

            // Recherche une solution avec la nouvelle cible.
            List<String> solution = rechercherSolution(nombres, nouvelleCible);
            if (solution != null) {
                return solution; // Retourne la solution si trouvée.
            }

            delta++; // Incrémente le décalage.
        }

        return null; // Retourne null si aucune solution n'est trouvée.
    }







}

