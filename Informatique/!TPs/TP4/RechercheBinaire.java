public class RechercheBinaire {

    // Méthode pour effectuer une recherche binaire
    public static int rechercheBinaire(int[] tableau, int valeurRecherchee) {
        int gauche = 0; // Index de gauche
        int droite = tableau.length - 1; // Index de droite

        // Tant que l'index de gauche est inférieur ou égal à l'index de droite
        while (gauche <= droite) {
            int milieu = gauche + (droite - gauche) / 2; // Calculer l'index du milieu

            // Vérifier si la valeur recherchée est présente à l'index du milieu
            if (tableau[milieu] == valeurRecherchee) {
                return milieu; // La valeur a été trouvée, retourner l'index
            }

            // Si la valeur recherchée est plus grande, ignorer la moitié gauche
            if (tableau[milieu] < valeurRecherchee) {
                gauche = milieu + 1;
            }
            // Si la valeur recherchée est plus petite, ignorer la moitié droite
            else {
                droite = milieu - 1;
            }
        }

        return -1; // La valeur n'a pas été trouvée dans le tableau
    }

    public static void main(String[] args) {
        int[] tableau = {1, 2, 3, 4, 5, 6, 7, 8, 9, 10}; // Tableau trié
        int valeurRecherchee = 8; // Valeur à rechercher

        // Appel de la méthode de recherche binaire
        int resultat = rechercheBinaire(tableau, valeurRecherchee);

        // Affichage du résultat
        if (resultat == -1) {
            System.out.println("Valeur non trouvée dans le tableau.");
        } else {
            System.out.println("Valeur trouvée à l'index : " + resultat);
        }
    }
}
