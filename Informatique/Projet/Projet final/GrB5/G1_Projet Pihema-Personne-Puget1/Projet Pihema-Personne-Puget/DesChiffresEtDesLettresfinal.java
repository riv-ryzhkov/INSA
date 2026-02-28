import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;

public class DesChiffresEtDesLettresfinal {

        public static String texteFenetre1 = ""; // Variable pour stocker le texte entré dans la fenêtre 1
        public static String texteFenetre2 = ""; // Variable pour stocker le texte entré dans la fenêtre 2
        public static int ScoreJoueur2;
        public static int ScoreJoueur1;
        public static int taille;
        public static boolean continuer;
        public static int[] timeLeft1 = { 40 }; // Le temps initial en secondes
        public static String[] DicoValide = new String[22740]; // Dictionaire trié
        public static int NombreMotsValides = 0; // Nombre de mots dans le nouveau dictionnaire

        public static void Chiffres(String Nom_Joueur1, String Nom_Joueur2) throws InterruptedException {
                int chiffrerecherché, i, valide, choix;
                int[] chiffresutilisables = new int[6];
                int[] possibilités = new int[100000000];
                String[] solutionoptimalechiffre = new String[1];
                // on choisit un chiffre entre 101 et 999
                chiffrerecherché = (int) (Math.random() * 898 + 101);
                valide = 0;
                // on crée un tableau avec les contraintes données, jusqu'à ce que le tableau
                // nous permette d'atteindre le chiffre cible
                while (valide != 1) {
                        for (i = 0; i <= 5; i += 1) {
                                choix = (int) (Math.random() * 14);
                                if (choix <= 10) {
                                        chiffresutilisables[i] = choix;
                                } else {
                                        switch (choix) {
                                                case 11: {
                                                        chiffresutilisables[i] = 25;
                                                        break;
                                                }
                                                case 12: {
                                                        chiffresutilisables[i] = 50;
                                                        break;
                                                }
                                                case 13: {
                                                        chiffresutilisables[i] = 75;
                                                        break;
                                                }
                                                case 14: {
                                                        chiffresutilisables[i] = 100;
                                                        break;
                                                }
                                        }
                                }
                        }
                        // cette étape nous permet de vérifier si le tableau proposé atteint le chiffre
                        // cible, avec la fonction vérification
                        valide = Vérification(chiffresutilisables, chiffrerecherché, solutionoptimalechiffre,
                                        possibilités);
                }
                System.out.println();
                System.out.println(chiffrerecherché);
                for (i = 0; i <= 5; i += 1) {
                        System.out.print("|" + chiffresutilisables[i] + "|");

                }
                System.out.println();
                texteFenetre1 = "";
                texteFenetre2 = "";
                DeuxFenetresAvecVariables(Nom_Joueur1, Nom_Joueur2); // Prendre les réponses des joueurs
                while ((texteFenetre1 == "" || texteFenetre2 == "") && timeLeft1[0] != 0) {
                        try {
                                Thread.sleep(100);
                        } catch (InterruptedException e) {
                                // Auto-generated catch block
                                e.printStackTrace();
                        } // attente de la réponse des deux joueurs
                }
                System.out.print("\033[H\033[2J"); // Ligne qui vide le terminal pour raison estétique (Envoie une
                                                   // séquence d'échappement ANSI pour effacer l'écran dans un terminal)
                int v1 = 0; // Verifications des réponses et distribution des points
                if (texteFenetre1 != ""){
                for (int j = 0; j < taille; j++) {
                        if (possibilités[j] == Integer.parseInt(texteFenetre1)) {
                                v1 = 1;
                        }
                }
                if (v1 == 1) {
                        System.out.println("La réponse de " + Nom_Joueur1 + " est acceptée");
                        if (Math.abs(chiffrerecherché - Integer.parseInt(texteFenetre1)) == 0) {
                                System.out.println(Nom_Joueur1 + " gagne 10 points");
                                ScoreJoueur1 = ScoreJoueur1 + 10;
                        } else if (Math.abs(chiffrerecherché - Integer.parseInt(texteFenetre1)) < 10) {
                                System.out.println(Nom_Joueur1 + " gagne 5 points");
                                ScoreJoueur1 = ScoreJoueur1 + 5;
                        } else if (Math.abs(chiffrerecherché - Integer.parseInt(texteFenetre1)) < 20) {
                                System.out.println(Nom_Joueur1 + " gagne 3 points");
                                ScoreJoueur1 = ScoreJoueur1 + 3;
                        } else {
                                System.out.println(Nom_Joueur1 + " ne gagne pas de points");
                        }
                } else {
                        System.out.println("La réponse de " + Nom_Joueur1 + " n'est pas possible");
                }
			}

                int v2 = 0;
                if (texteFenetre2 != ""){
                for (int k = 0; k < taille; k++) {
                        if (possibilités[k] == Integer.parseInt(texteFenetre2)) {
                                v2 = 1;
                        }
                }
                if (v2 == 1) {
                        System.out.println("La réponse de " + Nom_Joueur2 + " est acceptée");
                        if (Math.abs(chiffrerecherché - Integer.parseInt(texteFenetre2)) == 0) {
                                System.out.println(Nom_Joueur2 + " gagne 10 points");
                                ScoreJoueur2 = ScoreJoueur2 + 10;
                        } else if (Math.abs(chiffrerecherché - Integer.parseInt(texteFenetre2)) < 10) {
                                System.out.println(Nom_Joueur2 + " gagne 5 points");
                                ScoreJoueur2 = ScoreJoueur2 + 5;
                        } else if (Math.abs(chiffrerecherché - Integer.parseInt(texteFenetre2)) < 20) {
                                System.out.println(Nom_Joueur2 + " gagne 3 points");
                                ScoreJoueur2 = ScoreJoueur2 + 3;
                        } else {
                                System.out.println(Nom_Joueur2 + " ne gagne pas de points");
                        }
                } else {
                        System.out.println("La réponse de " + Nom_Joueur2 + " n'est pas possible");
                }
			}
                System.out.println("la solution optimale est : "+solutionoptimalechiffre[0]);
                System.out.println("Score actuel :\n" + Nom_Joueur1 + " : " + ScoreJoueur1 + "\n"+ Nom_Joueur2 + " : " + ScoreJoueur2); // Score général apres la manche
				System.out.println();
                Thread.sleep(4000); // Attend 4 sec avant de lancer la suite du programme
                continuer = true;
        }

