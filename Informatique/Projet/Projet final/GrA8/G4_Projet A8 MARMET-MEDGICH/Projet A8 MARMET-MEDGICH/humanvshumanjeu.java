/*
 * jeu.java
 * 
 * Copyright 2025 youss <youss@YOUSSEF_MEGDICH>
 * 
 * This program is free software; you can redistribute it and/or modify
 * it under the terms of the GNU General Public License as published by
 * the Free Software Foundation; either version 2 of the License, or
 * (at your option) any later version.
 * 
 * This program is distributed in the hope that it will be useful,
 * but WITHOUT ANY WARRANTY; without even the implied warranty of
 * MERCHANTABILITY or FITNESS FOR A PARTICULAR PURPOSE.  See the
 * GNU General Public License for more details.
 * 
 * You should have received a copy of the GNU General Public License
 * along with this program; if not, write to the Free Software
 * Foundation, Inc., 51 Franklin Street, Fifth Floor, Boston,
 * MA 02110-1301, USA.
 * 
 * 
 */

import java.util.ArrayList;
import java.util.List;
import java.util.Random;
import java.util.concurrent.*;
import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.Scanner;
import java.util.concurrent.*;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;
import java.util.concurrent.*;
import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.Random;
import java.util.Scanner;
import java.util.concurrent.*;
import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class humanvshumanjeu {
    // Création d'une liste de nombres aléatoires
    public static ArrayList<Integer> generation() {
        ArrayList<Integer> nombrespossibles = new ArrayList<>();
        for (int i = 1; i <= 10; i++) {
            nombrespossibles.add(i);
        }
        nombrespossibles.add(25);
        nombrespossibles.add(50);
        nombrespossibles.add(75);
        nombrespossibles.add(100);

        Random aleatoire = new Random();
        ArrayList<Integer> tirage = new ArrayList<>();
        for (int i = 0; i < 6; i++) {
            int n = aleatoire.nextInt(nombrespossibles.size());  // Tirage d'un nombre au hasard
            tirage.add(nombrespossibles.get(n));
        }
        return tirage;
    }

    // Définition des opérations possibles
    public static int calculs(int a, int b, char op) {
        switch (op) {
            case '+': return a + b;
            case '-': return a - b;
            case '*': return a * b;
            case '/': return b != 0 ? a / b : 0;
            default: throw new IllegalArgumentException("Opérateur invalide : " + op);
        }
    }

    // Tirage des nombres pour les joueurs
    public static void affichage_nombres(ArrayList<Integer> nombrespossibles) {
        int[] nombres = new int[6];

        for (int i = 0; i < 6; i++) {
            nombres[i] = nombrespossibles.get(i);
            System.out.println(nombres[i]);
        }
    }

    // Détermination du nombre cible entre 101 et 999
    public static int nombre_cible() {
        return (101) + new Random().nextInt(899);
    }

    // Détermination des solutions possibles
    public static List<String> solutions(int[] nombres, int cible) {
        List<String> solutions = new ArrayList<>();
        List<Integer> listeNombres = new ArrayList<>();
        for (int nombre : nombres) {
            listeNombres.add(nombre);
        }
        return solutions;
    }

    // Recherche des solutions possibles avec plusieurs étapes (combinant plusieurs nombres)
    public static List<String> trouver_solutions(ArrayList<Integer> nombres, int cible) {
        List<String> solutions = new ArrayList<>();
        char[] operations = {'+', '-', '*', '/'};

        trouver_recursif(nombres, cible, "", solutions);
        return solutions;
    }

    private static void trouver_recursif(List<Integer> nombres, int cible, String expression, List<String> solutions) {
        if (nombres.size() == 1) {
            if (nombres.get(0) == cible) {
                solutions.add(expression + " = " + cible);
            }
            return;
        }

        for (int i = 0; i < nombres.size(); i++) {
            for (int j = i + 1; j < nombres.size(); j++) {
                for (char op : new char[]{'+', '-', '*', '/'}) {
                    List<Integer> next = new ArrayList<>(nombres);
                    int a = next.remove(j);
                    int b = next.remove(i);

                    try {
                        int result = calculs(a, b, op);
                        next.add(result);
                        trouver_recursif(next, cible, expression.isEmpty() ? (a + " " + op + " " + b) : ("(" + expression + ") " + op + " " + b), solutions);
                    } catch (ArithmeticException ignored) {
                    }
                }
            }
        }
    }

    // Score
    public static int scorec(int cible, int reponse) {
        int difference = Math.abs(cible - reponse);

        if (difference == 0) {
            return 10; // Exact
        } else if (difference <= 10) {
            return 7; // Proche (±10)
        } else if (difference <= 20) {
            return 5; // Assez proche (±20)
        } else {
            return 0; // Trop éloigné
        }
    }

    public static int demanderReponse(int joueur, int cible) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Joueur " + joueur + ", veuillez entrer un nombre :");
        int reponse = scanner.nextInt();
        scanner.close();
        return reponse;
    }

    // Vérification du dictionnaire
    public static boolean verifdict(String m) {
        BufferedReader reader = null;

        try {
            reader = new BufferedReader(new FileReader("dict"));
            String line;
            String mUpper = m.toUpperCase();

            while ((line = reader.readLine()) != null) {
                if (line.trim().toUpperCase().equals(mUpper)) {
                    return true;
                }
            }

        } catch (IOException e) {
            System.err.println("Erreur lors de la lecture du fichier : " + e.getMessage());
        } finally {
            try {
                if (reader != null) {
                    reader.close();
                }
            } catch (IOException e) {
                System.err.println("Erreur lors de la fermeture du fichier : " + e.getMessage());
            }
        }
        return false;
    }

    public static int rec(String ch, char a) {
        int s = 0;
        for (int i = 0; i < ch.length(); i++) {
            if (a == ch.charAt(i)) {
                s = s + 1;
            }
        }
        return s;
    }

    public static boolean verif(String ch, String n) {
        boolean test = true;
        for (int i = 0; i < n.length(); i++) {
            if ((rec(ch, Character.toUpperCase(n.charAt(i))) < rec(n.toUpperCase(), Character.toUpperCase(n.charAt(i)))) || (ch.indexOf(Character.toUpperCase(n.charAt(i))) == -1)) {
                test = false;
            }
        }
        return test;
    }

    public static String lettresalea() {
        Random random = new Random();
        String randomString = "";
        for (int i = 0; i < 10; i++) {
            char randomChar = (char) ('A' + random.nextInt(26));
            randomString += randomChar;
        }
        return randomString;
    }

    public static String opt(String ch, String filePath) {
        String longestWord = "";
        int maxLength = 0;
        boolean foundValidWord = false;

        try (BufferedReader reader = new BufferedReader(new FileReader(filePath))) {
            String line;
            while ((line = reader.readLine()) != null) {
                line = line.trim();
                if (verif(ch, line)) {
                    foundValidWord = true;
                    if (line.length() > maxLength) {
                        maxLength = line.length();
                        longestWord = line;
                    }
                }
            }
        } catch (IOException e) {
            System.err.println("Erreur lors de la lecture du fichier : " + e.getMessage());
        }

        if (!foundValidWord) {
            return "Il n'y a pas de solution";
        }

        return longestWord;
    }

    public static void main(String[] args) {
        // Initialisation
        int points1 = 0;
        int points2 = 0;

        // Tirage
        ArrayList<Integer> nombrespossibles = generation();
        affichage_nombres(nombrespossibles);

        // Objectif
        int cible = nombre_cible();
        System.out.println("\nNombre cible : " + cible);

        // Réponse du joueur + minuteur de 30 secondes
        ExecutorService executor = Executors.newFixedThreadPool(2);
        Future<Integer> reponseJoueur1 = executor.submit(() -> demanderReponse(1, cible));
        Future<Integer> reponseJoueur2 = executor.submit(() -> demanderReponse(2, cible));
        int reponse1 = -1; // Valeur par défaut
        int reponse2 = -1;
        try {
            reponse1 = reponseJoueur1.get(30, TimeUnit.SECONDS);
            reponse2 = reponseJoueur2.get(30, TimeUnit.SECONDS);
            System.out.println("Joueur1 Votre réponse : " + reponse1);
            System.out.println("Joueur2 Votre réponse : " + reponse2);
        } catch (TimeoutException e) {
            System.out.println("Le temps imparti est écoulé. Vous n'avez pas répondu à temps.");
        } catch (InterruptedException | ExecutionException e) {
            System.out.println("Erreur lors de la saisie de la réponse.");
        } finally {
            executor.shutdown();
        }

        // Vérification des réponses
        if (reponse1 != -1) {
            points1 += scorec(cible, reponse1);
            System.out.println("Score 1 : " + points1);
        } else {
            System.out.println("Pas de score calculé, aucune réponse valide.");
        }

        if (reponse2 != -1) {
            points2 += scorec(cible, reponse2);
            System.out.println("Score 2 : " + points2);
        } else {
            System.out.println("Pas de score calculé, aucune réponse valide.");
        }

        System.out.println("\nSolutions possibles pour atteindre la cible :");
        List<String> solutions = trouver_solutions(nombrespossibles, cible);
        if (!solutions.isEmpty()) {
            for (String solution : solutions) {
                System.out.println(solution);
            }
        } else {
            System.out.println("Aucune solution trouvée.");
        }



 String ch = lettresalea();  // Mot aléatoire

        System.out.println("Le mot à deviner contient ces lettres : " + ch);

        

        // Créer une tâche pour demander à Joueur 1 d'entrer un mot
        Callable<String> tâcheDemandeMotJoueur1 = () -> {
            Scanner scanner = new Scanner(System.in);
            System.out.println("Joueur 1, veuillez entrer un mot : ");
            return scanner.nextLine();
        };

        // Créer une tâche pour demander à Joueur 2 d'entrer un mot
        Callable<String> tâcheDemandeMotJoueur2 = () -> {
            Scanner scanner = new Scanner(System.in);
            System.out.println("Joueur 2, veuillez entrer un mot : ");
            return scanner.nextLine();
        };

        // Soumettre la tâche pour Joueur 1
        Future<String> future1 = executor.submit(tâcheDemandeMotJoueur1);
        // Soumettre la tâche pour Joueur 2
        Future<String> future2 = executor.submit(tâcheDemandeMotJoueur2);

        try {
            // Attendre les réponses des deux joueurs pendant un délai de 30 secondes
            String m = null;
            String m1 = null;

            // Tentez de récupérer les réponses des joueurs, avec un délai de 30 secondes pour chaque joueur
            try {
                m = future1.get(30, TimeUnit.SECONDS);
                System.out.println("Joueur 1 a entré le mot : " + m);
            } catch (TimeoutException e) {
                System.out.println("Joueur 1 a dépassé le temps imparti.");
                System.out.println("Joueur 1, votre score reste inchangé : " + points2);
                future1.cancel(true);
            }

            try {
                m1 = future2.get(30, TimeUnit.SECONDS);
                System.out.println("Joueur 2 a entré le mot : " + m1);
            } catch (TimeoutException e) {
                System.out.println("Joueur 2 a dépassé le temps imparti.");
                System.out.println("Joueur 2, votre score reste inchangé : " + points2);
                future2.cancel(true);
            }

            // Vérifier si les mots sont valides et mettre à jour les scores
            if (m != null && !m.isEmpty() && verif(ch, m) && verifdict(m)) {
                points1 += m.length();
                System.out.println("Joueur 1, votre score est : " + points1);
            } else if (m != null && !m.isEmpty()) {
                System.out.println("Joueur 1, votre mot est invalide.");
                 System.out.println("Joueur 2, votre score reste : " + points2);
            }

            if (m1 != null && !m1.isEmpty() && verif(ch, m1) && verifdict(m1)) {
                points2 += m1.length();
                System.out.println("Joueur 2, votre score est : " + points2);
            } else if (m1 != null && !m1.isEmpty()) {
                System.out.println("Joueur 2, votre mot est invalide.");
                 System.out.println("Joueur 2, votre score reste : " + points2);
            }

        } catch (InterruptedException | ExecutionException e) {
            System.out.println("Une erreur s'est produite : " + e.getMessage());
        } finally {
            executor.shutdownNow();
        }

        // Calcul du mot le plus long dans le fichier 'dict'
        String filePath = "dict";  // Remplacer par le chemin de votre fichier dict
        String result = opt(ch, filePath);

        // Affichage de la solution optimale
        System.out.println("La solution optimale est : " + result);
					

        // Annoncer le gagnant
        if (points1 > points2) {
            System.out.println("Joueur 1 gagne avec un score de : " + points1);
        } else if (points1 < points2) {
            System.out.println("Joueur 2 gagne avec un score de : " + points2);
        } else {
            System.out.println("C'est une égalité !");
        }
    }
}
