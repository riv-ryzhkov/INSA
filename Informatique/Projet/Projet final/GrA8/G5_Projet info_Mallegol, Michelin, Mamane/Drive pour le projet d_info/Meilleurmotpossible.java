public class Meilleurmotpossible {
    public static String Meilleurmotpossible(char[] listeslettre, String[] dictionnaire) {
        String meilleurmotpossible = "";
        for (int i = 0; i < 22740; i++) { //parcours tous les mots du dictionnaire
            if (Motvalable.Motvalable(dictionnaire[i], listeslettre)) { //si le mot du dictionnaire peut s obtenir avec les lettres du tirage
                if (dictionnaire[i].length() > meilleurmotpossible.length()) { //si le mot est plus long que le précédent 
                    meilleurmotpossible = dictionnaire[i]; //on garde le plus long
                }
            }
        }
    return meilleurmotpossible;
    }
}