        // fonction de vérification
        public static int Vérification(int[] Tableauchiffres, int chiffrecherché, String[] solutionoptimale,
        int[] possibilités) {
                int Valide, i, j, rappel, a;
                String rappelsolution;
                String[] solution = new String[100000000];
                for (i = 0; i <= 100000000 - 1; i += 1) {
                        possibilités[i] = 0;
                }
                Valide = 0;
                taille = 0;
                for (i = 0; i <= 5; i += 1) {
                        for (j = 0; j <= 5; j += 1) {
                                if (i != j) {
                                        possibilités[taille] = Tableauchiffres[i] + Tableauchiffres[j];
                                        solution[taille] = Tableauchiffres[i] + "+" + Tableauchiffres[j];
                                        rappelsolution = solution[taille];
                                        rappel = possibilités[taille];
                                        taille = taille + 1;
                                        Hérédité(Tableauchiffres, i, j, rappel, possibilités, solution, rappelsolution);
                                        possibilités[taille] = Tableauchiffres[i] - Tableauchiffres[j];
                                        solution[taille] = Tableauchiffres[i] + "-" + Tableauchiffres[j];
                                        rappelsolution = solution[taille];
                                        rappel = possibilités[taille];
                                        taille = taille + 1;
                                        Hérédité(Tableauchiffres, i, j, rappel, possibilités, solution, rappelsolution);
                                        possibilités[taille] = -Tableauchiffres[i] + Tableauchiffres[j];
                                        solution[taille] = Tableauchiffres[j] + "-" + Tableauchiffres[i];
                                        rappelsolution = solution[taille];
                                        rappel = possibilités[taille];
                                        taille = taille + 1;
                                        Hérédité(Tableauchiffres, i, j, rappel, possibilités, solution, rappelsolution);
                                        possibilités[taille] = Tableauchiffres[i] * Tableauchiffres[j];
                                        solution[taille] = Tableauchiffres[i] + "*" + Tableauchiffres[j];
                                        rappelsolution = solution[taille];
                                        rappel = possibilités[taille];
                                        taille = taille + 1;
                                        Hérédité(Tableauchiffres, i, j, rappel, possibilités, solution, rappelsolution);
                                        if (Tableauchiffres[j] != 0) {
                                                if (Tableauchiffres[i] % Tableauchiffres[j] == 0) {
                                                        possibilités[taille] = Tableauchiffres[i] / Tableauchiffres[j];
                                                        solution[taille] = Tableauchiffres[i] + "/"
                                                                        + Tableauchiffres[j];
                                                        rappelsolution = solution[taille];
                                                        rappel = possibilités[taille];
                                                        taille = taille + 1;
                                                        Hérédité(Tableauchiffres, i, j, rappel, possibilités, solution,
                                                                        rappelsolution);
                                                }
                                        }
                                        if (Tableauchiffres[i] != 0) {
                                                if (Tableauchiffres[j] % Tableauchiffres[i] == 0) {
                                                        possibilités[taille] = Tableauchiffres[j] / Tableauchiffres[i];
                                                        solution[taille] = Tableauchiffres[j] + "/"
                                                                        + Tableauchiffres[i];
                                                        rappelsolution = solution[taille];
                                                        rappel = possibilités[taille];
                                                        taille = taille + 1;
                                                        Hérédité(Tableauchiffres, i, j, rappel, possibilités, solution,
                                                                        rappelsolution);
                                                }
                                        }
                                }
                        }
                }
                for (a = 0; a <= taille - 1; a += 1) {
                        if (possibilités[a] == chiffrecherché) {
                                Valide = 1;
                                solutionoptimale[0] = solution[a];
                                break;
                        }
                }
                return Valide;
        }

        // première procédure pour répéter les opérations aux résultats donner par la
        // fonction
        public static void Hérédité(int[] Tableauchiffres, int i, int j, int rappel, int[] possibilités,
                        String[] solution, String rappelsolution) {
                int k, rappel1;
                String rappelsolution1;
                for (k = 0; k <= 5; k += 1) {
                        if ((i != k) && (j != k)) {
                                possibilités[taille] = rappel + Tableauchiffres[k];
                                solution[taille] = "(" + rappelsolution + ")" + "+" + Tableauchiffres[k];
                                rappelsolution1 = solution[taille];
                                rappel1 = possibilités[taille];
                                taille = taille + 1;
                                Hérédité2(Tableauchiffres, i, j, k, rappel1, rappel, possibilités, solution,
                                                rappelsolution1, rappelsolution);
                                possibilités[taille] = rappel - Tableauchiffres[k];
                                solution[taille] = "(" + rappelsolution + ")" + "-" + Tableauchiffres[k];
                                rappelsolution1 = solution[taille];
                                rappel1 = possibilités[taille];
                                taille = taille + 1;
                                Hérédité2(Tableauchiffres, i, j, k, rappel1, rappel, possibilités, solution,
                                                rappelsolution1, rappelsolution);
                                possibilités[taille] = -rappel + Tableauchiffres[k];
                                solution[taille] = Tableauchiffres[k] + "-" + "(" + rappelsolution + ")";
                                rappelsolution1 = solution[taille];
                                rappel1 = possibilités[taille];
                                taille = taille + 1;
                                Hérédité2(Tableauchiffres, i, j, k, rappel1, rappel, possibilités, solution,
                                                rappelsolution1, rappelsolution);
                                possibilités[taille] = rappel * Tableauchiffres[k];
                                solution[taille] = "(" + rappelsolution + ")" + "*" + Tableauchiffres[k];
                                rappelsolution1 = solution[taille];
                                rappel1 = possibilités[taille];
                                taille = taille + 1;
                                Hérédité2(Tableauchiffres, i, j, k, rappel1, rappel, possibilités, solution,
                                                rappelsolution1, rappelsolution);
                                if (Tableauchiffres[k] != 0) {
                                        if (rappel % Tableauchiffres[k] == 0) {
                                                possibilités[taille] = rappel / Tableauchiffres[k];
                                                solution[taille] = "(" + rappelsolution + ")" + "/"
                                                                + Tableauchiffres[k];
                                                rappelsolution1 = solution[taille];
                                                rappel1 = possibilités[taille];
                                                taille = taille + 1;
                                                Hérédité2(Tableauchiffres, i, j, k, rappel1, rappel, possibilités,
                                                                solution, rappelsolution1, rappelsolution);
                                        }
                                }
                                if (rappel != 0) {
                                        if (Tableauchiffres[k] % rappel == 0) {
                                                possibilités[taille] = Tableauchiffres[k] / rappel;
                                                solution[taille] = Tableauchiffres[k] + "/" + "(" + rappelsolution
                                                                + ")";
                                                rappelsolution1 = solution[taille];
                                                rappel1 = possibilités[taille];
                                                taille = taille + 1;
                                                Hérédité2(Tableauchiffres, i, j, k, rappel1, rappel, possibilités,
                                                                solution, rappelsolution1, rappelsolution);
                                        }
                                }
                        }
                }
        }

