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
import java.util.ArrayList;
import java.util.List;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.IOException;

public class Lettres {
	
	public boolean verification_Lettres(String []lettre_random,List<String> mot_Valide,String mot_donnee ) {
		String nom_fichier = "Dictionnaire.txt";
        List<String> lettre_random2 = new ArrayList<>();
        for(int i = 0 ; i<lettre_random.length; i++) {
            lettre_random2.add(lettre_random[i]);
        }
		try {
            File file = new File(nom_fichier);
            // Créer l'objet File Reader
            FileReader fr = new FileReader(file);
            // Créer l'objet BufferedReader
            BufferedReader br = new BufferedReader(fr);
            String ligne;
            while ((ligne = br.readLine()) != null) {
				int a =0;
                char[]tab_caractere = ligne.toCharArray();
				for(int i =0; i<ligne.length();i++){
                    for (int j = 0 ; j<=10;j++){
                        if(tab_caractere[i]==lettre_random[j].charAt(0)){
                            if(lettre_random[j].equals(lettre_random2.get(j))){
                                lettre_random2.set(j,"1");
                                a=a+1;
                            }
                         }
                    }
                }
				if (a==ligne.length()){
					mot_Valide.add(ligne);
				}
            }
            fr.close();
        } catch (IOException e) {
            e.printStackTrace();
        }
		for(int k=0;k<mot_Valide.size();k++){
			if(mot_Valide.get(k)==mot_donnee){
				return true;
			}
		}
		return false;
	}
	
	public static void main (String[] args) {
		
	}
}

