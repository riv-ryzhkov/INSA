import java.util.Random;

import javax.crypto.spec.DESedeKeySpec;

import java.util.ArrayList;
import java.util.List;

public class lettres2 {
    public static String[] genererLettres() {
        String[] alphabet = new String[26];
        for (int i = 0; i < 26; i++) {
            alphabet[i] = String.valueOf((char) ('A' + i));
        }
        String[] lettre_random = new String[10];
        for (int i = 0; i < 10; i++) {
            Random random = new Random();
            int randomNumber = random.nextInt(26);
            lettre_random[i] = alphabet[randomNumber];
        }
        return lettre_random;
    }

    public static void main(String[] args) {
        String[] lettre_random = genererLettres();
         for (int i = 0; i < 10; i++) {
			 System.out.println(lettre_random[i]);
		 }
        System.out.println("Donnez votre mot");
        String mot_donne=Lire.S();
        mot_donne = mot_donne.toUpperCase(); //met le mot en majuscule
        Lettress lettres = new Lettress();
        List<String> mot_Valide = new ArrayList<>();
        if (lettres.verification_Lettres(mot_donne) == true) {
            System.out.println("Vous avez reussi");
        } else {
            System.out.println("Vous avez raté");
            System.out.println("Les mots valides sont:");
            for (int i = 0; i < mot_Valide.size(); i++) {
                System.out.println(mot_Valide.get(i));
            }
        }

    }
}