        // deuxième procédure pour répéter une nouvelle fois les opérations
        public static void Hérédité2(int[] Tableauchiffres, int i, int j, int k, int rappel1, int rappel,
                        int[] possibilités, String[] solution, String rappelsolution1, String rappelsolution) {
                int l, rappel2;
                String rappelsolution2;
                for (l = 0; l <= 5; l += 1) {
                        if ((i != l) && (j != l) && (l != k)) {
                                possibilités[taille] = rappel1 + Tableauchiffres[l];
                                solution[taille] = "(" + rappelsolution1 + ")" + "+" + Tableauchiffres[l];
                                rappelsolution2 = solution[taille];
                                rappel2 = possibilités[taille];
                                taille = taille + 1;
                                Hérédité3(Tableauchiffres, i, j, k, l, rappel2, rappel1, possibilités, solution,
                                                rappelsolution2, rappelsolution1);
                                possibilités[taille] = rappel1 - Tableauchiffres[l];
                                solution[taille] = "(" + rappelsolution1 + ")" + "-" + Tableauchiffres[l];
                                rappelsolution2 = solution[taille];
                                rappel2 = possibilités[taille];
                                taille = taille + 1;
                                Hérédité3(Tableauchiffres, i, j, k, l, rappel2, rappel1, possibilités, solution,
                                                rappelsolution2, rappelsolution1);
                                possibilités[taille] = -rappel1 + Tableauchiffres[l];
                                solution[taille] = Tableauchiffres[l] + "-" + "(" + rappelsolution1 + ")";
                                rappelsolution2 = solution[taille];
                                rappel2 = possibilités[taille];
                                taille = taille + 1;
                                Hérédité3(Tableauchiffres, i, j, k, l, rappel2, rappel1, possibilités, solution,
                                                rappelsolution2, rappelsolution1);
                                possibilités[taille] = rappel1 * Tableauchiffres[l];
                                solution[taille] = "(" + rappelsolution1 + ")" + "*" + Tableauchiffres[l];
                                rappelsolution2 = solution[taille];
                                rappel2 = possibilités[taille];
                                taille = taille + 1;
                                Hérédité3(Tableauchiffres, i, j, k, l, rappel2, rappel1, possibilités, solution,
                                                rappelsolution2, rappelsolution1);
                                possibilités[taille] = rappel * (Tableauchiffres[l] + Tableauchiffres[k]);
                                solution[taille] = "(" + rappelsolution + ")" + "*" + "(" + Tableauchiffres[l] + "+"
                                                + Tableauchiffres[k] + ")";
                                rappelsolution2 = solution[taille];
                                rappel2 = possibilités[taille];
                                taille = taille + 1;
                                Hérédité3(Tableauchiffres, i, j, k, l, rappel2, rappel1, possibilités, solution,
                                                rappelsolution2, rappelsolution1);
                                possibilités[taille] = rappel * (Tableauchiffres[l] - Tableauchiffres[k]);
                                solution[taille] = "(" + rappelsolution + ")" + "*" + "(" + Tableauchiffres[l] + "-"
                                                + Tableauchiffres[k] + ")";
                                rappelsolution2 = solution[taille];
                                rappel2 = possibilités[taille];
                                taille = taille + 1;
                                Hérédité3(Tableauchiffres, i, j, k, l, rappel2, rappel1, possibilités, solution,
                                                rappelsolution2, rappelsolution1);
                                possibilités[taille] = rappel * (-Tableauchiffres[l] + Tableauchiffres[k]);
                                solution[taille] = "(" + rappelsolution + ")" + "*" + "(" + Tableauchiffres[k] + "-"
                                                + Tableauchiffres[l] + ")";
                                rappelsolution2 = solution[taille];
                                rappel2 = possibilités[taille];
                                taille = taille + 1;
                                Hérédité3(Tableauchiffres, i, j, k, l, rappel2, rappel1, possibilités, solution,
                                                rappelsolution2, rappelsolution1);
                                if ((Tableauchiffres[k] + Tableauchiffres[l]) != 0) {
                                        if (rappel % (Tableauchiffres[k] + Tableauchiffres[l]) == 0) {
                                                possibilités[taille] = rappel
                                                                / (Tableauchiffres[k] + Tableauchiffres[l]);
                                                solution[taille] = "(" + rappelsolution + ")" + "/" + "("
                                                                + Tableauchiffres[l] + "+" + Tableauchiffres[k] + ")";
                                                rappelsolution2 = solution[taille];
                                                rappel2 = possibilités[taille];
                                                taille = taille + 1;
                                                Hérédité3(Tableauchiffres, i, j, k, l, rappel2, rappel1, possibilités,
                                                                solution, rappelsolution2, rappelsolution1);
                                        }
                                }
                                if ((Tableauchiffres[k] - Tableauchiffres[l]) != 0) {
                                        if (rappel % (Tableauchiffres[k] - Tableauchiffres[l]) == 0) {
                                                possibilités[taille] = rappel
                                                                / (Tableauchiffres[k] - Tableauchiffres[l]);
                                                solution[taille] = "(" + rappelsolution + ")" + "/" + "("
                                                                + Tableauchiffres[k] + "-" + Tableauchiffres[l] + ")";
                                                rappelsolution2 = solution[taille];
                                                rappel2 = possibilités[taille];
                                                taille = taille + 1;
                                                Hérédité3(Tableauchiffres, i, j, k, l, rappel2, rappel1, possibilités,
                                                                solution, rappelsolution2, rappelsolution1);
                                        }
                                }
                                if ((-Tableauchiffres[k] + Tableauchiffres[l]) != 0) {
                                        if (rappel % (-Tableauchiffres[k] + Tableauchiffres[l]) == 0) {
                                                possibilités[taille] = rappel
                                                                / (-Tableauchiffres[k] + Tableauchiffres[l]);
                                                solution[taille] = "(" + rappelsolution + ")" + "/" + "("
                                                                + Tableauchiffres[l] + "-" + Tableauchiffres[k] + ")";
                                                rappelsolution2 = solution[taille];
                                                rappel2 = possibilités[taille];
                                                taille = taille + 1;
                                                Hérédité3(Tableauchiffres, i, j, k, l, rappel2, rappel1, possibilités,
                                                                solution, rappelsolution2, rappelsolution1);
                                        }
                                }
                                if (Tableauchiffres[l] != 0) {
                                        if (rappel1 % Tableauchiffres[l] == 0) {
                                                possibilités[taille] = rappel1 / Tableauchiffres[l];
                                                solution[taille] = "(" + rappelsolution1 + ")" + "/"
                                                                + Tableauchiffres[l];
                                                rappelsolution2 = solution[taille];
                                                rappel2 = possibilités[taille];
                                                taille = taille + 1;
                                                Hérédité3(Tableauchiffres, i, j, k, l, rappel2, rappel1, possibilités,
                                                                solution, rappelsolution2, rappelsolution1);
                                        }
                                }
                                if (rappel1 != 0) {
                                        if (Tableauchiffres[l] % rappel1 == 0) {
                                                possibilités[taille] = Tableauchiffres[l] / rappel1;
                                                solution[taille] = Tableauchiffres[l] + "/" + "(" + rappelsolution1
                                                                + ")";
                                                rappelsolution2 = solution[taille];
                                                rappel2 = possibilités[taille];
                                                taille = taille + 1;
                                                Hérédité3(Tableauchiffres, i, j, k, l, rappel2, rappel1, possibilités,
                                                                solution, rappelsolution2, rappelsolution1);
                                        }
                                }
                        }
                }
        }

