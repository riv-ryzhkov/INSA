package Librairie;

public class ScoreSystem {
    int scoreJoueur1 = 0;
    int scoreJoueur2 = 0;
    int POINTS_REUSSITE_EXACT_CHIFFRES = 20;
    int POINTS_BASE_LETTRES = 0;
    int POINTS_BONUS_PAR_LETTRE = 2;

    // Ajoute des points au joueur spécifié
    public void ajouterPointsJoueur(int joueur, int points) {
        if (joueur == 1) {
            scoreJoueur1 += points;
        } else if (joueur == 2) {
            scoreJoueur2 += points;
        }
    }

    // Méthode pour obtenir le score d'un joueur
    public int getScore(int joueur) {
        if (joueur == 1) {
            return scoreJoueur1;
        } else if (joueur == 2) {
            return scoreJoueur2;
        } else {
            return 0; // Retourne 0 si le joueur n'est pas 1 ou 2
        }
    }

    public int calculerScoreChiffres(int nombreCible, int resultatJoueur, int joueur) {
        int points = 0;
        int difference = Math.abs(nombreCible - resultatJoueur);  // Utiliser la valeur absolue pour éviter les résultats négatifs
    
        // Si la différence est 0, score parfait
        if (difference == 0) {
            points = POINTS_REUSSITE_EXACT_CHIFFRES;
        } 
        // Si la différence est faible, on calcule un score basé sur la proximité
        else if (difference <= 10) {
            points = (int) (POINTS_REUSSITE_EXACT_CHIFFRES - (difference / 2.0));
        } 
        // Si la différence est plus grande, appliquer une pénalité plus strict
        else if (difference <= 20) {
            points = (int) (POINTS_REUSSITE_EXACT_CHIFFRES - (difference / 3.0));
        } 
        // Si la différence dépasse 20, attribuer un score minimum
        else {
            points = 0;
        }
    
        // Assurer que le score ne soit jamais négatif
        if (points < 0) {
            points = 0;
        }
    
        // Ajouter les points au joueur
        if (joueur == 1) {
            scoreJoueur1 += points;
        } else {
            scoreJoueur2 += points;
        }
    
        return points;
    }
    
    public int calculerScoreLettres(String motJoueur, String motPlusLong, boolean estValide, int joueur) {
        int points = 0;

        if (estValide) {
            points = 5;

            if (motJoueur.length() == motPlusLong.length()) {
                points = 20;
            } else {
                int difference = motPlusLong.length() - motJoueur.length();
                points = Math.max(0, points + (5 - (difference * 2)));
            }
        }

        return points;
    }

    public int determinerGagnant() {
        if (scoreJoueur1 > scoreJoueur2) {
            return 1;
        } else if (scoreJoueur2 > scoreJoueur1) {
            return 2;
        } else {
            return 0;
        }
    }
}
