import java.util.*;

public class ModeChiffre {


    // Cette procédure permet de calculer le score des deux joueurs. (Selon les règles du jeu de société)

    public static void Score(int[] scores, String exp1, String exp2, int Goal, int[] nombresAleatoires) {
        if (valider(exp1, nombresAleatoires) && !valider(exp2, nombresAleatoires)) { //si l'expression 1 est valide et l'expression 2 n'est pas valide
            scores[0] += 7; //le score du joueur 1 est augmenté de 7
        }
        else if (valider(exp2, nombresAleatoires) && !valider(exp1, nombresAleatoires)) { //si l'expression 2 est valide et l'expression 1 n'est pas valide
            scores[1] += 7; //le score du joueur 2 est augmenté de 7


        } else if (valider(exp1, nombresAleatoires) && valider(exp2, nombresAleatoires)) {
            if (Math.abs(Goal - evaluer(exp1)) < Math.abs(Goal - evaluer(exp2))) { // On vérifie quel joueur se retrouve le plus proche du nombre cible
                scores[0] += 7;
            } else if (Math.abs(Goal - evaluer(exp1)) > Math.abs(Goal - evaluer(exp2))) { // On vérifie quel joueur se retrouve le plus proche du nombre cible
                scores[1] += 7;
            } else if (evaluer(exp1) == Goal && evaluer(exp2) == Goal) { // Si les deux joueurs trouvent la solution
                scores[0] += 10;
                scores[1] += 10;
            } else if (evaluer(exp1) == Goal && evaluer(exp2) != Goal) { // Si seul le joueur 1 trouve la solution
                scores[0] += 10;
            } else if (evaluer(exp2) == Goal && evaluer(exp1) != Goal) { // Si seul le joueur 2 trouve la solution
                scores[1] += 10;
            }
        }
    }

    // Cette fonction permet d'afficher les nombres du tableau.


    public String imprimerTableau(int[] nombres) {  // procédure imprimerTableau
        String result = "| ";  // crée une chaine de caractères vide
        for (int i = 0; i < nombres.length; i++) {
            result += nombres[i] + " | ";  // ajoute chaque élément i du tableau à la chaine de caractères
            //System.out.print(ANSI_BLUE + array[i] + " " + ANSI_RESET);  // imprime chaque élément i du tableau
        }
        return result;

    }

    // Cette fonction permet de générer un objectif à atteindre.

    public int newGoal() {  //procédure pour générer un nombre goal aléatoire
        int NombreGoal = 101 + (int)(Math.random()*899); //crée un nombre aléatoire entre 101 et 999
        System.out.println("Nombre Goal: " + NombreGoal);  //affiche le nombre goal
        return NombreGoal;  //retourne le nombre goal
    }

    // Cette fonction permet de générer une liste de nombres aléatoires.

    public int[] genererNombresAleatoires() { //
        int[] nombresPossibles = {1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 25, 50, 75, 100}; // les nombres possibles
        int[] nombresAleatoires = new int[6];  // les nombres aléatoires
        for (int i = 0; i < 6; i++) {
            int index = (int)(Math.random()*14);   // génère un nombre aléatoire entre 0 et 13
            nombresAleatoires[i] = nombresPossibles[index];  //le nombre possible à l'index généré est ajouté au tableau des nombres aléatoires
        }

        return nombresAleatoires;   //renvoie le tableau des nombres aléatoires
    }

    // Cette fonction permet de vérifier si l'expression est valide. (c'est-à-dire si l'expression est composée des nombres du tableau)

    public static boolean valider(String expression, int[] nombresAleatoires) {
        // Séparer l'expression en parties en utilisant les opérateurs comme séparateurs
        String[] parties = new String[0];
        if (expression != null) parties = expression.split("[+\\-*/()]"); // la procédure split permet de séparer une chaine de caractères en utilisant un séparateur
        // Compter les occurrences des nombres dans nombresAleatoires
        int[] compteNombres = new int[101]; // Supposons que les nombres sont entre 0 et 100
        for (int nombre : nombresAleatoires) {
            compteNombres[nombre]++;
        }

        // Compter les nombres utilisés dans l'expression
        int[] nombresUtilises = new int[101]; // Supposons que les nombres sont entre 0 et 100
        for (String partie : parties) { //pour chaque partie dans les parties
            try {
                int nombre = Integer.parseInt(partie.trim());
                if (nombre < 0 || nombre > 100 || nombresUtilises[nombre] >= compteNombres[nombre]) { //si le nombre est inférieur à 0 ou supérieur à 100 ou si le nombre est déjà utilisé
                    return false;
                }
                nombresUtilises[nombre]++; //le nombre est utilisé
            } catch (NumberFormatException e) {
                // Ignorer les parties qui ne sont pas des nombres
                return false;
            }
        }
    
        // Vérifier que les nombres utilisés dans l'expression sont présents dans nombresAleatoires
        for (int i = 0; i < nombresUtilises.length; i++) {
            if (nombresUtilises[i] > compteNombres[i]) {
                return false;
            }
        }
    
    return true;
}


// Cette fonction permet de calculer le résultat de l'expression.
    