        // troisième procédure
        public static void Hérédité3(int[] Tableauchiffres, int i, int j, int k, int l, int rappel2, int rappel1,
                        int[] possibilités, String[] solution, String rappelsolution2, String rappelsolution1) {
                int m, rappel3;
                String rappelsolution3;
                for (m = 0; m <= 5; m += 1) {
                        if ((m != i) && (m != j) && (m != k) && (m != l)) {
                                possibilités[taille] = rappel2 + Tableauchiffres[m];
                                solution[taille] = "(" + rappelsolution2 + ")" + "+" + Tableauchiffres[m];
                                rappelsolution3 = solution[taille];
                                rappel3 = possibilités[taille];
                                taille = taille + 1;
                                Opérations(Tableauchiffres, i, j, k, l, m, rappel3, rappel2, rappel1, possibilités,
                                                solution, rappelsolution3, rappelsolution2, rappelsolution1);
                                possibilités[taille] = rappel2 - Tableauchiffres[m];
                                solution[taille] = "(" + rappelsolution2 + ")" + "-" + Tableauchiffres[m];
                                rappelsolution3 = solution[taille];
                                rappel3 = possibilités[taille];
                                taille = taille + 1;
                                Opérations(Tableauchiffres, i, j, k, l, m, rappel3, rappel2, rappel1, possibilités,
                                                solution, rappelsolution3, rappelsolution2, rappelsolution1);
                                possibilités[taille] = -rappel2 + Tableauchiffres[m];
                                solution[taille] = Tableauchiffres[m] + "-" + "(" + rappelsolution2 + ")";
                                rappelsolution3 = solution[taille];
                                rappel3 = possibilités[taille];
                                taille = taille + 1;
                                Opérations(Tableauchiffres, i, j, k, l, m, rappel3, rappel2, rappel1, possibilités,
                                                solution, rappelsolution3, rappelsolution2, rappelsolution1);
                                possibilités[taille] = rappel2 * Tableauchiffres[m];
                                solution[taille] = "(" + rappelsolution2 + ")" + "*" + Tableauchiffres[m];
                                rappelsolution3 = solution[taille];
                                rappel3 = possibilités[taille];
                                taille = taille + 1;
                                Opérations(Tableauchiffres, i, j, k, l, m, rappel3, rappel2, rappel1, possibilités,
                                                solution, rappelsolution3, rappelsolution2, rappelsolution1);
                                possibilités[taille] = rappel1 * (Tableauchiffres[l] + Tableauchiffres[m]);
                                solution[taille] = "(" + rappelsolution1 + ")" + "*" + "(" + Tableauchiffres[l] + "+"
                                                + Tableauchiffres[m] + ")";
                                rappelsolution3 = solution[taille];
                                rappel3 = possibilités[taille];
                                taille = taille + 1;
                                Opérations(Tableauchiffres, i, j, k, l, m, rappel3, rappel2, rappel1, possibilités,
                                                solution, rappelsolution3, rappelsolution2, rappelsolution1);
                                possibilités[taille] = rappel1 * (Tableauchiffres[l] - Tableauchiffres[m]);
                                solution[taille] = "(" + rappelsolution1 + ")" + "*" + "(" + Tableauchiffres[l] + "-"
                                                + Tableauchiffres[m] + ")";
                                rappelsolution3 = solution[taille];
                                rappel3 = possibilités[taille];
                                taille = taille + 1;
                                Opérations(Tableauchiffres, i, j, k, l, m, rappel3, rappel2, rappel1, possibilités,
                                                solution, rappelsolution3, rappelsolution2, rappelsolution1);
                                possibilités[taille] = rappel1 * (-Tableauchiffres[l] + Tableauchiffres[m]);
                                solution[taille] = "(" + rappelsolution1 + ")" + "*" + "(" + Tableauchiffres[m] + "-"
                                                + Tableauchiffres[l] + ")";
                                rappelsolution3 = solution[taille];
                                rappel3 = possibilités[taille];
                                taille = taille + 1;
                                Opérations(Tableauchiffres, i, j, k, l, m, rappel3, rappel2, rappel1, possibilités,
                                                solution, rappelsolution3, rappelsolution2, rappelsolution1);
                                if ((Tableauchiffres[m] + Tableauchiffres[l]) != 0) {
                                        if (rappel1 % (Tableauchiffres[m] + Tableauchiffres[l]) == 0) {
                                                possibilités[taille] = rappel1
                                                                / (Tableauchiffres[m] + Tableauchiffres[l]);
                                                solution[taille] = "(" + rappelsolution1 + ")" + "/" + "("
                                                                + Tableauchiffres[l] + "+" + Tableauchiffres[m] + ")";
                                                rappelsolution3 = solution[taille];
                                                rappel3 = possibilités[taille];
                                                taille = taille + 1;
                                                Opérations(Tableauchiffres, i, j, k, l, m, rappel3, rappel2, rappel1,
                                                                possibilités, solution, rappelsolution3,
                                                                rappelsolution2, rappelsolution1);
                                        }
                                }
                                if ((Tableauchiffres[m] - Tableauchiffres[l]) != 0) {
                                        if (rappel1 % (Tableauchiffres[m] - Tableauchiffres[l]) == 0) {
                                                possibilités[taille] = rappel1
                                                                / (Tableauchiffres[m] - Tableauchiffres[l]);
                                                solution[taille] = "(" + rappelsolution1 + ")" + "/" + "("
                                                                + Tableauchiffres[m] + "-" + Tableauchiffres[l] + ")";
                                                rappelsolution3 = solution[taille];
                                                rappel3 = possibilités[taille];
                                                taille = taille + 1;
                                                Opérations(Tableauchiffres, i, j, k, l, m, rappel3, rappel2, rappel1,
                                                                possibilités, solution, rappelsolution3,
                                                                rappelsolution2, rappelsolution1);
                                        }
                                }
                                if ((-Tableauchiffres[m] + Tableauchiffres[l]) != 0) {
                                        if (rappel1 % (-Tableauchiffres[m] + Tableauchiffres[l]) == 0) {
                                                possibilités[taille] = rappel1
                                                                / (-Tableauchiffres[m] + Tableauchiffres[l]);
                                                solution[taille] = "(" + rappelsolution1 + ")" + "/" + "("
                                                                + Tableauchiffres[l] + "-" + Tableauchiffres[m] + ")";
                                                rappelsolution3 = solution[taille];
                                                rappel3 = possibilités[taille];
                                                taille = taille + 1;
                                                Opérations(Tableauchiffres, i, j, k, l, m, rappel3, rappel2, rappel1,
                                                                possibilités, solution, rappelsolution3,
                                                                rappelsolution2, rappelsolution1);
                                        }
                                }
                                if (rappel1 != 0) {
                                        if ((Tableauchiffres[m] + Tableauchiffres[l]) % rappel1 == 0) {
                                                possibilités[taille] = (Tableauchiffres[m] + Tableauchiffres[l])
                                                                / rappel1;
                                                solution[taille] = "(" + Tableauchiffres[l] + "+" + Tableauchiffres[m]
                                                                + ")" + "/" + "(" + rappelsolution1 + ")";
                                                rappelsolution3 = solution[taille];
                                                rappel3 = possibilités[taille];
                                                taille = taille + 1;
                                                Opérations(Tableauchiffres, i, j, k, l, m, rappel3, rappel2, rappel1,
                                                                possibilités, solution, rappelsolution3,
                                                                rappelsolution2, rappelsolution1);
                                        }
                                }
                                if (rappel1 != 0) {
                                        if ((Tableauchiffres[m] - Tableauchiffres[l]) % rappel1 == 0) {
                                                possibilités[taille] = (Tableauchiffres[m] - Tableauchiffres[l])
                                                                / rappel1;
                                                solution[taille] = "(" + Tableauchiffres[m] + "-" + Tableauchiffres[l]
                                                                + ")" + "/" + "(" + rappelsolution1 + ")";
                                                rappelsolution3 = solution[taille];
                                                rappel3 = possibilités[taille];
                                                taille = taille + 1;
                                                Opérations(Tableauchiffres, i, j, k, l, m, rappel3, rappel2, rappel1,
                                                                possibilités, solution, rappelsolution3,
                                                                rappelsolution2, rappelsolution1);
                                        }
                                }
                                if (rappel1 != 0) {
                                        if ((-Tableauchiffres[m] + Tableauchiffres[l]) % rappel1 == 0) {
                                                possibilités[taille] = (-Tableauchiffres[m] + Tableauchiffres[l])
                                                                / rappel1;
                                                solution[taille] = "(" + Tableauchiffres[l] + "-" + Tableauchiffres[m]
                                                                + ")" + "/" + "(" + rappelsolution1 + ")";
                                                rappelsolution3 = solution[taille];
                                                rappel3 = possibilités[taille];
                                                taille = taille + 1;
                                                Opérations(Tableauchiffres, i, j, k, l, m, rappel3, rappel2, rappel1,
                                                                possibilités, solution, rappelsolution3,
                                                                rappelsolution2, rappelsolution1);
                                        }
                                }
                                if (Tableauchiffres[m] != 0) {
                                        if (rappel2 % Tableauchiffres[m] == 0) {
                                                possibilités[taille] = rappel2 / Tableauchiffres[m];
                                                solution[taille] = "(" + rappelsolution2 + ")" + "/"
                                                                + Tableauchiffres[m];
                                                rappelsolution3 = solution[taille];
                                                rappel3 = possibilités[taille];
                                                taille = taille + 1;
                                                Opérations(Tableauchiffres, i, j, k, l, m, rappel3, rappel2, rappel1,
                                                                possibilités, solution, rappelsolution3,
                                                                rappelsolution2, rappelsolution1);
                                        }
                                }
                                if (rappel2 != 0) {
                                        if (Tableauchiffres[m] % rappel2 == 0) {
                                                possibilités[taille] = Tableauchiffres[m] / rappel2;
                                                solution[taille] = Tableauchiffres[m] + "/" + "(" + rappelsolution2
                                                                + ")";
                                                rappelsolution3 = solution[taille];
                                                rappel3 = possibilités[taille];
                                                taille = taille + 1;
                                                Opérations(Tableauchiffres, i, j, k, l, m, rappel3, rappel2, rappel1,
                                                                possibilités, solution, rappelsolution3,
                                                                rappelsolution2, rappelsolution1);
                                        }
                                }
                        }
                }
        }

