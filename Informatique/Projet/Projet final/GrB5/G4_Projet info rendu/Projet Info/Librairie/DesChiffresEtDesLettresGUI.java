package Librairie;

import javafx.animation.Timeline;//animations javafx
import javafx.animation.KeyFrame;
import javafx.animation.KeyValue;
import javafx.util.Duration;
import javafx.scene.control.*;// composant d'interface
import javafx.scene.layout.*;
import javafx.scene.Scene;
import javafx.stage.Stage;
import javafx.application.Application;
import javafx.geometry.Pos;//mise en page javafx
import javafx.geometry.Insets;
import javafx.scene.paint.Color;
import net.objecthunter.exp4j.Expression;//expressions maths 
import net.objecthunter.exp4j.ExpressionBuilder;
import java.util.*;



public class DesChiffresEtDesLettresGUI extends Application {
    private int scoreJoueur1 = 0; // Initialisation du score du joueur 1
    private int scoreJoueur2 = 0; // Initialisation du score du joueur 2
    private boolean joueur1Répondu = false; // Flag pour vérifier si le joueur 1 a répondu
    private boolean joueur2Répondu = false; // Flag pour vérifier si le joueur 2 a répondu
    private Label timerLabelJoueur1; // Label pour le timer du joueur 1
    private Label timerLabelJoueur2; // Label pour le timer du joueur 2

    private final ScoreSystem scoreSystem = new ScoreSystem();
    private final Lettres lettresGame = new Lettres();
    private String modeJeu;
    private Stage joueur1Stage;
    private Stage joueur2Stage;
    private int nombreCible;
    private String[] chiffres;
    private String[] lettres;
    private int tempsRestant = 30; // Le temps initial en secondes
    private Timeline timeline; // Timeline pour gérer le décompte du timer
    public static void main(String[] args) {
        launch(args);
    }

    
    public void start(Stage primaryStage) {
        choisirMode(primaryStage);
    }

    private void choisirMode(Stage stage) { 
        Alert alert = new Alert(Alert.AlertType.CONFIRMATION);
        alert.setTitle("Choisir le Mode");
        alert.setHeaderText("Choisissez le mode de jeu");
        alert.setContentText("Quel mode souhaitez-vous jouer ?");
    
        ButtonType buttonTypeChiffres = new ButtonType("Chiffres");
        ButtonType buttonTypeLettres = new ButtonType("Lettres");
        alert.getButtonTypes().setAll(buttonTypeChiffres, buttonTypeLettres);
        
        // Personnalisation 
        alert.getDialogPane().setStyle("-fx-background-color:#e1fafc;");
        alert.getDialogPane().setPrefWidth(600);
        alert.getButtonTypes().forEach(buttonType -> {
            Button button = (Button) alert.getDialogPane().lookupButton(buttonType);
            button.setStyle("-fx-background-color:#e47474; -fx-font-size: 16px; -fx-text-fill: white; -fx-border-radius: 5px;");
            button.setMinWidth(250);
        });
    
        alert.showAndWait().ifPresent(result -> {
            modeJeu = result == buttonTypeChiffres ? "Chiffres" : "Lettres";
            lancerEpreuve(stage);
        });
    }
    

