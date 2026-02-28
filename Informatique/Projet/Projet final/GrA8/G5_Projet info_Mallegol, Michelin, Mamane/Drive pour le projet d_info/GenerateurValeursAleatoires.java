public class GenerateurValeursAleatoires {
    public static int[] choisirValeursAleatoires() {
        int valeurspossibles[] = new int[14]; //tableaux avec les valeurs possibles
        int valeursdonées[] = new int[6]; //tableaux avec les valeurs disponible pour le joueur
        //définie les valeurs possibles
        valeurspossibles[0]=1;
        valeurspossibles[1]=2;
        valeurspossibles[2]=3;
        valeurspossibles[3]=4;
        valeurspossibles[4]=5;
        valeurspossibles[5]=6;
        valeurspossibles[6]=7;
        valeurspossibles[7]=8;
        valeurspossibles[8]=9;
        valeurspossibles[9]=10;
        valeurspossibles[10]=25;
        valeurspossibles[11]=50;
        valeurspossibles[12]=75;
        valeurspossibles[13]=100;
        for (int i = 0; i < 6; i++) { //choisis 6 valeurs
            valeursdonées[i] = valeurspossibles[(int) (Math.random() * 14 - 1)]; //génère un rang aléatoire entre 0 et 14
        }
        return valeursdonées;
    }
}