        // dernière procédure
        public static void Opérations(int[] Tableauchiffres, int i, int j, int k, int l, int m, int rappel3,
                        int rappel2, int rappel1, int[] possibilités, String[] solution, String rappelsolution3,
                        String rappelsolution2, String rappelsolution1) {
                int n;
                for (n = 0; n <= 5; n += 1) {
                        if ((i != n) && (j != n) && (k != n) && (l != n) && (m != n)) {
                                possibilités[taille] = rappel3 + Tableauchiffres[n];
                                solution[taille] = "(" + rappelsolution3 + ")" + "+" + Tableauchiffres[n];
                                taille = taille + 1;
                                possibilités[taille] = rappel3 - Tableauchiffres[n];
                                solution[taille] = "(" + rappelsolution3 + ")" + "-" + Tableauchiffres[n];
                                taille = taille + 1;
                                possibilités[taille] = -rappel3 + Tableauchiffres[n];
                                solution[taille] = Tableauchiffres[n] + "-" + "(" + rappelsolution3 + ")";
                                taille = taille + 1;
                                possibilités[taille] = rappel3 * Tableauchiffres[n];
                                solution[taille] = "(" + rappelsolution3 + ")" + "*" + Tableauchiffres[n];
                                taille = taille + 1;
                                possibilités[taille] = rappel2 * (Tableauchiffres[n] + Tableauchiffres[m]);
                                solution[taille] = "(" + rappelsolution2 + ")" + "*" + "(" + Tableauchiffres[n] + "+"
                                                + Tableauchiffres[m] + ")";
                                taille = taille + 1;
                                possibilités[taille] = rappel2 * (Tableauchiffres[n] - Tableauchiffres[m]);
                                solution[taille] = "(" + rappelsolution2 + ")" + "*" + "(" + Tableauchiffres[n] + "-"
                                                + Tableauchiffres[m] + ")";
                                taille = taille + 1;
                                possibilités[taille] = rappel2 * (-Tableauchiffres[n] + Tableauchiffres[m]);
                                solution[taille] = "(" + rappelsolution2 + ")" + "*" + "(" + Tableauchiffres[m] + "-"
                                                + Tableauchiffres[n] + ")";
                                taille = taille + 1;
                                if ((Tableauchiffres[n] + Tableauchiffres[m]) != 0) {
                                        if (rappel2 % (Tableauchiffres[n] + Tableauchiffres[m]) == 0) {
                                                possibilités[taille] = rappel2
                                                                / (Tableauchiffres[n] + Tableauchiffres[m]);
                                                solution[taille] = "(" + rappelsolution2 + ")" + "/" + "("
                                                                + Tableauchiffres[n] + "+" + Tableauchiffres[m] + ")";
                                                taille = taille + 1;
                                        }
                                }
                                if ((Tableauchiffres[n] - Tableauchiffres[m]) != 0) {
                                        if (rappel2 % (Tableauchiffres[n] - Tableauchiffres[m]) == 0) {
                                                possibilités[taille] = rappel2
                                                                / (Tableauchiffres[n] - Tableauchiffres[m]);
                                                solution[taille] = "(" + rappelsolution2 + ")" + "/" + "("
                                                                + Tableauchiffres[n] + "-" + Tableauchiffres[m] + ")";
                                                taille = taille + 1;
                                        }
                                }
                                if ((-Tableauchiffres[n] + Tableauchiffres[m]) != 0) {
                                        if (rappel2 % (-Tableauchiffres[n] + Tableauchiffres[m]) == 0) {
                                                possibilités[taille] = rappel2
                                                                / (-Tableauchiffres[n] + Tableauchiffres[m]);
                                                solution[taille] = "(" + rappelsolution2 + ")" + "/" + "("
                                                                + Tableauchiffres[m] + "-" + Tableauchiffres[n] + ")";
                                                taille = taille + 1;
                                        }
                                }
                                if (rappel2 != 0) {
                                        if ((Tableauchiffres[n] + Tableauchiffres[m]) % rappel2 == 0) {
                                                possibilités[taille] = (Tableauchiffres[n] + Tableauchiffres[m])
                                                                / rappel2;
                                                solution[taille] = "(" + Tableauchiffres[n] + "+" + Tableauchiffres[m]
                                                                + ")" + "/" + "(" + rappelsolution2 + ")";
                                                taille = taille + 1;
                                        }
                                }
                                if (rappel2 != 0) {
                                        if ((Tableauchiffres[n] - Tableauchiffres[m]) % rappel2 == 0) {
                                                possibilités[taille] = (Tableauchiffres[n] - Tableauchiffres[m])
                                                                / rappel2;
                                                solution[taille] = "(" + Tableauchiffres[n] + "-" + Tableauchiffres[m]
                                                                + ")" + "/" + "(" + rappelsolution2 + ")";
                                                taille = taille + 1;
                                        }
                                }
                                if (rappel2 != 0) {
                                        if ((-Tableauchiffres[n] + Tableauchiffres[m]) % rappel2 == 0) {
                                                possibilités[taille] = (-Tableauchiffres[n] + Tableauchiffres[m])
                                                                / rappel2;
                                                solution[taille] = "(" + Tableauchiffres[m] + "-" + Tableauchiffres[n]
                                                                + ")" + "/" + "(" + rappelsolution2 + ")";
                                                taille = taille + 1;
                                        }
                                }
                                if (Tableauchiffres[n] != 0) {
                                        if (rappel3 % Tableauchiffres[n] == 0) {
                                                possibilités[taille] = rappel3 / Tableauchiffres[n];
                                                solution[taille] = "(" + rappelsolution3 + ")" + "/"
                                                                + Tableauchiffres[n];
                                                taille = taille + 1;
                                        }
                                }
                                if (rappel3 != 0) {
                                        if (Tableauchiffres[n] % rappel3 == 0) {
                                                possibilités[taille] = Tableauchiffres[n] / rappel3;
                                                solution[taille] = Tableauchiffres[n] + "/" + "(" + rappelsolution3
                                                                + ")";
                                                taille = taille + 1;
                                        }
                                }
                                possibilités[taille] = rappel1
                                                * (Tableauchiffres[l] + Tableauchiffres[m] + Tableauchiffres[n]);
                                solution[taille] = "(" + rappelsolution1 + ")" + "*" + "(" + Tableauchiffres[l] + "+"
                                                + Tableauchiffres[m] + "+" + Tableauchiffres[n] + ")";
                                taille = taille + 1;
                                possibilités[taille] = rappel1
                                                * (Tableauchiffres[l] - Tableauchiffres[m] + Tableauchiffres[n]);
                                solution[taille] = "(" + rappelsolution1 + ")" + "*" + "(" + Tableauchiffres[l] + "-"
                                                + Tableauchiffres[m] + "+" + Tableauchiffres[n] + ")";
                                taille = taille + 1;
                                possibilités[taille] = rappel1
                                                * (Tableauchiffres[l] - Tableauchiffres[m] - Tableauchiffres[n]);
                                solution[taille] = "(" + rappelsolution1 + ")" + "*" + "(" + Tableauchiffres[l] + "-"
                                                + Tableauchiffres[m] + "-" + Tableauchiffres[n] + ")";
                                taille = taille + 1;
                                possibilités[taille] = rappel1
                                                * (-Tableauchiffres[l] + Tableauchiffres[m] + Tableauchiffres[n]);
                                solution[taille] = "(" + rappelsolution1 + ")" + "*" + "(" + Tableauchiffres[m] + "-"
                                                + Tableauchiffres[l] + "+" + Tableauchiffres[n] + ")";
                                taille = taille + 1;
                                possibilités[taille] = rappel1
                                                * (Tableauchiffres[l] + Tableauchiffres[m] - Tableauchiffres[n]);
                                solution[taille] = "(" + rappelsolution1 + ")" + "*" + "(" + Tableauchiffres[l] + "+"
                                                + Tableauchiffres[m] + "-" + Tableauchiffres[n] + ")";
                                taille = taille + 1;
                                possibilités[taille] = rappel1
                                                * (-Tableauchiffres[l] + Tableauchiffres[m] - Tableauchiffres[n]);
                                solution[taille] = "(" + rappelsolution1 + ")" + "*" + "(" + Tableauchiffres[m] + "-"
                                                + Tableauchiffres[l] + "-" + Tableauchiffres[n] + ")";
                                taille = taille + 1;
                                possibilités[taille] = rappel1
                                                * (-Tableauchiffres[l] - Tableauchiffres[m] + Tableauchiffres[n]);
                                solution[taille] = "(" + rappelsolution1 + ")" + "*" + "(" + Tableauchiffres[n] + "-"
                                                + Tableauchiffres[m] + "-" + Tableauchiffres[l] + ")";
                                taille = taille + 1;
                                if (rappel1 != 0) {
                                        if ((Tableauchiffres[l] + Tableauchiffres[m] + Tableauchiffres[n])
                                                        % rappel1 == 0) {
                                                possibilités[taille] = (Tableauchiffres[l] + Tableauchiffres[m]
                                                                + Tableauchiffres[n]) / rappel1;
                                                solution[taille] = "(" + Tableauchiffres[l] + "+" + Tableauchiffres[m]
                                                                + "+" + Tableauchiffres[n] + ")" + "/" + "("
                                                                + rappelsolution1 + ")";
                                                taille = taille + 1;
                                        }
                                }
                                if (rappel1 != 0) {
                                        if ((-Tableauchiffres[l] + Tableauchiffres[m] + Tableauchiffres[n])
                                                        % rappel1 == 0) {
                                                possibilités[taille] = (-Tableauchiffres[l] + Tableauchiffres[m]
                                                                + Tableauchiffres[n]) / rappel1;
                                                solution[taille] = "(" + Tableauchiffres[m] + "-" + Tableauchiffres[l]
                                                                + "+" + Tableauchiffres[n] + ")" + "/" + "("
                                                                + rappelsolution1 + ")";
                                                taille = taille + 1;
                                        }
                                }
                                if (rappel1 != 0) {
                                        if ((Tableauchiffres[l] - Tableauchiffres[m] + Tableauchiffres[n])
                                                        % rappel1 == 0) {
                                                possibilités[taille] = (Tableauchiffres[l] - Tableauchiffres[m]
                                                                + Tableauchiffres[n]) / rappel1;
                                                solution[taille] = "(" + Tableauchiffres[l] + "-" + Tableauchiffres[m]
                                                                + "+" + Tableauchiffres[n] + ")" + "/" + "("
                                                                + rappelsolution1 + ")";
                                                taille = taille + 1;
                                        }
                                }
                                if (rappel1 != 0) {
                                        if ((Tableauchiffres[l] + Tableauchiffres[m] - Tableauchiffres[n])
                                                        % rappel1 == 0) {
                                                possibilités[taille] = (Tableauchiffres[l] + Tableauchiffres[m]
                                                                - Tableauchiffres[n]) / rappel1;
                                                solution[taille] = "(" + Tableauchiffres[l] + "+" + Tableauchiffres[m]
                                                                + "-" + Tableauchiffres[n] + ")" + "/" + "("
                                                                + rappelsolution1 + ")";
                                                taille = taille + 1;
                                        }
                                }
                                if (rappel1 != 0) {
                                        if ((-Tableauchiffres[l] - Tableauchiffres[m] + Tableauchiffres[n])
                                                        % rappel1 == 0) {
                                                possibilités[taille] = (-Tableauchiffres[l] - Tableauchiffres[m]
                                                                + Tableauchiffres[n]) / rappel1;
                                                solution[taille] = "(" + Tableauchiffres[n] + "-" + Tableauchiffres[m]
                                                                + "-" + Tableauchiffres[l] + ")" + "/" + "("
                                                                + rappelsolution1 + ")";
                                                taille = taille + 1;
                                        }
                                }
                                if (rappel1 != 0) {
                                        if ((-Tableauchiffres[l] + Tableauchiffres[m] - Tableauchiffres[n])
                                                        % rappel1 == 0) {
                                                possibilités[taille] = (-Tableauchiffres[l] + Tableauchiffres[m]
                                                                - Tableauchiffres[n]) / rappel1;
                                                solution[taille] = "(" + Tableauchiffres[m] + "-" + Tableauchiffres[l]
                                                                + "-" + Tableauchiffres[n] + ")" + "/" + "("
                                                                + rappelsolution1 + ")";
                                                taille = taille + 1;
                                        }
                                }
                                if (rappel1 != 0) {
                                        if ((Tableauchiffres[l] - Tableauchiffres[m] - Tableauchiffres[n])
                                                        % rappel1 == 0) {
                                                possibilités[taille] = (Tableauchiffres[l] - Tableauchiffres[m]
                                                                - Tableauchiffres[n]) / rappel1;
                                                solution[taille] = "(" + Tableauchiffres[l] + "-" + Tableauchiffres[m]
                                                                + "-" + Tableauchiffres[n] + ")" + "/" + "("
                                                                + rappelsolution1 + ")";
                                                taille = taille + 1;
                                        }
                                }
                        }
                }
        }