    @SuppressWarnings("unused")
    private void lancerEpreuve(Stage stage) {
        if ("Chiffres".equals(modeJeu)) {
            chiffres = genererChiffres();
            nombreCible = (int) (Math.random() * 899 + 101);
        } else {
            lettres = genererLettres();
        }
    
        VBox root = new VBox(20);
        root.setStyle("-fx-background-color: linear-gradient(to bottom, #EBF8FF, #e1fafc);"); // Gradient doux
        root.setPadding(new Insets(30));
        root.setAlignment(Pos.CENTER);
    
        // Label du mode
        Label modeLabel = new Label("Mode : " + modeJeu);
        modeLabel.setStyle("-fx-font-size: 24px; -fx-font-weight: bold; -fx-text-fill: #333; -fx-effect: dropshadow(gaussian, rgba(0, 0, 0, 0.2), 5, 0.5, 2, 2);");
    
        // Labels des chiffres ou lettres
        Label chiffresLabel = new Label("Chiffres : " + ("Chiffres".equals(modeJeu) ? String.join(" ", chiffres) : ""));
        Label lettresLabel = new Label("Lettres : " + ("Lettres".equals(modeJeu) ? String.join(" ", lettres) : ""));
        Label cibleLabel = new Label("Cible : " + ("Chiffres".equals(modeJeu) ? nombreCible : ""));
        
        // Style des labels
        Arrays.asList(chiffresLabel, lettresLabel, cibleLabel).forEach(label ->
            label.setStyle("-fx-font-size: 18px; -fx-font-weight: normal; -fx-text-fill: #4a4a4a; -fx-padding: 5px 0;")
        );
    
        // Bouton pour démarrer le jeu
        Button startButton = new Button("Lancer le jeu");
        startButton.setStyle("-fx-background-color:#e47474; -fx-text-fill: white; -fx-font-size: 18px; -fx-padding: 15px 30px; -fx-background-radius: 30px; -fx-effect: dropshadow(gaussian, rgba(0, 0, 0, 0.3), 6, 0.5, 2, 2);");
        startButton.setOnAction(event -> {
            if ("Chiffres".equals(modeJeu)) {
                cibleLabel.setText("Cible : " + nombreCible);
            }
            stage.close();
            ouvrirFenetreJoueurs();
            startTimer(); // Lancer le timer à la fin de la préparation
        });
    
        // Ajouter les composants à la scène
        root.getChildren().addAll(modeLabel, chiffresLabel, lettresLabel, cibleLabel, startButton);
    
        // Créer et afficher la scène
        Scene scene = new Scene(root, 500, 350);
        scene.setFill(Color.WHITE); // Ajouter un fond blanc pour une apparence propre
        stage.setTitle("Des Chiffres et des Lettres");
        stage.setScene(scene);
        stage.show();
    }    
    private void startTimer() {
        tempsRestant = 30; // Réinitialiser le temps à chaque  manche
        if (timeline != null) {
            timeline.stop(); // Arrêter le précédent timer
        }
    
        timeline = new Timeline(new KeyFrame(Duration.seconds(1), _ -> {
            tempsRestant=tempsRestant-1; // Réduire d'une seconde
            
            // Mettre à jour les deux labels de timer
            if (timerLabelJoueur1 != null) {
                timerLabelJoueur1.setText("Temps restant : " + tempsRestant + " sec");
            }
            if (timerLabelJoueur2 != null) {
                timerLabelJoueur2.setText("Temps restant : " + tempsRestant + " sec");
            }
    
            // Si le temps est écoulé, arrêter le jeu ou valider la réponse
            if (tempsRestant <= 0) {
                timeline.stop();
                // Valider les réponses de tous les joueurs
                if ("Chiffres".equals(modeJeu)) {
                    verifierChiffres(1, new TextArea(), new Label("Score: " + scoreJoueur1)); // Exemple pour joueur 1
                    verifierChiffres(2, new TextArea(), new Label("Score: " + scoreJoueur2)); // Exemple pour joueur 2
                } else {
                    verifierLettres(1, new TextArea(), new Label("Score: " + scoreJoueur1)); // Exemple pour joueur 1
                    verifierLettres(2, new TextArea(), new Label("Score: " + scoreJoueur2)); // Exemple pour joueur 2
                }
            }
        }));
    
        timeline.setCycleCount(Timeline.INDEFINITE);
        timeline.play();
    }
    
    private void ouvrirFenetreJoueurs() {
        joueur1Stage = new Stage();
        joueur2Stage = new Stage();
    
        Scene sceneJoueur1 = createScene(joueur1Stage, 1);
        Scene sceneJoueur2 = createScene(joueur2Stage, 2);
    
        setupStage(joueur1Stage, sceneJoueur1, 100, 100);
        setupStage(joueur2Stage, sceneJoueur2, 600, 100);
    }
    
    private void setupStage(Stage stage, Scene scene, int x, int y) {
        stage.setTitle("Joueur");
        stage.setScene(scene);
        stage.setWidth(400);
        stage.setHeight(500);
        stage.setX(x);
        stage.setY(y);
        stage.show();
    }

