import java.io.File;
import java.io.FileNotFoundException;
import java.util.Scanner;
import java.util.concurrent.*;
import java.util.ArrayList;
import java.util.Arrays;

public class deschiffresetdeslettres{
	private static char[] tirage = new char[10]; // variable pour stocker les lettres tirees
    private static int score1, score2;  // variables pour stocker le score des deux joueurs tout au long de la partie  

    public static void main(String[] args) {
        // initialisation des scores a 0
        score1 = 0;
        score2 = 0;

        for (int i = 0; i < 10; i++) { // une partie de 10 tours
		    System.out.println();
            System.out.println("TOUR " + (i + 1));

            // mode chiffre quand i est pair
            if (i % 2 == 0) {
                modelettres();
            } 
            // mode lettres quand i est impair
            else {
                modechiffres();
            }
            if (i!=9) 
            System.out.println("Veuillez appuyer sur Entree pour passez au tour suivant");
            String attente=Lire.S();
        }

        // affichage des scores totaux finaux apres les 10 tours
        System.out.println();
        System.out.println( "FIN DE LA PARTIE");
        if (score1 > score2) {
            System.out.println("Bravo au Joueur 1 ! Vous remportez la partie avec un score de " + score1 + " points");
            System.out.println("Le joueur 2 termine avec un score de " + score2 + " points");
        } else if (score1 < score2) {
            System.out.println("Bravo au Joueur 2 ! Vous remportez la partie avec un score de " + score2 + " points");
            System.out.println("Le joueur 1 termine avec un score de " + score1 + " points");
        } else {
            System.out.println("C'est une egalite ! Les deux joueurs ont un score de " + score1 + " points");
        }
    }
    // MODE LETTRES
    public static void modelettres() {
		
		int scoreJoueur1=0;
		int scoreJoueur2=0;
        tirage_lettre();
        
        // Joueur 1
        System.out.println("Joueur 1 : entrez votre mot en majuscule, vous avez 15 secondes");
        String mot1 = chronolettres(15);

        if (mot1.equals("")) {
            System.out.println("Temps ecoule pour le Joueur 1. Aucun mot saisi.");
        } else {
            if (!verifier_dictionnaire(mot1)) {
                System.out.println("Votre mot n'est pas dans le dictionnaire");
            }
            if (!verifier_lettres(mot1)) {
                System.out.println("Votre mot ne contient pas les bonnes lettres");
            }
        }
        // Calcul du score du joueur 1 
        scoreJoueur1 = calculer_score_lettres(mot1);

        // Joueur 2
        System.out.println(" Joueur 2 : entrez votre mot en majuscule, vous avez 15 secondes");
        String mot2 = chronolettres(15);

        if (mot2.equals("")) {
            System.out.println("Temps ecoule pour le Joueur 2. Aucun mot saisi.");
        } else {
            if (!verifier_dictionnaire(mot2)) {
                System.out.println("Votre mot n'est pas dans le dictionnaire");
            }
            if (!verifier_lettres(mot2)) {
                System.out.println("Votre mot ne contient pas les bonnes lettres");
            }
        }
        // calcul du score du joueur 2
        scoreJoueur2 = calculer_score_lettres(mot2);
        
        //affichage de la meilleur solution 
        System.out.println("La meilleure solution est : " + meilleure_solution_lettres(tirage)); 
        
        // comparaison et sauvegarde des scores des joueurs à la fin du tour 
        mise_a_jour_scores(scoreJoueur1, scoreJoueur2);
}
       
    public static int calculer_score_lettres(String mot) {
        if (verifier_dictionnaire(mot) && verifier_lettres(mot)) {
            return mot.length();  // Le score est egal a  la longueur du mot si ce dernier est valide
        } else {
            return 0;  // si le mot est invalide, le score est de 0
        }
    }
    
    public static String chronolettres(int temps) {
        ExecutorService executor = Executors.newSingleThreadExecutor();// un executeur est cree pour gerer la saisie de l'utilisateur  tout en controlant son interruption
    Future<String> reponse = executor.submit(() -> { //"reponse" sera un futur resultat
        return Lire.S(); // lit le mot saisie par l'utilisateur
    });

    try {
        return reponse.get(temps, TimeUnit.SECONDS);}// attend que la tache se termine pour recuperer le mot
     catch (TimeoutException e) { // l'exception TimeoutException est levee
        return "";} // retourne une chaine vide si le joueur n'a pas repondu a  temps
     catch (Exception e) {
       return "";} // gestion des autres erreurs
     finally {// se produira dans tous les cas
        executor.shutdownNow();} // arreter l'executor
}