        public static void TriDico() {
                try {
                        BufferedReader lecture = new BufferedReader(new FileReader("dictionnaire.txt")); // creation
                                                                                                         // d'un element
                                                                                                         // pour la
                                                                                                         // lecture
                        String ligne;
                        ligne = lecture.readLine(); // ligne prends la valeur de la première ligne du doc
                        while (ligne != null) {
                                if (ligne.length() <= 10 && (ligne.matches("[a-zA-Z]+")) == true) { // trie tous les
                                                                                                    // mots superieurs à
                                                                                                    // 10 lettres et pas
                                                                                                    // "simples"
                                        DicoValide[NombreMotsValides] = ligne.toLowerCase(); // ajoute au dico en
                                                                                             // minuscule
                                        NombreMotsValides += 1;
                                }
                                ligne = lecture.readLine();
                        } // ligne prends la valeur de la ligne suivante
                        lecture.close();
                } catch (IOException e) { // Evite le crash lors de la lecture du ficher en traitant l'erreur
                        e.printStackTrace();
                }
                /*
                 * for (int i = 0; i < NombreMotsValides; i++) { //affiche tous les mots
                 * disponibles
                 * System.out.println(dicoValide[i]);
                 * }
                 */

        }

        public static String MotLong(char[] LettresJeu, String[] DicoValide, int NombreMotsValides) {
                boolean Motvalide;
                String MotleplusLong;
                MotleplusLong = "";
                char[] LettresMot = new char[10];
                char[] LettresJeuTemp = new char[10];
                for (int i = 0; i < NombreMotsValides; i++) {
                        LettresMot = DicoValide[i].toCharArray();
                        LettresJeuTemp = LettresJeu.clone();
                        for (int j = 0; j < LettresMot.length; j++) {
                                for (int k = 0; k < 10; k++) {
                                        if (LettresMot[j] == LettresJeuTemp[k]) {
                                                LettresMot[j] = 'T';
                                                LettresJeuTemp[k] = 'T';
                                                break;
                                        }
                                }
                        }
                        Motvalide = true;
                        for (int j = 0; j < ((LettresMot.length) - 1); j++) {
                                if (LettresMot[j] != 'T') {
                                        Motvalide = false;
                                        break;
                                }
                        }
                        if (Motvalide && (DicoValide[i].length() > MotleplusLong.length())) {
                                MotleplusLong = DicoValide[i];
                        }
                }
                return MotleplusLong;
        }

