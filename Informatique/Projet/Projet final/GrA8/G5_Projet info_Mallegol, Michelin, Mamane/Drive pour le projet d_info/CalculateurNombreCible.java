public class CalculateurNombreCible {
    public static String atteindreCible(int[] valeurs, int cible) {
        String chemin = peutAtteindreCible(valeurs, 6, cible);
        if (!chemin.isEmpty()) {
            return "Cible atteinte : " + cible + "\nÉtapes pour atteindre la cible :\n" + chemin;
        } else {
            return "Impossible d'atteindre la cible : " + cible;
        }
    }
    private static String peutAtteindreCible(int[] valeurs, int taille, int cible) {
        /* pour vérifier si le nombre cible est atteignable le programme part de la valeur cible et essaye toutes les
        combinaisons possibles entre les valeurs disponibles et cette valeur cible avec les différentes opérations puis
        a nouveau vérifie si toutes ces combinaisons sont atteignable de le même manière jusqu'à tomber sur une combinaison
        qui donne une valeur présente dans les nombres dispos ou que toutes les combinaisons possibles aient été explorés 
        et que le nombre cible ne soit pas atteignable */
        if (taille == 0) {
            return "";
        }
        for (int i = 0; i < taille; i++) {
            int valeurActuelle = valeurs[i];
            // Cas simple : Si la valeur actuelle est égale à la cible
            if (valeurActuelle == cible) {
                return valeurActuelle + "\n"; // Étape finale
            }
            // On crée un tableau temporaire sans la valeur actuelle
            int[] reste = new int[taille - 1];
            int index = 0;
            for (int j = 0; j < taille; j++) {
                if (j != i) {
                    reste[index++] = valeurs[j];
                }
            }
            // Addition
            String resultat = peutAtteindreCible(reste, taille - 1, cible - valeurActuelle);
            if (!resultat.isEmpty()) {
                return resultat + (cible - valeurActuelle) + " + " + valeurActuelle + " = " + cible + "\n";
            }
            // Soustraction
            resultat = peutAtteindreCible(reste, taille - 1, cible + valeurActuelle);
            if (!resultat.isEmpty()) {
                return resultat + (cible + valeurActuelle) + " - " + valeurActuelle + " = " + cible + "\n";
            }
            // Soustraction dans l'autre sens
            resultat = peutAtteindreCible(reste, taille - 1, valeurActuelle - cible);
            if (!resultat.isEmpty()) {
                return resultat + valeurActuelle + " - " + (valeurActuelle - cible) + " = " + cible + "\n";
            }
            // Multiplication
            if (cible % valeurActuelle == 0) {
                resultat = peutAtteindreCible(reste, taille - 1, cible / valeurActuelle);
                if (!resultat.isEmpty()) {
                    return resultat + (cible / valeurActuelle) + " * " + valeurActuelle + " = " + cible + "\n";
                }
            }
            // Division
            if (valeurActuelle != 0) {
                resultat = peutAtteindreCible(reste, taille - 1, cible * valeurActuelle);
                if (!resultat.isEmpty()) {
                    return resultat + (cible * valeurActuelle) + " / " + valeurActuelle + " = " + cible + "\n";
                }
            }
        }
        // Si aucune combinaison ne fonctionne, retourne une chaîne vide
        return "";
    }
}