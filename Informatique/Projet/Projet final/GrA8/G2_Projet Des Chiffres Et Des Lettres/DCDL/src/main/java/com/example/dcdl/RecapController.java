package com.example.dcdl;

import javafx.animation.Animation;
import javafx.animation.KeyFrame;
import javafx.animation.Timeline;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.paint.Color;
import javafx.util.Duration;

import java.util.Random;

public class RecapController {
    @FXML
    private Button j1;
    @FXML
    private Button j2;
    @FXML
    private Label scorej1;
    @FXML
    private Label scorej2;
    static final int Cooldown = 55;
    private int cooldown;
    static double interval=0.0001;
    int scoreJoueur1 = HelloApplication.get_score(true);
    int scoreJoueur2 = HelloApplication.get_score(false);
    int compt;
    int compteurClick=0;
    boolean j1clicke=false;
    boolean j2clicke=false;
    static boolean affvainq=false;
    Timeline timeline = new Timeline();
    Random rdm = new Random();
    public void actualise_score(Label scorej, int score,boolean joueur1){
        j1clicke=true;
        j2clicke=true;
        timeline.getKeyFrames().clear();
        timeline.getKeyFrames().add(new KeyFrame(Duration.seconds(interval), evt -> {
            if (cooldown > 0) {
                scorej.setText(String.valueOf((score*(Cooldown - cooldown)/Cooldown)));
                cooldown--;
                // Augmenter progressivement l'intervalle pour décélérer
                interval += 0.00002 * compt;
                compt += (Cooldown - cooldown < 50) ? 10 : 500;
                // Reconfigurer le Timeline avec le nouvel intervalle
                actualise_score(scorej,score,joueur1);
                timeline.playFromStart();
            }
            else{
                timeline.stop();
                scorej.setText("" + score);
                scorej.setTextFill(Color.web("#000000"));
                compteurClick++;
                if (joueur1) j2clicke=false;
                else j1clicke=false;
                if (compteurClick==2) affvainq=true;
            }
        }));
        timeline.play();
    }
    public static boolean getAffvainq(){
        return affvainq;
    }
    public void onJ1ButtonClick(){
        if (!j1clicke) {
            interval=0.0001;
            cooldown = Cooldown;
            compt=1;
            actualise_score(scorej1,scoreJoueur1,true);
        }
    }
    public void onJ2ButtonClick(){
        if (!j2clicke) {
            interval=0.0001;
            cooldown = Cooldown;
            compt=1;
            actualise_score(scorej2,scoreJoueur2,false);

        }
    }
    public void initialize(){
        j1.setText("SCORE DE "+HelloApplication.getNomJoueur1().toUpperCase());
        j2.setText("SCORE DE "+HelloApplication.getNomJoueur2().toUpperCase());
    }
}
