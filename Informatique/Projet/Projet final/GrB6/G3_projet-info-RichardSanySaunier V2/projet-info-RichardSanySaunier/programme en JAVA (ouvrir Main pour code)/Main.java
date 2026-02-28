import java.util.*;
import java.io.*;

// Classe principale : Main
public class Main{
    public static void main(String[] args) { 
        Scanner scanner = new Scanner(System.in); // Création d'un objet Scanner pour lire les entrées utilisateur
        System.out.println("Bienvenue dans le jeu 'Des Chiffres et des Lettres'!"); // Affichage d'un message de bienvenue

        // Création des joueurs
        System.out.print("Entrez le nom du joueur 1 : "); // Création du premier joueur
        Joueur joueur1 = new Joueur(scanner.nextLine()); // On crée un Joueur avec le nom entré par l'utilisateur

        System.out.print("Entrez le nom du joueur 2 : "); // Création du deuxième joueur
        Joueur joueur2 = new Joueur(scanner.nextLine()); // Même chose pour le second joueur
        
        // Lancement des 5 manches
        for (int manche = 1; manche <= 5; manche++) {
            System.out.println("\n--- Manche " + manche + " ---"); // Affichage du numéro de la manche en cours

            // Mode Lettres : Le mot le plus long
            System.out.println("Mode Lettres : Le mot le plus long");
            Lettres.jouer(joueur1, joueur2, scanner, manche); // Appel de la classe Lettres pour cette manche

            // Mode Chiffres : Le compte est bon
            System.out.println("Mode Chiffres : Le compte est bon");
            Chiffres.jouer(joueur1, joueur2, scanner); // Appel de la classe Chiffres pour cette manche
        }
        // Affichage des résultats finaux après les 5 manches
        Resultat.afficherResultats(joueur1, joueur2);
    }
}

// Classe Joueur
class Joueur {
    private String nom; // stocke le nom du joueur, de type String
    private int score; //stocke le score du joueur, de type entier (int)

    public Joueur(String nom) {
        this.nom = nom; // Initialisation du 'nom' avec la valeur donnée au départ
        this.score = 0; // Initialisation du score à 0 par défaut lors de la création du joueur
    }
	
	// Méthode pour obtenir le nom du joueur
    public String getNom() {
        return nom; // Retourne le nom du joueur
    }

	// Méthode pour obtenir le score du joueur
    public int getScore() {
        return score; // Retourne le score actuel du joueur
    }

	// Méthode pour ajouter des points au score du joueur
    public void ajouterPoints(int points) {
        this.score += points; // Augmente le score du joueur en ajoutant les points spécifiés
    }
}


// Classe Lettres : Le mot le plus long
class Lettres {
    private static final String VOYELLES = "AEIOUY"; //définie les lettres voyelles
    private static final String CONSONNES = "BCDFGHJKLMNPQRSTVWXZ"; //définie les lettres consonnes
    private static Set<String> dictionnaire; //pour que le dictionnaire des mots fonctionne

    static {
        dictionnaire = new HashSet<>();
        try (BufferedReader br = new BufferedReader(new FileReader("dictionnaire.txt"))) { // appel le dictionnaire enregistrer (fichier text)
            String ligne;
            while ((ligne = br.readLine()) != null) {
                dictionnaire.add(ligne.trim().toUpperCase());
            }
        } catch (IOException e) {
            System.err.println("Erreur lors du chargement du dictionnaire : " + e.getMessage()); // si le dictionnaire n'est pas trouvé on nous l'indiquera
        }
    }

