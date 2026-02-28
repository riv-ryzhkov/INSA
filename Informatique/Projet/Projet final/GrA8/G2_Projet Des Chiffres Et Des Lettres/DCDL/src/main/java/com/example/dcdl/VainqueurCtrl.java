package com.example.dcdl;

import javafx.animation.Animation;
import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.animation.KeyFrame;
import javafx.animation.Timeline;
import javafx.util.Duration;
import java.util.Random;
import javafx.scene.paint.Color;

public class VainqueurCtrl {
    @FXML
    private Label vainqueur;
    static boolean winner=HelloApplication.get_score(true)>HelloApplication.get_score(false);
    static boolean egalite=HelloApplication.get_score(true)==HelloApplication.get_score(false);
    Random rdm = new Random();

    public static void setEgalite(){
        egalite=true;
    }
    public static void setVainqueur(boolean val){
        winner = val;
    }
    public void initialize(){
        if(egalite){
             vainqueur.setText("EGALITE");
        }
        else{
            vainqueur.setText((winner ? HelloApplication.getNomJoueur1() : HelloApplication.getNomJoueur2()).toUpperCase());
            Timeline couleurMlt = new Timeline(
                    new KeyFrame(Duration.seconds(0.1), e -> {
                        Color couleur = Color.color(rdm.nextDouble(), rdm.nextDouble(), rdm.nextDouble());      //Color est un elt de formé de 3 décimaux entre 0 et 1 on générer donc 3 décimax avec random
                        if (couleur != Color.web("#ffffff")) vainqueur.setTextFill(couleur);
                    })
            );
            couleurMlt.setCycleCount(Animation.INDEFINITE);
            couleurMlt.play();
        }
    }
}
