/*
 * Jeu.java
 * 
 * 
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
import java.util.Random;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStreamReader;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Scanner;
import java.util.Timer;
import java.util.TimerTask;
import java.io.*;
import java.nio.charset.StandardCharsets;
import java.util.*;

public class Jeu {
	
	/////////////////////////////////////FONCTION POUR DEMANDER LE PRENOM DU JOUEUR\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\

    public static String demanderPrenom(int numeroJoueur) {
        System.out.print("Joueur " + numeroJoueur + ", veuillez entrer votre prénom : ");
        BufferedReader reader = new BufferedReader(new InputStreamReader(System.in));
        try {
            return reader.readLine().trim();
        } catch (IOException e) {
            System.out.println("Erreur de saisie : " + e.getMessage());
            return "Joueur" + numeroJoueur;
        }
    }
    
    ////////////////////////////////////FONCTION POUR EFFACER LA CONSOLE///////////////////////////////////////////
    public static void clearConsole() {  // Déclaration de la méthode clearConsole
    try {  // Début du bloc try pour gérer les exceptions
        if (System.getProperty("os.name").contains("Windows")) {  // Vérifie si l'OS est Windows
            new ProcessBuilder("cmd", "/c", "cls")  // Crée un processus pour exécuter la commande 'cls' sur Windows
                .inheritIO()  // Hérite des flux d'entrée, sortie et erreur du processus parent
                .start()  // Lance le processus
                .waitFor();  // Attend que le processus se termine
        } else {  // Si l'OS n'est pas Windows (autres systèmes, comme Linux ou Mac)
            System.out.print("\033[H\033[2J");  // Envoie des codes d'échappement ANSI pour effacer la console
            System.out.flush();  // Force l'exécution de la commande d'effacement
        }
    } catch (Exception e) {  // Si une exception se produit dans le bloc try
        System.out.println("Erreur lors de l'effacement de la console.");  // Affiche un message d'erreur
    }
}

	
	public static void main (String[] args) {
		
		int[] scoresTotaux = {0, 0};
		int[] scores = {0, 0};
		int[] scoresFinals = {0, 0};  // Tableau pour stocker les scores finaux
		
		// Appel de la fonction pour charger les mots
        List<String> motsFrancais = ModeLettre.chargerMotsFrancais("Dictionnaire.txt");
		
		String prenomJoueur1 = demanderPrenom(1);
        String prenomJoueur2 = demanderPrenom(2);
		
		// Nombre de parties à jouer
        int nombreDeParties = 10;

		for (int partie = 1; partie <= nombreDeParties; partie++) {
        System.out.println("\n===================================Partie " + partie + " sur " + nombreDeParties + "==================================");
		
		// Appel à la fonction genererLettresAléatoires pour générer 10 lettres aléatoires
         List<String> lettresAleatoires = ModeLettre.genererLettresAléatoires(10);
		
		// Liste des mots valides (mots du dictionnaire qu'on peut former avec lettres aléatoires)
            List<String> motsValides = new ArrayList<>();

            // Vérification de chaque mot du dictionnaire
            for (int i = 0; i < motsFrancais.size(); i++) {
                String mot = motsFrancais.get(i);  // Accès à l'élément avec get(i)
                boolean peutFormer = ModeLettre.peutFormerMot(mot, lettresAleatoires);
                if (peutFormer==true) {
                    motsValides.add(mot);
                 }
            }
            
        
            //JOUEUR 1
            String motJoueur1 = ModeLettre.jouerTourJoueur(prenomJoueur1,lettresAleatoires);
              
            
            clearConsole();  // Effacer la console 
            
            //JOUEUR 2
            String motJoueur2 = ModeLettre.jouerTourJoueur(prenomJoueur2,lettresAleatoires);
            
            
            // Lancer le jeu Human VS Human        
            ModeLettre.jouerHumainVersusHumain(partie,prenomJoueur1,prenomJoueur2,motJoueur1,motJoueur2, motsValides,scoresTotaux);
            
            // Liste des mots valides
            System.out.println("\nMots valides : " + motsValides);

            
            // Appel à la fonction pour trouver et afficher le mot le plus long parmi les mots valides
            List<String> motsLesPlusLongs = ModeLettre.trouverMotsLesPlusLongs(motsValides);
            if (motsLesPlusLongs.size() == 1) {        // Condition pour afficher le message approprié
                System.out.println("\nLe mot le plus long est : " + motsLesPlusLongs.get(0));
            } else {
                System.out.println("\nLes mots les plus longs sont : " + String.join(", ", motsLesPlusLongs));
            }
        
            // 🎯 Génération des nombres et du nombre cible
			int cible = ModeChiffre.tirerCible();
			List<Integer> nombresAleatoires = ModeChiffre.tirerNombres();

			// 🎮 Tour du joueur 1
			String[] saisieJoueur1 = ModeChiffre.jouerTourChiffre(prenomJoueur1, cible, nombresAleatoires);
			int ecartJoueur1 = ModeChiffre.evaluerTour(cible, nombresAleatoires, prenomJoueur1, saisieJoueur1[0], saisieJoueur1[1]);
                    
			clearConsole();  // Effacer la console                          

			// 🎮 Tour du joueur 2
			String[] saisieJoueur2 = ModeChiffre.jouerTourChiffre(prenomJoueur2, cible, nombresAleatoires);
			int ecartJoueur2 = ModeChiffre.evaluerTour(cible, nombresAleatoires, prenomJoueur2, saisieJoueur2[0], saisieJoueur2[1]);
        
		     // 🎯 Calcul des scores
			ModeChiffre.calculerScores(partie,cible, ecartJoueur1, ecartJoueur2, scores, prenomJoueur1, prenomJoueur2); 
	
	
			// Appel de la méthode pour rechercher une solution exacte.
			List<String> solution = ModeChiffre.rechercherSolution(nombresAleatoires, cible);

			// Vérifie si une solution exacte a été trouvée.
			if (solution != null && !solution.isEmpty()) {
            // Affiche les étapes de la solution trouvée.
            System.out.println("\n====Solution exacte trouvée====:");
            for (String etape : solution) {
                System.out.println(etape); // Affiche chaque étape du calcul.
            }
        } else {
            // Affiche un message si aucune solution exacte n'a été trouvée.
            System.out.println("\n Aucune solution exacte trouvée.");
            System.out.println("Recherche des solutions avec des cibles proches...");

            // Recherche une solution avec des cibles ajustées.
            List<String> solutionAvecVariation = ModeChiffre.rechercherSolutionAvecVariation(nombresAleatoires, cible);
            if (solutionAvecVariation != null) {
                // Affiche les étapes de la solution avec une cible modifiée.
                System.out.println("\n Solution trouvée avec une cible modifiée :");
                for (String etape : solutionAvecVariation) {
                    System.out.println(etape);
                }
            } else {
                // Affiche un message si aucune solution proche n'a été trouvée.
                System.out.println("\n Aucune solution trouvée avec une cible proche.");
            }
        }
        
	    scoresFinals[0] = scores[0] + scoresTotaux[0];  // Total du joueur 1
		scoresFinals[1] = scores[1] + scoresTotaux[1];  // Total du joueur 2

		// Afficher les résultats finaux après toutes les parties
		System.out.println("\n+======== SCORE : + PARTIE " + partie+ "=========+ ");
		System.out.println(prenomJoueur1 + ": " + scoresFinals[0] + " points");
		System.out.println(prenomJoueur2 + ": " + scoresFinals[1] + " points");
	 
	    if (scoresFinals[0] > scoresFinals[1]) {
			System.out.println("🏆 Félicitations " + prenomJoueur1 + ", vous êtes le grand gagnant avec " + scoresFinals[0] + " points !");
			System.out.println("❌ Désolé " + prenomJoueur2 + ", vous avez perdu avec " + scoresFinals[1] + " points.");
		} else if (scoresFinals[1] > scoresFinals[0]) {
			System.out.println("🏆 Félicitations " + prenomJoueur2 + ", vous êtes le grand gagnant avec " + scoresFinals[1] + " points !");
			System.out.println("❌ Désolé " + prenomJoueur1 + ", vous avez perdu avec " + scoresFinals[0] + " points.");
		} else {
			System.out.println("⚖️ Match nul ! Les deux joueurs ont marqué " + scoresFinals[0] + " points. Bravo à tous les deux !");
}
		
		clearConsole();  // Effacer la console
		
		
	 }
	    clearConsole();  // Effacer la console
	 
		scoresFinals[0] = scores[0] + scoresTotaux[0];  // Total du joueur 1
		scoresFinals[1] = scores[1] + scoresTotaux[1];  // Total du joueur 2

		// Afficher les résultats finaux après toutes les parties
		System.out.println("\n+======== Résultats finaux après " + nombreDeParties + " parties========+ ");
		System.out.println(prenomJoueur1 + ": " + scoresFinals[0] + " points");
		System.out.println(prenomJoueur2 + ": " + scoresFinals[1] + " points");
	 
	    if (scoresFinals[0] > scoresFinals[1]) {
			System.out.println("🏆 Félicitations " + prenomJoueur1 + ", vous êtes le grand gagnant avec " + scoresFinals[0] + " points !");
			System.out.println("❌ Désolé " + prenomJoueur2 + ", vous avez perdu avec " + scoresFinals[1] + " points.");
		} else if (scoresFinals[1] > scoresFinals[0]) {
			System.out.println("🏆 Félicitations " + prenomJoueur2 + ", vous êtes le grand gagnant avec " + scoresFinals[1] + " points !");
			System.out.println("❌ Désolé " + prenomJoueur1 + ", vous avez perdu avec " + scoresFinals[0] + " points.");
		} else {
			System.out.println("⚖️ Match nul ! Les deux joueurs ont marqué " + scoresFinals[0] + " points. Bravo à tous les deux !");
}
	 
	 
	 
	}
}

