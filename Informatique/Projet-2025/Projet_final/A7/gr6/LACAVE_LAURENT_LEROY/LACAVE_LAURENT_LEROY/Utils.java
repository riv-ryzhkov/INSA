// Utils.java
// Fonctions utilitaires : parsing des coordonnées, lecture sécurisée d'int, conversion etc.

import java.util.Scanner;

public class Utils {
    // Convertit "A1" -> 0 (col), "J10" -> 9 etc.
    public static int parseCol(String coord) {
        if (coord == null || coord.length() < 2) throw new IllegalArgumentException("Coordonnée trop courte.");
        char letter = coord.charAt(0);
        if (letter < 'A' || letter > 'J') throw new IllegalArgumentException("Colonne invalide (A-J).");
        return letter - 'A';
    }

    // Convertit "A1" -> 0 (row). Accepte 1-10.
    public static int parseRow(String coord) {
        if (coord == null || coord.length() < 2) throw new IllegalArgumentException("Coordonnée trop courte.");
        String numPart = coord.substring(1);
        try {
            int num = Integer.parseInt(numPart);
            if (num < 1 || num > 10) throw new IllegalArgumentException("Ligne invalide (1-10).");
            return num - 1;
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("Format de ligne invalide.");
        }
    }

    // lit un int dans un intervalle [min, max] avec gestion d'erreurs
    public static int readIntInRange(Scanner scanner, int min, int max) {
        while (true) {
            String s = scanner.nextLine().trim();
            try {
                int v = Integer.parseInt(s);
                if (v < min || v > max) {
                    System.out.print("Entier entre " + min + " et " + max + " requis : ");
                    continue;
                }
                return v;
            } catch (NumberFormatException e) {
                System.out.print("Entier requis : ");
            }
        }
    }

    // convertit indices en "A1" format
    public static String coordToString(int r, int c) {
        char col = (char)('A' + c);
        return "" + col + (r + 1);
    }
}
