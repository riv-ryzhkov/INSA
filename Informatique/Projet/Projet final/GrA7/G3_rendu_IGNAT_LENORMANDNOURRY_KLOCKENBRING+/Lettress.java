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

import java.util.List;
import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;

public class Lettress {
	
	public boolean verification_Lettres(String mot_donnee ) {
		String nom_fichier = "Dictionnaire.txt";
        try (BufferedReader br = new BufferedReader(new FileReader(nom_fichier))) {
            String ligne;
            while ((ligne = br.readLine()) != null) {
                if (ligne.equals(mot_donnee)) {
                    return true;
                }
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
		return false;
	}
	
	public static void main(String[]args){
		
	}
}
