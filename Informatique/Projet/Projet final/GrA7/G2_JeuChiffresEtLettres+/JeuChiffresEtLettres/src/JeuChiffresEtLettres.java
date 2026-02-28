import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.net.ServerSocket;
import java.net.Socket;
import java.util.concurrent.*;

public class JeuChiffresEtLettres {


    public static void main(String[] args) {

                                                              // Initialisation des variables \\

        int[] scores = {0, 0}; // Scores des joueurs
        int tour = 1; // Indice du tour
        int tourMax = 12; // Nombre de tours
        char modeJeu; // Mode actuel (Lettres ou Chiffres)
        int temp_chiffre = 45; // Temps de réflexion pour les chiffres (Selon les règles du jeu de société)
        int temp_lettre = 30; // Temps de réflexion pour les lettres (Selon les règles du jeu de société)

        ModeLettre lettre = new ModeLettre(); // Librairie du mode lettre
        ModeChiffre chiffre = new ModeChiffre(); // Librairie du mode chiffre


        // Configuration du serveur
        try (ServerSocket serverSocket = new ServerSocket(12345)) {
            System.out.println("En attente des joueurs...");
            Socket joueur1Socket = serverSocket.accept(); // Connexion du joueur 1
            System.out.println("Joueur 1 connecté !");
            Socket joueur2Socket = serverSocket.accept(); // Connexion du joueur 2
            System.out.println("Joueur 2 connecté !");

            // Flux de communication avec les joueurs. Utilisation de BufferedReader pour lire les messages et de PrintWriter pour envoyer des messages sur le serveur.
            BufferedReader joueur1Input = new BufferedReader(new InputStreamReader(joueur1Socket.getInputStream()));
            PrintWriter joueur1Output = new PrintWriter(joueur1Socket.getOutputStream(), true);
            BufferedReader joueur2Input = new BufferedReader(new InputStreamReader(joueur2Socket.getInputStream()));
            PrintWriter joueur2Output = new PrintWriter(joueur2Socket.getOutputStream(), true);

            
            afficherRegles(joueur1Output, joueur2Output, tourMax); // Afficher les règles du jeu

            
            compteARebours(10, joueur1Output, joueur2Output); // Attendre 10 secondes pour laisser aux joueurs le temps de lire les règles (et de s'échauffer).

            // Boucle principale du jeu
            for (tour = 1; tour <= tourMax; tour++) { 
                modeJeu = (tour % 2 == 0) ? 'C' : 'L';
                                                      
                 
                if (modeJeu == 'L') {
                    jouerModeLettres(tour, lettre, joueur1Input, joueur1Output, joueur2Input, joueur2Output, scores, temp_lettre);
                } else {
                    jouerModeChiffres(tour, chiffre, joueur1Input, joueur1Output, joueur2Input, joueur2Output, scores, temp_chiffre);
                }
            }


            // Fin du jeu

            if (scores[0] > scores[1]) {
                afficherMessageAvecMiseEnEvidence("VICTOIRE !!!", true, joueur1Output, false);
                afficherMessageAvecMiseEnEvidence("DEFAITE !!!", false, joueur2Output, false);
            } else if (scores[0] < scores[1]) {
                afficherMessageAvecMiseEnEvidence("VICTOIRE !!!", true, joueur2Output, false);
                afficherMessageAvecMiseEnEvidence("DEFAITE !!!", false, joueur1Output, false);
            } else {
                afficherMessageAvecMiseEnEvidence("MATCH NUL ", false, joueur1Output, true);
                afficherMessageAvecMiseEnEvidence("MATCH NUL ", false, joueur2Output, true);
            }

            joueur1Output.println("Fin du jeu ! Score final : " + scores[0]);
            joueur2Output.println("Fin du jeu ! Score final : " + scores[1]);




        } catch (IOException e) { // Fin d'un bloc try
            System.err.println("Erreur" + e.getMessage());
        }
    }



    //---------------------------------------------------- Définition des fonctions ----------------------------------------------------\\



                            //---------------------------- Gestion du confort visuel ----------------------------\\

    // Cette procédure affiche les règles du jeu aux joueurs

    private static void afficherRegles(PrintWriter joueur1Output, PrintWriter joueur2Output, int tourMax) {
        String regles = "Bienvenue dans le jeu des chiffres et des lettres !\n" +
                        "Règles :\n" +
                        "1. Vous aurez 45 secondes pour répondre.\n" +
                        "2. Le jeu alterne entre les modes Lettres et Chiffres.\n" +
                        "3. Le jeu se termine après " + tourMax + " tours.\n" +
                        "4. Le joueur avec le score le plus élevé à la fin du jeu gagne.\n" +
                        "5. Afin d'éviter tout problème, n'appuyez pas sur ENTER sans avoir au moins écrit quelque chose ou si vous n'en n'avez pas le droit !\n";

        joueur1Output.println(regles);
        joueur2Output.println(regles);
    }

// Cette procédure permet d'espacer les lignes pour une meilleure lisibilité

