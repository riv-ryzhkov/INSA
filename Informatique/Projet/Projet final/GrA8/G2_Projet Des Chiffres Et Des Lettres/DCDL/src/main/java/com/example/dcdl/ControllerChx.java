package com.example.dcdl;

import javafx.fxml.FXML;
import javafx.scene.control.Label;

public class ControllerChx {
    @FXML
    private Label texte_chx;
    public void initialize(){
        texte_chx.setText((HelloApplication.getManche()==0)?"ON COMMENCE PAR...":"ON CONTINUE AVEC...");
    }
}
