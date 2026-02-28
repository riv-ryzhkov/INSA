
//         javac ChatServer.java ChatClient.java    >>> compiler les deux fichiers
//         java ChatServer        >>> dans un seul terminal Bash
//         java ChatClient        >>> dans le deuxième terminal Bash
//         java ChatClient        >>> dans le troisième terminal Bash

import java.io.*;
import java.net.*;

public class ChatServer {
    private static final int PORT = 12345;

    public static void main(String[] args) {
        try (ServerSocket serverSocket = new ServerSocket(PORT)) {
            System.out.println("Le serveur est en cours d'exécution. En attente de connexion...");

            Socket client1 = serverSocket.accept();
            System.out.println("Le premier utilisateur est connecté.");
            Socket client2 = serverSocket.accept();
            System.out.println("Le deuxième utilisateur est connecté.");

            // Создаем потоки для ввода и вывода данных
            new ClientHandler(client1, client2).start();
            new ClientHandler(client2, client1).start();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}

class ClientHandler extends Thread {
    private Socket clientSocket;
    private Socket otherClientSocket;

    public ClientHandler(Socket clientSocket, Socket otherClientSocket) {
        this.clientSocket = clientSocket;
        this.otherClientSocket = otherClientSocket;
    }

    public void run() {
        try (BufferedReader in = new BufferedReader(new InputStreamReader(clientSocket.getInputStream()));
             PrintWriter out = new PrintWriter(otherClientSocket.getOutputStream(), true)) {

            String message;
            while ((message = in.readLine()) != null) {
                System.out.println("Reçu:" + message);
                out.println(message); // Отправляем сообщение другому клиенту
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