    public static void espacerLesLignes(PrintWriter joueur1Output, PrintWriter joueur2Output) {
        for (int i = 0; i < 4; i++) {
            joueur1Output.println();
            joueur2Output.println();
        }
    }


    // Effectue un compte à rebours en secondes pour le début de la partie.

    private static void compteARebours(int secondes, PrintWriter joueur1Output, PrintWriter joueur2Output) {
        for (int i = secondes; i > 0; i--) {
            joueur1Output.println("Le prochain jeu commence dans " + i + " secondes...");
            joueur2Output.println("Le prochain jeu commence dans " + i + " secondes...");
            try {
                Thread.sleep(1000); // Pause de 1 seconde
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }
    } 

    // Affiche un message avec une mise en évidence pour les joueurs.

    public static final String VERT = "\u001B[32m"; // Code ANSI pour le texte vert (vainqueur)
    public static final String ROUGE = "\u001B[31m"; // Code ANSI pour le texte rouge (perdant)
    public static final String JAUNE = "\u001B[33m"; // Code ANSI pour le texte jaune (égalité)
    public static final String RESET = "\u001B[0m";  // Code ANSI pour réinitialiser la couleur

    private static void afficherMessageAvecMiseEnEvidence(String message, boolean estVainqueur, PrintWriter joueurOutput, boolean égalité) {

        // Choisit la couleur selon si c'est un message de victoire ou de défaite
        String couleur = "";
        
        if (estVainqueur == true) {
            couleur = VERT;
        } else if (!estVainqueur && !égalité) {
            couleur = ROUGE;
        } else if (égalité==true) {
            couleur = JAUNE;
        }

        String border = couleur + "*".repeat(message.length() + 4) + RESET;     // Crée une bordure de caractères '*' de la longueur du message + 4
        
        // Envoie le message avec bordure au joueur via le PrintWriter
        joueurOutput.println(border);
        joueurOutput.println(couleur + "* " + message + " *" + RESET);
        joueurOutput.println(border);
    }



                            //---------------------------- Gestion de modes de jeu ----------------------------\\

    // Gestions du déroulement du mode lettre. Fontionnement au tour par tour.

    private static void jouerModeLettres(int tour, ModeLettre lettre, BufferedReader joueur1Input, PrintWriter joueur1Output, BufferedReader joueur2Input, PrintWriter joueur2Output, int[] scores, int temp) {
        
        espacerLesLignes(joueur1Output, joueur2Output);

        if (tour !=1) compteARebours(3, joueur1Output, joueur2Output);

        joueur1Output.println("Tour " + tour + " - Mode Lettres");
        joueur2Output.println("Tour " + tour + " - Mode Lettres");

        char[] lettres = lettre.genererLettres();
        joueur1Output.println("Composez un mot parmi la liste suivante: " + lettre.Afficher(lettres));


        String mot1 = lireReponse(joueur1Input, joueur1Output, temp);
        if (mot1 != null && lettre.valide(mot1, lettres)) {
            joueur1Output.println("Le mot entré est valide !");
        } else {
            joueur1Output.println("Mot invalide ou temps écoulé.");
        }

        joueur2Output.println("Composez un mot parmi la liste suivante: " + lettre.Afficher(lettres));

        String mot2 = lireReponse(joueur2Input, joueur2Output, temp);
        if (mot2 != null && lettre.valide(mot2, lettres)) {
            joueur2Output.println("Le mot entré est valide !");
        } else {
            joueur2Output.println("Mot invalide ou temps écoulé.");
        }

        // Affichage de la solution optimale
        joueur1Output.println("la meilleure solution était: " + lettre.solutionOptimale(lettres));
        joueur2Output.println("la meilleure solution était: " + lettre.solutionOptimale(lettres));

        // Calcul du score
        lettre.Score(mot1, mot2, scores, lettres); 
        joueur1Output.println("Votre score " + scores[0]);
        joueur2Output.println("Votre score " + scores[1]);
    }

    // Gestions du déroulement du mode chiffre. Fontionnement au tour par tour.

    private static void jouerModeChiffres(int tour, ModeChiffre chiffre, BufferedReader joueur1Input, PrintWriter joueur1Output,BufferedReader joueur2Input, PrintWriter joueur2Output, int[] scores, int temp) {
        
        espacerLesLignes(joueur1Output, joueur2Output);

        if (tour !=1)compteARebours(3, joueur1Output, joueur2Output);
        
        joueur1Output.println("Tour " + tour + " - Mode Chiffres");
        joueur2Output.println("Tour " + tour + " - Mode Chiffres");

        int objectif = chiffre.newGoal();
        int[] nombres = chiffre.genererNombresAleatoires();


        joueur1Output.println("Composez une expression pour atteindre : " + objectif + " avec " + chiffre.imprimerTableau(nombres));

        String exp1 = lireReponse(joueur1Input, joueur1Output, temp);
        if (exp1 != null && ModeChiffre.valider(exp1, nombres)) {
            joueur1Output.println("Votre expression est valide ! et vaut " + chiffre.evaluer(exp1));
        } else {
            joueur1Output.println("Expression invalide ou temps écoulé.");
        }

        joueur2Output.println("Composez une expression pour atteindre : " + objectif + " avec " + chiffre.imprimerTableau(nombres));

        String exp2 = lireReponse(joueur2Input, joueur2Output, temp);
        if (exp2 != null && ModeChiffre.valider(exp2, nombres)) {
            joueur2Output.println("Votre expression est valide ! et vaut " + chiffre.evaluer(exp2));
        } else {
            joueur2Output.println("Expression invalide ou temps écoulé.");
        }

        // Affichage de la solution optimale
        joueur1Output.println("la meilleure solution entière était: " + chiffre.meilleureSolution(nombres, objectif) + "\n ou alors " + chiffre.meilleurSolution2(nombres, objectif));
        joueur2Output.println("la meilleure solution entière était: " + chiffre.meilleureSolution(nombres, objectif) + "\n ou alors " + chiffre.meilleurSolution2(nombres, objectif));




        // Calcul du score
        ModeChiffre.Score(scores, exp1, exp2, objectif, nombres);
        joueur1Output.println("Votre score " + scores[0]);
        joueur2Output.println("Votre score " + scores[1]);
    }


                            //---------------------------- Gestion des réponses ----------------------------\\

    // Lit la réponse d'un joueur avec une limite de temps.

    private static String lireReponse(BufferedReader input, PrintWriter output, int timeout) {
        // Crée un service pour exécuter une tâche unique dans un thread séparé. Un thread est un processus léger qui peut s'exécuter en parallèle avec d'autres threads.
        ExecutorService executor = Executors.newSingleThreadExecutor();
        
        // Crée un service pour planifier des tâches (dans notre cas, arrêter une opération après un délai)
        ScheduledExecutorService scheduler = Executors.newScheduledThreadPool(1);
    
        // Crée une tâche qui lit une ligne depuis le BufferedReader (entrée utilisateur)
        Future<String> future = executor.submit(() -> input.readLine());
    
        try {
            // Planifie une tâche pour annuler la lecture si elle dépasse le délai (timeout)
            scheduler.schedule(() -> future.cancel(true), timeout, TimeUnit.SECONDS);
    
            // Vérifie si une réponse a été obtenue avant le délai
            if (future.get() != null) {
                // Si une réponse est disponible, on la retourne
                return future.get();
            } else {
                // Si aucune réponse n'est disponible, on retourne null
                return null;
            }
        } catch (CancellationException e) {
            // Si le délai est écoulé, informe l'utilisateur et retourne null
            output.println("Temps écoulé !");
            return null;
        } catch (Exception e) {
            // En cas d'erreur, affiche un message d'erreur et retourne null
            output.println("Erreur : " + e.getMessage());
            return null;
        } finally {
            // Arrête tous les services pour libérer les ressources
            executor.shutdownNow(); // Arrête immédiatement le thread de lecture
            scheduler.shutdownNow(); // Arrête immédiatement le planificateur
        }

        /* 
        Explications des principaux concepts :


    BufferedReader et PrintWriter : BufferedReader input : Permet de lire des données (comme une ligne de texte) fournies par l'utilisateur.
    PrintWriter output : Permet d'envoyer des messages ou des informations à l'utilisateur.


    ExecutorService et ScheduledExecutorService : ExecutorService : Gère l'exécution d'une tâche dans un thread séparé. Ici, il lit une réponse utilisateur.
    ScheduledExecutorService : Permet de planifier des tâches dans le futur, comme arrêter la tâche après un délai.


    Future : Représente le résultat d'une tâche qui sera complétée à un moment donné. Ici, il est utilisé pour attendre la réponse utilisateur.
    
    Gestion des erreurs : si la tâche prend trop de temps, elle est annulée avec future.cancel(true).
    Les exceptions (CancellationException, etc.) permettent de gérer les cas où l'utilisateur ne répond pas ou qu'une autre erreur survient.
    
    
    Bloc finally : le code dans ce bloc est toujours exécuté, même si une erreur se produit. Il garantit que les ressources utilisées (threads, services) sont correctement libérées. 
    
    */
    }
    
}