    public static void tirage_lettre() {
        char[] consonne = {'B', 'C', 'D', 'F', 'G', 'H', 'J', 'K', 'L', 'M', 'N', 'P', 'Q', 'R', 'S', 'T', 'V', 'W', 'X', 'Z'}; 
        char[] voyelle = {'A', 'E', 'I', 'O', 'U', 'Y'}; 
        tirage = new char[10]; // tableau defini plus haut pour stocker les lettres tirees 

        System.out.print("Les 10 lettres sont : ");
        for (int i = 0; i < 10; i++) {
            int pile_ou_face = (int) (Math.random() * 2); // genere 0 ou 1 pour choisir consonne ou voyelle
            if (pile_ou_face == 0) { // la ieme lettre sera une consonne
                int indice = (int) (Math.random() * 20); // genere un indice aleatoire entre 0 et 19
                tirage[i] = consonne[indice]; // stocke la lettre dans le tableau
            } else {
                int indice = (int) (Math.random() * 6); // genee un indice aleatoire entre 0 et 5
                tirage[i] = voyelle[indice]; // stocke la lettre dans le tableau
            }
            System.out.print(tirage[i] + " | "); // affiche la lettre avec un espace
        }
        System.out.print("\n\n "); // juste pour afficher le texte suivant a la ligne
    }

    public static boolean verifier_lettres(String mot) { // verifie si le mot contient des lettres valables 
        char[] lettres_restantes = tirage.clone();// lettres tirees sont copiees dans une liste que l'on va modifier sans pour autant modifier tirage

        for (int i = 0; i < mot.length(); i++) {
            char lettre = mot.charAt(i); // "lettre" prend la valeur de chaque lettre du mot
            boolean trouve = false;
            for (int j = 0; j < lettres_restantes.length; j++) {
                if (lettres_restantes[j] == lettre) {
                    lettres_restantes[j] = ' '; // supprime la lettre utilisee pour ne pas l'avoir en double
                    trouve = true;
                    break; // passe a la lettre suivante du mot
                }
            }
            if (!trouve) {
                return false; // si une lettre n'est pas valide, le mot est invalide
            }
        }
        return true; // si toutes les lettres sont valides, le mot est valide
    }

    public static boolean verifier_dictionnaire(String mot) {// verifie si le mot est dans le dictionnaire
        File dico = new File("dictionnaire.txt");// creation d'un objet file pour ouvrir et lire le fichier
        try (Scanner scanner = new Scanner(dico)) {
            while (scanner.hasNextLine()) { //continue tant qu'il ya des lignes dans le fichier
                String ligne = scanner.nextLine().trim(); // lire la ligne et enlever les espaces
                if (ligne.equalsIgnoreCase(mot)) { // Comparer la ligne lue avec le mot recherche
                    return true; // si le mot est trouve, on retourne true
                }
            }
        } catch (Exception e) {
            System.out.println("Erreur lors de la lecture du fichier " ); // lignes pour eviter les bugs, sans ca la fonction ne marchait pas
        }
        return false; // si le mot n'a pas ete trouve dans le fichier
    }

    public static String meilleure_solution_lettres(char[] tirage) {
        File dico = new File("dictionnaire.txt");// creation d'un objet file pour ouvrir et lire le fichier
        String meilleure_solution_lettres = "";// initialisation de la variable pour stocker la meilleur solution

        try (Scanner scanner = new Scanner(dico)) {
            while (scanner.hasNextLine()) {//continue tant qu'il ya des lignes dans le fichier
                String mot = scanner.nextLine().trim();// lire la ligne et enlever les espaces
                char[] tirageArray = tirage.clone();// lettres tirees sont copiees dans une liste que l'on va modifier sans pour autant modifier tirage
                boolean existe = true;

                for (int i = 0; i < mot.length(); i++) {//parcourt chaque lettre du mot
                    char lettre = mot.charAt(i);//lettre devient le lettre a  la position i
                    boolean lettre_trouvee = false;// lettre_trouvee indique si la lettre est dans le tirage

                    for (int j = 0; j < tirageArray.length; j++) {//parcourt le tableau tirage
                        if (Character.toLowerCase(tirageArray[j]) == Character.toLowerCase(lettre)) {//regarde si les deux lettres sont egales
                            tirageArray[j] = ' ';// si oui on remplace par un espace pour ne pas l'utiliser deux fois
                            lettre_trouvee = true;
                            break;
                        }
                    }
                    if (!lettre_trouvee) {
                        existe = false;// sinon existe prend le valeur false
                        break;
                    }
                }
                if (existe && mot.length() > meilleure_solution_lettres.length()) {// si le mot est faisable et qu'il est plus long que la meilleure solution precedente
                    meilleure_solution_lettres = mot; //le mot devient alors la meilleure solution
                }
            }
        } catch (FileNotFoundException e) {
            System.out.println("Erreur lors de la lecture du fichier "); // lignes pour eviter les bugs, sans ca la fonction ne marchait pas
        }

        return meilleure_solution_lettres;
    }

