import java.util.*;

public class SolutionOptimale {

    private static final char[] OPERATIONS = {'+', '-', '*', '/'};

    public static class Result {
        String expression;
        int value;

        public Result(String expression, int value) {
            this.expression = expression;
            this.value = value;
        }
    }

    public String trouverSolutionOptimale(int[] nombres, int cible) {
        List<Integer> nombresDisponibles = new ArrayList<>();
        for (int n : nombres) {
            nombresDisponibles.add(n);
        }

        for (int operationsCount = 1; operationsCount <= nombres.length - 1; operationsCount++) {
            Result result = trouverAvecLimiteOperations(nombresDisponibles, cible, operationsCount);
            if (result != null && result.value == cible) {
                return result.expression;
            }
        }
        return "Aucune solution trouvée";
    }

    private Result trouverAvecLimiteOperations(List<Integer> nombres, int cible, int limiteOperations) {
        if (limiteOperations == 0) {
            for (int nombre : nombres) {
                if (nombre == cible) {
                    return new Result(String.valueOf(nombre), nombre);
                }
            }
            return null;
        }

        for (int i = 0; i < nombres.size(); i++) {
            for (int j = 0; j < nombres.size(); j++) {
                if (i == j) continue;

                int a = nombres.get(i);
                int b = nombres.get(j);

                for (char op : OPERATIONS) {
                    if (op == '/' && (b == 0 || a % b != 0)) continue;
                    if (op == '-' && a <= b) continue;

                    int resultat = appliquerOperation(a, b, op);
                    if (resultat <= 0) continue;

                    List<Integer> restants = new ArrayList<>(nombres);
                    restants.remove(i > j ? i : j); // Remove the larger index first
                    restants.remove(i > j ? j : i); // Then remove the smaller index
                    restants.add(resultat);

                    Result sousResultat = trouverAvecLimiteOperations(restants, cible, limiteOperations - 1);
                    if (sousResultat != null && sousResultat.value == cible) {
                        String nouvelleExpression = "(" + a + " " + op + " " + b + ") = " + resultat;
                        if (!sousResultat.expression.equals(String.valueOf(cible))) {
                            nouvelleExpression = nouvelleExpression + " -> " + sousResultat.expression;
                        }
                        return new Result(nouvelleExpression, cible);
                    }
                }
            }
        }
        return null;
    }

    private int appliquerOperation(int a, int b, char operation) {
        return switch (operation) {
            case '+' -> a + b;
            case '-' -> a - b;
            case '*' -> a * b;
            case '/' -> a / b;
            default -> 0;
        };
    }
		// Main de test, exemple d'appel de la recherche de solution optimale
   /* public static void main(String[] args) {
        SolutionOptimale solutionOptimale = new SolutionOptimale();
        int[] nombres = {2, 3, 7, 4, 75, 50};
        int cible = 987;

        String solution = solutionOptimale.trouverSolutionOptimale(nombres, cible);
        System.out.println("Solution optimale: " + solution);
    }*/
}
