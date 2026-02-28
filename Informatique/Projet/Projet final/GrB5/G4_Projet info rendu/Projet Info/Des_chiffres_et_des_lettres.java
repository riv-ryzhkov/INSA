import java.util.Random;
import Librairie.Chiffres;
import Librairie.Lettres;
import Librairie.ScoreSystem;
import java.util.ArrayList;
import java.util.List;
import net.objecthunter.exp4j.Expression;
import net.objecthunter.exp4j.ExpressionBuilder;

public class Des_chiffres_et_des_lettres {

    public static void main(String[] args) {
        ScoreSystem scoreSystem = new ScoreSystem();
        System.out.println("Bienvenue dans le jeu Des Chiffres et des Lettres !");
        System.out.println("Joueur 1 vs Joueur 2");

        for (int m = 1; m <= 10; m++) {
            System.out.println("\nManche " + m);
            System.out.println("Score Joueur 1: " + scoreSystem.getScore(1));
            System.out.println("Score Joueur 2: " + scoreSystem.getScore(2));
            int mode = m;
            if ((mode % 2) == 0) {
                // Mode Chiffres
                System.out.println("\nMode Chiffres");
                int[] nb_visee = new int[1];
                int[] nb_aleatoire = new int[6];
                Chiffres chiffres = new Chiffres();
                String[] tabOperateur = new String[6];
                chiffres.mode_Chiffres(nb_visee, tabOperateur,nb_aleatoire);
                for (int joueur = 1; joueur <= 2; joueur++) {
                    System.out.println("\nTour du Joueur " + joueur);
                    System.out.println("Le nombre Ã  atteindre est : " + nb_visee[0]);
			        System.out.println("Voici les 6 nombres alÃ©atoires Ã  utilisÃ©s :");
                    for (int i = 0; i < 6; i++) {
                        System.out.println(nb_aleatoire[i]);
                    }
                    System.out.println("Faites votre opÃ©ration");
                    String resultat = Lire.S();
                    int result = 0;
                   try {
                        Expression exp = new ExpressionBuilder(resultat).build();
                        result = (int) exp.evaluate();
                        System.out.println("RÃ©sultat : " + result);
                    } catch (Exception e) {
                        System.out.println("Erreur dans l'Ã©valuation de l'expression : " + e.getMessage());
                    } 
                    if (result == nb_visee[0]) {
                        int pointsGagnes = scoreSystem.calculerScoreChiffres(nb_visee[0], result, joueur);
                        System.out.println("Tu as rÃ©ussi ! Points gagnÃ©s : " + pointsGagnes);
                    } else {
                        int difference = Math.abs(nb_visee[0] - result);
                        int pointsGagnes = scoreSystem.calculerScoreChiffres(nb_visee[0], result, joueur);
                        System.out.println("Tu as ratÃ© de : " + difference);
                        System.out.println("Points gagnÃ©s : " + pointsGagnes);
                        System.out.println("Une des faÃ§on de rÃ©ussir est :" + tabOperateur[5]);
                    }

                }

            } else {
                // Mode Lettres
                System.out.println("\nMode Lettres");
                String[] alphabet = new String[26];
                for (int i = 0; i < 26; i++) {
                    alphabet[i] = String.valueOf((char) ('A' + i));
                }
                String[] lettre_random = new String[10];
                boolean verification_mot = false;
                while (verification_mot==false) {
                    for (int i = 0; i < 10; i++) {
                        Random random = new Random();
                        int randomNumber = random.nextInt(26);
                        lettre_random[i] = alphabet[randomNumber];
                    }
                    Lettres lettre = new Lettres();
                    List<String> mot_Valides = new ArrayList<>();
                    lettre.verification_Lettres(lettre_random, mot_Valides, "*");
                    if (mot_Valides.isEmpty()==false) {
                        verification_mot = true;
                    }
                }
                for (int joueur = 1; joueur <= 2; joueur++) {
                    System.out.println("\nTour du Joueur " + joueur);
                    System.out.println("Voici les 10 lettres alÃ©atoires :");
                    for (int i = 0; i < 10; i++) {
                        System.out.println(lettre_random[i]);
                    }
                    System.out.println("Donnez votre mot");
                    String mot_donne = Lire.S();
                    mot_donne = mot_donne.toUpperCase();
                    Lettres lettres = new Lettres();
                    List<String> mot_Valide = new ArrayList<>();
                    boolean estValide = lettres.verification_Lettres(lettre_random, mot_Valide, mot_donne);
                    String motPlusLong = "";
                    if (!mot_Valide.isEmpty()) {
                        motPlusLong = mot_Valide.get(0);
                        for (int i = 1; i < mot_Valide.size(); i++) {
                            if (mot_Valide.get(i).length() > motPlusLong.length()) {
                                motPlusLong = mot_Valide.get(i);
                            }
                        }
                    }
                    int pointsGagnes = scoreSystem.calculerScoreLettres(mot_donne, motPlusLong, estValide, joueur);
                    if (estValide) {
                        System.out.println("Vous avez rÃ©ussi ! Points gagnÃ©s : " + pointsGagnes);
                    } else {
                        System.out.println("Vous avez ratÃ©. Points gagnÃ©s : " + pointsGagnes);
                        System.out.println("L'un des mots valides le plus long est : " + motPlusLong);
                    }

                }

            }
        }
    }
}