    private Scene createScene(Stage stage, int joueur) {
        VBox root = new VBox(20);
        root.setAlignment(Pos.CENTER);
        root.setPadding(new Insets(20));
        root.setStyle("-fx-background-color: linear-gradient(to bottom, #EBF8FF,rgb(232, 190, 248));");
    
        // Score
        Label scoreLabel = new Label("Score: 0");
        scoreLabel.setStyle("-fx-font-size: 18px; -fx-font-weight: bold;");
    
        // Timer
        Label localTimerLabel = new Label("Temps restant : " + tempsRestant + " sec");
        localTimerLabel.setStyle("-fx-font-size: 22px; -fx-font-weight: bold; -fx-text-fill:#e47474;");
    
        if (joueur == 1) {
            timerLabelJoueur1 = localTimerLabel;
        } else {
            timerLabelJoueur2 = localTimerLabel;
        }
    
        // Zone de logs
        TextArea logs = new TextArea();
        logs.setEditable(false);
        logs.setPrefRowCount(4);
        logs.setStyle("-fx-background-color:rgb(212, 230, 241); -fx-border-color: #CBD5E0; -fx-border-radius: 4px;");
        logs.setPrefWidth(300);
    
        // Labels d'information
        VBox infoBox = new VBox(10);
        infoBox.setAlignment(Pos.CENTER);
        
        Label titreLabel = new Label("Joueur " + joueur);
        
        Label chiffresLabel = new Label("Chiffres : " + ("Chiffres".equals(modeJeu) ? String.join(" ", chiffres) : ""));
        Label lettresLabel = new Label("Lettres : " + ("Lettres".equals(modeJeu) ? String.join(" ", lettres) : ""));
        Label cibleLabel = new Label("Cible : " + ("Chiffres".equals(modeJeu) ? nombreCible : ""));
        infoBox.getChildren().addAll(titreLabel, chiffresLabel, lettresLabel, cibleLabel);
        
        titreLabel.setStyle("-fx-font-size: 22px; -fx-font-weight: bold;"); //style joueur x 
        Arrays.asList(chiffresLabel, lettresLabel, cibleLabel).forEach(label -> 
            label.setStyle("-fx-font-size: 16px;")); // style 
    
    
        // Bouton
        Button submitButton = new Button("Soumettre la réponse");
        submitButton.setStyle("-fx-background-color:#e47474; -fx-text-fill: white; -fx-font-size: 16px; " +
                             "-fx-padding: 10 20; -fx-background-radius: 4px;"); //style boutton
        submitButton.setOnAction(_ -> {
            if ("Chiffres".equals(modeJeu)) {
                verifierChiffres(joueur, logs, scoreLabel);
            } else {
                verifierLettres(joueur, logs, scoreLabel);
            }
        });
    
        // Conteneur principal
        VBox container = new VBox(15);
        container.setStyle("-fx-background-color: white; -fx-padding: 20; -fx-background-radius: 10;" +
                          "-fx-effect: dropshadow(three-pass-box, rgba(0,0,0,0.1), 10, 0, 0, 0);");
        container.setMaxWidth(400);
        container.setAlignment(Pos.CENTER);
        container.getChildren().addAll(infoBox, scoreLabel, localTimerLabel, logs, submitButton);
    
        root.getChildren().add(container);
    
        return new Scene(root, 450, 600);
    }   
 


    private void verifierChiffres(int joueur, TextArea logs, Label scoreLabel) {
        TextInputDialog dialog = new TextInputDialog();
        dialog.setTitle("Mode Chiffres - Joueur " + joueur);
        dialog.setHeaderText("Entrez votre série d'opérations pour atteindre " + nombreCible);
        dialog.setContentText("Opérations séparées par des espaces (ex : 6+4 5*2) :");
    
        Optional<String> input = dialog.showAndWait();
        input.ifPresent(result -> {
            String[] operations = result.split(" ");
            int total = 0;
            boolean valide = true;
    
            for (String operation : operations) {
                try {
                    if (!operationValide(operation)) {
                        valide = false;
                        logs.appendText("Erreur : L'opération " + operation + " contient des chiffres non autorisés.\n");
                        break;
                    }
    
                    int resultat = evaluerExpression(operation);
                    total += resultat;
                } catch (Exception e) {
                    valide = false;
                    logs.appendText("Erreur dans l'opération : " + operation + "\n");
                    break;
                }
            }
    
            if (valide) {
                int points = scoreSystem.calculerScoreChiffres(nombreCible, total, joueur);
                logs.appendText("Joueur " + joueur + " a obtenu un total de " + total + " (Points : " + points + ")\n");
    
                if (joueur == 1) {
                    scoreJoueur1 += points;
                    joueur1Répondu = true;
                    scoreLabel.setText("Score: " + scoreJoueur1);
                } else {
                    scoreJoueur2 += points;
                    joueur2Répondu = true;
                    scoreLabel.setText("Score: " + scoreJoueur2);
                }
    
                // Vérifier la fin de manche immédiatement après la mise à jour des scores
                if (joueur1Répondu && joueur2Répondu) {
                    timeline.stop(); // Arrêter le timer
                    vérifierFinDeManche(new ArrayList<>()); // Passer une liste vide car pas besoin en mode Chiffres
                }
            }
        });
    }
    
