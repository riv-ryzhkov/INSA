/*
 * ModeLettre.java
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


public class ModeLettre {
	
	////////////////////////////////////////FONCTION POUR CHARGER DICTIONNAIRE\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\
	
	public static List<String> chargerMotsFrancais(String cheminFichier) {
		List<String> motsFrancais = new ArrayList<>();
        File fichier = new File(cheminFichier);
        
        // Vérifie si le fichier existe avant d'essayer de le lire
         if (fichier.exists()) {
            try (
                // Ouvre le fichier avec l'encodage UTF-8 pour éviter les problèmes d'accents
                BufferedReader br = new BufferedReader(new InputStreamReader(new FileInputStream(fichier), StandardCharsets.UTF_8))
            ) {
                String ligne;
                while ((ligne = br.readLine()) != null) {
                    // Supprime les espaces au début et à la fin de la ligne
                    ligne = ligne.trim();
                    
                    // Vérifie si la ligne n'est pas vide
                    if (!ligne.isEmpty()) {
                        // Ajoute la ligne (le mot ou l'expression) dans la liste
                        motsFrancais.add(ligne);
                    }
                } 
                
                // Affiche le nombre de mots chargés
                //System.out.println("Nombre de mots lus depuis le fichier : " + motsFrancais.size());

                // Affiche tous les mots (optionnel, car la liste peut être grande)
                // System.out.println("Mots lus depuis le fichier : " + motsFrancais);

            } catch (IOException e) {
                System.out.println("Erreur lors de la lecture du fichier : " + e.getMessage());
            }
        } else {
            System.out.println("Fichier non trouvé : " + fichier.getAbsolutePath());
        }
         
         
        //Assure que la liste est trié
        Collections.sort(motsFrancais);
        
        //Nettoie la liste (enlève les espaces et met tout en minuscule)
        for (int i = 0; i < motsFrancais.size(); i++) {
                motsFrancais.set(i, motsFrancais.get(i).trim().toLowerCase());
        }
		
		
		return motsFrancais;
	}
	
	
	
    ////////////////////////////////////////FONCTION POUR GENERER LES LETTRES ALEATOIRES\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\
    
    public static List<String> genererLettresAléatoires(int taille){ 
       Random random = new Random();

        // Tableaux de voyelles et de consonnes sont crées et intialisé 
        String[] voyelles = {"a", "e", "i", "o", "u", "y"};
        String[] consonnes = {"b", "c", "d", "f", "g", "h", "j", "k", "l", "m", "n", "p", "q", "r", "s", "t", "v", "w", "x", "z"};

        // Générer 10 lettres générées aléatoires à l'aide d'une boucle
        List<String> lettresGenerees = new ArrayList<>();
        for (int i = 0; i < 10; i++) {
            // Choisir aléatoirement une voyelle ou une consonne: 
            //Cette ligne utilise random.nextBoolean() pour choisir de façon aléatoire entre true ou false. 
            //Si c'est true, on choisira une voyelle ; si c'est false, une consonne.
            boolean isVoyelle = random.nextBoolean();

            // Générer une lettre aléatoire
            
            if (isVoyelle) {
                //cette ligne sélectionne une voyelle aléatoire à partir du tableau voyelles. 
                //La méthode random.nextInt(voyelles.length) génère un nombre entier entre 0 et 
                //la longueur du tableau voyelle exclue (ici 6),puis récupère la voyelle correspondante.
                lettresGenerees.add(voyelles[random.nextInt(voyelles.length)]);
            } else {
                lettresGenerees.add(consonnes[random.nextInt(consonnes.length)]);
            }
        }  
    return lettresGenerees;
    }
    
    
    
////////////FONCTION BOLEENE QUI VERIFIE SI UN MOT DU DICTIONNAIRE PEUT ETRE FORMER A PARTIR DES LETTRES ALEATOIRES\\\\\\\

    public static boolean peutFormerMot(String mot, List<String> lettres) {
        
        List<String> lettresRestantes = new ArrayList<>(lettres);

        // Boucle sur chaque caractère du mot
        for (int i = 0; i < mot.length(); i++) {
            String caractere = String.valueOf(mot.charAt(i));//La méthode String.valueOf() est utilisée pour convertir un  un caractère de type char en une chaîne de caractères (String). 
            if (lettresRestantes.contains(caractere)) {      // nécessaire car les méthodes de manipulation des chaînes (comme contains() ou remove()) fonctionnent avec des String, pas des char.
                lettresRestantes.remove(caractere); // Retirer la lettre trouvée de la liste
            } else {
                return false; // Lettre non trouvée, le mot ne peut pas être formé
            }
        }
        // Toutes les lettres ont été trouvées
        return true;
    }
    

    
        
///////////////////////////FONCTION POUR TROUVER LE MOT LE PLUS DANS LA LISTE DES MOTS VALIDES\\\\\\\\\\\\\\\\\\\\\\\\\\

    public static List<String> trouverMotsLesPlusLongs(List<String> motsValides) {
        
        List<String> motsLesPlusLongs = new ArrayList<>(); // Liste pour stocker les mots les plus longs
        int longueurMax = 0;// Initialisation avec une liste de chaîne vide
        // Parcours de la liste des mots valides
        for (int i = 0; i < motsValides.size(); i++) {
            String mot = motsValides.get(i); // Récupère le mot à l'indice i
            int longueurMot = mot.length(); // Calcule la longueur du mot

        // Si un mot plus long est trouvé, on réinitialise la liste
            if (longueurMot > longueurMax) {
                motsLesPlusLongs.clear(); // Réinitialisation de la liste
                motsLesPlusLongs.add(mot); // Ajout du nouveau mot le plus long
                longueurMax = longueurMot; // Mise à jour de la longueur maximale
            } else if (longueurMot == longueurMax) {
                motsLesPlusLongs.add(mot); // Si un mot a la même longueur maximale, on l'ajoute à la liste
        }
    }
    return motsLesPlusLongs; // Retourne la liste des mots les plus longs
}
    
    
    
    
////////////////////////////////////////////FONCTION POUR CALCULER LE SCORE\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\

    public static int calculerScore(String prenomJoueur,String motJoueur, boolean estValide, String motAdversaire,boolean motAdverse) {
        if (estValide==false || motJoueur.length() < motAdversaire.length() && motAdverse==true) {
            System.out.println(prenomJoueur+"! Vous avez échoué ce tour!!");
            return 0;
        }
        System.out.println(prenomJoueur+"! Vous avez réussi ce tour!!");
        return motJoueur.length();
    }
 
    ////////////////DEMANDER JOUEUR S'IL PRET///////////////////////////////////////
    private static boolean JoueurPrêt (String prenom) {
    Scanner scanner = new Scanner(System.in);
    System.out.print(prenom + ", êtes-vous prêt à commencer la saisie du mot avec délai ? (oui/non) : ");
    
    // Correction de la condition et du return
    if (scanner.nextLine().trim().equalsIgnoreCase("oui")) {
    return true;
    }
    return false;
}    
  
 ////////////////// MÉTHODE POUR GÉRER LA SAISIE DU MOT PAR UN JOUEUR //////////////////
    public static String jouerTourJoueur(String prenom,List<String> lettresAleatoires) {
        if (JoueurPrêt(prenom)) {
            System.out.print(prenom + ", entrez le mot le plus long que vous pouvez former : ");
            String motJoueur = saisirMotAvecDelai(lettresAleatoires);
            if (!motJoueur.isEmpty()) {
                //System.out.println("🎯 " + prenom + ", vous avez saisi le mot : " + motJoueur);
                return motJoueur;
            } else {
                System.out.println("🚨 " + prenom + ", vous n'avez pas saisi de mot à temps !");
            }
        } else {
            System.out.println("👋 D'accord " + prenom + ", revenez quand vous serez prêt !");
        }
        return "";
    }
   
///////////////////////////////FONCTION POUR SAISIR UN MOT AVEC UN DELAI DE 30 SECONDES\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\

    public static String saisirMotAvecDelai(List<String> lettresAleatoires) {
    System.out.println("Lettres aléatoires : " + lettresAleatoires);
    Scanner scanner = new Scanner(System.in); // Utilise Scanner pour la saisie
    String mot = "";// Déclarer et initialiser la variable mot pour stocker le mot saisi par chaque joueur.
    final boolean[] tempsEcoule = {false};// Indique si le temps est écoulé ou non pendant la saisie d'un mot.final est utilisé pour garantir que la référence au tableau ne changera pas. Ainsi on ne peut pas réassigner le tableau lui-même à un autre tableau, mais les valeurs à l'intérieur du tableau peuvent être modifiées.
    Timer timer = new Timer();// Gérer le compte à rebours :
        
    //Tâche à exécuter après un certain délai.
    TimerTask task = new TimerTask() {
        @Override
        public void run() {// Code exécuté lorsque le compte à rebours est terminé
            System.out.println("⏰ Temps écoulé ! Fin de la saisie.");
            tempsEcoule[0] = true; // Indique que le temps est écoulé 
            timer.cancel();// Arrêter le timer
        }
    };

    timer.schedule(task, 30000);/* La méthode schedule() de l'objet Timer schedule() permet 
        de planifier l'exécution d'une tâche après un certain délai.Ici, après 30 secondes, 
        la méthode run() sera appelée, annonçant que le temps est écoulé.*/

    System.out.println("⏳ Vous avez 30 secondes pour saisir un mot : ");
    long startTime = System.currentTimeMillis();/* La méthode System.currentTimeMillis() est utilisée pour obtenir le temps actuel en millisecondes. 
    Cette valeur est stockée dans startTime pour vérifier combien de temps s'est écoulé pendant la saisie.*/

    while (!tempsEcoule[0]) { // Boucle d'attente pendant que le temps n'est pas écoulé
        if (scanner.hasNextLine() && (System.currentTimeMillis() - startTime) < 30000) { // Vérification si l'utilisateur a saisi une ligne et si le temps ne dépasse pas 30 secondes
            mot = scanner.nextLine().trim().toLowerCase();
            tempsEcoule[0] = true;
            timer.cancel();
            break;// Sortir de la boucle
        }
    }

    return mot;
}

    
        
