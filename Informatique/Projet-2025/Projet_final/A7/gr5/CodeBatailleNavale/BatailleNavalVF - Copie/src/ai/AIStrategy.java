package ai;

import grid.Position;
import java.util.Set;
// Importe l'interface Set pour stocker une collection sans doublons

public interface AIStrategy {
// Déclare une interface : elle définit un contrat que toutes les stratégies d'IA devront respecter

    Position chooseShot(Set<Position> alreadyTried);
    // Méthode que toute stratégie d'IA devra implémenter
    // Elle retourne une Position correspondant au tir choisi par l'IA
    // Le paramètre alreadyTried contient toutes les positions déjà testées
    // Cela permet d'éviter que l'IA tire deux fois au même endroit
}
