public class Motvalable {
    public static boolean Motvalable(String mot, char[] listeslettre) {
        char[] lettresdumot = mot.toCharArray(); //remplace le mot par un tableau contenant les lettres du mots
        boolean lettretrouvée;
        char [] lettresdispo = new char[10];
        for (int l = 0; l < 10; l++) { //clone le tableau des valeurs dispos pour pouvoir le modifier
            lettresdispo[l] = listeslettre[l];   
        }
        for (int i = 0; i < mot.length(); i++) { //parcours chaque lettre du mot
            lettretrouvée = false;
            for (int j = 0; j < 10; j++) { //parcours toutes les lettres dispos
                if (Character.toLowerCase(lettresdumot[i]) == Character.toLowerCase(lettresdispo[j])) { //verifie si chaque lettres du mot est dans la liste de valeurs dispo sans prendre en compte les majuscules
                    lettretrouvée = true;
                    lettresdispo[j] = 0; //remplace par un charactère particulier pour que la lettre ne soit pas reutilisée
                    break; //termine la boucle pour ne pas remplacer plusieurs fois la lettre utilisée (doublons dans les valeurs dispos)
                }
            }
            if (!lettretrouvée) { //une lettre pas trouvée = mot pas valable
                return false;
            } 
        }
        return true; //si toutes les lettres ont été trouvées
    }
}