    private void verifierLettres(int joueur, TextArea logs, Label scoreLabel) {
        TextInputDialog dialog = new TextInputDialog();
        dialog.setTitle("Mode Lettres - Joueur " + joueur);
        dialog.setHeaderText("                  Entrez votre mot                  ");
        dialog.setContentText("Mot :");
        
        Optional<String> input = dialog.showAndWait();
        input.ifPresent(result -> {
            String motJoueur = result.toUpperCase();
            List<String> motsValides = new ArrayList<>();
            String[] lettreRandom = lettres;
            
            boolean estValide = lettresGame.verification_Lettres(lettreRandom, motsValides, motJoueur);
            // Trier les mots valides par longueur
            motsValides.sort((m1, m2) -> Integer.compare(m2.length(), m1.length()));
            String motLePlusLong = motsValides.isEmpty() ? "" : motsValides.get(0);
            if (!estValide) {
                logs.appendText("Mot invalide : " + motJoueur + " n'est pas dans le dictionnaire.\n");
                if (!motsValides.isEmpty()) {
                    // Garder le mot le plus long pour l'alerte finale
                } else {
                    logs.appendText("Aucun mot valide trouvé.\n");
                }
            } else {
                int points = scoreSystem.calculerScoreLettres(motJoueur, motLePlusLong, true, joueur);
                logs.appendText("Joueur " + joueur + " a trouvé un mot valide : " + motJoueur + " (Points : " + points + ")\n");
                
                if (joueur == 1) {
                    scoreJoueur1 += points;
                } else {
                    scoreJoueur2 += points;
                }
            }
            
            scoreLabel.setText("Score: " + (joueur == 1 ? scoreJoueur1 : scoreJoueur2));
            
            if (joueur == 1) {
                joueur1Répondu = true;
            } else {
                joueur2Répondu = true;
            }
            
            vérifierFinDeManche(motsValides);
        });
    }
    private boolean operationValide(String operation) {
        // Créer un Set avec les chiffres générés
        Set<String> chiffresUtilises = new HashSet<>(Arrays.asList(chiffres));
    
        // Utiliser une expression régulière pour extraire tous les nombres (y compris ceux à plusieurs chiffres)
        String[] elements = operation.split("[^0-9]+"); // Sépare l'expression par tout ce qui n'est pas un chiffre (comme les opérateurs)
    
        for (String element : elements) {
            if (!element.isEmpty()) {
                // Vérifier si l'élément est un chiffre et si ce chiffre fait partie des chiffres générés
                if (!chiffresUtilises.contains(element)) {
                    return false; // Si un nombre n'est pas dans les chiffres générés, l'opération est invalide
                }
            }
        }
        return true; // Si tous les chiffres dans l'opération sont valides
    }
    
    private int evaluerExpression(String expression) {
        try {
            Expression exp = new ExpressionBuilder(expression).build();
            double result = exp.evaluate();
            return (int) result;
        } catch (Exception e) {
            throw new RuntimeException("Erreur dans l'évaluation de l'expression : " + e.getMessage(), e);
        }
    }

    private String[] genererLettres() {
        String alphabet = "ABCDEFGHIJKLMNOPQRSTUVWXYZ";
        String[] lettres = new String[10];
        for (int i = 0; i < 10; i++) {
            lettres[i] = String.valueOf(alphabet.charAt((int) (Math.random() * alphabet.length())));
        }
        return lettres;
    }
    
