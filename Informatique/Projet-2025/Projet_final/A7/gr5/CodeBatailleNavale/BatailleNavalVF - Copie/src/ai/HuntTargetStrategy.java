package ai;

import grid.Position;
import java.util.*;
// Importe les classes utilitaires (Queue, LinkedList, Set, Random, etc.)

public class HuntTargetStrategy implements AIStrategy {
// Implémente l'interface AIStrategy : cette classe définit une stratégie d'IA concrète

    private final Queue<Position> targets = new LinkedList<>();
    // File contenant les positions prioritaires à tirer (mode ciblage)

    private Position lastHit = null;
    // Stocke la dernière position touchée (utile pour suivre un navire)

    @Override
    public Position chooseShot(Set<Position> alreadyTried) {
        // Méthode appelée pour choisir la prochaine position de tir de l'IA

        // MODE CIBLAGE : on a des cases prioritaires
        while (!targets.isEmpty()) {
            // Tant qu'il reste des positions prioritaires à tester

            Position p = targets.poll();
            // Récupère et retire la première position de la file

            if (!alreadyTried.contains(p) && p.isValid()) {
                // Vérifie que la position n'a pas déjà été testée
                // et qu'elle est bien dans les limites de la grille

                return p;
                // Si la position est valide, on la retourne comme tir choisi
            }
        }

        // MODE CHASSE : tir aléatoire
        Random random = new Random();
        // Générateur de nombres aléatoires

        Position p;
        // Variable qui va contenir la position tirée au hasard

        do {
            p = new Position(random.nextInt(10), random.nextInt(10));
            // Génère une position aléatoire dans une grille 10x10
        } while (alreadyTried.contains(p));
        // Répète tant que la position a déjà été jouée

        return p;
        // Retourne la position choisie aléatoirement
    }

    /**
     * À appeler quand un tir touche un navire
     */
    public void notifyHit(Position hitPosition) {
        // Méthode appelée par le jeu lorsqu'un tir de l'IA touche un bateau

        lastHit = hitPosition;
        // Enregistre la position du tir réussi

        // Ajout des cases adjacentes
        targets.add(new Position(hitPosition.row - 1, hitPosition.col));
        // Case au-dessus

        targets.add(new Position(hitPosition.row + 1, hitPosition.col));
        // Case en dessous

        targets.add(new Position(hitPosition.row, hitPosition.col - 1));
        // Case à gauche

        targets.add(new Position(hitPosition.row, hitPosition.col + 1));
        // Case à droite
    }

    /**
     * À appeler quand un navire est coulé
     */
    public void notifySunk() {
        // Méthode appelée lorsque le navire ciblé est entièrement coulé

        targets.clear();
        // Vide toutes les cibles prioritaires

        lastHit = null;
        // Réinitialise la dernière position touchée
    }
}

