/*
 * Lettres.java
 * 
 * Copyright 2024 zoeca <zoeca@BOOK-1J9P8DGHKI>
 * 
 * This program is free software; you can redistribute it and/or modify
 * it under the terms of the GNU General Public License as published by
 * the Free Software Foundation; either version 2 of the License, or
 * (at your option) any later version.
 * 
 * This program is distributed in the hope that it will be useful,
 * but WITHOUT ANY WARRANTY; without even the implied warranty of
 * MERCHANTABILITY or FITNESS FOR A PARTICULAR PURPOSE.  See the
 * GNU General Public License for more details.
 * 
 * You should have received a copy of the GNU General Public License
 * along with this program; if not, write to the Free Software
 * Foundation, Inc., 51 Franklin Street, Fifth Floor, Boston,
 * MA 02110-1301, USA.
 * 
 * 
 */

package Librairie;

import java.util.List;
import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;

public class Lettres {

    public boolean verification_Lettres(String[] lettre_random, List<String> mot_Valide, String mot_donnee) {
        String nom_fichier = "Dictionnaire.txt";

        try (BufferedReader br = new BufferedReader(new FileReader(nom_fichier))) {
            String ligne;
            while ((ligne = br.readLine()) != null) {
                String[] lettre_random2 = lettre_random.clone();// pour dedoublonner les lettres

                // on transforme une String en tableau de String (en passant par un tableau de
                // char)
                String[] tab = new String[ligne.length()];
                for (int k = 0; k < ligne.length(); k++) {
                    tab[k] = "" + ligne.toUpperCase().charAt(k); // Convertir le caractère en chaîne
                }
                int a = tab.length;
                // Fin de transformation ligne => tab
                for (int i = 0; i < tab.length; i++) {
                    for (int j = 0; j < lettre_random.length; j++) {
                        if (lettre_random[j].equalsIgnoreCase(tab[i]) &&
                                !lettre_random2[j].isEmpty()) {
                            lettre_random2[j] = "";
                            tab[i] = "";
                            a -= 1;
                        }
                    }
                }
                if (a == 0) {
                    mot_Valide.add(ligne.toUpperCase());
                }
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
        for (int k = 0; k < mot_Valide.size(); k++) {
            if (mot_Valide.get(k).equals(mot_donnee)) {
                return true;
            }
        }
        return false;
    }

    public static void main(String[] args) {

    }

    
}