    public static void jouer(Joueur joueur1, Joueur joueur2, Scanner scanner, int manche) {
        Random random = new Random();

        Joueur joueurActuel = (manche % 2 == 1) ? joueur1 : joueur2;
        System.out.print(joueurActuel.getNom() + ", choisissez le nombre de voyelles : "); //demande a un joueur de donner le nombre de voyelles
        int nbVoyelles = scanner.nextInt(); //reprends ce qui est donner par l'utilisateur
        scanner.nextLine(); // Consommer la ligne

        String tirage = genererTirage(nbVoyelles, random);
        System.out.println("Tirage : " + tirage); //tirage de lettre aleatoire

        
        chrono.lancerChronometre(30); //appel au chronometre (30 seconde)

        String mot1 = demanderMot(joueur1, scanner); //demander le mot au premier joueur
        String mot2 = demanderMot(joueur2, scanner); // idem au deuxieme

		// calcul des points en fonction de la longeur du mot
        int points1 = motValide(mot1, tirage) ? mot1.length() : 0;
        int points2 = motValide(mot2, tirage) ? mot2.length() : 0;

		// déterrmine le gagnant de la manche
        if (points1 > points2) {
            joueur1.ajouterPoints(points1);
            System.out.println(joueur1.getNom() + " gagne avec " + mot1 + " (" + points1 + " points)");
        } else if (points2 > points1) {
            joueur2.ajouterPoints(points2);
            System.out.println(joueur2.getNom() + " gagne avec " + mot2 + " (" + points2 + " points)");
        } else {
            System.out.println("Égalité avec " + points1 + " points chacun !");
        }
        String motOptimal = trouverMotOptimal(tirage);
        //affiche le mot le plus long possible pour la manche (un des plus grands seulement)
System.out.println("Le mot le plus long possible était : " + motOptimal + " (" + motOptimal.length() + " lettres)");

    }

	//génère un tirage de lettre aléatoir avec le bon nombre de voyelles
    private static String genererTirage(int nbVoyelles, Random random) {
        StringBuilder tirage = new StringBuilder();
        for (int i = 0; i < nbVoyelles; i++) {
            tirage.append(VOYELLES.charAt(random.nextInt(VOYELLES.length())));
        }
        for (int i = nbVoyelles; i < 10; i++) {
            tirage.append(CONSONNES.charAt(random.nextInt(CONSONNES.length())));
        }
        return tirage.toString();
    }

	//demande le mot au joueur et enregistre le mot du joueur
    private static String demanderMot(Joueur joueur, Scanner scanner) {
        System.out.print(joueur.getNom() + ", entrez votre mot : ");
        return scanner.nextLine().toUpperCase();
    }
    
	//vérifie que le mot est valide
    private static boolean motValide(String mot, String tirage) {
        if (!dictionnaire.contains(mot)) {
            System.out.println("Le mot " + mot + " n'est pas dans le dictionnaire.");
            return false;
        }

        Map<Character, Integer> freqTirage = new HashMap<>();
        for (char c : tirage.toCharArray()) {
            freqTirage.put(c, freqTirage.getOrDefault(c, 0) + 1);
        }
        
		// vérifie que le mot n'est bien que des lettres du tirage
        for (char c : mot.toCharArray()) {
            if (freqTirage.getOrDefault(c, 0) <= 0) {
                System.out.println("Le mot " + mot + " utilise des lettres non disponibles dans le tirage.");
                return false;
            }
            freqTirage.put(c, freqTirage.get(c) - 1);
        }

        return true;
    }
    private static String trouverMotOptimal(String tirage) { //pour chercher le meilleur mot possible
    Map<Character, Integer> freqTirage = new HashMap<>();
    for (char c : tirage.toCharArray()) {
        freqTirage.put(c, freqTirage.getOrDefault(c, 0) + 1);
    }

    String motOptimal = "";
    for (String mot : dictionnaire) {
        if (motValideAvecFreq(mot, freqTirage) && mot.length() > motOptimal.length()) {
            motOptimal = mot;
        }
    }
    return motOptimal;
}

//vérifie si le mot est possible avec la frequence de lettre donné
private static boolean motValideAvecFreq(String mot, Map<Character, Integer> freqTirage) {
    Map<Character, Integer> freqMot = new HashMap<>();
    for (char c : mot.toCharArray()) {
        freqMot.put(c, freqMot.getOrDefault(c, 0) + 1);
    }

    for (Map.Entry<Character, Integer> entry : freqMot.entrySet()) {
        if (freqTirage.getOrDefault(entry.getKey(), 0) < entry.getValue()) {
            return false;
        }
    }
    return true;
}
}