        public static void Lettres(String Nom_Joueur1, String Nom_Joueur2) throws InterruptedException {

                int IndiceMotAleatoire;
                String MotAleaoire;
                char LettreAleatoire;

                char[] LettresJeu = new char[10];
                char[] LettresMot = new char[10];
                char[] Alphabet = { 'a', 'b', 'c', 'd', 'e', 'f', 'g', 'h', 'i', 'j', 'k', 'l', 'm', 'n', 'o', 'p', 'q',
                                'r', 's', 't', 'u', 'v', 'w', 'x', 'y', 'z' };

                // -----------------------Géneration des lettres pour le
                // jeu-----------------------//
                IndiceMotAleatoire = (int) (Math.random() * NombreMotsValides);
                MotAleaoire = DicoValide[IndiceMotAleatoire]; // Génère un mot valide aléatoire à partir d'un indice
                                                              // aléatoire

                LettresMot = MotAleaoire.toCharArray(); // Place les lettres du mot dans la liste des lettres du jeu
                for (int j = 0; j < MotAleaoire.length(); j++) {
                        LettresJeu[j] = LettresMot[j];
                }

                for (int i = MotAleaoire.length(); i < 10; i++) { // Remplis la liste de lettre de jeu jusqu'à 10 avec
                                                                  // lettres aléatoires
                        LettreAleatoire = Alphabet[(int) (Math.random() * 26)];
                        LettresJeu[i] = LettreAleatoire;
                }

                for (int i = 0; i < 10; i++) { // Mélange des lettres (échange 2 elements, 10 fois)
                        int randomIndex = (int) (Math.random() * 10); // Indice aléatoire
                        char temp = LettresJeu[i];
                        LettresJeu[i] = LettresJeu[randomIndex]; // ième elem prend la valeur du Random
                        LettresJeu[randomIndex] = temp; // Random prend la valeur du ieme elem
                }
                // -----------------------FIN Géneration du mot cible-----------------------//
                // -----------------------Interaction avec les joueurs-----------------------//

                System.out.println("Les lettres a disposition sont : \n"); // Indique les lettres a disposition des
                                                                           // joueurs
                for (int i = 0; i < 10; i++) {
                        System.out.print(LettresJeu[i] + " ");
                }
                System.out.println("\n");
                texteFenetre1 = "";
                texteFenetre2 = "";                                           
                DeuxFenetresAvecVariables(Nom_Joueur1, Nom_Joueur2); // Prendre les réponses des joueurs
                while ((texteFenetre1 == "" || texteFenetre2 == "") && timeLeft1[0] != 0) {
                        Thread.sleep(100); // attente de la réponse des deux joueurs
                }                        
                // -----------------------FIN Interaction avec les
                // joueurs-----------------------//
                // -----------------------Verification et attribution des
                // points-----------------------//
                // Verification
                boolean Mot1Existe = false;
                boolean Mot2Existe = false;
                String Mot1 = texteFenetre1;
                String Mot2 = texteFenetre2;
                for (int i = 0; i < DicoValide.length; i++) { // Parcours tous les mots pour voir si les réponses sont
                                                              // justes.
                        if (Mot1 != null) { // Ne fait la vérif que si l'entrée du joueur existe
                                if (Mot1.equals(DicoValide[i])) {
                                        Mot1Existe = true;
                                }
                        }
                        if (Mot2 != null) {
                                if (Mot2.equals(DicoValide[i])) {
                                        Mot2Existe = true;
                                }
                        }
                        char[] LettresMot1 = Mot1.toCharArray();
                        char[] LettresMot2 = Mot1.toCharArray();
                        char[] LettresJeuTemp1 = LettresJeu.clone();
                        char[] LettresJeuTemp2 = LettresJeu.clone();
                        for (int j = 0; j < LettresMot1.length; j++) {
                                for (int k = 0; k < 10; k++) {
                                        if (LettresMot1[j] == LettresJeuTemp1[k]) {
                                                LettresMot1[j] = 'T';
                                                LettresJeuTemp1[k] = 'T';
                                                break;
                                        }
                                }
                        }
                        for (int j = 0; j < LettresMot1.length; j++) {
                                for (int k = 0; k < 10; k++) {
                                        if (LettresMot2[j] == LettresJeuTemp2[k]) {
                                                LettresMot2[j] = 'T';
                                                LettresJeuTemp2[k] = 'T';
                                                break;
                                        }
                                }
                        }
                        for (int j = 0; j < ((LettresMot1.length) - 1); j++) {
                                if (LettresMot1[j] != 'T') {
                                        Mot1Existe = false;
                                }
                        }
                        for (int j = 0; j < ((LettresMot1.length) - 1); j++) {
                                if (LettresMot1[j] != 'T') {
                                        Mot1Existe = false;
                                }
                        }

                }

                System.out.print("\033[H\033[2J"); // Ligne qui vide le terminal pour raison estétique (Envoie une
                                                   // séquence d'échappement ANSI pour effacer l'écran dans un terminal)
                System.out.println();
                System.out.println("Les lettres a disposition étaient : \n"); // Rappel des lettres disponibles
                for (int i = 0; i < 10; i++) {
                        System.out.print(LettresJeu[i] + " ");
                }

                if (Mot1Existe == false) { // Si le mot n'existe pas on supprime la réponse et bilan des résponses
                        System.out.println("\n\nLe mot '" + Mot1 + "' du joueur 1 n'est pas valide ");
                        Mot1 = null;
                } else {
                        System.out.println("\n\nLe mot '" + Mot1 + "' du joueur 1 est valide ");
                }
                if (Mot2Existe == false) {
                        System.out.println("Le mot '" + Mot2 + "' du joueur 2 n'est pas valide ");
                        Mot2 = null;
                } else {
                        System.out.println("Le mot '" + Mot2 + "' du joueur 2 est valide ");
                }
                System.out.println("Le mot le plus long était : '" + MotLong(LettresJeu, DicoValide, NombreMotsValides)
                                + "'"); // Donne le mot le plus long possible
                System.out.println("Un mot possible était : '" + MotAleaoire + "'"); // Montre aux joueurs le mot qui a
                                                                                     // permis de choisir les lettres

                // Score et résultat de manche
                int ScoreManche1, ScoreManche2; // Var qui stoque les points a attribuer pour cette manche

                if (Mot1 == null) { // Points à attribuer pour le mot trouvé
                        ScoreManche1 = 0;
                } else {
                        ScoreManche1 = Mot1.length();
                }
                if (Mot2 == null) {
                        ScoreManche2 = 0;
                } else {
                        ScoreManche2 = Mot2.length();
                }
                if (ScoreManche1 > ScoreManche2) { // Gestion de la distribution des points en fonction du vainqueur
                        ScoreJoueur1 += ScoreManche1;
                        System.out.println(Nom_Joueur1 + "gagne " + ScoreManche1 + " points.");
                }
                if (ScoreManche1 < ScoreManche2) {
                        ScoreJoueur2 += ScoreManche2;
                        System.out.println(Nom_Joueur2 + " gagne " + ScoreManche2 + " points.");
                }
                if (ScoreManche1 == ScoreManche2) {
                        ScoreJoueur1 += ScoreManche1;
                        ScoreJoueur2 += ScoreManche2;
                        System.out.println(Nom_Joueur1 + " gagne " + ScoreManche1 + " points. \n"+Nom_Joueur2 + " gagne "+ ScoreManche2 + " points.\n");
                }

                System.out.println("Score actuel :\n" + Nom_Joueur1 + " : " + ScoreJoueur1 + "\n"
                                + Nom_Joueur2 + " : " + ScoreJoueur2); // Score général apres la manche
                // -----------------------Verification et attribution des
                // points-----------------------//
                System.out.println();
                Thread.sleep(5000); // Attends 5 sec avant de lancer la suite du programme
                continuer = true;
                /// -----------------------------------FIN manche
                /// lettre-----------------------------------///
        }

        public static void DeuxFenetresAvecVariables(String Nom_Joueur1, String Nom_Joueur2) {
                // Créer et afficher les deux fenêtres
                SwingUtilities.invokeLater(new Runnable() {
                        @Override
                        public void run() {
                                // Créer et afficher la première fenêtre
                                createFenetre1(Nom_Joueur1);

                                // Créer et afficher la deuxième fenêtre
                                createFenetre2(Nom_Joueur2);
                        }
                });
        }

