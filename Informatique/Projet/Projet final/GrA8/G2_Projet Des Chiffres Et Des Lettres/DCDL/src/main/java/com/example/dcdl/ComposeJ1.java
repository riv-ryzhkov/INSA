package com.example.dcdl;

import javafx.fxml.FXML;
import javafx.scene.control.Label;


public class ComposeJ1 {
    @FXML
    private Label name;
    public void initialize(){
        name.setText("joueur : "+ HelloApplication.getNomJoueur1());
    }
}