    public static float evaluer(String expression) {
        Stack<Float> nombres = new Stack<>();   // crée une nouvelle pile pour les nombres
        Stack<Character> operateurs = new Stack<>();   // crée une nouvelle pile pour les opérateurs
        int i = 0;
        while (i < expression.length()) {        // i inférieur à la longueur de l'expression
            char c = expression.charAt(i); // c est le caractère à l'index i
            if (Character.isDigit(c)) {  //si c est un chiffre
                StringBuilder sb = new StringBuilder();
                while (i < expression.length() && Character.isDigit(expression.charAt(i))) { //tant que i est inférieur à la longueur de l'expression et que le caractère à l'index i est un chiffre
                    sb.append(expression.charAt(i));// ajoute le caractère à la fin de sb (un type de string)
                    i++;
                }
                nombres.push(Float.parseFloat(sb.toString()));
                i--;
            } else if (c == '(') {  // si c est une parenthèse ouvrante
                operateurs.push(c);  // ajoute la parenthèse ouvrante à la pile des opérateurs
            } else if (c == ')') { //si c est une parenthèse fermante
                while (operateurs.peek() != '(') {   // tant que l'opérateur au dessus de la pile n'est pas une parenthèse ouvrante
                    nombres.push(appliqueOperation(operateurs.pop(), nombres.pop(), nombres.pop()));                }
                    operateurs.pop();
            } 
            else if (c == '+' || c == '-' || c == '*' || c == '/') {
                while (!operateurs.isEmpty() && priotité(c, operateurs.peek())) {  // tant que la pile des opérateurs n'est pas vide et que c a une précédence sur l'opérateur au dessus de la pile
                    nombres.push(appliqueOperation(operateurs.pop(), nombres.pop(), nombres.pop()));  // ajoute le résultat de l'opération à la pile des nombres
                }
                operateurs.push(c);  // ajoute l'opérateur à la pile des opérateurs
            } else {
                    throw new IllegalArgumentException("Caractère invalide dans l'expression: " + c);
                }
                i++;
            }
            while (!operateurs.isEmpty()) {
                nombres.push(appliqueOperation(operateurs.pop(), nombres.pop(), nombres.pop())); //applique l'opération sur les deux derniers nombres de la pile et le dernier opérateur de la pile
            }
            return nombres.pop();  //retourne le dernier élément de la pile des nombres (le resultat)
        }

        
    private static boolean priotité(char op1, char op2) {
        if (op2 == '(' || op2 == ')') { //si l'opérateur 2 est une parenthèse ouvrante ou fermante alors retourne faux
            return false;
        }
        if ((op1 == '*' || op1 == '/') && (op2 == '+' || op2 == '-')) {  //si l'opérateur 1 est une multiplication ou une division et l'opérateur 2 est une addition ou une soustraction alors retourne faux
            return false;
        }
        return true; //sinon retourne vrai
    }

    private static float appliqueOperation(char op, float b, float a) {  //applique l'opération sur les deux nombres a et b avec les opérateurs +, -, *, /
        switch (op) {
            case '+':
                return a + b;
            case '-':
                return a - b;
            case '*':
                return a * b;
            case '/':
                if (b == 0) {
                    throw new ArithmeticException("Division par zéro");  //on ne peut pas diviser par 0
                }
                return a / b;
        }
        return 0;
}



// Cette fonction permet de générer les expressions puis de trouver la (première) meilleure solution entière.