//Classe chiffres: le compte est bon
class Chiffres {
    public static void jouer(Joueur joueur1, Joueur joueur2, Scanner scanner) {
        Random random = new Random();

        int[] nombres = new int[6];
        for (int i = 0; i < 6; i++) {
            nombres[i] = 1 + random.nextInt(100); //tirage des 6 nombres au hasard et affichage tableau
        }
        int cible = 101 + random.nextInt(899); //tirage du nombre cible

        System.out.println("Nombres tirés : " + Arrays.toString(nombres)); //affichage des nombres au hasard
        System.out.println("Nombre cible : " + cible); //affichage du nombre cible
        
        chrono.lancerChronometre(40); //appel au chronometre (40 seconde)

        System.out.print(joueur1.getNom() + ", entrez votre résultat final : "); //demande de la réponse joueur 1
        int resultat1 = scanner.nextInt(); //enregistrer le résultat du joueur 1

        System.out.print(joueur2.getNom() + ", entrez votre résultat final : "); //demande de la réponse joueur 2
        int resultat2 = scanner.nextInt(); //enregistrer le résultat du joueur 2
        scanner.nextLine();

        int ecart1 = Math.abs(cible - resultat1); //calcul de d'écart entre le résultat et la cible du joueur 1
        int ecart2 = Math.abs(cible - resultat2); //calcul de d'écart entre le résultat et la cible du joueur 2

        Joueur joueurPlusProche; //mise en place des variables entières pour savoir l'écart entre la cible et le résultat des joueurs
        int resultatPlusProche;
        int ecartPlusProche;
        
		//analyse du joueur le plus proche du nombre cible avec son résultat et son écart
        if (ecart1 < ecart2) { // joueur 1 le plus proche
            joueurPlusProche = joueur1;
            resultatPlusProche = resultat1;
            ecartPlusProche = ecart1;
        } else if (ecart2 < ecart1) { //joueur 2 le plus proche
            joueurPlusProche = joueur2;
            resultatPlusProche = resultat2;
            ecartPlusProche = ecart2;
        } else { //cas d'égalité : les écarts sont les mêmes
            System.out.println("Égalité des écarts : aucun point attribué :(");
            return;
        }

		//affichage du joueur le plus proche avec l'écart entre son résultat et la cible
        System.out.println(joueurPlusProche.getNom() + " est le plus proche avec un écart de " + ecartPlusProche + ".");
        // demande uniquement au joueur le plus proche de détailler ses calculs (pour vérifier si il a juste)
        System.out.println(joueurPlusProche.getNom() + ", détaillez vos calculs pour atteindre " + cible + ":");

        int resultatVerifie = demanderCalcul(joueurPlusProche, scanner, nombres);
        
        // attribution des points : 10 si le résulat donné et vérifié est le cible, 7 si c'est le plus proche
        if (resultatVerifie == cible) { 
            joueurPlusProche.ajouterPoints(10);
            System.out.println(joueurPlusProche.getNom() + " a donné un calcul exact et gagne 10 points !");
        } else if (resultatVerifie == resultatPlusProche) {
            joueurPlusProche.ajouterPoints(7);
            System.out.println(joueurPlusProche.getNom() + " a donné un calcul correct mais pas exact, et gagne 7 points !");
        //0 point pour le joueur le plus proche mais dont le résultat n'a pas pu être trouvé avec calculatrice (fonction demanderCalcul)
        } else { 
            System.out.println("Calcul incorrect ! Aucun point pour " + joueurPlusProche.getNom() + ".");
        }

        afficherOptimalite(nombres, cible); //affichage de l'optimalité
    }

	//fonction qui premet de confirmer et calculer le résultat du joueur le plus proche de la cible
    private static int demanderCalcul(Joueur joueur, Scanner scanner, int[] nombres) {
        int resultat = 0; //initialisation du résultat à 0
        boolean calculCorrect = true;

		//demande des calculs intermédiaires pour le joueur ( 5 calculs intérmédiaires possibles)
        for (int i = 0; i < 5; i++) { 
            System.out.print("Étape " + (i + 1) + " : Entrez l'opération (ou 'FIN' pour terminer) : "); //demande du type d'opération algébrique
            String operation = scanner.nextLine().toUpperCase();
            if (operation.equals("FIN")) { // si le joueur écrit fin, il a atteint le résultat qu'il souhaite : fin calculs
                break;
            }

            System.out.print("Entrez le premier nombre : "); //entrer opérande 1
            int a = scanner.nextInt();
            System.out.print("Entrez le deuxième nombre : "); //entrer opérande 2
            int b = scanner.nextInt();
            scanner.nextLine();

			//calculatrice
            switch (operation) {
                case "+":
                    resultat = a + b;
                    break;
                case "-":
                    resultat = a - b;
                    break;
                case "*":
                    resultat = a * b;
                    break;
                case "/":
                    if (b != 0 && a % b == 0) {
                        resultat = a / b;
                    } else {
                        System.out.println("Division impossible ou non entière ! Calcul incorrect.");
                        calculCorrect = false;
                    }
                    break;
                default: //résulat de la calculatrice ne correspond pas à ce qui était annoncé
                    System.out.println("Opération invalide ! Calcul incorrect.");
                    calculCorrect = false;
                    break;
            }

            if (!calculCorrect) {
                break;
            }

            System.out.println("Résultat intermédiaire : " + resultat); //affichage des résultats intermediaires
        }

		// affichage du résultat du joueur soit juste soit faux 
        if (calculCorrect) {
            System.out.println(joueur.getNom() + " a terminé avec un résultat de : " + resultat);
        } else {
            System.out.println("Calcul incorrect pour " + joueur.getNom() + ".");
            resultat = Integer.MAX_VALUE;
        }

        return resultat;
    }

