package com.example.dcdl;

import javafx.fxml.FXML;
import javafx.scene.control.Label;

public class ControllerCalculeJ {
    private static boolean joueur1;
    @FXML
    private Label name;
    @FXML
    private Label cible;


    public static void switch_joueur(boolean val){
        joueur1=val;
    }
    public void initialize(){
        name.setText("joueur : "+ ((joueur1)?HelloApplication.getNomJoueur1():HelloApplication.getNomJoueur2()));
        cible.setText(""+HelloApplication.getCible());
    }
}
