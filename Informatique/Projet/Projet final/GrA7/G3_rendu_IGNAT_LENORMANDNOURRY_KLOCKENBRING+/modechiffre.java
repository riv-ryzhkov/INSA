import java.util.ArrayList;
import java.util.List;
import java.util.Random;
import java.util.Scanner;

public class modechiffre {

    // Méthode pour générer un tirage de chiffres (6 chiffres)
    public static List<Integer> genererChiffres() {
        List<Integer> chiffres = new ArrayList<>();
        Random rand = new Random();

        // Les 6 chiffres sont générés parmi ces valeurs
        int[] valeurs = {1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 25, 50, 75, 100};

        // Ajouter 6 chiffres aléatoires à la liste
        for (int i = 0; i < 6; i++) {
            int index = rand.nextInt(valeurs.length);
            chiffres.add(valeurs[index]);
        }

        return chiffres;
    }

    // Méthode pour générer un nombre cible entre 100 et 999
    public static int genererCible() {
        Random rand = new Random();
        return 100 + rand.nextInt(900);  // Cible entre 100 et 999
    }

    // Méthode pour évaluer une expression mathématique simple
    public static double evaluerExpression(String expression) {
        double result = 0.0;

        // Remplacer les espaces pour simplifier l'expression
        expression = expression.replaceAll("\\s", "");

        try {
            // Utilisation de l'évaluation d'expressions basiques
            result = evaluer(expression);
        } catch (Exception e) {
            System.out.println("Erreur dans l'évaluation de l'expression.");
        }
        return result;
    }

    // Méthode d'évaluation d'expressions de base
    public static double evaluer(String expression) throws Exception {
        if (expression.contains("+")) {
            String[] parts = expression.split("\\+");
            return evaluer(parts[0]) + evaluer(parts[1]);
        } else if (expression.contains("-")) {
            String[] parts = expression.split("-");
            return evaluer(parts[0]) - evaluer(parts[1]);
        } else if (expression.contains("*")) {
            String[] parts = expression.split("\\*");
            return evaluer(parts[0]) * evaluer(parts[1]);
        } else if (expression.contains("/")) {
            String[] parts = expression.split("/");
            return evaluer(parts[0]) / evaluer(parts[1]);
        } else {
            // Si l'expression est un nombre simple
            return Double.parseDouble(expression);
        }
    }

    // Méthode pour vérifier si la solution est correcte
    public static boolean verifierSolution(String solution, int cible) {
        double result = evaluerExpression(solution);
        // Vérifie si la solution est suffisamment proche de la cible
        return Math.abs(result - cible) < 1e-6;
    }

    // Fonction pour demander à l'utilisateur de trouver la solution
    public static void jouer(List<Integer> chiffres, int cible) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("Voici les chiffres : " + chiffres);
        System.out.println("Le nombre cible est : " + cible);
        System.out.println("Essayez de trouver une combinaison qui donne la cible en utilisant les opérations (+, -, *, /) avec les chiffres donnés.");

        System.out.println("Entrez une solution possible : ");
        String solution = scanner.nextLine();

        // Affiche la solution donnée par l'utilisateur
        System.out.println("Votre solution : " + solution);

        // Vérification de la solution
        if (verifierSolution(solution, cible)) {
            System.out.println("Félicitations ! Vous avez trouvé la bonne solution.");
        } else {
            System.out.println("Désolé, la solution n'est pas correcte.");
        }
    }

}