	//affichage de la solution optimale et calculs
    private static void afficherOptimalite(int[] nombres, int cible) { //les paramètres sont le tableau des 6 entiers et le nombre cible
        List<String> etapes = new ArrayList<>(); //liste à compléter qui garde une trace des calculs qui ont menés au résultat optimal
        int meilleurResultat = trouverMeilleurResultat(nombres, cible, etapes); //mise en place de la variable du meilleur résultat
        
		// affichage du résultat optimal et son développement algébrique
        System.out.println("Le meilleur résultat atteignable est : " + meilleurResultat);
        System.out.println("Les calculs pour atteindre le résultat sont :");
        for (String etape : etapes) { // boucle à travers toutes les étapes enregistrées dans la liste
            System.out.println(etape); //affiche chaques étapes
        }
    }

	//fonction pour trouver le résultat optimal
	//les paramètres sont le tableau, la cible et la liste à compléter des calculs qui menent à la cible
    private static int trouverMeilleurResultat(int[] nombres, int cible, List<String> etapes) { 
        Set<Integer> combinaisons = new HashSet<>(); //paramètre qui enregistre les résultats générés
        Map<Integer, String> calculs = new HashMap<>(); //paramètre qui enregistre chaque résultat à son étape de calcul
        //Generer toutes les combinaisons possible avec les nombres, les résultats intermédiaires (combinaisons) et sauvegarder tous les calculs
        genererCombinaisons(nombres, combinaisons, calculs); 

        int meilleurResultat = Integer.MAX_VALUE; // initialise le meilleur résultat avec une valeur infinie positive
        int ecartMin = Integer.MAX_VALUE; // initialise l'écart minimal avec une valeur infinie positive

        for (int resultat : combinaisons) {  // parcourt tous les résultats générés
            int ecart = Math.abs(cible - resultat); // calcul de l'écart entre le résultat et la cible
            // si cet écart est plus petit que l'écart minimal actuel remise à jour de l'écart minimal et du meilleur résultat
            if (ecart < ecartMin) { 
                ecartMin = ecart;
                meilleurResultat = resultat;
            }
        }

		// si le meilleur résultat a des étapes associées dans la carte "calculs" (enregistre résultat à son calcul) il faut ajouter la nouvelle étape
        if (calculs.containsKey(meilleurResultat)) {
            etapes.add(calculs.get(meilleurResultat));
        }

        return meilleurResultat; // renvoie le meilleur résultat
    }

	//Generer toutes les combinaisons possible avec les nombres, les résultats intermédiaires (combinaisons) et sauvegarder tous les calculs
    private static void genererCombinaisons(int[] nombres, Set<Integer> combinaisons, Map<Integer, String> calculs) {
        List<Integer> nombreList = new ArrayList<>(); // convertit le tableau en une liste pour une manipulation plus facile
        for (int nombre : nombres) { // parcourt chaque nombre dans le tableau
            nombreList.add(nombre); // ajoute le nombre à la liste
        }
        rechercherToutesCombinaisons(nombreList, combinaisons, calculs, ""); // appel à la fonction qui génére les combinaisons
    }