      // MODE CHIFFRES
      public static void modechiffres() {
		  
          int[] tirage = new int[6];
          int scoreJoueur1=0;
          int scoreJoueur2=0;
    
      System.out.println("Vous disposez des nombres suivants :");
      for (int i = 0; i < 6; i++) {    //car 6 chiffres a tirer
        tirage[i] = tirage_chiffre();
    }
    
      // Tri des nombres en ordre decroissant
      Arrays.sort(tirage);     // le .sort permet de trier la liste dans l'ordre croissant
      for (int i = tirage.length - 1; i >= 0; i--) { //permet d'afficher les nombres dans l'ordre croissant
        System.out.print(tirage[i] + "   |  ");
    }
    System.out.println();
    
      // Tirage du nombre cible
      int cible = (int) (Math.random() * 899 + 101);  //899 car 899+101 = 100 donc le nombre est bien compris entre 101 et 999
      System.out.println();
      System.out.println("Il faut vous rapprocher le plus possible du nombre : " + cible);
      
      // Joueur 1
        System.out.println(" Joueur 1 : entrez votre nombre, vous avez 15 secondes : ");
      int nombre1 = chronochiffres(15); // Le joueur 1 donne son nombre
      boolean valide1 = verifier_chiffres(tirage, nombre1); // verification de sa solution
      if (nombre1 == 0) {
      System.out.println("Temps ecoule pour le Joueur 2. Aucun nombre n'a ete saisi.");
      }
      else {
      if (!valide1) {
        System.out.println("Vous avez propose un nombre invalide !");
      }
      }
      
      // Joueur 2
        System.out.println(" Joueur 2 : entrez votre nombre, vous avez 15 secondes : ");
      int nombre2=chronochiffres(15);
      boolean valide2 = verifier_chiffres(tirage, nombre2); // verification de sa solution
      if (nombre2 == 0) {
      System.out.println("Temps ecoule pour le Joueur 2. Aucun nombre n'a ete saisi.");
      }
      else {
      if (!valide2) {
        System.out.println("Vous avez propose un nombre invalide !");
    }
}

    // Calcul de la solution optimale
      String solution_optimale_chiffres = meilleure_solution_chiffres(tirage, cible);
        System.out.println("La solution optimale pour atteindre le nombre cible est :\n" + solution_optimale_chiffres);
   
    // Calcul du score des deux joueurs (le score d'un joueur depend du score de l'autre)
     int difference1 = Math.abs(cible - nombre1); // on calcule la difference entre le reponse donnee et la cible
     int difference2 = Math.abs(cible - nombre2);

     if (difference1 < difference2 && valide1) {
     scoreJoueur1 = calculer_score_chiffres(nombre1, difference1); // si la difference du joueur 1 est plus petite que celle du joueur 2 
                                                                   // et que la reponse du joueur 1 est valide, on calcule son score
    } 
     else if (difference2 < difference1 && valide2) {     
     scoreJoueur2 = calculer_score_chiffres(nombre2, difference2); // de meme si c'est la difference du joueur 2 qui est plus petite 
    } 
     else if (difference1 == difference2 && valide1 && valide2) {
     scoreJoueur1 = scoreJoueur2 = calculer_score_chiffres(nombre1, difference1); // si c'est une egalite les deux gagnent le meme score.
    }
     mise_a_jour_scores(scoreJoueur1, scoreJoueur2); // mise a jour des deux scores totaux a la fin du tour
}
   public static int chronochiffres(int temps) {
        ExecutorService executor = Executors.newSingleThreadExecutor();// un executeur est cree pour gerer la saisie de l'utilisateur  tout en controlant son interruption
    Future<Integer> reponse = executor.submit(() -> { //"reponse" sera un futur resultat
        return Lire.i(); // lit le mot saisie par l'utilisateur
    });

    try {
        return reponse.get(temps, TimeUnit.SECONDS);}// attend que la tache se termine pour recuperer le mot
     catch (TimeoutException e) { // l'exception TimeoutException est levee
        return 0;} // retourne une chaine vide si le joueur n'a pas repondu a  temps
     catch (Exception e) {
       return 0;} // gestion des autres erreurs
     finally {// se produira dans tous les cas
        executor.shutdownNow();} // arreter l'executor
}
     // fonction pour generer un nombre aleatoire
     public static int tirage_chiffre() {
     int nb_alea;
     float alea = (float) (Math.random());
    
     if (alea < 0.1) {
        nb_alea = 25;
     } else if (alea < 0.2) {
        nb_alea = 50;
     } else if (alea < 0.3) {
        nb_alea = 75;
     } else if (alea < 0.4) {
        nb_alea = 100;
     } else {
        nb_alea = (int) (Math.random() * 10 + 1);
     }
     return nb_alea;
}

