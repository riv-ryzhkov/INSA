package com.example.dcdl;

import javafx.fxml.FXML;
import javafx.scene.control.Label;

public class RepartitionChiffres {
    private static int nbPt = 0;
    private static int nbGd = 6;
    private static boolean joueur1;
    @FXML
    private Label name;
    @FXML
    private Label affichageGd;
    @FXML
    private Label affichagePt;

    public static int get_nbPt(){
        return nbPt;
    }
    public static void switch_joueur(boolean val){
        joueur1=val;
    }
    public static void resetNbNbs(){
        nbPt = 0;
        nbGd = 6;
    }
    public void onPButtonClick(){
        if (nbPt<6) {
            nbPt++;
            nbGd--;
            affichagePt.setText("" + nbPt);
            affichageGd.setText("" + nbGd);
        }
    }
    public void onGButtonClick(){
        if (nbGd<6) {
            nbPt--;
            nbGd++;
            affichagePt.setText("" + nbPt);
            affichageGd.setText("" + nbGd);
        }
    }
    public void initialize(){
        name.setText("joueur : "+ ((joueur1)?HelloApplication.getNomJoueur1():HelloApplication.getNomJoueur2()));
        affichagePt.setText(""+nbPt);
        affichageGd.setText(""+nbGd);
    }
}