	//fonction génère toutes les combinaisons possibles en utilisant les nombres donnés et les quatre opérations
    private static void rechercherToutesCombinaisons(List<Integer> nombres, Set<Integer> combinaisons, Map<Integer, String> calculs, String chemin) {
        if (nombres.size() == 1) { // condition d'arrêt de la boucle : il ne reste qu'un seul nombre
            int valeur = nombres.get(0); // prend le seul nombre restant
            // si cette valeur n'a pas déjà été ajoutée, elle est ajoutée à l'ensemble des combinaisons
            if (!combinaisons.contains(valeur)) {
                combinaisons.add(valeur);
                calculs.put(valeur, chemin.isEmpty() ? String.valueOf(valeur) : chemin); // associe cette valeur au chemin (calculs effectués)
            }
            return; //arret de la boucle
        }

        for (int i = 0; i < nombres.size(); i++) { // boucle pour choisir un 1e nombre
            for (int j = i + 1; j < nombres.size(); j++) { // boucle pour choisir un 2e nombre
                int a = nombres.get(i); //1e nombre choisi
                int b = nombres.get(j); //2e nombre choisi

                List<Integer> reste = new ArrayList<>(nombres); // créer une copie des nombres restants pour sauvegarder la liste
                reste.remove(j); // enleve 1e nombre
                reste.remove(i); // enleve 2e nombre 
                // ==> mise a jour de la liste des nombres encore utilisable

				// Appel la fonction : recherche toutes les combinaisons avec le résultat des opérations (+, -, *, /) ajoutés à la liste des restes
                rechercherToutesCombinaisons(ajouterEtRetournerListe(reste, a + b), combinaisons, calculs, chemin + "(" + a + " + " + b + ")");
                rechercherToutesCombinaisons(ajouterEtRetournerListe(reste, a - b), combinaisons, calculs, chemin + "(" + a + " - " + b + ")");
                rechercherToutesCombinaisons(ajouterEtRetournerListe(reste, b - a), combinaisons, calculs, chemin + "(" + b + " - " + a + ")");
                rechercherToutesCombinaisons(ajouterEtRetournerListe(reste, a * b), combinaisons, calculs, chemin + "(" + a + " * " + b + ")");
                if (b != 0 && a % b == 0) { //vérification que le division est possible
                    rechercherToutesCombinaisons(ajouterEtRetournerListe(reste, a / b), combinaisons, calculs, chemin + "(" + a + " / " + b + ")");
                }
                if (a != 0 && b % a == 0) { //vérification que le division inverse est possible
                    rechercherToutesCombinaisons(ajouterEtRetournerListe(reste, b / a), combinaisons, calculs, chemin + "(" + b + " / " + a + ")");
                }
            }
        }
    }

    private static List<Integer> ajouterEtRetournerListe(List<Integer> liste, int element) {
        List<Integer> nouvelleListe = new ArrayList<>(liste); // créer une nouvelle liste copiée à partir de la liste existante
        nouvelleListe.add(element); // ajoute l'élément donné à la nouvelle liste
        return nouvelleListe; //renvoie la nouvelle liste
    }  
}

//Classe du chronomètre
class chrono {
	public static void lancerChronometre(int secondes) { //i est défini lors de l'appel à la fonction
		
		//Boucle pour qui commence à "secondes" et décrémente par tranches de 5 jusqu'à ce que i soit inférieur ou égal à 0 : fin du chrono
		for (int i = secondes; i > 0; i -= 5) { 
			System.out.println("Temps restant : " + i + " seconde(s)"); //affichage du temps restant
			try {
				Thread.sleep(5000); // Pause de 5 secondes
			} catch (InterruptedException e) { // capte si le chrono a été interrompu pendant sa pause de 5 secondes
				System.err.println("Le chronomètre a été interrompu : " + e.getMessage()); //affichage du message d'erreur
			}
		}
		System.out.println("Temps écoulé !"); //message affiché à la fin du chronomètre
	}
}

// Classe Resultat
class Resultat {
	// affiche les résultats finaux
    public static void afficherResultats(Joueur joueur1, Joueur joueur2) {
        System.out.println("\n--- Résultats finaux ---");
        System.out.println(joueur1.getNom() + " : " + joueur1.getScore() + " points"); // Affichage du nom et du score du joueur 1
        System.out.println(joueur2.getNom() + " : " + joueur2.getScore() + " points"); // Affichage du nom et du score du joueur 2

		// Comparaison des scores des deux joueurs pour déterminer le gagnant
        if (joueur1.getScore() > joueur2.getScore()) { // Si le score du joueur 1 est supérieur à celui du joueur 2
            System.out.println("Le gagnant est " + joueur1.getNom() + " !");
        } else if (joueur2.getScore() > joueur1.getScore()) { // Si le score du joueur 2 est supérieur à celui du joueur 1
            System.out.println("Le gagnant est " + joueur2.getNom() + " !");
        } else { // Si les scores des deux joueurs sont égaux
            System.out.println("C'est une égalité !");
        }
    }
}