    public String meilleureSolution(int[] numbers, int goal){

        String expression = new String();
        char[] operators = {'+', '-', '*', '/'};
        List<String> expressions = new ArrayList<>(); // Une liste est beaucoup plus pratique pour ajouter des éléments dynamiquement
        for (int i = 0; i < numbers.length; i++) { // Nombre 1
            for(int j = 0; j < operators.length; j++) { // Opérateur 1
                for(int k = 0; k < 5; k++) { // Nombre 2
                    if (i == k) {
                        continue;
                    }
                    for(int l = 0; l < operators.length; l++) { // Opérateur 2
                        for(int m = 0; m < numbers.length; m++) { // Nombre 3
                            if (k == m || i == m) {
                                continue;
                            }
                            for(int n = 0; n < operators.length; n++) { // Opérateur 3
                                for(int o = 0; o < numbers.length; o++) { // Nombre 4
                                    if (m == o || k == o || i == o) {
                                        continue;
                                    }
                                    for (int p = 0; p < operators.length; p++) { // Opérateur 4
                                        for (int q = 0; q < numbers.length; q++) { // Nombre 5
                                            if (o == q || m == q || k == q || i == q) {
                                                continue;
                                            }
                                            for (int r = 0; r<operators.length; r++) { // Opérateur 5
                                                for (int s=0; s<numbers.length; s++){ // Nombre 6
                                                    if (q == s || o == s || m == s || k == s || i == s) {
                                                        continue;
                                                    }
                                                    expression = numbers[i] + "" + operators[j] + "" + numbers[k] + "" + operators[l] + "" + numbers[m] + "" + operators[n] + "" + numbers[o] + "" + operators[p] + "" + numbers[q] + "" + operators[r] + "" + numbers[s];
                                                    //System.out.println(expression); pour debug le code
                                                    expressions.add(expression);

                                                }
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }

                }
            }
        }


        float delta_goal = goal; //Initialise delta_goal en goal
        String good_expression = ""; //renome good_expression en une chaine de caractères vide
        for (String exp : expressions) { //pour chaque expression dans la liste d'expressions
            float result = evaluer(exp); //calcule la valeur de l'expression
            if (result == goal) {  //si le résultat est égal au goal
                good_expression = exp; //la solution est lexpression
                break; //sort de la boucle
            }
            else {
                if (Math.abs(goal - result) < delta_goal && result == (int) result) { //si la valeur absolue de la différence entre le goal et le résultat est inférieure à delta_goal et que le résultat est un entier
                    good_expression = exp; //la solution est lexpression
                    delta_goal = Math.abs(goal - result); //delta_goal est la valeur absolue de la différence entre le goal et le résultat
                }
            }
        }
        return good_expression + " qui vaut " + evaluer(good_expression);
    }





    
                        ////////////////////// Autre fonction pour trouver la meilleure solution (fonctionne avec les parenthèses) //////////////////////







        




        public Set<String> genèreExpressions(int[] numbers) {
            char[] opérandes = {'+', '-', '*', '/'};
            Set<String> résultat = new HashSet<>(); // Utilisation d'un ensemble pour éviter les doublons

            // Genère toutes les permutations des nombres
            List<int[]> PermutationsNombres = permute(numbers); //permutation des nombres

            for (int[] numPerm : PermutationsNombres) {
                // Generate toutes les combinaisons d'opérateurs
                List<char[]> opérandesCombinaisons = GénèreOpérandesCombinaisons(opérandes, numbers.length - 1);

                for (char[] ops : opérandesCombinaisons) {
                    // Generate toutes les expressions avec les parenthèses
                    List<String> expressions = insèreParentheses(numPerm, ops);
                    résultat.addAll(expressions);
                }
            }

            return résultat;
        }

        public List<int[]> permute(int[] nombres) {
            List<int[]> résultat = new ArrayList<>(); //crée une liste vide
            permutateur(nombres, 0, résultat); //appel de la fonction permutateur
            return résultat;
        }

        private void permutateur(int[] nombres, int début, List<int[]> résultat) {
            if (début == nombres.length) { //si le début est égal à la longueur des nombres
                résultat.add(nombres.clone()); //ajoute une copie des nombres à la liste résultat
                return;
            }
            for (int i = début; i < nombres.length; i++) { //pour chaque i de début à la longueur des nombres
                change(nombres, début, i); //change les nombres
                permutateur(nombres, début + 1, résultat); //appel récursif de la fonction permutateur
                change(nombres, début, i); //change les nombres
            }
        }

        private void change(int[] nombres, int i, int j) { //change les nombres
            int temp = nombres[i]; //temp est égal à nombres[i]
            nombres[i] = nombres[j]; //nombres[i] est égal à nombres[j]
            nombres[j] = temp; //nombres[j] est égal à temp
        }

        public List<char[]> GénèreOpérandesCombinaisons(char[] opérandes, int slots) { //génère les combinaisons d'opérandes
            List<char[]> résultat = new ArrayList<>(); //crée une liste vide
            génèreOpérandes(opérandes, new char[slots], 0, résultat); //appel de la fonction génèreOpérandes
            return résultat;
        }

        private void génèreOpérandes(char[] opérandes, char[] actuel, int index, List<char[]> résultat) { //génère les opérandes
            if (index == actuel.length) { //si l'index est égal à la longueur actuelle
                résultat.add(actuel.clone()); //ajoute une copie de actuel à la liste résultat
                return;
            }
            for (char op : opérandes) { //pour chaque opérande dans opérandes
                actuel[index] = op; //actuel à l'index est égal à op
                génèreOpérandes(opérandes, actuel, index + 1, résultat); //appel récursif de la fonction génèreOpérandes
            }
        }

        public List<String> insèreParentheses(int[] nombres, char[] opérandes) { //insère les parenthèses
            List<String> expressions = new ArrayList<>(); //crée une liste vide
            String baseExpression = ConstruitBaseExpression(nombres, opérandes); //construit l'expression de base

            // est sur que les parenthèses sont bien placées
            for (int i = 0; i < baseExpression.length(); i++) { //pour chaque i de 0 à la longueur de l'expression de base
                for (int j = i + 3; j <= baseExpression.length(); j++) { //pour chaque j de i+3 à la longueur de l'expression de base
                    if (ParenthèseValide(baseExpression, i, j)) { //si les parenthèses sont valides
                        String expr = baseExpression.substring(0, i) + "(" + //expr est égal à l'expression de base de 0 à i + (
                                baseExpression.substring(i, j) + ")" +//expr est égal à l'expression de base de i à j + )
                                baseExpression.substring(j); //expr est égal à l'expression de base de j à la fin
                        expressions.add(expr); //ajoute expr à la liste expressions
                    }
                }
            }

            return expressions;
        }

        private String ConstruitBaseExpression(int[] nombres, char[] opérandes) { //construit l'expression de base
            StringBuilder expression = new StringBuilder(); //crée une nouvelle chaine de caractères
            for (int i = 0; i < nombres.length; i++) { //pour chaque i de 0 à la longueur des nombres
                expression.append(nombres[i]); //ajoute le nombre i à la fin de l'expression
                if (i < opérandes.length) { //si i est inférieur à la longueur des opérandes
                    expression.append(opérandes[i]); //ajoute l'opérande i à la fin de l'expression
                }
            }
            return expression.toString();
        }

        private boolean ParenthèseValide(String baseExpression, int début, int fin) {
            if (début > 0 && "+-*/".indexOf(baseExpression.charAt(début - 1)) == -1) {
                return false; //s'assurer que ( est après un opérateur ou au début
            }
            if (fin < baseExpression.length() && "+-*/".indexOf(baseExpression.charAt(fin)) != -1) {
                return false; //s'assurer que ) n'est pas immédiatement suivi d'un opérateur
            }
            if (début < baseExpression.length() && !Character.isDigit(baseExpression.charAt(début))) {
                return false; //s'assurer que ( est suivi d'un nombre
            }
            if (fin > 0 && !Character.isDigit(baseExpression.charAt(fin - 1))) {
                return false; //s'assurer que ) est précédé d'un nombre
            }
            if (fin < baseExpression.length() && "+-*/".indexOf(baseExpression.charAt(fin)) == -1 && fin != baseExpression.length()) {
                return false; //s'assurer que ) est suivi d'un opérateur ou est le dernier caractère
            }
            String inner = baseExpression.substring(début, fin);
            if (inner.matches(".*\\d\\)[\\d].*")) {
                return false; // Empêcher les nombres concaténés en raison des parenthèses
            }
            for (int i = 0; i < inner.length() - 1; i++) {
                if ("+-*/".indexOf(inner.charAt(i)) != -1 && "+-*/".indexOf(inner.charAt(i + 1)) != -1) {
                    return false; // Empêcher les opérateurs consécutifs à l'intérieur des parenthèses
                }
            }
            return true;
        }

        public String meilleurSolution2(int[] nombresAleatoires, int nombreGoal) {

            ModeChiffre expressionGenerator = new ModeChiffre(); //crée une nouvelle instance de ModeChiffre
            Set<String> allExpressions = expressionGenerator.genèreExpressions(nombresAleatoires); //génère toutes les expressions possibles



            String solution = "";
            float closestDifference = Float.MAX_VALUE; //initialise la différence la plus proche à la valeur maximale d'un float
            float closestResult = 0; //initialise le résultat le plus proche à 0

            ModeChiffre evaluateur = new ModeChiffre();//crée une nouvelle instance de ModeChiffre

            for (String expr : allExpressions) { //pour chaque expression dans la liste d'expressions
                try {
                    float result = evaluateur.evaluer(expr); //calcule la valeur de l'expression
                    float difference = Math.abs(nombreGoal - result); //calcule la différence entre le goal et le résultat
                    if (difference < closestDifference) { //si la différence est inférieure à la différence la plus proche
                        closestDifference = difference; //la différence la plus proche est égale à la différence
                        closestResult = result; //le résultat le plus proche est égal au résultat
                        solution = expr; //la solution est l'expression
                    }
                } catch (Exception e) {
                    // Ignore les expressions invalides
                }
            }



            return solution + " = " + closestResult + " (Différence: " + closestDifference + ")";  //retourne la solution
        }


    }





    