     // fonction pour trouver la solution optimale en mode chiffres
     public static String meilleure_solution_chiffres(int[] tirage, int cible) {
     ArrayList<Integer> list = new ArrayList<>();    // pour creer une liste dynamique d'entiers
     for (int nombre : tirage) list.add(nombre);        // copie les nombres tires dans la liste

     StringBuilder solution = new StringBuilder();    // est utilise pour construire et manipuler des chaînes de caractères de maniere dynamique (donc mieux que string)
     if (verifier_calcul(list, cible, solution)) {
        return solution.toString();
     } else {
        return "Aucune solution exacte trouvee.";
     }
}

     // fonction recursive pour resoudre le probleme
     public static boolean verifier_calcul(ArrayList<Integer> list, int cible, StringBuilder solution) {
     if (list.contains(cible)) {
        solution.append(cible).append(" est atteint."); //apend est utile pour modifier du texte (vient grace a Stringbuilder)
        return true;
     }

     // une boucle qui permet d'explorer toutes les combinaisons possibles entre les nombres tires
     for (int i = 0; i < list.size(); i++) {                //permet de parcourir tous les nombres qu'on a copie dans list
        for (int j = i + 1; j < list.size(); j++) {    // parcours les nombres restant apres le premier
            for (int oper = 0; oper < 4; oper++) {        // test les 4 operateurs possibles
                ArrayList<Integer> copie = new ArrayList<>(list);        //on copie la liste pour pouvoir faire nos tests sans impacter la liste initiale
                calculs_nombres(i, j, oper, copie);
                if (!copie.contains(0) && verifier_calcul(copie, cible, solution)) {    // verifie que le resultat n'est pas nul et si la solution a ete trouvee
                    solution.insert(0, list.get(i) + (oper == 0 ? "+" : oper == 1 ? "-" : oper == 2 ? "*" : "/") + list.get(j) + "=" + copie.get(i) + "\n");
                    return true;
                }
            }
        }
      }
      return false;
}

     // Fonctions de calcul possible entre deux nombres
     public static void calculs_nombres(int i1, int i2, int n_oper, ArrayList<Integer> list) {
     int nbr = 0, nb1 = list.get(i1), nb2 = list.get(i2);
     switch (n_oper) {
        case 0: nbr = nb1 + nb2; break;
        case 1: nbr = nb1 - nb2; break;
        case 2: nbr = nb1 * nb2; break;
        case 3: nbr = (nb2 != 0 && nb1 % nb2 == 0) ? (nb1 / nb2) : 0; break;
     }
     list.set(i1, nbr);
     list.remove(i2);
}

     // Fonction pour verifier si une solution est valide
     public static boolean verifier_chiffres(int[] tirage, int resultat) {
     ArrayList<Integer> list = new ArrayList<>();
     for (int nombre : tirage) list.add(nombre);

     StringBuilder solution = new StringBuilder();
     return verifier_calcul(list, resultat, solution);
}
     // Calcul du score du joueur en mode chiffres
     public static int calculer_score_chiffres(int nombre, int difference) {
     if (nombre != 0) {
        if (difference == 0) {
            return 10; // Score si le compte est bon
        } else {
            return 7; // Score pour la solution la plus proche de la cible
        }
     }
     return 0; // si la solution n'est pas valide
}

     // comparaison, sauvegarde et affichage des scores des joueurs a la fin de chaque tour
     public static void mise_a_jour_scores(int scoreJoueur1, int scoreJoueur2) {
     if (scoreJoueur1 < scoreJoueur2) {
        System.out.println("Bravo au joueur 2 ! Vous gagnez  " + scoreJoueur2 + " points");
        score2 = (score2 + scoreJoueur2); // mise a jour du score total des joueurs selon leur perfromances
     } else if (scoreJoueur1 == scoreJoueur2) {
        if (scoreJoueur1 == 0) {
            System.out.println("Aucun point n'a ete marque ");
        } else {
            System.out.println("C'est une egalite ! Vous marquez chacun " + scoreJoueur1 + " points.");
        }
        score1 = (score1 + scoreJoueur1); 
        score2 = (score2 + scoreJoueur2); 
     } else {
        System.out.println("Bravo au joueur 1 ! Vous remportez ce tour avec un score de " + scoreJoueur1 + " points");
        score1 = (score1 + scoreJoueur1); 
     }
}
}