    private String[] genererChiffres() {
        int[] valeursPossibles = {1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 25, 50, 75, 100};
        String[] chiffres = new String[6];
                for (int i = 0; i < 6; i++) {
            int index = (int) (Math.random() * valeursPossibles.length);
            chiffres[i] = String.valueOf(valeursPossibles[index]);
        }
        
        return chiffres;
    }
    
private int mancheActuelle = 1; // Compteur de manches
private static final int TOTAL_MANCHES = 10; // Nombre total de manches

private void vérifierFinDeManche(List<String> motsValides) { 
    // Vérifier si les deux joueurs ont répondu
    System.out.println("Vérification de fin de manche...");
    if (joueur1Répondu && joueur2Répondu) {
        System.out.println("Les deux joueurs ont répondu.");
        
        // Préparer le message spécifique au mode
        String modeSpecificInfo = "";
        if ("Chiffres".equals(modeJeu)) {
            // Convertir les chiffres String[] en int[]
            int[] chiffresInt = new int[chiffres.length];
            for (int i = 0; i < chiffres.length; i++) {
                chiffresInt[i] = Integer.parseInt(chiffres[i]);
            }
            
            // Utiliser la classe Chiffres existante
            String[] tabOperateurs = new String[6];
            Chiffres chiffresObj = new Chiffres();
            chiffresObj.verification(chiffresInt, nombreCible, tabOperateurs);
            
            // La solution se trouve dans tabOperateurs[5]
            modeSpecificInfo = "\nSolution possible : " + 
                (tabOperateurs[5] != null ? tabOperateurs[5] : "Aucune solution exacte trouvée");
        } else {
            // Mode Lettres
            String motLong = "";
            if (!motsValides.isEmpty()) {
                motsValides.sort((m1, m2) -> Integer.compare(m2.length(), m1.length()));
                motLong = motsValides.get(0); // Le mot le plus long
            }
            modeSpecificInfo = "\nMot le plus long : " + motLong;
        }
            
        // Affichage de la fin de la manche avec un bouton pour passer à la prochaine manche
        Alert finDeMancheAlert = new Alert(Alert.AlertType.INFORMATION);
        finDeMancheAlert.setTitle("Fin de la Manche");
        finDeMancheAlert.setHeaderText("La manche " + mancheActuelle + " est terminée !");
        finDeMancheAlert.setContentText("Scores actuels :\nJoueur 1 : " + scoreJoueur1 + 
                                      "\nJoueur 2 : " + scoreJoueur2 + modeSpecificInfo);

        // Personnalisation de l'alerte
        finDeMancheAlert.getDialogPane().setStyle("-fx-background-color: #f0f8ff;");
        finDeMancheAlert.getDialogPane().setPrefWidth(400);
        ButtonType boutonProchaineManche = new ButtonType("Prochaine Manche");

        // Stylisation du bouton
        finDeMancheAlert.getButtonTypes().setAll(boutonProchaineManche);
        finDeMancheAlert.getDialogPane().lookupButton(boutonProchaineManche)
            .setStyle("-fx-background-color: #e47474; -fx-font-size: 16px; -fx-text-fill: white; " +
                     "-fx-padding: 10 20; -fx-background-radius: 5px;");

        // Animation d'affichage
        finDeMancheAlert.setOnShown(event -> {
            Alert alert = (Alert) event.getSource();
            alert.getDialogPane().setOpacity(0.0);
            Timeline timeline = new Timeline(
                new KeyFrame(Duration.seconds(0.5), 
                new KeyValue(alert.getDialogPane().opacityProperty(), 1.0))
            );
            timeline.play();
        });

        finDeMancheAlert.showAndWait().ifPresent(response -> {
            if (response == boutonProchaineManche) {
                System.out.println("Passage à la prochaine manche...");
                // Réinitialiser les flags pour les prochaines manches
                joueur1Répondu = false;
                joueur2Répondu = false;

                // Passer à la manche suivante
                if (mancheActuelle < TOTAL_MANCHES) {
                    mancheActuelle++;  // Incrémenter la manche actuelle ici
                    alternerModeEtRelancer();  // Passer à la nouvelle manche et changer le mode
                } else {
                    terminerJeu();  // Terminer le jeu si toutes les manches sont terminées
                }
            }
        });
    }
}


private void alternerModeEtRelancer() {
    // Log du changement de mode
    System.out.println("Changement de mode, nouvelle manche : " + mancheActuelle);
    modeJeu = "Chiffres".equals(modeJeu) ? "Lettres" : "Chiffres";  // Alterner les modes
    System.out.println("Mode actuel : " + modeJeu);

    // Réinitialiser les éléments de jeu pour la nouvelle manche
    if ("Chiffres".equals(modeJeu)) {
        chiffres = genererChiffres();
        nombreCible = (int) (Math.random() * 900 + 100);
        System.out.println("Nouveaux chiffres générés : " + Arrays.toString(chiffres));
    } else {
        lettres = genererLettres();
        System.out.println("Nouvelles lettres générées : " + Arrays.toString(lettres));
    }

    // Créer une nouvelle scène pour la nouvelle manche
    System.out.println("Création d'une nouvelle scène...");
    Stage newStage = new Stage();
    lancerEpreuve(newStage);  // Relancer la scène avec la nouvelle manche
}

private void terminerJeu() {
    Alert finDeJeuAlert = new Alert(Alert.AlertType.INFORMATION);
    finDeJeuAlert.setTitle("Fin du Jeu");
    finDeJeuAlert.setHeaderText("Le jeu est terminé !");
    finDeJeuAlert.setContentText("Scores finaux :\nJoueur 1 : " + scoreJoueur1 + "\nJoueur 2 : " + scoreJoueur2  );  
    finDeJeuAlert.showAndWait();
    // Réinitialiser les scores pour recommencer un nouveau jeu
    mancheActuelle = 1;  // Réinitialiser la manche ici
    // Relancer la sélection du mode si nécessaire
    Stage primaryStage = new Stage();
    choisirMode(primaryStage);
}


}  