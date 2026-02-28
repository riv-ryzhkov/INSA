public class Tiragelettresaleatoires {
    public static char[] tiragelettresaleatoires(int nombrevoyelles) {
        char voyellesspossibles[] = new char[6];
        char consonespossibles[] = new char[20];
        // Initialisation des voyelles
        voyellesspossibles[0] = 'A';
        voyellesspossibles[1] = 'E';
        voyellesspossibles[2] = 'I';
        voyellesspossibles[3] = 'O';
        voyellesspossibles[4] = 'U';
        voyellesspossibles[5] = 'Y';
        // Initialisation des consonnes
        consonespossibles[0] = 'B';
        consonespossibles[1] = 'C';
        consonespossibles[2] = 'D';
        consonespossibles[3] = 'F';
        consonespossibles[4] = 'G';
        consonespossibles[5] = 'H';
        consonespossibles[6] = 'J';
        consonespossibles[7] = 'K';
        consonespossibles[8] = 'L';
        consonespossibles[9] = 'M';
        consonespossibles[10] = 'N';
        consonespossibles[11] = 'P';
        consonespossibles[12] = 'Q';
        consonespossibles[13] = 'R';
        consonespossibles[14] = 'S';
        consonespossibles[15] = 'T';
        consonespossibles[16] = 'V';
        consonespossibles[17] = 'W';
        consonespossibles[18] = 'X';
        consonespossibles[19] = 'Z';
        char[] tirage = new char[10];
        for (int i = 0; i < nombrevoyelles; i++) { //tire au hazard le nombre de voyelle voulue
            tirage[i] = voyellesspossibles[(int)(Math.random()*6)];
        }
        for (int i = nombrevoyelles; i < 10; i++) { //complete les lettres manquantes avec des consonnes
            tirage[i] = consonespossibles[(int)(Math.random()*6)];
        }
    return tirage;
}
}