//////////////////////////////////////////////// FONCTION PRINCIPALE DU JEU\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\

    public static void jouerHumainVersusHumain(int epreuve, String prenomJoueur1, String prenomJoueur2, String motJoueur1, String motJoueur2, List<String> motsValides, int[] scoresTotaux) {
    // Vérification de la validité des mots
    boolean motJoueur1Valide = motsValides.contains(motJoueur1);
    boolean motJoueur2Valide = motsValides.contains(motJoueur2);

    // Calcul des scores
    int scoreJoueur1 = calculerScore(prenomJoueur1, motJoueur1, motJoueur1Valide, motJoueur2, motJoueur2Valide);
    int scoreJoueur2 = calculerScore(prenomJoueur2, motJoueur2, motJoueur2Valide, motJoueur1, motJoueur1Valide);

    // Appel à la fonction pour trouver et afficher le mot le plus long parmi les mots valides
    List<String> motsLesPlusLongs = trouverMotsLesPlusLongs(motsValides);

    // Afficher le score de l'épreuve
    System.out.println("\n======SCORE DE LA PARTIE LETTRE " + epreuve + "=======");
    System.out.println(prenomJoueur1 + " votre score pour ce tour est : " + scoreJoueur1 + " points");
    System.out.println(prenomJoueur2 + " votre score ce tour est de : " + scoreJoueur2 + " points");

    // Ajouter le score total
    scoresTotaux[0] += scoreJoueur1;
    scoresTotaux[1] += scoreJoueur2;

    // Vérification si l'un des joueurs a trouvé le mot le plus long
    if (motsLesPlusLongs.contains(motJoueur1)) {
        System.out.println(prenomJoueur1 + " a trouvé un des mots les plus longs !");
    }
    if (motsLesPlusLongs.contains(motJoueur2)) {
        System.out.println(prenomJoueur2 + " a trouvé un des mots les plus longs !");
    }

    // Afficher qui est en tête après cette épreuve
    if (scoresTotaux[0] > scoresTotaux[1]) {
        System.out.println("🏆 " + prenomJoueur1 + " est en tête avec un score de " + scoresTotaux[0] + " points");
        System.out.println("❌ " + prenomJoueur2 + " suit avec un score de " + scoresTotaux[1] + " points");
    } else if (scoresTotaux[1] > scoresTotaux[0]) {
        System.out.println("🏆 " + prenomJoueur2 + " est en tête avec un score de " + scoresTotaux[1] + " points");
        System.out.println("❌ " + prenomJoueur1 + " suit avec un score de " + scoresTotaux[0] + " points");
    } else {
        System.out.println("⚖️ Égalité entre les deux joueurs ! " + scoresTotaux[0] + " points");
    }
}

}