        // Créer la première fenêtre avec un minuteur
        public static void createFenetre1(String Nom_Joueur1) {
                // Créer la première fenêtre
                JFrame fenetre1 = new JFrame("Fenêtre 1");
                fenetre1.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
                fenetre1.setSize(400, 200);
                fenetre1.setLocation(100, 100); // Positionner la fenêtre

                // Créer un JTextArea pour la saisie de texte
                JTextArea textArea1 = new JTextArea(5, 20); // 5 lignes et 20 colonnes
                JScrollPane scrollPane1 = new JScrollPane(textArea1); // Ajouter un JScrollPane pour la barre de
                                                                      // défilement

                // Créer un JLabel pour afficher le minuteur
                JLabel timerLabel1 = new JLabel("Temps restant : 40 secondes");
                timerLabel1.setFont(new Font("Serif", Font.BOLD, 16)); // Appliquer un style de police pour le minuteur

                // Créer un bouton pour enregistrer et afficher le texte
                JButton bouton1 = new JButton("Soumettre la réponse de " + Nom_Joueur1);
                bouton1.addActionListener(new ActionListener() {
                        @Override
                        public void actionPerformed(ActionEvent e) {
                                // Récupérer et stocker le texte de la première fenêtre
                                texteFenetre1 = textArea1.getText();
                                System.out.println("Réponse de " + Nom_Joueur1 + " : " + texteFenetre1);
                                fenetre1.setVisible(false);
                        }
                });

                // Ajouter le minuteur à un Timer
                int[] timeLeft1 = { 40 }; // Le temps initial en secondes 
                Timer timer1 = new Timer(1000, new ActionListener() {
                        @Override
                        public void actionPerformed(ActionEvent e) {
                                if (timeLeft1[0] > 0) {
                                        timeLeft1[0]--;
                                        timerLabel1.setText("Temps restant : " + timeLeft1[0] + " secondes");
                                } else {
                                        // Quand le temps est écoulé, on ferme la fenêtre
                                        fenetre1.setVisible(false);
                                        ((Timer) e.getSource()).stop(); // Arrêter le timer
                                }
                        }
                });
                timer1.start(); // Démarrer le minuteur

                // Ajouter les composants à la fenêtre
                JPanel panel1 = new JPanel();
                panel1.setLayout(new BorderLayout());
                panel1.add(scrollPane1, BorderLayout.CENTER);
                panel1.add(bouton1, BorderLayout.SOUTH);
                panel1.add(timerLabel1, BorderLayout.NORTH); // Ajouter le timer en haut de la fenêtre

                fenetre1.getContentPane().add(panel1);

                // Rendre la fenêtre visible
                fenetre1.setVisible(true);
        }

        // Créer la deuxième fenêtre avec un minuteur
        public static void createFenetre2(String Nom_Joueur2) {
                // Créer la deuxième fenêtre
                JFrame fenetre2 = new JFrame("Fenêtre 2");
                fenetre2.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
                fenetre2.setSize(400, 200);
                fenetre2.setLocation(600, 100); // Positionner la fenêtre

                // Créer un JTextArea pour la saisie de texte
                JTextArea textArea2 = new JTextArea(5, 20); // 5 lignes et 20 colonnes
                JScrollPane scrollPane2 = new JScrollPane(textArea2); // Ajouter un JScrollPane pour la barre de
                                                                      // défilement

                // Créer un JLabel pour afficher le minuteur
                JLabel timerLabel2 = new JLabel("Temps restant : 40 secondes");
                timerLabel2.setFont(new Font("Serif", Font.BOLD, 16)); // Appliquer un style de police pour le minuteur

                // Créer un bouton pour enregistrer et afficher le texte
                JButton bouton2 = new JButton("Soumettre la réponse de " + Nom_Joueur2);
                bouton2.addActionListener(new ActionListener() {
                        @Override
                        public void actionPerformed(ActionEvent e) {
                                // Récupérer et stocker le texte de la deuxième fenêtre
                                texteFenetre2 = textArea2.getText();
                                System.out.println("Réponse de " + Nom_Joueur2 + " : " + texteFenetre2);
                                fenetre2.setVisible(false);

                        }
                });

                // Ajouter le minuteur à un Timer
                int[] timeLeft2 = { 40 }; // Le temps initial en secondes
                Timer timer2 = new Timer(1000, new ActionListener() {
                        @Override
                        public void actionPerformed(ActionEvent e) {
                                if (timeLeft2[0] > 0) {
                                        timeLeft2[0]--;
                                        timerLabel2.setText("Temps restant : " + timeLeft2[0] + " secondes");
                                } else {
                                        // Quand le temps est écoulé, on ferme la fenêtre
                                        fenetre2.setVisible(false);
                                        ((Timer) e.getSource()).stop(); // Arrêter le timer
                                }
                        }
                });
                timer2.start(); // Démarrer le minuteur

                // Ajouter les composants à la fenêtre
                JPanel panel2 = new JPanel();
                panel2.setLayout(new BorderLayout());
                panel2.add(scrollPane2, BorderLayout.CENTER);
                panel2.add(bouton2, BorderLayout.SOUTH);
                panel2.add(timerLabel2, BorderLayout.NORTH); // Ajouter le timer en haut de la fenêtre

                fenetre2.getContentPane().add(panel2);

                // Rendre la fenêtre visible
                fenetre2.setVisible(true);
        }

        public static void main(String[] args) throws InterruptedException {
                // variables
                String Nom_Joueur1, Nom_Joueur2;
				System.out.println("Bienvenue sur Des Chiffres et des Lettres !");
				System.out.println();
                System.out.println("Donnez le nom du premier joueur");
                Nom_Joueur1 = Lire.S();
                System.out.println("Donnez le nom du second joueur");
                Nom_Joueur2 = Lire.S();

                ScoreJoueur1 = 0;
                ScoreJoueur2 = 0;

                System.out.println("Avant de commencer, voici les règles du jeu :");
                System.out.println(
                                "Vous disputerez 10 manches, 5 dans le mode chiffres et 5 dans le mode lettres. Au final, le joueur totalisant le plus de points au fil des manches gagne !");
                System.out.println("Mode Chiffres : rapprochez-vous le plus possible du nombre cible en effectuant des opération sur les 6 nombres donnés.");
                System.out.println("Mode Lettres : créez le mot le plus long possible avec les lettres données.");
                System.out.println("Si " + Nom_Joueur1 + " a la réponse, l'écrire dans la Fenêtre 1. Si " + Nom_Joueur2+ " a la réponse, l'écrire dans la Fenêtre 2.");
                System.out.println("Bonne chance !");
                TriDico();
				Thread.sleep(2000); //laisse le temps aux joueurs de lire les règles avant de commencer à jouer
				
                for (int Nmanche = 0; Nmanche < 10; Nmanche++) {
                        continuer = false;
                        if (Nmanche % 2 == 0) {
                                System.out.println ("Mode Chiffres : Rapprochez-vous du nombre cible !");
                                Chiffres(Nom_Joueur1, Nom_Joueur2);
                        } else {
                                System.out.println("Mode Lettres : Écrivez le mot le plus long !");
                                Lettres(Nom_Joueur1, Nom_Joueur2);
                        }
                        while (!continuer) {
                                Thread.sleep(100);
                        }
                }
				Thread.sleep(3000); //pour laisser le temps aux joueurs de lire les résultats intermédiaires
				//annonce du score et fin du jeu
				System.out.println("Le jeu est terminé !\n");
				if (ScoreJoueur1>ScoreJoueur2){
					 System.out.println("Victoire de "+Nom_Joueur1+" ! \n Score final: "+ScoreJoueur1 +"-"+ScoreJoueur2);	
					}else if (ScoreJoueur1<ScoreJoueur2){
						System.out.println("Victoire de "+Nom_Joueur2+" ! \n Score final: "+ScoreJoueur2+"-"+ScoreJoueur1);
					}else if (ScoreJoueur1==ScoreJoueur2){
						System.out.println("Égalité ! \nScore final: "+ScoreJoueur1+" - "+ScoreJoueur2);	
					}
				System.out.println("\n Merci d'avoir joué à Des Chiffres et des Lettres ! (signé Tamati, Matteo, Jules)");
        }
}
