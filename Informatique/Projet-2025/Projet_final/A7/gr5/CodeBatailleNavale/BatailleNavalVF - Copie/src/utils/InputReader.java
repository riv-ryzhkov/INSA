package utils;
// Package regroupant les utilitaires pour la lecture des entrées utilisateur

import grid.Position;
import java.util.Scanner;
public class InputReader {
// Classe utilitaire pour lire les entrées utilisateur de manière sécurisée

    private static final Scanner scanner = new Scanner(System.in);
    // Scanner unique partagé par toute l'application

    //  Lecture sécurisée d'une position
    public static Position readPosition() {
        // Demande à l'utilisateur une position valide dans la grille

        while (true) {
            // Boucle jusqu'à obtenir une entrée correcte

            try {
                System.out.print("Ligne (0-9) : ");

                String rowInput = scanner.nextLine().trim();
                // Lit et nettoie l'entrée

                int row = Integer.parseInt(rowInput);
                // Convertit l'entrée en entier

                if (row < 0 || row > 9) {
                    // Vérifie que la ligne est dans les limites

                    System.out.println("❌ La ligne doit être comprise entre 0 et 9.");
                    continue;
                }

                System.out.print("Colonne (0-9) : ");

                String colInput = scanner.nextLine().trim();
                // Lit et nettoie l'entrée

                int col = Integer.parseInt(colInput);
                // Convertit l'entrée en entier

                if (col < 0 || col > 9) {
                    // Vérifie que la colonne est dans les limites

                    System.out.println("❌ La colonne doit être comprise entre 0 et 9.");
                    continue;
                }

                return new Position(row, col);
                // Retourne une position valide

            } catch (NumberFormatException e) {
                // Capture les erreurs de conversion (lettres, symboles, etc.)

                System.out.println("❌ Entrée invalide. Veuillez entrer un nombre.");

            }
        }
    }

    //  Lecture simple de texte (orientation, menu, etc.)
    public static String readLine() {
        // Lit une ligne de texte saisie par l'utilisateur

        return scanner.nextLine();
        // Retourne directement la ligne saisie
    }
}

