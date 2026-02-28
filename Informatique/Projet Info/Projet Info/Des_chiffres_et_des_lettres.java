import java.util.Random;
package Librairie;
import javax.crypto.spec.DESedeKeySpec;

import Librairie.Chiffres;
import Librairie.Lettres;
import java.util.ArrayList;
import java.util.List;

public class Des_chiffres_et_des_lettres{
    
    public static void main(String[] args) {
        int mode = 3;
        while((mode != 0)&&(mode != 1)) {
            System.out.println("Si vous choissisez le mode Chiffres tapez 0, si vous choissisez le mode Lettres tapez 1 ");
            mode = Lire.i();
        }
        if(mode == 0) {
            Chiffres chiffres = new Chiffres();
            Random random = new Random();
            int nb_visee = 101 + random.nextInt(999 - 101 + 1);
            System.out.println("Le nombre à visée est : " + nb_visee);
            int nb_hasard[] = new int[14];
            for (int i = 0; i < 10; i++) {
                nb_hasard[i] = i+1;
            }
            nb_hasard[10]=25;
            nb_hasard[11]=50;
            nb_hasard[12]=75;
            nb_hasard[13]=100;
            System.out.println("Voici les 6 nombres aléatoires :");
            int []nb_aleatoire = new int[6];
            for (int i = 0; i < 6; i++) {
                Random r = new Random();
                int randomNumber = r.nextInt(14);
                nb_aleatoire[i] = nb_hasard[randomNumber];
                System.out.println(nb_aleatoire[i]);
            }
            if (chiffres.verification(nb_aleatoire,nb_visee)==true){
              System.out.println("OUI");
            }
            else{
			System.out.println("Le nombre a atteindre est impossible.");
			}
        }
        else {
            String[] alphabet = new String[26];
            for (int i = 0; i < 26; i++) {
            alphabet[i] = String.valueOf((char) ('A' + i));  
		    }
		    String[] lettre_random = new String[10];
            System.out.println("Voici les 10 lettres aléatoires :");
            for (int i = 0; i <10 ; i++) {
                Random random = new Random();
                int randomNumber = random.nextInt(26);
                lettre_random [i]= alphabet[randomNumber];
                System.out.println(lettre_random [i]);
            }  
            System.out.println("Donnez votre mot");
            String mot_donne = Lire.S();
            Lettres lettres = new Lettres();
            List<String> mot_Valide = new ArrayList<>();
            if(lettres.verification_Lettres(lettre_random,mot_Valide,mot_donne)==true){
                System.out.println("Vous avez reussi");
            }
            else{
                System.out.println("Vous avez raté");
                System.out.println("Les mots valides sont:");
                for(int i = 0;i<mot_Valide.size();i++){
                    System.out.println(mot_Valide.get(i));
                }
            }
        }
        
    }
}
