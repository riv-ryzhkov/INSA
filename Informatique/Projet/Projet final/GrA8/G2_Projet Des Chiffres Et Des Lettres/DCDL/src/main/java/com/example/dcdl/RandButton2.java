package com.example.dcdl;

import javafx.fxml.FXML;
import javafx.scene.control.Label;

public class RandButton2 {
    private static String liste = "";
    @FXML
    private Label listelettre;
    @FXML
    private Label name;
    @FXML
    GenRandom rdm = new GenRandom();
    private static int i=0;
    public static String get_liste(){
        return liste;
    }
    public static int geti(){
        return i;
    }
    public static void addi(){
        i++;
    }
    public void onVButtonClick() {
        if (i<10) {
            liste += rdm.GenRandomVoyelle() + "   ";
            listelettre.setText(liste);
            i++;
        }
    }
    public void onCButtonClick() {
        if (i<10) {
            liste += rdm.GenRandomConsonne() + "   ";
            listelettre.setText(liste);
            i++;
        }
    }
    public void initialize(){
        name.setText("joueur : "+ HelloApplication.getNomJoueur2());

    }
}
