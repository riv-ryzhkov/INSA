package ai;


import grid.Position;
import java.util.Random;
// Utilisé pour générer des nombres aléatoires
import java.util.Set;
// Collection utilisée pour stocker les positions déjà tentées (sans doublons)

public class RandomStrategy implements AIStrategy {
// Stratégie d'IA simple : tire totalement au hasard

    private final Random random = new Random();
    // Générateur de nombres aléatoires, créé une seule fois pour toute la classe

    @Override
    public Position chooseShot(Set<Position> alreadyTried) {
        // Méthode imposée par l'interface AIStrategy
        // Elle choisit une position de tir aléatoire non encore utilisée

        Position p;
        // Variable qui contiendra la position choisie

        do {
            int row = random.nextInt(10);
            // Génère un numéro de ligne aléatoire entre 0 et 9

            int col = random.nextInt(10);
            // Génère un numéro de colonne aléatoire entre 0 et 9

            p = new Position(row, col);
            // Crée une nouvelle position à partir de la ligne et de la colonne
        } while (alreadyTried.contains(p));
        // Recommence tant que la position a déjà été jouée

        return p;
        // Retourne la position choisie
    }
}
