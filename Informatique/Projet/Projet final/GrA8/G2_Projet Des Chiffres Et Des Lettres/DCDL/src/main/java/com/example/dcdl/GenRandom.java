package com.example.dcdl;
import java.util.Random;



public class GenRandom {

    Random random = new Random();

    public char GenRandomVoyelle(){
        String lettres = "AAAEEEIIIOOOUUY";
        char lettre = lettres.charAt(random.nextInt(lettres.length()-1));
        return lettre;//renvoie la lettre à la position aléatoire dans "aeiouy"
    }

    public char GenRandomConsonne(){
        String lettres="BBBCCCDDFFGGHHJJKLLLMMNNNPPQRRSSSTTTVVWXZ";
        char lettre =lettres.charAt(random.nextInt(lettres.length()-1));
        return lettre; //renvoie la lettre à la position aléatoire dans "BCDFGHJKLMNPQRSTVWXYZ"
    }
}
