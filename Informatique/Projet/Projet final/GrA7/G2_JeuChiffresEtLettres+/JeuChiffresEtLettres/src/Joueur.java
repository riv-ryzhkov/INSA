import java.io.*;
import java.net.*;

public class Joueur {
    // Déclare les flux utilisés pour la communication entre le client, l'utilisateur et le serveur
    private static BufferedReader userInput;  // Flux pour lire les entrées de l'utilisateur depuis la console
    private static BufferedReader serverInput; // Flux pour lire les messages reçus du serveur
    private static PrintWriter serverOutput;  // Flux pour envoyer des messages au serveur

    public static void main(String[] args) {
        try {
            // Étape 1 : Se connecter au serveur via un socket à l'adresse localhost et au port 12345
            Socket socket = new Socket("localhost", 12345);

            // Étape 2 : Initialisation des flux pour la communication
            serverInput = new BufferedReader(new InputStreamReader(socket.getInputStream())); // Pour lire depuis le serveur
            serverOutput = new PrintWriter(socket.getOutputStream(), true); // Pour écrire vers le serveur
            userInput = new BufferedReader(new InputStreamReader(System.in)); // Pour lire les entrées utilisateur

            // Déclare les variables pour les messages envoyés et reçus
            String messageEnvoye;
            String messageRecu;

            // Étape 3 : Boucle principale pour gérer les échanges entre le client et le serveur
            while (true) {
                // Lire le message envoyé par le serveur
                messageRecu = serverInput.readLine();
                System.out.println(messageRecu); // Afficher le message reçu dans la console

                // Vérifie si le serveur a envoyé un message null (connexion interrompue ou problème)
                if (messageRecu == null) {
                    System.out.println("Vous n'avez rien envoyé");
                }

                // Si le serveur demande une réponse spécifique (exemple : une expression ou un mot)
                if (messageRecu.contains("Composez une expression pour atteindre") || 
                    messageRecu.contains("Composez un mot parmi la liste suivante")) {
                    
                    // Inviter l'utilisateur à saisir sa réponse
                    System.out.print("Entrez votre réponse: ");
                    messageEnvoye = userInput.readLine(); // Lire la réponse saisie par l'utilisateur
                    serverOutput.println(messageEnvoye); // Envoyer la réponse au serveur

                    // Vérifie si l'utilisateur a tapé "exit" pour quitter
                    if (messageEnvoye.equalsIgnoreCase("exit")) {
                        break; // Quitte la boucle principale et termine la communication
                    }
                }

                // Si le serveur envoie un message de fin de jeu. Cette partie du code ne sert qu'à éviter la fermeture automatique des fénêtres à la fin du jeu.
                if (messageRecu.contains("Fin du jeu")) {
                    messageEnvoye = userInput.readLine(); // L'utilisateur peut saisir une réponse finale
                    serverOutput.println(messageEnvoye); // Envoie de la réponse au serveur
                }
            }

            // Étape 4 : Fermeture des flux et du socket une fois la communication terminée
            userInput.close(); // Fermer le flux de lecture des entrées utilisateur
            serverInput.close(); // Fermer le flux de lecture des messages serveur
            serverOutput.close(); // Fermer le flux d'écriture vers le serveur
            socket.close(); // Fermer le socket de connexion au serveur
        } catch (IOException e) {
            // En cas d'erreur (exemple : problème de connexion ou de communication), afficher l'exception
            e.printStackTrace();
        }
    }
}
