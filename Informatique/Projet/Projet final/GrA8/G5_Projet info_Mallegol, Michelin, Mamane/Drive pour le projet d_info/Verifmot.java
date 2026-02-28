public class Verifmot {
    public static boolean verifmot(String mot, String[] dictionnaire) {
    int i = 0;
    while (i < 22740 && mot.compareToIgnoreCase(dictionnaire[i]) > 0) { //parcours le dictionnaire jusqu'à la place que devrait avoir le mot proposé si on classe tous par ordre aplhabétique 
                i++;
            }
        return dictionnaire[i].compareToIgnoreCase(mot) == 0; //si le dernier mot parcourue du dictionnaire est différent de celui donné ce qu il n'existe pas
    }
    }
