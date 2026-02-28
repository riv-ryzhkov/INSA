package com.example.dcdl;

import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.animation.KeyFrame;
import javafx.animation.Timeline;
import javafx.util.Duration;
import java.util.Random;
import javafx.scene.paint.Color;


public class Resultat {
    Random rdm = new Random();
    private static boolean joueur1=true;
    private static int compteurTemps=0;
    @FXML
    private Label phrase_score;
    @FXML
    private Label score;
    private static Label tour;
    //private int compt = 1;
    private static int cooldown=2000;
    public void actualise_score(){

        Timeline timeline = new Timeline(
                new KeyFrame(Duration.seconds(0.001),
                        evt -> {
                                score.setText("" + rdm.nextInt(11));
                                Color couleur = Color.color(rdm.nextDouble(), rdm.nextDouble(), rdm.nextDouble());      //Color est un elt de formé de 3 décimaux entre 0 et 1 on générer donc 3 décimax avec random
                                score.setTextFill(couleur);
                        }

                )
        );
        timeline.setCycleCount(cooldown); //s'arrete apres 2000 cycles (2sec)
        timeline.setOnFinished(evt -> { //ce qui se passe après la fin des cycles
            int scoreJoueur = HelloApplication.get_score_manche(joueur1);
            score.setText("" + scoreJoueur);
            score.setTextFill(Color.web("#000000"));
        });
        timeline.play();
    }
    public static void afftour(){
        tour.setText("a ton tour "+((joueur1)?HelloApplication.getNomJoueur1():HelloApplication.getNomJoueur2()));
    }
    public static void switch_joueur(boolean val){
        joueur1=val;
    }
    public static int getCooldown(){return cooldown;}
    public void initialize(){
        phrase_score.setText(((joueur1)?HelloApplication.getNomJoueur1():HelloApplication.getNomJoueur2()).toUpperCase()+" A MARQUÉ...");
        actualise_score();
    }


}
