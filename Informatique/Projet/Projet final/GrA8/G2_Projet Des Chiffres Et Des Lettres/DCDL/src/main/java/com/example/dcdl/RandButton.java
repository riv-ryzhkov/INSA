package com.example.dcdl;

import javafx.fxml.FXML;
import javafx.scene.control.Label;

public class RandButton {
    private static String liste = "";
    private static String affliste = "";
    private static boolean joueur1;
    @FXML
    private Label listelettre;
    @FXML
    private Label name;


    GenRandom rdm = new GenRandom();
    private static int i=0;
    public static String get_liste(){
        return liste;
    }
    public static void reset_liste(){
        liste = "";
        affliste="";
    }
    public static void switch_joueur(boolean val){
        joueur1=val;
    }
    public static int geti(){
        return i;
    }
    public static void reseti(){
        i=0;
    }
    public void onVButtonClick() {
        if (i<10) {
            liste += rdm.GenRandomVoyelle() + "   ";
            affliste += "O";
            listelettre.setText(affliste);
            i++;
        }
    }
    public void onCButtonClick() {
        if (i<10) {
            liste += rdm.GenRandomConsonne() + "   ";
            affliste += "X";
            listelettre.setText(affliste);
            i++;
        }
    }
    public void initialize(){
        name.setText("joueur : "+ ((joueur1)?HelloApplication.getNomJoueur1():HelloApplication.getNomJoueur2()));
    }


}
