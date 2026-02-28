import java.util.ArrayList;
import java.util.Scanner;

public class Zodiac {

//classe bateau
    public static class ModeleBateau {
        private String nom;
        private int taille;
        private int quantite;

        public ModeleBateau(String nom, int taille, int quantite) {
            this.nom = nom;
            this.taille = taille;
            this.quantite = quantite;
        }

        public String getNom() { return nom; }
        public int getTaille() { return taille; }
        public int getQuantite() { return quantite; }
    }
      static ModeleBateau[] modeles = {
         new ModeleBateau("Destroyer", 2, 3),
         new ModeleBateau("Croiseur", 3, 2),
         new ModeleBateau("Torpilleur", 1, 4),
         new ModeleBateau("Cuirassé", 4, 1),
    };

    static ModeleBateau[] modelesSNAKEEATER = {
         new ModeleBateau("Destroyer", 2, 4)};

    static ModeleBateau[] modelesMETALGEAR = {
        new ModeleBateau("Destroyer", 2, 3),
        new ModeleBateau("Croiseur", 3, 2),
        new ModeleBateau("Torpilleur", 1, 4),
        new ModeleBateau("Cuirassé", 4, 1), 
        new ModeleBateau("PorteMort", 8, 1)};

    static ModeleBateau[] flotteActive1 = modeles;
    static ModeleBateau[] flotteActive2 = modeles;

public static void              whiteout        (int[][] gomugomu) {
        for (int i = 0; i < gomugomu.length; i++) {
            for (int j = 0; j < gomugomu[i].length; j++) {
                gomugomu[i][j] = 0;
        }
    }
}
public static void              iDroid(int[][] cylinder) {

    System.out.print("\t"); // coin vide
    for (int j = 1; j <= cylinder[0].length; j++) {
        System.out.print(j + "\t");
    }
    System.out.println();


    for (int i = 0; i < cylinder.length; i++) {
        System.out.print((i + 1) + "\t"); // index vertical

        for (int j = 0; j < cylinder[i].length; j++) {
            System.out.print(cylinder[i][j] + "\t");
        }
        System.out.println();
    }
}

public static int[][]           heatmapMAKER    (int[][] hm0, int[] compt, int VIRGO) {
    // Déclaration de toutes les variables au début
    int gamma = hm0.length;
    int ClavarLaEspada, i, j;

    int[][] stamp;
    int[][] haki0 = new int[gamma][gamma];

    whiteout(haki0);

    // mettre une flotte perso
    flotteActive1 = fairelistedebateauxencoreenvie(modeles, compt, VIRGO);

    for(ClavarLaEspada = 0; ClavarLaEspada <= 1500; ClavarLaEspada++){
        
        stamp = new int[gamma][gamma];
            for (i = 0; i < gamma; i++) {
                for (j = 0; j < gamma; j++) {
                    stamp[i][j] = hm0[i][j]; 
                }
            }

        placerBateauxIA(flotteActive1, stamp, haki0, 0); // trouver un moyen de les placer sur haki0 ET hm0 en se basant sur hm0
    }

        return haki0;
}
public static int[]             suggestionTIR   (int[][] haki0) {
    int gamma = haki0.length;
    int alpha, beta, count, n, occurrence, OMEGA, EPSILON;
    int maxVal = 0;

            OMEGA = (int)(Math.random()*10);
            EPSILON = (int)(Math.random()*10);

    // 1. Trouver la valeur max
    for (alpha = 0; alpha < gamma; alpha++) {
        for (beta = 0; beta < gamma; beta++) {
            if (haki0[alpha][beta] > maxVal) {
                maxVal = haki0[alpha][beta];
            }
        }
    }
    // 2. Trouver le n aléatoire
        // A. trouver le nombre d'occurence de maxVal
            count = 0;
            for (alpha = 0; alpha < gamma; alpha++)  {
            for (beta = 0; beta < gamma; beta++) {
                if (haki0[alpha][beta] == maxVal) {
                    count++;
                }
            }
        }
        // B. trouver un aléatoire giga grand et mettre modulo nombredapparition
            n = ((int)(Math.random()*1000000)) % count;
        // C. chopper la n-ième apparition de maxVal
            occurrence = 0;
                for (alpha = 0; alpha < gamma; alpha++) {
                    for (beta = 0; beta < gamma; beta++) {
                        if (haki0[alpha][beta] == maxVal) {
                  if (occurrence == n) {
                    OMEGA = alpha;
                    EPSILON = beta;

                    
                }
                occurrence++;
            }
                    }}

int[] gomugomu = new int[]{OMEGA, EPSILON}; // ligne et colonne choisies
return gomugomu;

    }
public static ModeleBateau[]    fairelistedebateauxencoreenvie(ModeleBateau[] modeles, int[] compt, int VIRGO) {

    //on va créer une nouvelle lsite qu'on va retourner à la fin enft
    ArrayList<ModeleBateau> actifs = new ArrayList<>();
    int taille, q;


    for (ModeleBateau m : modeles) {
        taille = m.getTaille();
        q = compt[VIRGO + taille];   // quantité restante de ce type

        if (q > 0) {
            actifs.add(new ModeleBateau(m.getNom(), taille, q));
        }
    }

    return actifs.toArray(new ModeleBateau[0]);
}

public static int       FAIRYLAW        (int aChasse, int a2Chasse, int bChasse, int b2Chasse, int[][] gomugomu) {
    int taille = 0;
    int lig, col, minCol, maxCol, minLig, maxLig;
    // Cas horizontal
    if (aChasse == a2Chasse) {
        minCol = Math.min(bChasse, b2Chasse);
        maxCol = Math.max(bChasse, b2Chasse);

        // Vérifier extrémités
        boolean gaucheEau = (minCol - 1 < 0) || gomugomu[aChasse][minCol - 1] == 0 || gomugomu[aChasse][minCol - 1] == -1;
        boolean droiteEau = (maxCol + 1 > 9) || gomugomu[aChasse][maxCol + 1] == 0 || gomugomu[aChasse][maxCol + 1] == -1;

        if (gaucheEau && droiteEau) {
            // Compter les cases du segment
            for (col = minCol; col <= maxCol; col++) {
                if (gomugomu[aChasse][col] == -2) {
                    taille++;
                }
            }
        }
    }

    // Cas vertical
    if (bChasse == b2Chasse) {
        minLig = Math.min(aChasse, a2Chasse);
        maxLig = Math.max(aChasse, a2Chasse);

        // Vérifier extrémités
        boolean hautEau = (minLig - 1 < 0) || gomugomu[minLig - 1][bChasse] == 0 || gomugomu[minLig - 1][bChasse] == -1;
        boolean basEau  = (maxLig + 1 > 9) || gomugomu[maxLig + 1][bChasse] == 0 || gomugomu[maxLig + 1][bChasse] == -1;

        if (hautEau && basEau) {
            // Compter les cases du segment
            for (lig = minLig; lig <= maxLig; lig++) {
                if (gomugomu[lig][bChasse] == -2) {
                    taille++;
                }
            }
        }
    }

    return taille; // retourne 0 si pas coulé, sinon la taille du bateau
}
public static int       FAIRYGLITTER    (int E, int F, int[][] gomugomu){

    int SUPER;
    int GAMMA = gomugomu.length;
    int eTraque = 5;
    int fTraque = 5;


if(E == 1 && F == GAMMA-1){


                eTraque = E + 1;   fTraque = F;
                if(gomugomu[eTraque][fTraque] != 0) return 0;

                eTraque = E;   fTraque = F - 1;
                if(gomugomu[eTraque][fTraque] != 0) return 0;

                return 1;


            }
            
    
if(E == 1 && F == 1){


            eTraque = E - 1;   fTraque = F; 
            if(gomugomu[eTraque][fTraque] != 0) return 0;
  

            eTraque = E;   fTraque = F + 1;
            if(gomugomu[eTraque][fTraque] != 0) return 0;

            return 1;

            }
            

if(E == GAMMA-1 && F == 1){
    
            eTraque = E + 1;   fTraque = F;
            if(gomugomu[eTraque][fTraque] != 0) return 0;

            eTraque = E;   fTraque = F + 1;
            if(gomugomu[eTraque][fTraque] != 0) return 0;
            
            return 1;
        }


if(E == GAMMA-1 && F == GAMMA-1){

            eTraque = E - 1;   fTraque = F;
            if(gomugomu[eTraque][fTraque] != 0) return 0;

            eTraque = E;   fTraque = F - 1;
            if(gomugomu[eTraque][fTraque] != 0) return 0;

            return 1;

        }


if(E == 1 && F != (GAMMA-1) && F != 1){

            eTraque = E + 1;   fTraque = F;     if(gomugomu[eTraque][fTraque] != 0) return 0;
            eTraque = E;       fTraque = F + 1; if(gomugomu[eTraque][fTraque] != 0) return 0;
            eTraque = E;       fTraque = F - 1; if(gomugomu[eTraque][fTraque] != 0) return 0;

            return 1;

        }


if(F == 1 && E != (GAMMA-1) && E != 1){
                
                eTraque = E + 1;   fTraque = F; if(gomugomu[eTraque][fTraque] != 0)     return 0;
                eTraque = E;       fTraque = F + 1; if(gomugomu[eTraque][fTraque] != 0) return 0;
                eTraque = E - 1;       fTraque = F; if(gomugomu[eTraque][fTraque] != 0) return 0;

                return 1;

        }


if(E == GAMMA-1 && F != (GAMMA-1) && F != 1){

                eTraque = E;   fTraque = F - 1; if(gomugomu[eTraque][fTraque] != 0) return 0;
                eTraque = E;       fTraque = F + 1; if(gomugomu[eTraque][fTraque] != 0) return 0;
                eTraque = E - 1;       fTraque = F; if(gomugomu[eTraque][fTraque] != 0) return 0;

                return 1;

        }


if(F == GAMMA-1 && E != (GAMMA-1) && E != 1){


                eTraque = E;   fTraque = F - 1; if(gomugomu[eTraque][fTraque] != 0) return 0;
                eTraque = E + 1;       fTraque = F; if(gomugomu[eTraque][fTraque] != 0) return 0;
                eTraque = E - 1;       fTraque = F; if(gomugomu[eTraque][fTraque] != 0) return 0;

                return 1;
        }


else {

    
                eTraque = E + 1;   fTraque = F; if(gomugomu[eTraque][fTraque] != 0)     return 0;
                eTraque = E - 1;   fTraque = F; if(gomugomu[eTraque][fTraque] != 0)     return 0;
                eTraque = E;       fTraque = F + 1; if(gomugomu[eTraque][fTraque] != 0) return 0;
                eTraque = E;       fTraque = F - 1; if(gomugomu[eTraque][fTraque] != 0) return 0;
            
            return 1;
    }
}
public static int[]     FAIRYSPHERE     (int E, int F, int[][] gomugomu, int leo){

    int SUPER;
    int GAMMA = gomugomu.length;
    int eTraque = 5;
    int fTraque = 5;
    GAMMA --;

//coin haut droit
if(E == 1 && F == GAMMA-1){
            SUPER = (int)(Math.random()*2) + 1;
            switch(SUPER){
                case 1 : eTraque = E + 1;   fTraque = F; break;
                case 2 : eTraque = E;   fTraque = F - 1; break;
            }

if(leo == 1){
            while (gomugomu[eTraque][fTraque] != -2 && gomugomu[eTraque][fTraque] != 1) {
            SUPER = (int)(Math.random()*2) + 1;
            switch(SUPER){
                case 1 : eTraque = E + 1;   fTraque = F; break;
                case 2 : eTraque = E;   fTraque = F - 1; break;
            }
            }
        }

            int[] STANDO = {eTraque, fTraque};
            return STANDO;
        }


if(E == 1 && F == 1){
            SUPER = (int)(Math.random()*2) + 1;
            switch(SUPER){
                case 1 : eTraque = E - 1;   fTraque = F; break;
                case 2 : eTraque = E;   fTraque = F + 1; break;
            }

if(leo == 1){
            while (gomugomu[eTraque][fTraque] != -2 && gomugomu[eTraque][fTraque] != 1) {
            SUPER = (int)(Math.random()*2) + 1;
            switch(SUPER){
                case 1 : eTraque = E - 1;   fTraque = F; break;
                case 2 : eTraque = E;   fTraque = F + 1; break;
            }
            }
        }

            int[] STANDO = {eTraque, fTraque};
            return STANDO;
        }


if(E == GAMMA-1 && F == 1){
            SUPER = (int)(Math.random()*2) + 1;
            switch(SUPER){
                case 1 : eTraque = E + 1;   fTraque = F; break;
                case 2 : eTraque = E;   fTraque = F + 1; break;
            }

        if(leo == 1){
            while (gomugomu[eTraque][fTraque] != -2 && gomugomu[eTraque][fTraque] != 1) {
            SUPER = (int)(Math.random()*2) + 1;
            switch(SUPER){
                case 1 : eTraque = E + 1;   fTraque = F; break;
                case 2 : eTraque = E;   fTraque = F + 1; break;
            }
            }
        }

            int[] STANDO = {eTraque, fTraque};
            return STANDO;
        }


if(E == GAMMA-1 && F == GAMMA-1){
            SUPER = (int)(Math.random()*2) + 1;
            switch(SUPER){
                case 1 : eTraque = E - 1;   fTraque = F; break;
                case 2 : eTraque = E;   fTraque = F - 1; break;
            }

        if(leo == 1){
            while (gomugomu[eTraque][fTraque] != -2 && gomugomu[eTraque][fTraque] != 1) {
            SUPER = (int)(Math.random()*2) + 1;
            switch(SUPER){
                case 1 : eTraque = E - 1;   fTraque = F; break;
                case 2 : eTraque = E;   fTraque = F - 1; break;
            }
            }
        }

            int[] STANDO = {eTraque, fTraque};
            return STANDO;
        }


if(E == 1 && F != (GAMMA-1) && F != 1){

            SUPER = (int)(Math.random()*3) + 1;
            switch(SUPER){
                case 1 : eTraque = E + 1;   fTraque = F; break;
                case 2 : eTraque = E;       fTraque = F + 1; break;
                case 3 : eTraque = E;       fTraque = F - 1; break;
            }

        if(leo == 1){
            while (gomugomu[eTraque][fTraque] != -2 && gomugomu[eTraque][fTraque] != 1) {
            SUPER = (int)(Math.random()*3) + 1;
            switch(SUPER){
                case 1 : eTraque = E + 1;   fTraque = F; break;
                case 3 : eTraque = E;       fTraque = F + 1; break;
                case 2 : eTraque = E;       fTraque = F - 1; break;
            }
            }
        }


            int[] STANDO = {eTraque, fTraque};
            return STANDO;
        }


if(F == 1 && E != (GAMMA-1) && E != 1){

    SUPER = (int)(Math.random()*3) + 1;
            switch(SUPER){
                case 1 : eTraque = E + 1;   fTraque = F; break;
                case 2 : eTraque = E;       fTraque = F + 1; break;
                case 3 : eTraque = E - 1;       fTraque = F; break;
            }

        if(leo == 1){
            while (gomugomu[eTraque][fTraque] != -2 && gomugomu[eTraque][fTraque] != 1) {
            SUPER = (int)(Math.random()*3) + 1;
            switch(SUPER){
                case 1 : eTraque = E + 1;   fTraque = F; break;
                case 2 : eTraque = E;       fTraque = F + 1; break;
                case 3 : eTraque = E - 1;       fTraque = F; break;
            }
            }
        }

            int[] STANDO = {eTraque, fTraque};
            return STANDO;
        }


if(E == GAMMA-1 && F != (GAMMA-1) && F != 1){

    SUPER = (int)(Math.random()*3) + 1;
            switch(SUPER){
                case 1 : eTraque = E;   fTraque = F - 1; break;
                case 2 : eTraque = E;       fTraque = F + 1; break;
                case 3 : eTraque = E - 1;       fTraque = F; break;
            }

        if(leo == 1){
            while (gomugomu[eTraque][fTraque] != -2 && gomugomu[eTraque][fTraque] != 1) {
            SUPER = (int)(Math.random()*3) + 1;
            switch(SUPER){
                case 1 : eTraque = E;   fTraque = F - 1; break;
                case 2 : eTraque = E;       fTraque = F + 1; break;
                case 3 : eTraque = E - 1;       fTraque = F; break;
            }
            }
        }

            int[] STANDO = {eTraque, fTraque};
            return STANDO;
        }


if(F == GAMMA-1 && E != (GAMMA-1) && E != 1){

    SUPER = (int)(Math.random()*3) + 1;
            switch(SUPER){
                case 1 : eTraque = E;   fTraque = F - 1; break;
                case 2 : eTraque = E + 1;       fTraque = F; break;
                case 3 : eTraque = E - 1;       fTraque = F; break;
            }

        if(leo == 1){
            while (gomugomu[eTraque][fTraque] != -2 && gomugomu[eTraque][fTraque] != 1) {
            SUPER = (int)(Math.random()*3) + 1;
            switch(SUPER){
                case 1 : eTraque = E;   fTraque = F - 1; break;
                case 2 : eTraque = E + 1;       fTraque = F; break;
                case 3 : eTraque = E - 1;       fTraque = F; break;
            }
            }
        }

            int[] STANDO = {eTraque, fTraque};
            return STANDO;
        }


else {
        SUPER = (int)(Math.random()*4) + 1;
            switch(SUPER){
                case 1 : eTraque = E + 1;   fTraque = F; break;
                case 2 : eTraque = E - 1;   fTraque = F; break;
                case 3 : eTraque = E;       fTraque = F + 1; break;
                case 4 : eTraque = E;       fTraque = F - 1; break;
            }

        if(leo == 1){
            while (gomugomu[eTraque][fTraque] != -2 && gomugomu[eTraque][fTraque] != 1) {
            SUPER = (int)(Math.random()*4) + 1;
            switch(SUPER){
                case 1 : eTraque = E + 1;   fTraque = F; break;
                case 2 : eTraque = E - 1;   fTraque = F; break;
                case 3 : eTraque = E;       fTraque = F + 1; break;
                case 4 : eTraque = E;       fTraque = F - 1; break;
            }
        
    }
}

            int[] STANDO = {eTraque, fTraque};
            return STANDO;

    }
}
    public static int       ERZA            (int E, int F, int[][] gomugomu){

    int SUPER;
    int GAMMA = gomugomu.length;
    int eTraque = 5;
    int fTraque = 5;


if(E == 1 && F == GAMMA-1){



                eTraque = E + 1;   fTraque = F;
                if(gomugomu[eTraque][fTraque] != -2) return 0;

                eTraque = E;   fTraque = F - 1;
                if(gomugomu[eTraque][fTraque] != -2) return 0;

                return 1;


            }
            
    
if(E == 1 && F == 1){


            eTraque = E - 1;   fTraque = F; 
            if(gomugomu[eTraque][fTraque] != -2) return 0;
  

            eTraque = E;   fTraque = F + 1;
            if(gomugomu[eTraque][fTraque] != -2) return 0;

            return 1;

            }
            

if(E == GAMMA-1 && F == 1){
    
            eTraque = E + 1;   fTraque = F;
            if(gomugomu[eTraque][fTraque] != -2) return 0;

            eTraque = E;   fTraque = F + 1;
            if(gomugomu[eTraque][fTraque] != -2) return 0;
            
            return 1;
        }


if(E == GAMMA-1 && F == GAMMA-1){

            eTraque = E - 1;   fTraque = F;
            if(gomugomu[eTraque][fTraque] != -2) return 0;

            eTraque = E;   fTraque = F - 1;
            if(gomugomu[eTraque][fTraque] != -2) return 0;

            return 1;

        }


if(E == 1 && F != (GAMMA-1) && F != 1){

            eTraque = E + 1;   fTraque = F;     if(gomugomu[eTraque][fTraque] != -2) return 0;
            eTraque = E;       fTraque = F + 1; if(gomugomu[eTraque][fTraque] != -2) return 0;
            eTraque = E;       fTraque = F - 1; if(gomugomu[eTraque][fTraque] != -2) return 0;

            return 1;

        }


if(F == 1 && E != (GAMMA-1) && E != 1){
                
                eTraque = E + 1;   fTraque = F; if(gomugomu[eTraque][fTraque] != -2)     return 0;
                eTraque = E;       fTraque = F + 1; if(gomugomu[eTraque][fTraque] != -2) return 0;
                eTraque = E - 1;       fTraque = F; if(gomugomu[eTraque][fTraque] != -2) return 0;

                return 1;

        }


if(E == GAMMA-1 && F != (GAMMA-1) && F != 1){

                eTraque = E;   fTraque = F - 1; if(gomugomu[eTraque][fTraque] != -2) return 0;
                eTraque = E;       fTraque = F + 1; if(gomugomu[eTraque][fTraque] != -2) return 0;
                eTraque = E - 1;       fTraque = F; if(gomugomu[eTraque][fTraque] != -2) return 0;

                return 1;

        }


if(F == GAMMA-1 && E != (GAMMA-1) && E != 1){


                eTraque = E;   fTraque = F - 1; if(gomugomu[eTraque][fTraque] != -2) return 0;
                eTraque = E + 1;       fTraque = F; if(gomugomu[eTraque][fTraque] != -2) return 0;
                eTraque = E - 1;       fTraque = F; if(gomugomu[eTraque][fTraque] != -2) return 0;

                return 1;
        }


else {

    
                eTraque = E + 1;   fTraque = F; if(gomugomu[eTraque][fTraque] != -2)     return 0;
                eTraque = E - 1;   fTraque = F; if(gomugomu[eTraque][fTraque] != -2)     return 0;
                eTraque = E;       fTraque = F + 1; if(gomugomu[eTraque][fTraque] != -2) return 0;
                eTraque = E;       fTraque = F - 1; if(gomugomu[eTraque][fTraque] != -2) return 0;
            
            return 1;
    }
}
    public static void      THEWORLD        (int E, int F, int[][] gomugomu, int[][] hmE){

    int SUPER;
    int GAMMA = gomugomu.length;
    int eTraque = 5;
    int fTraque = 5;


if(E == 1 && F == GAMMA-1){



                eTraque = E + 1;   fTraque = F;
                if(gomugomu[eTraque][fTraque] != 0) hmE[eTraque][fTraque] = -3;

                eTraque = E;   fTraque = F - 1;
                if(gomugomu[eTraque][fTraque] != 0) {hmE[eTraque][fTraque] = -3;}




            }


if(E == 1 && F == 1){


            eTraque = E - 1;   fTraque = F; 
            if(gomugomu[eTraque][fTraque] != 0) hmE[eTraque][fTraque] = -3;
  

            eTraque = E;   fTraque = F + 1;
            if(gomugomu[eTraque][fTraque] != 0) hmE[eTraque][fTraque] = -3;



            }
            

if(E == GAMMA-1 && F == 1){
    
            eTraque = E + 1;   fTraque = F;
            if(gomugomu[eTraque][fTraque] != 0) hmE[eTraque][fTraque] = -3;

            eTraque = E;   fTraque = F + 1;
            if(gomugomu[eTraque][fTraque] != 0) hmE[eTraque][fTraque] = -3;
            

        }


if(E == GAMMA-1 && F == GAMMA-1){

            eTraque = E - 1;   fTraque = F;
            if(gomugomu[eTraque][fTraque] != 0) hmE[eTraque][fTraque] = -3;

            eTraque = E;   fTraque = F - 1;
            if(gomugomu[eTraque][fTraque] != 0) hmE[eTraque][fTraque] = -3;



        }


if(E == 1 && F != (GAMMA-1) && F != 1){

            eTraque = E + 1;   fTraque = F;     if(gomugomu[eTraque][fTraque] != 0) hmE[eTraque][fTraque] = -3;
            eTraque = E;       fTraque = F + 1; if(gomugomu[eTraque][fTraque] != 0) hmE[eTraque][fTraque] = -3;
            eTraque = E;       fTraque = F - 1; if(gomugomu[eTraque][fTraque] != 0) hmE[eTraque][fTraque] = -3;



        }


if(F == 1 && E != (GAMMA-1) && E != 1){
                
                eTraque = E + 1;   fTraque = F; if(gomugomu[eTraque][fTraque] != 0)     hmE[eTraque][fTraque] = -3;
                eTraque = E;       fTraque = F + 1; if(gomugomu[eTraque][fTraque] != 0) hmE[eTraque][fTraque] = -3;
                eTraque = E - 1;       fTraque = F; if(gomugomu[eTraque][fTraque] != 0) hmE[eTraque][fTraque] = -3;



        }


if(E == GAMMA-1 && F != (GAMMA-1) && F != 1){

                eTraque = E;   fTraque = F - 1; if(gomugomu[eTraque][fTraque] != 0) hmE[eTraque][fTraque] = -3;
                eTraque = E;       fTraque = F + 1; if(gomugomu[eTraque][fTraque] != 0) hmE[eTraque][fTraque] = -3;
                eTraque = E - 1;       fTraque = F; if(gomugomu[eTraque][fTraque] != 0) hmE[eTraque][fTraque] = -3;



        }


if(F == GAMMA-1 && E != (GAMMA-1) && E != 1){


                eTraque = E;   fTraque = F - 1; if(gomugomu[eTraque][fTraque] != 0) hmE[eTraque][fTraque] = -3;
                eTraque = E + 1;       fTraque = F; if(gomugomu[eTraque][fTraque] != 0) hmE[eTraque][fTraque] = -3;
                eTraque = E - 1;       fTraque = F; if(gomugomu[eTraque][fTraque] != 0) hmE[eTraque][fTraque] = -3;


        }


else {

    
                eTraque = E + 1;   fTraque = F; if(gomugomu[eTraque][fTraque] != 0)     hmE[eTraque][fTraque] = -3;
                eTraque = E - 1;   fTraque = F; if(gomugomu[eTraque][fTraque] != 0)     hmE[eTraque][fTraque] = -3;
                eTraque = E;       fTraque = F + 1; if(gomugomu[eTraque][fTraque] != 0) hmE[eTraque][fTraque] = -3;
                eTraque = E;       fTraque = F - 1; if(gomugomu[eTraque][fTraque] != 0) hmE[eTraque][fTraque] = -3;
            

    }
}
    public static int       nutcracker      (int E, int F, int[][] gomugomu){

    int SUPER;
    int GAMMA = gomugomu.length;
    int eTraque = 5;
    int fTraque = 5;


if(E == 1 && F == GAMMA-1){



                eTraque = E + 1;   fTraque = F;
                if(gomugomu[eTraque][fTraque] != -3) return 0;

                eTraque = E;   fTraque = F - 1;
                if(gomugomu[eTraque][fTraque] != -3) return 0;

                return 1;


            }
            
    
if(E == 1 && F == 1){


            eTraque = E - 1;   fTraque = F; 
            if(gomugomu[eTraque][fTraque] != -3) return 0;
  

            eTraque = E;   fTraque = F + 1;
            if(gomugomu[eTraque][fTraque] != -3) return 0;

            return 1;

            }
            

if(E == GAMMA-1 && F == 1){
    
            eTraque = E + 1;   fTraque = F;
            if(gomugomu[eTraque][fTraque] != -3) return 0;

            eTraque = E;   fTraque = F + 1;
            if(gomugomu[eTraque][fTraque] != -3) return 0;
            
            return 1;
        }


if(E == GAMMA-1 && F == GAMMA-1){

            eTraque = E - 1;   fTraque = F;
            if(gomugomu[eTraque][fTraque] != -3) return 0;

            eTraque = E;   fTraque = F - 1;
            if(gomugomu[eTraque][fTraque] != -3) return 0;

            return 1;

        }


if(E == 1 && F != (GAMMA-1) && F != 1){

            eTraque = E + 1;   fTraque = F;     if(gomugomu[eTraque][fTraque] != -3) return 0;
            eTraque = E;       fTraque = F + 1; if(gomugomu[eTraque][fTraque] != -3) return 0;
            eTraque = E;       fTraque = F - 1; if(gomugomu[eTraque][fTraque] != -3) return 0;

            return 1;

        }


if(F == 1 && E != (GAMMA-1) && E != 1){
                
                eTraque = E + 1;   fTraque = F; if(gomugomu[eTraque][fTraque] != -3)     return 0;
                eTraque = E;       fTraque = F + 1; if(gomugomu[eTraque][fTraque] != -3) return 0;
                eTraque = E - 1;       fTraque = F; if(gomugomu[eTraque][fTraque] != -3) return 0;

                return 1;

        }


if(E == GAMMA-1 && F != (GAMMA-1) && F != 1){

                eTraque = E;   fTraque = F - 1; if(gomugomu[eTraque][fTraque] != -3) return 0;
                eTraque = E;       fTraque = F + 1; if(gomugomu[eTraque][fTraque] != -3) return 0;
                eTraque = E - 1;       fTraque = F; if(gomugomu[eTraque][fTraque] != -3) return 0;

                return 1;

        }


if(F == GAMMA-1 && E != (GAMMA-1) && E != 1){


                eTraque = E;   fTraque = F - 1; if(gomugomu[eTraque][fTraque] != -3) return 0;
                eTraque = E + 1;       fTraque = F; if(gomugomu[eTraque][fTraque] != -3) return 0;
                eTraque = E - 1;       fTraque = F; if(gomugomu[eTraque][fTraque] != -3) return 0;

                return 1;
        }


else {

    
                eTraque = E + 1;   fTraque = F; if(gomugomu[eTraque][fTraque] != -3)     return 0;
                eTraque = E - 1;   fTraque = F; if(gomugomu[eTraque][fTraque] != -3)     return 0;
                eTraque = E;       fTraque = F + 1; if(gomugomu[eTraque][fTraque] != -3) return 0;
                eTraque = E;       fTraque = F - 1; if(gomugomu[eTraque][fTraque] != -3) return 0;
            
            return 1;
    }
}
    public static int       PepinLeBref     (int E, int F, int[][] gomugomu){

    int SUPER;
    int GAMMA = gomugomu.length;
    int eTraque = 5;
    int fTraque = 5;


if(E == 1 && F == GAMMA-1){



                eTraque = E + 1;   fTraque = F;
                if(gomugomu[eTraque][fTraque] != -2) return 0;

                eTraque = E;   fTraque = F - 1;
                if(gomugomu[eTraque][fTraque] != -2) return 0;

                return 1;


            }
            
    
if(E == 1 && F == 1){


            eTraque = E - 1;   fTraque = F; 
            if(gomugomu[eTraque][fTraque] != -2) return 0;
  

            eTraque = E;   fTraque = F + 1;
            if(gomugomu[eTraque][fTraque] != -2) return 0;

            return 1;

            }
            

if(E == GAMMA-1 && F == 1){
    
            eTraque = E + 1;   fTraque = F;
            if(gomugomu[eTraque][fTraque] != -2) return 0;

            eTraque = E;   fTraque = F + 1;
            if(gomugomu[eTraque][fTraque] != -2) return 0;
            
            return 1;
        }


if(E == GAMMA-1 && F == GAMMA-1){

            eTraque = E - 1;   fTraque = F;
            if(gomugomu[eTraque][fTraque] != -2) return 0;

            eTraque = E;   fTraque = F - 1;
            if(gomugomu[eTraque][fTraque] != -2) return 0;

            return 1;

        }


if(E == 1 && F != (GAMMA-1) && F != 1){

            eTraque = E + 1;   fTraque = F;     if(gomugomu[eTraque][fTraque] != -2) return 0;
            eTraque = E;       fTraque = F + 1; if(gomugomu[eTraque][fTraque] != -2) return 0;
            eTraque = E;       fTraque = F - 1; if(gomugomu[eTraque][fTraque] != -2) return 0;

            return 1;

        }


if(F == 1 && E != (GAMMA-1) && E != 1){
                
                eTraque = E + 1;   fTraque = F; if(gomugomu[eTraque][fTraque] != -2)     return 0;
                eTraque = E;       fTraque = F + 1; if(gomugomu[eTraque][fTraque] != -2) return 0;
                eTraque = E - 1;       fTraque = F; if(gomugomu[eTraque][fTraque] != -2) return 0;

                return 1;

        }


if(E == GAMMA-1 && F != (GAMMA-1) && F != 1){

                eTraque = E;   fTraque = F - 1; if(gomugomu[eTraque][fTraque] != -2) return 0;
                eTraque = E;       fTraque = F + 1; if(gomugomu[eTraque][fTraque] != -2) return 0;
                eTraque = E - 1;       fTraque = F; if(gomugomu[eTraque][fTraque] != -2) return 0;

                return 1;

        }


if(F == GAMMA-1 && E != (GAMMA-1) && E != 1){


                eTraque = E;   fTraque = F - 1; if(gomugomu[eTraque][fTraque] != -2) return 0;
                eTraque = E + 1;       fTraque = F; if(gomugomu[eTraque][fTraque] != -2) return 0;
                eTraque = E - 1;       fTraque = F; if(gomugomu[eTraque][fTraque] != -2) return 0;

                return 1;
        }


else {

    
                eTraque = E + 1;   fTraque = F; if(gomugomu[eTraque][fTraque] != -2)     return 0;
                eTraque = E - 1;   fTraque = F; if(gomugomu[eTraque][fTraque] != -2)     return 0;
                eTraque = E;       fTraque = F + 1; if(gomugomu[eTraque][fTraque] != -2) return 0;
                eTraque = E;       fTraque = F - 1; if(gomugomu[eTraque][fTraque] != -2) return 0;
            
            return 1;
    }
}
    public static int[]     BASILELETUEURDEBULGARE     (int E, int F, int[][] gomugomu, int leo){

    int SUPER;
    int GAMMA = gomugomu.length;
    int eTraque = 5;
    int fTraque = 5;


if(E == 1 && F == GAMMA-1){
            SUPER = (int)(Math.random()*2) + 1;
            switch(SUPER){
                case 1 : eTraque = E + 1;   fTraque = F; break;
                case 2 : eTraque = E;   fTraque = F - 1; break;
            }

if(leo == 1){
            while (gomugomu[eTraque][fTraque] != -2) {
            SUPER = (int)(Math.random()*2) + 1;
            switch(SUPER){
                case 1 : eTraque = E + 1;   fTraque = F; break;
                case 2 : eTraque = E;   fTraque = F - 1; break;
            }
            }
        }

            int[] STANDO = {eTraque, fTraque};
            return STANDO;
        }


if(E == 1 && F == 1){
            SUPER = (int)(Math.random()*2) + 1;
            switch(SUPER){
                case 1 : eTraque = E - 1;   fTraque = F; break;
                case 2 : eTraque = E;   fTraque = F + 1; break;
            }

if(leo == 1){
            while (gomugomu[eTraque][fTraque] != -2) {
            SUPER = (int)(Math.random()*2) + 1;
            switch(SUPER){
                case 1 : eTraque = E - 1;   fTraque = F; break;
                case 2 : eTraque = E;   fTraque = F + 1; break;
            }
            }
        }

            int[] STANDO = {eTraque, fTraque};
            return STANDO;
        }


if(E == GAMMA-1 && F == 1){
            SUPER = (int)(Math.random()*2) + 1;
            switch(SUPER){
                case 1 : eTraque = E + 1;   fTraque = F; break;
                case 2 : eTraque = E;   fTraque = F + 1; break;
            }

        if(leo == 1){
            while (gomugomu[eTraque][fTraque] != -2) {
            SUPER = (int)(Math.random()*2) + 1;
            switch(SUPER){
                case 1 : eTraque = E + 1;   fTraque = F; break;
                case 2 : eTraque = E;   fTraque = F + 1; break;
            }
            }
        }

            int[] STANDO = {eTraque, fTraque};
            return STANDO;
        }


if(E == GAMMA-1 && F == GAMMA-1){
            SUPER = (int)(Math.random()*2) + 1;
            switch(SUPER){
                case 1 : eTraque = E - 1;   fTraque = F; break;
                case 2 : eTraque = E;   fTraque = F - 1; break;
            }

        if(leo == 1){
            while (gomugomu[eTraque][fTraque] != -2) {
            SUPER = (int)(Math.random()*2) + 1;
            switch(SUPER){
                case 1 : eTraque = E - 1;   fTraque = F; break;
                case 2 : eTraque = E;   fTraque = F - 1; break;
            }
            }
        }

            int[] STANDO = {eTraque, fTraque};
            return STANDO;
        }


if(E == 1 && F != (GAMMA-1) && F != 1){

            SUPER = (int)(Math.random()*3) + 1;
            switch(SUPER){
                case 1 : eTraque = E + 1;   fTraque = F; break;
                case 2 : eTraque = E;       fTraque = F + 1; break;
                case 3 : eTraque = E;       fTraque = F - 1; break;
            }

        if(leo == 1){
            while (gomugomu[eTraque][fTraque] != -2) {
            SUPER = (int)(Math.random()*3) + 1;
            switch(SUPER){
                case 1 : eTraque = E + 1;   fTraque = F; break;
                case 3 : eTraque = E;       fTraque = F + 1; break;
                case 2 : eTraque = E;       fTraque = F - 1; break;
            }
            }
        }


            int[] STANDO = {eTraque, fTraque};
            return STANDO;
        }


if(F == 1 && E != (GAMMA-1) && E != 1){

    SUPER = (int)(Math.random()*3) + 1;
            switch(SUPER){
                case 1 : eTraque = E + 1;   fTraque = F; break;
                case 2 : eTraque = E;       fTraque = F + 1; break;
                case 3 : eTraque = E - 1;       fTraque = F; break;
            }

        if(leo == 1){
            while (gomugomu[eTraque][fTraque] != -2) {
            SUPER = (int)(Math.random()*3) + 1;
            switch(SUPER){
                case 1 : eTraque = E + 1;   fTraque = F; break;
                case 2 : eTraque = E;       fTraque = F + 1; break;
                case 3 : eTraque = E - 1;       fTraque = F; break;
            }
            }
        }

            int[] STANDO = {eTraque, fTraque};
            return STANDO;
        }


if(E == GAMMA-1 && F != (GAMMA-1) && F != 1){

    SUPER = (int)(Math.random()*3) + 1;
            switch(SUPER){
                case 1 : eTraque = E;   fTraque = F - 1; break;
                case 2 : eTraque = E;       fTraque = F + 1; break;
                case 3 : eTraque = E - 1;       fTraque = F; break;
            }

        if(leo == 1){
            while (gomugomu[eTraque][fTraque] != -2) {
            SUPER = (int)(Math.random()*3) + 1;
            switch(SUPER){
                case 1 : eTraque = E;   fTraque = F - 1; break;
                case 2 : eTraque = E;       fTraque = F + 1; break;
                case 3 : eTraque = E - 1;       fTraque = F; break;
            }
            }
        }

            int[] STANDO = {eTraque, fTraque};
            return STANDO;
        }


if(F == GAMMA-1 && E != (GAMMA-1) && E != 1){

    SUPER = (int)(Math.random()*3) + 1;
            switch(SUPER){
                case 1 : eTraque = E;   fTraque = F - 1; break;
                case 2 : eTraque = E + 1;       fTraque = F; break;
                case 3 : eTraque = E - 1;       fTraque = F; break;
            }

        if(leo == 1){
            while (gomugomu[eTraque][fTraque] != -2) {
            SUPER = (int)(Math.random()*3) + 1;
            switch(SUPER){
                case 1 : eTraque = E;   fTraque = F - 1; break;
                case 2 : eTraque = E + 1;       fTraque = F; break;
                case 3 : eTraque = E - 1;       fTraque = F; break;
            }
            }
        }

            int[] STANDO = {eTraque, fTraque};
            return STANDO;
        }


else {
        SUPER = (int)(Math.random()*4) + 1;
            switch(SUPER){
                case 1 : eTraque = E + 1;   fTraque = F; break;
                case 2 : eTraque = E - 1;   fTraque = F; break;
                case 3 : eTraque = E;       fTraque = F + 1; break;
                case 4 : eTraque = E;       fTraque = F - 1; break;
            }

        if(leo == 1){
            while (gomugomu[eTraque][fTraque] != -2) {
            SUPER = (int)(Math.random()*4) + 1;
            switch(SUPER){
                case 1 : eTraque = E + 1;   fTraque = F; break;
                case 2 : eTraque = E - 1;   fTraque = F; break;
                case 3 : eTraque = E;       fTraque = F + 1; break;
                case 4 : eTraque = E;       fTraque = F - 1; break;
            }
        
    }
}

            int[] STANDO = {eTraque, fTraque};
            return STANDO;

    }
}
    public static int       BROKENWAR       (int E, int F, int[][] gomugomu, int[][] bingobook) {

    int gemini = gomugomu.length;
    int count = 0;

    //jpp carrément ça dérive c'est hilarant (omniscience ref)
    for (int dE = -1; dE <= 1; dE++) {
        for (int dF = -1; dF <= 1; dF++) {

            // skip le centre
            if (dE == 0 && dF == 0) continue;

            int e = E + dE;
            int f = F + dF;

            // garde fou
            if (e < 0 || e >= gemini || f < 0 || f >= gemini) continue;

            // remplir bingobook
            bingobook[count][0] = e;
            bingobook[count][1] = f;
            count++;
        }
    }

    return count; // et voila le travail (feu)
}
        //les fonctions de repérage

public static void      MyriadOfTruths  (int[] COMPT, int virgo, int libra){
        
    if (libra == 0){
    System.out.println("il reste à cet infâme forban :");
        System.out.println(COMPT[virgo + 1] + " torpilleur(s)");
        System.out.println(COMPT[virgo + 2] + " destroyer(s)");
        System.out.println(COMPT[virgo + 3] + " croiseur(s)");
        System.out.println(COMPT[virgo] + " cuirassé");}
    
    if (libra == 1){
    System.out.println("il nous reste :");
        System.out.println(COMPT[virgo + 1] + " torpilleur(s)");
        System.out.println(COMPT[virgo + 2] + " destroyer(s)");
        System.out.println(COMPT[virgo + 3] + " croiseur(s)");
        System.out.println(COMPT[virgo] + " cuirassé");}

    }
public static int       BoogieWoogie    (int aries){
    if(aries == 2){
        aries = 6;
        return aries;}

    if(aries == 3){
        aries = 7;
        return aries;}
    
    if(aries == 4){
        aries = 4;
        return aries;}

    return aries;
}
public static int       LUXUS           (int e, int e2, int f, int f2){
    if(e == e2) return 1; //m^ ligne   <=> horizontal
    if(f == f2) return 0; //m^ colonne <=> vertical
    else return 67;       // SIXSEVEN
}
public static int[]     EMPEROR         (int G, int H, int[][] gomugomu) {

    int g, h, ori;
    int GAMMA = gomugomu.length;

    int[] gateZa = FAIRYSPHERE(G, H, gomugomu, 1); 
    int[] gateZb = {G, H, gateZa[0], gateZa[1]}; 
    int[] gateZc = new int[4];

    ori = LUXUS(G, gateZa[0], H, gateZa[1]); 
    // 1 = horizontal, 0 = vertical

    if (ori == 1) { 
        // HORIZONTAL

        // gratte vers la gauche
        g = G; h = Math.min(H, gateZa[1]);
        while (h - 1 >= 0 && gomugomu[g][h - 1] == -2) {
            h--;
        }
        gateZc[0] = g;
        gateZc[1] = h;

        // gratter vers la droite
        g = G; h = Math.max(H, gateZa[1]);
        while (h + 1 < GAMMA && gomugomu[g][h + 1] == -2) {
            h++;
        }
        gateZc[2] = g;
        gateZc[3] = h;
    }

    else if (ori == 0) { 
        // VERTICAL


        // gratte vers le haut
        g = Math.min(G, gateZa[0]);h = H;
        while (g - 1 >= 0 && gomugomu[g - 1][h] == -2) {
            g--;
        }
        gateZc[0] = g;
        gateZc[1] = h;

        // gratte vers le bas
        g = Math.max(G, gateZa[0]); h = H;
        while (g + 1 < GAMMA && gomugomu[g + 1][h] == -2) {
            g++;
        }
        gateZc[2] = g;
        gateZc[3] = h;
    }

    return gateZc;
}
public static void      GILDARTS        (int[] emperor, int[][] hmA1){

    int GAMMA = hmA1.length - 1;
    int CANCER, ori;

    ori = LUXUS(emperor[0], emperor[2], emperor[1], emperor[3]);

    if (ori == 1) { // HORIZONTAl

        int taillebateau = emperor[3] - emperor[1] + 1;

        if (emperor[1] - 1 >= 0) {

            // case gauche centre
            hmA1[emperor[0]][emperor[1] - 1] = -3;

            // case en haut
            if (emperor[0] - 1 >= 0)
                hmA1[emperor[0] - 1][emperor[1] - 1] = -3;

            // case en bas
            if (emperor[0] + 1 <= GAMMA)
                hmA1[emperor[0] + 1][emperor[1] - 1] = -3;
        }

        for (CANCER = emperor[1]; CANCER <= emperor[3]; CANCER++) {

            // case au-dessus
            if (emperor[0] - 1 >= 0)
                hmA1[emperor[0] - 1][CANCER] = -3;

            // case en-dessous
            if (emperor[0] + 1 <= GAMMA)
                hmA1[emperor[0] + 1][CANCER] = -3;
        }

        if (emperor[3] + 1 <= GAMMA) {

            // case centrale
            hmA1[emperor[0]][emperor[3] + 1] = -3;

            // case en haut
            if (emperor[0] - 1 >= 0)
                hmA1[emperor[0] - 1][emperor[3] + 1] = -3;

            // case en bas
            if (emperor[0] + 1 <= GAMMA)
                hmA1[emperor[0] + 1][emperor[3] + 1] = -3;
        }}
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
        if (ori == 0) { // VERTICAL

        int taillebateau = emperor[2] - emperor[0] + 1;

        if (emperor[0] - 1 >= 0) {

            // case centrale
            hmA1[emperor[0] - 1][emperor[1]] = -3;

            // case à gauche
            if (emperor[1] - 1 >= 0)
                hmA1[emperor[0] - 1][emperor[1] - 1] = -3;

            // case à droite
            if (emperor[1] + 1 <= GAMMA)
                hmA1[emperor[0] - 1][emperor[1] + 1] = -3;}
        
        for (CANCER = emperor[0]; CANCER <= emperor[2]; CANCER++) {

            // case à gauche
            if (emperor[1] - 1 >= 0)
                hmA1[CANCER][emperor[1] - 1] = -3;

            // case à droite
            if (emperor[1] + 1 <= GAMMA)
                hmA1[CANCER][emperor[1] + 1] = -3;}

        if (emperor[2] + 1 <= GAMMA) {

            // case centrale
            hmA1[emperor[2] + 1][emperor[1]] = -3;

            // case à gauche
            if (emperor[1] - 1 >= 0)
                hmA1[emperor[2] + 1][emperor[1] - 1] = -3;

            // case à droite
            if (emperor[1] + 1 <= GAMMA)
                hmA1[emperor[2] + 1][emperor[1] + 1] = -3;}}}

public static void      RailJack        (Scanner intel, int[][] seaA, int[][] seaB, int[][] hmA1, int[][] hmA2, int[][] hmB, int[][] hmB2, int[]ChassePartie, int[] thunderjaw, int[] lighthouse, int[] compt, int[] TOURPARA, int DIFFICULTE, int RHO, int[] PSI){
    

    int SUPER, DiableJambe, OM;
    int ARIES, alpha, beta;
    int A = 5, B = 5;
    int gemini = seaA.length;
    boolean coordonnéesOK = false;
    int  lebronjames;
    int ManteauChaud, vazarin;
    int[][] bingobook = new int[8][2];


            if(DIFFICULTE == 1) {
            coordonnéesOK = false;
            while (!coordonnéesOK) {
                A = (int)(Math.random() * gemini);
                B = (int)(Math.random() * gemini);

                if (A < 0 || A >= gemini || B < 0 || B >= gemini) continue;


            //ruine    
        if(RHO == 1 || PSI[1] == 1){lebronjames = JikiJikiNoMi(seaB, hmB, hmB2, lighthouse, compt, 0, 0);
            if(lebronjames == 0){return;}
        }
            //foudre
        if(RHO == 4 || PSI[2] == 1 || PSI[2] == 1){              RaimeNoHaki(seaB, hmB, hmB2, lighthouse, compt, 0, 0);} 
        
        
                        if (seaA[A][B] == 1) {
                            seaA[A][B] = -2;
                            hmA1[A][B] = -2;
                            hmA2[A][B] = -2;
                            lighthouse[0]--;

                            if(FAIRYGLITTER(A, B, seaA)==1){
                                compt[1]--;
                                coordonnéesOK = true;
                                continue;
                            }
                            else { 
                            //pour vérifier que on passe pas en thunderjaw[0] 2 alors qu'on vient d'achever un bateau (fieffé coquin va)
                            int[] gate1 = FAIRYSPHERE(A, B, seaA, 1);
                            if(FAIRYLAW(A, gate1[0], B, gate1[1], seaA) > 0){
                                        ARIES = FAIRYLAW(A, gate1[0], B, gate1[1], seaA);
                                        compt[4-BoogieWoogie(ARIES)]--;
                                        coordonnéesOK = true;
                                        continue;
                                    }
                            
                            }   
                         
                            coordonnéesOK = true;
                            continue;
                        }                                                 
                        else if (seaA[A][B] == 0) {
                            seaA[A][B] = -1;
                            hmA1[A][B] = -1;
                            hmA2[A][B] = -1;

                            TOURPARA[0]++;
                        coordonnéesOK = true;}
                        else if(seaA[A][B] == 67) {
                            seaA[A][B] = -1;             // plateau du J1
                            hmA1[A][B] = -1;             // plateau du J1 en cours de découverte
                            hmA2[A][B] = -1;

                ManteauChaud = BROKENWAR(A, B, seaA, bingobook);
                for (vazarin = 0; vazarin < ManteauChaud; vazarin++){
                    HildrynPrime(seaA, hmA1, hmA2, bingobook[vazarin][0], bingobook[vazarin][1], lighthouse, compt, TOURPARA);
                }
              
                TOURPARA[0] ++; }
        

                        else {
                        continue;
                        }
                    
}
            }
        
            if(DIFFICULTE==2)   {
            if (thunderjaw[0] == 1) {
                while (!coordonnéesOK) {

                    for (alpha = 0; alpha < gemini; alpha++) {
                        for (beta = 0; beta < gemini; beta++) {
                            if (seaA[alpha][beta] == -2) {
                                if ((PepinLeBref(alpha, beta, hmA2) == 1) && (nutcracker(alpha, beta, hmA2)==0)){
                                    ChassePartie[2]  = alpha;
                                    ChassePartie[3] = beta;

                                    thunderjaw[0] = 2;
                                }

                                if ((ERZA(alpha, beta, hmA2) == 0) && (nutcracker(alpha, beta, hmA2)==0)){
                                    ChassePartie[2]  = alpha;
                                    ChassePartie[3] = beta;

                                    int[] bulgaroctone = BASILELETUEURDEBULGARE(alpha, beta, hmA2, 1);
                                    ChassePartie[4] = bulgaroctone[0];
                                    ChassePartie[5] = bulgaroctone[1];


                                    thunderjaw[0] = 3;

                                }
                }
            }
        }
                    // si y'a un -2 par ruine ou par foudre l'ordi va direct chercher autour


                    A = (int)(Math.random() * gemini);
                    B = (int)(Math.random() * gemini);


                    if (A < 0 || A >= gemini || B < 0 || B >= gemini) {
                        continue;

                    }
                    
                                            //hop là je le sort de ma ptite valise de programmeur
            //ruine    
        if(RHO == 1 || PSI[1] == 1){lebronjames = JikiJikiNoMi(seaB, hmB, hmB2, lighthouse, compt, 0, 0);
            if(lebronjames == 0){return;}
        }
            //foudre
        if(RHO == 4 || PSI[2] == 1){              RaimeNoHaki(seaB, hmB, hmB2, lighthouse, compt, 0, 0);}
                    


                        if (seaA[A][B] == 1) {
                            seaA[A][B] = -2;
                            hmA1[A][B] = -2;
                            hmA2[A][B] = -2;
                            lighthouse[0]--;

                            if(FAIRYGLITTER(A, B, seaA)==1){
                                compt[5]--;
                                thunderjaw[0] = 1;
                                coordonnéesOK = true;
                                continue;
                            }

                            else { 
                            //pour vérifier que on passe pas en thunderjaw[0] 2 alors qu'on vient d'achever un bateau (fieffé coquin va)
                            int[] gate1 = FAIRYSPHERE(A, B, seaA, 1);
                                ChassePartie[0] = gate1[0];
                                ChassePartie[1] = gate1[1];

                            if(FAIRYLAW(A, ChassePartie[0], B, ChassePartie[1], seaA) > 0){
                                        ARIES = FAIRYLAW(A, ChassePartie[0], B, ChassePartie[1], seaA);
                                        compt[4-BoogieWoogie(ARIES)]--;
                                        thunderjaw[0] = 1;
                                        coordonnéesOK = true;
                                        continue;
                                    }
                            
                            }   
                            // 2 gardes passés, et si non réveillés alors accès à la suite                            
                            ChassePartie[2]  = A;
                            ChassePartie[3] = B;

                            thunderjaw[0] = 2;

                            coordonnéesOK = true;
                            continue;
                        }                                                 
                        else if (seaA[A][B] == 0) {
                            seaA[A][B] = -1;
                            hmA1[A][B] = -1;
                            hmA2[A][B] = -1;



                            TOURPARA[0]++;
                        coordonnéesOK = true;} 
                        else if(seaA[A][B] == 67) {
                            seaA[A][B] = -1;             // plateau du J1
                            hmA1[A][B] = -1;             // plateau du J1 en cours de découverte
                            hmA2[A][B] = -1;

                ManteauChaud = BROKENWAR(A, B, seaA, bingobook);
                for (vazarin = 0; vazarin < ManteauChaud; vazarin++){
                    HildrynPrime(seaA, hmA1, hmA2, bingobook[vazarin][0], bingobook[vazarin][1], lighthouse, compt, TOURPARA);
                }
              
                TOURPARA[0] ++; }
        
                        else {
                        continue;
                        }
                                            // taillebateau
                    }
                }
            if (thunderjaw[0] == 2) {
              coordonnéesOK = false;

                while (!coordonnéesOK) {

                            int[] gate2a = FAIRYSPHERE(ChassePartie[2],ChassePartie[3], seaA, 0);
                                A = gate2a[0];
                                B = gate2a[1];

                    if (A < 0 || A >= gemini || B < 0 || B >= gemini) continue;

            //ruine    
        if(RHO == 1 || PSI[1] == 1){lebronjames = JikiJikiNoMi(seaB, hmB, hmB2, lighthouse, compt, 0, 0);
            if(lebronjames == 0){return;}
        }
            //foudre
        if(RHO == 4 || PSI[2] == 1){              RaimeNoHaki(seaB, hmB, hmB2, lighthouse, compt, 0, 0);}  
                    
                    if (seaA[A][B] == 1) {
                        seaA[A][B] = -2;
                        hmA1[A][B] = -2;
                        hmA2[A][B] = -2;
                        lighthouse[0]--;


                    if(FAIRYLAW(A, ChassePartie[2], B, ChassePartie[3], seaA) > 0){
                        ARIES = FAIRYLAW(A, ChassePartie[2], B, ChassePartie[3], seaA);
                            compt[4-BoogieWoogie(ARIES)]--;
                            thunderjaw[0] = 1;
                            coordonnéesOK = true;
                            continue; // msk il se fait happer par le démon
                            }
                            
                            // les 2 gardes n'en font plus qu'un, et si on le passe SANS le réveiller on passe en thunderjaw[0] 3.                         


                    ChassePartie[4]  = A;
                    ChassePartie[5] = B;
                    coordonnéesOK = true;
                            thunderjaw[0] = 3;
                            continue;
                    } 
                    else if (seaA[A][B] == 0) {
                            seaA[A][B] = -1;
                            hmA1[A][B] = -1;
                            hmA2[A][B] = -1;
                        TOURPARA[0]++;
                        coordonnéesOK = true;}
                    else if(seaA[A][B] == 67) {
                            seaA[A][B] = -1;             // plateau du J1
                            hmA1[A][B] = -1;             // plateau du J1 en cours de découverte
                            hmA2[A][B] = -1;

                ManteauChaud = BROKENWAR(A, B, seaA, bingobook);
                for (vazarin = 0; vazarin < ManteauChaud; vazarin++){
                    HildrynPrime(seaA, hmA1, hmA2, bingobook[vazarin][0], bingobook[vazarin][1], lighthouse, compt, TOURPARA);
                }
              
                TOURPARA[0] ++; }
                    else {
                        continue;}
                }
            }
            if (thunderjaw[0] == 3) {

                coordonnéesOK = false;
                while (!coordonnéesOK) {
                    
                    

if(LUXUS(ChassePartie[2],ChassePartie[4],ChassePartie[3],ChassePartie[5]) == 0){ //vertical (agir sur A)
                        DiableJambe = (int)(Math.random() * 2) + 1;
                        switch (DiableJambe) {
                            case 1: 
                                while(seaA[A][B] != 1 && seaA[A][B] != 0){
                                    A = Math.min(ChassePartie[2], ChassePartie[4]); A--; B = ChassePartie[3];
                                        if (A < ChassePartie[2]) ChassePartie[2] = A;
                                        else if (A > ChassePartie[4]) ChassePartie[4] = A;
                                    }break;
                                
                            
                            case 2:
                                while(seaA[A][B] != 1 && seaA[A][B] != 0){
                                    A = Math.max(ChassePartie[2], ChassePartie[4]); A++; B = ChassePartie[3];
                                        if (A < ChassePartie[2]) ChassePartie[2] = A;
                                        else if (A > ChassePartie[4]) ChassePartie[4] = A;
                                        
                            }break;
                            }
                        }

else{                                                                           //horizontal (agir sur B)
                        DiableJambe = (int)(Math.random() * 2) + 1;
                        switch (DiableJambe) {
                            case 1:
                                while(seaA[A][B] != 1 && seaA[A][B] != 0){
                                    A = ChassePartie[2]; B = Math.min(ChassePartie[3], ChassePartie[5]); B--;
                                        if (B < ChassePartie[3]) ChassePartie[3] = B;
                                        else if (B > ChassePartie[5]) ChassePartie[5] = B;
                                    }break;


                            case 2: 
                                while(seaA[A][B] != 1 && seaA[A][B] != 0){
                                    A = ChassePartie[2]; B = Math.max(ChassePartie[3], ChassePartie[5]); B++;
                                        if (B < ChassePartie[3]) ChassePartie[3] = B;
                                        else if (B > ChassePartie[5]) ChassePartie[5] = B;
                                                                             
                            }break;
                        }}


                    if (A < 0 || A >= gemini || B < 0 || B >= gemini) continue;
                    
            //ruine    
        if(RHO == 1 || PSI[1] == 1){lebronjames = JikiJikiNoMi(seaB, hmB, hmB2, lighthouse, compt, 0, 0);
            if(lebronjames == 0){return;}
        }
            //foudre
        if(RHO == 4 || PSI[2] == 1){              RaimeNoHaki(seaB, hmB, hmB2, lighthouse, compt, 0, 0);}  

                    if (seaA[A][B] == 1) {

                        seaA[A][B] = -2;
                        hmA1[A][B] = -2;
                        hmA2[A][B] = -2;

                        lighthouse[0]--;

                    if(FAIRYLAW(ChassePartie[2], ChassePartie[4], ChassePartie[3], ChassePartie[5], seaA) > 0){
                        ARIES = FAIRYLAW(A, ChassePartie[2], B, ChassePartie[3], seaA);
                            compt[4-BoogieWoogie(ARIES)]--;
                            thunderjaw[0] = 1;
                            coordonnéesOK = true;
                            break; // msk il se fait happer par le démon
                    } 
                            // ===> on tire jusqu'à réveiller le vieux barbu                       
                    else{continue;}
                            }
                    else if (seaA[A][B] == 0) {
                            seaA[A][B] = -1;
                            hmA1[A][B] = -1;
                            hmA2[A][B] = -1;
                        TOURPARA[0]++;
                        coordonnéesOK = true;
                    }
                    else if(seaA[A][B] == 67) {
                            seaA[A][B] = -1;             // plateau du J1
                            hmA1[A][B] = -1;             // plateau du J1 en cours de découverte
                            hmA2[A][B] = -1;

                ManteauChaud = BROKENWAR(A, B, seaA, bingobook);
                for (vazarin = 0; vazarin < ManteauChaud; vazarin++){
                    HildrynPrime(seaA, hmA1, hmA2, bingobook[vazarin][0], bingobook[vazarin][1], lighthouse, compt, TOURPARA);
                }
              
                TOURPARA[0] ++; }
                    else continue;
                }
            }}
            
            if(DIFFICULTE == 3) {
            if (thunderjaw[0] == 1) {
                while (!coordonnéesOK) {
                    for (alpha = 0; alpha < gemini; alpha++) {
                        for (beta = 0; beta < gemini; beta++) {
                            if (seaA[alpha][beta] == -2) {
                                if ((PepinLeBref(alpha, beta, hmA2) == 1) && (nutcracker(alpha, beta, hmA2)==0)){
                                    ChassePartie[2]  = alpha;
                                    ChassePartie[3] = beta;

                                    thunderjaw[0] = 2;
                                    return;
                                    
                                }

                                if ((ERZA(alpha, beta, hmA2) == 0) && (nutcracker(alpha, beta, hmA2)==0)){
                                    ChassePartie[2]  = alpha;
                                    ChassePartie[3] = beta;

                                    int[] bulgaroctone = BASILELETUEURDEBULGARE(alpha, beta, hmA2, 1);
                                    ChassePartie[4] = bulgaroctone[0];
                                    ChassePartie[5] = bulgaroctone[1];

                                    thunderjaw[0] = 3;
                                    return;

                                }
                }
            }
        }
                    // si y'a un -2 par ruine ou par foudre ou par mine l'ordi va direct chercher autour

                    int[][] haki = heatmapMAKER(hmA2, compt, 0);
                    int[] coordonnees = suggestionTIR(haki);
                    A = coordonnees[0]; B = coordonnees[1];

                    if (A < 0 || A >= gemini || B < 0 || B >= gemini || hmA2[A][B] == -3) {
                        continue;}
             
             
            //ruine    
        if(RHO == 1 || PSI[1] == 1){lebronjames = JikiJikiNoMi(seaB, hmB, hmB2, lighthouse, compt, 0, 0);
            if(lebronjames == 0){return;}
        }
            //foudre
        if(RHO == 4 || PSI[2] == 1){              RaimeNoHaki(seaB, hmB, hmB2, lighthouse, compt, 0, 0);}  
             
                    


                        if (seaA[A][B] == 1) {
                            seaA[A][B] = -2;
                            hmA1[A][B] = -2;
                            hmA2[A][B] = -2;
                            lighthouse[0]--;

                            if(FAIRYGLITTER(A, B, seaA)==1){
                                compt[5]--;
                                thunderjaw[0] = 1;
                                coordonnéesOK = true;
                                THEWORLD(A, B, seaA, hmB2);
                                continue;
                            }

                            else { 
                            //pour vérifier que on passe pas en p2 alors qu'on vient d'achever un bateau (fieffé coquin va)
                            
                            
                            int[] gate1 = FAIRYSPHERE(A, B, seaA, 1);
                                ChassePartie[0] = gate1[0];
                                ChassePartie[1] = gate1[1];

                            if(FAIRYLAW(A, ChassePartie[0], B, ChassePartie[1], seaA) > 0){
                                        ARIES = FAIRYLAW(A, ChassePartie[0], B, ChassePartie[1], seaA);
                                        compt[4-BoogieWoogie(ARIES)]--;
                                        thunderjaw[0] = 1;
                                        coordonnéesOK = true;
                                        continue;
                                    }
                            
                            }   

                            // 2 gardes passés, et si non réveillés alors accès à la suite                            

                            ChassePartie[2]  = A;
                            ChassePartie[3] = B;

                            thunderjaw[0] = 2;

                            coordonnéesOK = true;
                            continue;
                        }
                        else if (seaA[A][B] == 0) {
        

                            seaA[A][B] = -1;
                            hmA1[A][B] = -1;
                            hmA2[A][B] = -1;

                            TOURPARA[0]++;
                            coordonnéesOK = true;}
                        else if(seaA[A][B] == 67) {
                            seaA[A][B] = -1;             // plateau du J1
                            hmA1[A][B] = -1;             // plateau du J1 en cours de découverte
                            hmA2[A][B] = -1;

                ManteauChaud = BROKENWAR(A, B, seaA, bingobook);
                for (vazarin = 0; vazarin < ManteauChaud; vazarin++){
                    HildrynPrime(seaA, hmA1, hmA2, bingobook[vazarin][0], bingobook[vazarin][1], lighthouse, compt, TOURPARA);
                }
              
                TOURPARA[0] ++; }
                        else {
                            coordonnéesOK = false;}
                    
                    }
                }
            if (thunderjaw[0] == 2) {
              coordonnéesOK = false;

                while (!coordonnéesOK) {

                            int[] gate2a = FAIRYSPHERE(ChassePartie[2],ChassePartie[3], seaA, 0);
                                A = gate2a[0];
                                B = gate2a[1];

                    if (A < 0 || A >= gemini || B < 0 || B >= gemini || hmA2[A][B] == -3) continue;
            //ruine    
        if(RHO == 1 || PSI[1] == 1){lebronjames = JikiJikiNoMi(seaB, hmB, hmB2, lighthouse, compt, 0, 0);
            if(lebronjames == 0){return;}
        }
            //foudre
        if(RHO == 4 || PSI[2] == 1){              RaimeNoHaki(seaB, hmB, hmB2, lighthouse, compt, 0, 0);}      





                    if (seaA[A][B] == 1) {
                        seaA[A][B] = -2;
                        hmA1[A][B] = -2;
                        hmA2[A][B] = -2;
                        lighthouse[0]--;


                    if(FAIRYLAW(A, ChassePartie[2], B, ChassePartie[3], seaA) > 0){
                        ARIES = FAIRYLAW(A, ChassePartie[2], B, ChassePartie[3], seaA);
                            compt[4-BoogieWoogie(ARIES)]--;
                            int[] emperor = EMPEROR(ChassePartie[2], ChassePartie[3], seaA);
                            GILDARTS(emperor, hmA2);
                            thunderjaw[0] = 1;
                            coordonnéesOK = true;
                            continue; // msk il se fait happer par le démon
                            }
                            
                            // les 2 gardes n'en font plus qu'un, et si on le passe SANS le réveiller on passe en thunderjaw[0] 3.                         


                    ChassePartie[4]  = A;
                    ChassePartie[5] = B;
                    coordonnéesOK = true;
                            thunderjaw[0] = 3;
                            continue;
                    } 
                    else if (seaA[A][B] == 0) {
    
                            seaA[A][B] = -1;
                            hmA1[A][B] = -1;
                            hmA2[A][B] = -1;

                        TOURPARA[0]++;
                        coordonnéesOK = true;}
                    else if(seaA[A][B] == 67) {
                            seaA[A][B] = -1;             // plateau du J1
                            hmA1[A][B] = -1;             // plateau du J1 en cours de découverte
                            hmA2[A][B] = -1;

                ManteauChaud = BROKENWAR(A, B, seaA, bingobook);
                for (vazarin = 0; vazarin < ManteauChaud; vazarin++){
                    HildrynPrime(seaA, hmA1, hmA2, bingobook[vazarin][0], bingobook[vazarin][1], lighthouse, compt, TOURPARA);
                }
              
                TOURPARA[0] ++; }       
                    else {
                        continue;}
                }
            }
            if (thunderjaw[0] == 3) {

                coordonnéesOK = false;
                while (!coordonnéesOK) {
                    
                    

if(LUXUS(ChassePartie[2],ChassePartie[4],ChassePartie[3],ChassePartie[5]) == 0){ //vertical (agir sur A)
                        DiableJambe = (int)(Math.random() * 2) + 1;
                        switch (DiableJambe) {
                            case 1: 
                                while(seaA[A][B] != 1 && seaA[A][B] != 0){
                                    A = Math.min(ChassePartie[2], ChassePartie[4]); A--; B = ChassePartie[3];
                                        if (A < ChassePartie[2]) ChassePartie[2] = A;
                                        else if (A > ChassePartie[4]) ChassePartie[4] = A;
                                }break;
                                
                            
                            case 2:
                                while(seaA[A][B] != 1 && seaA[A][B] != 0){
                                    A = Math.max(ChassePartie[2], ChassePartie[4]); A++; B = ChassePartie[3];
                                        if (A < ChassePartie[2]) ChassePartie[2] = A;
                                        else if (A > ChassePartie[4]) ChassePartie[4] = A;
                                        }break;
                            
                            }
                        }

else{                                                                           //horizontal (agir sur B)
                        DiableJambe = (int)(Math.random() * 2) + 1;
                        switch (DiableJambe) {
                            case 1:
                                while(seaA[A][B] != 1 && seaA[A][B] != 0){
                                    A = ChassePartie[2]; B = Math.min(ChassePartie[3], ChassePartie[5]); B--;
                                        if (B < ChassePartie[3]) ChassePartie[3] = B;
                                        else if (B > ChassePartie[5]) ChassePartie[5] = B;
                                    }break;


                            case 2: 
                                while(seaA[A][B] != 1 && seaA[A][B] != 0){
                                    A = ChassePartie[2]; B = Math.max(ChassePartie[3], ChassePartie[5]); B++;
                                        if (B < ChassePartie[3]) ChassePartie[3] = B;
                                        else if (B > ChassePartie[5]) ChassePartie[5] = B;
                                        }break;
                        }}


                    if (A < 0 || A >= gemini || B < 0 || B >= gemini || hmA2[A][B] == -3) continue;
            //ruine    
        if(RHO == 1 || PSI[1] == 1){lebronjames = JikiJikiNoMi(seaB, hmB, hmB2, lighthouse, compt, 0, 0);
            if(lebronjames == 0){return;}
        }
            //foudre
        if(RHO == 4 || PSI[2] == 1){              RaimeNoHaki(seaB, hmB, hmB2, lighthouse, compt, 0, 0);}  

        
                    if (seaA[A][B] == 1) {

                        seaA[A][B] = -2;
                        hmA1[A][B] = -2;
                        hmA2[A][B] = -2;

                        lighthouse[0]--;

                    if(FAIRYLAW(ChassePartie[2], ChassePartie[4], ChassePartie[3], ChassePartie[5], seaA) > 0){
                        ARIES = FAIRYLAW(A, ChassePartie[2], B, ChassePartie[3], seaA);
                            compt[4-BoogieWoogie(ARIES)]--;
                            int[] emperor = EMPEROR(ChassePartie[2], ChassePartie[3], seaA);
                            GILDARTS(emperor, hmA2);
                            thunderjaw[0] = 1;
                            coordonnéesOK = true;
                            break; // msk il se fait happer par le démon
                    } 
                            // ===> on tire jusqu'à réveiller le vieux barbu                       
                    else{continue;}
                            }
                    else if (seaA[A][B] == 0) {
    
                            seaA[A][B] = -1;
                            hmA1[A][B] = -1;
                            hmA2[A][B] = -1;


                        TOURPARA[0]++;
                        coordonnéesOK = true;
                    }
                    else if(seaA[A][B] == 67) {
                            seaA[A][B] = -1;             // plateau du J1
                            hmA1[A][B] = -1;             // plateau du J1 en cours de découverte
                            hmA2[A][B] = -1;

                ManteauChaud = BROKENWAR(A, B, seaA, bingobook);
                for (vazarin = 0; vazarin < ManteauChaud; vazarin++){
                    HildrynPrime(seaA, hmA1, hmA2, bingobook[vazarin][0], bingobook[vazarin][1], lighthouse, compt, TOURPARA);
                }
              
                TOURPARA[0] ++; }
                    else continue;



                }
            }}
            
            if(DIFFICULTE == 0) {
                coordonnéesOK = false;
                tourJC(intel, seaB, seaA, hmB, hmB2, hmA1, hmA2, TOURPARA, lighthouse, gemini, compt, 0, coordonnéesOK, RHO, PSI);  
                //A c'est le plateau adverse FORCEMENT
            }
        
}
public static void      MesaPrime       (int[][] seaD, int[][] hmD1, int[][] hmD2, int C, int D, int[] lighthouse, int[] compt, int[] tourPARAd, int VIRGO, int oxomoco, int calamity, int WonderOfU, int shtibidi){

int[][] bingobook = new int[8][2];
int ManteauChaud, vazarin;
int[] SIXSEVEN = {2,2};
    
        if (seaD[C][D] == 1) {
            seaD[C][D] = -2;    // plateau du J2 (joueur D enft)
            hmD1[C][D] = -2;    // plateau du J2 en cours de découverte
            hmD2[C][D] = -2;    // plateau du J2 en cours de découverte
            if(oxomoco==1)System.out.println("Touché !");
            lighthouse[(int)(0.25*VIRGO)]--; //on tape dans les pv de l'équipe adverse          si v = 0 => on tape dans case 2 ////// si v = 4 on tape dans J1

            int[] gate0 = FAIRYSPHERE(C, D, seaD, 1);
            SIXSEVEN[0] = gate0[0];
            SIXSEVEN[1] = gate0[1];


            if(FAIRYGLITTER(C, D, seaD) == 1){
    if(oxomoco==1)System.out.println("TORPILLEUR COULE");
    compt[VIRGO + 1] --;
    MyriadOfTruths(compt, VIRGO, 1);}
            else{
            switch (FAIRYLAW(C, SIXSEVEN[0], D, SIXSEVEN[1], seaD)) {

    case 0 : if(oxomoco==1){System.out.println("gros flop mon frère");} break;
    case 2 :
    if(oxomoco==1){System.out.println("DESTROYER COULE");}
    compt[VIRGO + 2] --;
    break;

    case 3 :
    if(oxomoco==1){System.out.println("CROISEUR COULE");}
    compt[VIRGO + 3] --;
    break;

    case 4 :
    if(oxomoco==1){System.out.println("CUIRASSE COULE");}
    compt[VIRGO] --;
    break;
    case 8 :
    if(oxomoco==1){System.out.println("PORTE MORT ENVOYE PAR LE FOND");}
    compt[(int)(VIRGO*0.25 + 8)] --;
    return;
            }
            if (FAIRYLAW(C, SIXSEVEN[0], D, SIXSEVEN[1], seaD) > 0 ) {
                MyriadOfTruths(compt, VIRGO, 1);
                int[] emperor = EMPEROR(C, D, seaD);
                GILDARTS(emperor, hmD2);
                    
            }}


        } 
        //si tir réussi
        
        else if (seaD[C][D] == 0) {
                 seaD[C][D] = -1;             // plateau du J2
                 hmD1[C][D] = -1;             // plateau du J2 en cours de découverte
                 hmD2[C][D] = -1;
                 if(oxomoco==1 && shtibidi != 5) System.out.println("Ça a fait plouf 👹 tour à l'autre équipe");
                 
if(calamity >= 15){

    switch(WonderOfU){

        case 0  : {                                                         }
        case 1  : { paradoxa270(seaD); paradoxa270(hmD1); paradoxa270(hmD2);}
        case 2  : { paradoxa180(seaD); paradoxa180(hmD1); paradoxa180(hmD2);}
        case 3  : { paradoxa90(seaD);  paradoxa90(hmD1);  paradoxa90(hmD2); }

        case 4  : { paradoxa270(seaD); paradoxa180(hmD1); paradoxa180(hmD2);}
        case 5  : { paradoxa180(seaD); paradoxa270(hmD1); paradoxa270(hmD2);}

        case 6  : { paradoxa90(seaD);  paradoxa180(hmD1); paradoxa180(hmD2);}
        case 7  : { paradoxa180(seaD); paradoxa90(hmD1);  paradoxa90(hmD2); }

        case 8  : { paradoxa270(seaD); paradoxa90(hmD1);  paradoxa90(hmD2); }
        case 9  : { paradoxa90(seaD);  paradoxa270(hmD1); paradoxa270(hmD2);}

        case 10 : {                   paradoxa270(hmD1); paradoxa270(hmD2); }
        case 11 : {                   paradoxa180(hmD1); paradoxa180(hmD2); }
        case 12 : {                   paradoxa90(hmD1);  paradoxa90(hmD2);  }
    }
}

        tourPARAd[0] ++; }
        //tir dans l'eau
        
        else if(seaD[C][D] == 67) {
                seaD[C][D] = -1;             // plateau du J2
                hmD1[C][D] = -1;             // plateau du J2 en cours de découverte
                hmD2[C][D] = -1;

                if(oxomoco== 1)System.out.println("mine touchée msk");

                ManteauChaud = BROKENWAR(C, D, seaD, bingobook);
                for (vazarin = 0; vazarin < ManteauChaud; vazarin++){
                    MesaPrime(seaD, hmD1, hmD2, bingobook[vazarin][0], bingobook[vazarin][1], lighthouse, compt, tourPARAd, VIRGO, oxomoco, -2, WonderOfU, 5);
                }
              
                tourPARAd[0] ++; }
        //grosse mine dtgmlrdp

        else {
            if(oxomoco==1 && shtibidi != 5)System.out.println("Case déjà torpillée choisit mieux chacal");
        }
        //case déja torpillée
}
public static void      HildrynPrime    (int[][] seaA, int[][] hmA1, int[][] hmA2, int A, int B, int[] lighthouse, int[] compt, int[] tourPARAd){
    int ARIES;
                        if (seaA[A][B] == 1) {
                            seaA[A][B] = -2;
                            hmA1[A][B] = -2;
                            hmA2[A][B] = -2;
                            lighthouse[0]--;

                            if(FAIRYGLITTER(A, B, seaA)==1){
                                compt[5]--;
                            }
                            else { 

                            int[] gate1 = FAIRYSPHERE(A, B, seaA, 1);
                            if(FAIRYLAW(A, gate1[0], B, gate1[1], seaA) > 0){
                                        ARIES = FAIRYLAW(A, gate1[0], B, gate1[1], seaA);
                                        compt[4-BoogieWoogie(ARIES)]--;
                                    }
                            
                            }   
                        }                                                 
                        else if (seaA[A][B] == 0) {
                            seaA[A][B] = -1;
                            hmA1[A][B] = -1;
                            hmA2[A][B] = -1;

                            tourPARAd[0]++;}                         
                        else if (seaA[A][B] == 67){

                            seaA[A][B] = -1;
                            hmA1[A][B] = -1;
                            hmA2[A][B] = -1;

                            HildrynPrime(seaA, hmA1, hmA2, A, B, lighthouse, compt, tourPARAd);
                        }
                        else {
                        }
}
public static void      RaimeNoHaki     (int[][] seaB, int[][] hmB, int[][] hmB2, int[] lighthouse, int[] compt, int virgo, int oxomoco){

int[] SIXSEVEN = {2, 3};
int alpha, beta, thunderbird;
int gemini = seaB.length;


            thunderbird = (int)(Math.random()*15);
            if(thunderbird == 0){

            alpha = (int)(Math.random() * gemini);
            beta =  (int)(Math.random() * gemini); 
            
                if      (seaB[alpha][beta] == 1){
                                                    seaB[alpha][beta] = -2;
                                                    hmB [alpha][beta] = -2;
                                                    hmB2[alpha][beta] = -2;
                                                    if(oxomoco == 1){System.out.println("le ciel se déchaine sur nous on a perdu une case");}
                                                                lighthouse[(int)(-0.25*virgo + 1)]--;
                                                                
                                                            //je suis un ordinateur, je suis un ordinateur...
                                                    
                                                    if(FAIRYGLITTER(alpha, beta, seaB) == 1){ 
                                                                        if(oxomoco == 1){System.out.println("on a perdu un torpilleur chef");}
                                                                        compt[(4-virgo) + 1] --;
                                                                    }
                                                    else{
                                                        int[] gate0 = FAIRYSPHERE(alpha, beta, seaB, 1);
                                                            SIXSEVEN[0] = gate0[0];
                                                            SIXSEVEN[1] = gate0[1];

                                                                switch (FAIRYLAW(alpha, SIXSEVEN[0], beta, SIXSEVEN[1], seaB))  {

                                                                    case 0 : if(oxomoco == 1){System.out.println("gros flop mon frère");} break;

                                                                    case 2 :
    if(oxomoco == 1){System.out.println("on a perdu un destroyer sale neuille");}                                                              
    compt[(4 - virgo) + 2]  --;
    break;

                                                                    case 3 :
    if(oxomoco == 1){System.out.println("le croiseur il est parti rejoindre bob l'éponge");}
    compt[(4 - virgo) + 3]  --;
    break;

                                                                    case 4 :
    if(oxomoco == 1){System.out.println("wsh d'où un cuirassé ça peut tomber par ça");}
    compt[(4 - virgo)]      --;
    break;
                                                                }
                                                                if (FAIRYLAW(alpha, SIXSEVEN[0], beta, SIXSEVEN[1], seaB) > 0 ) {
                                                                int[] emperor = EMPEROR(alpha, beta, seaB);
                                                                GILDARTS(emperor, hmB2);
                                                                }
                                                    }
                }
                else if (seaB[alpha][beta] == 0){
                        seaB[alpha][beta] = -1;
                        hmB [alpha][beta] = -1;
                        hmB2[alpha][beta] = -1;
                }
                else                            {

                }  
            }
        }
public static int       JikiJikiNoMi    (int[][] seaC, int[][] hmC1, int[][] hmC2, int[] lighthouse, int[] compt, int VIRGO, int oxomoco){
       
int alpha, beta, ruin, count, occurrence, n;
int[] SIXSEVEN = {2, 2};

int GEMINI = seaC.length;

            ruin = (int)(Math.random()*20);
            if(ruin == 0){
                
                        // Trouver le n aléatoire
                            // A. trouver le nombre d'occurence de 1
                                count = 0;
                                    for (alpha = 0; alpha < GEMINI; alpha++)  {
                                        for (beta = 0; beta < GEMINI; beta++) {
                                            if (seaC[alpha][beta] == 1) {
                    count++;
                }
            }
        }

                            // B. trouver un aléatoire giga grand et mettre modulo nombredapparition
                                n = ((int)(Math.random()*1000000)) % count;

                            // C. chopper la n-ième apparition de maxVal
                                occurrence = 0;
                                    for (alpha = 0; alpha < GEMINI; alpha++) {
                                        for (beta = 0; beta < GEMINI; beta++) {
                                            if (seaC[alpha][beta] == 1) {
                                                if (occurrence == n) {
                                                    seaC[alpha][beta] = -2;
                                                    hmC1[alpha][beta] = -2;
                                                    hmC2[alpha][beta] = -2;
                                                    if(oxomoco == 1){System.out.println("le materiel usé fait des siennes, l'obus a explosé dans le canon vous perdez une case");}
                                                                lighthouse[(int)(-0.25*VIRGO + 1)]--;
                                                                

                                                            
                                                    if(FAIRYGLITTER(alpha, beta, seaC) == 1){
                                                                        if(oxomoco == 1){System.out.println("on a perdu un torpilleur chef");}
                                                                        compt[(4-VIRGO) + 1] --;
                                                                        MyriadOfTruths(compt, (4 - VIRGO), 1);}
                                                    else{


                                                        int[] gate0 = FAIRYSPHERE(alpha, beta, seaC, 1);
                                                            SIXSEVEN[0] = gate0[0];
                                                            SIXSEVEN[1] = gate0[1];

                                                                switch (FAIRYLAW(alpha, SIXSEVEN[0], beta, SIXSEVEN[1], seaC)) {

                                                                    case 0 : if(oxomoco == 1){System.out.println("gros flop mon frère");} break;
                                                                    case 2 :
    if(oxomoco == 1){System.out.println("on a perdu un destroyer sale neuille");}
    compt[(4 - VIRGO) + 2] --;
    break;

                                                                    case 3 :
    if(oxomoco == 1){System.out.println("le croiseur il est parti rejoindre bob l'éponge");}
    compt[(4 - VIRGO) + 3] --;
    break;

                                                                    case 4 :
    if(oxomoco == 1){System.out.println("wsh d'où un cuirassé ça peut tomber par ça");}
    compt[(4 - VIRGO)] --;
    break;
            }
                                                                if (FAIRYLAW(alpha, SIXSEVEN[0], beta, SIXSEVEN[1], seaC) > 0 ) {
                                                                MyriadOfTruths(compt, (4 - VIRGO), 1);
                                                                int[] emperor = EMPEROR(alpha, beta, seaC);
                                                                GILDARTS(emperor, hmC2);
                                                                }
                                                    }
                                                }

                                                occurrence++;
                                            }
                                        }
                                    }
            }

            return ruin;
}
public static void      STAR            (int[][] gomugomu){

    int alpha, beta;
    int gamma = gomugomu.length;
    int deadbolt;
    int ARSENE = (int)(Math.random()*3 + 2);

    alpha = (int)(Math.random()*gamma);
    beta = (int)(Math.random()*gamma);

    for(deadbolt = 0; deadbolt < ARSENE + 1; deadbolt++){
        while (gomugomu[alpha][beta] != 0) {
            alpha = (int) (Math.random()*gamma);
            beta = (int)  (Math.random()*gamma);
        }

        gomugomu[alpha][beta] = 67;
    
    }

}
public static void      BrammaKuva      (int[][] seaD, int[][] hmD1, int[][] hmD2, int C, int D, int[] lighthouse, int[] compt, int[] tourPARAd, int VIRGO){

int ManteauChaud, vazarin;
int[][] bingobook = new int[8][2];

                seaD[C][D] = -1;             // plateau du J2
                hmD1[C][D] = -1;             // plateau du J2 en cours de découverte
                hmD2[C][D] = -1;

                ManteauChaud = BROKENWAR(C, D, seaD, bingobook);
                for (vazarin = 0; vazarin < ManteauChaud; vazarin++){
                    MesaPrime(seaD, hmD1, hmD2, bingobook[vazarin][0], bingobook[vazarin][1], lighthouse, compt, tourPARAd, VIRGO, 0, 0, 0, 0);
                }
              
                tourPARAd[0] ++;

}

public static void      paradoxa90      (int[][] gomugomu) { 
    
    int gemini = gomugomu.length;
    int para;

for (int i = 0; i < gemini; i++) { 
    for (int j = i + 1; j < gemini; j++) { 
        para = gomugomu[i][j];
        gomugomu[i][j] = gomugomu[j][i];
        gomugomu[j][i] = para;
    }
}

for (int i = 0; i < gemini; i++){
    for (int j = 0; j < gemini / 2; j++) {
        para = gomugomu[i][j];
        gomugomu[i][j] = gomugomu[i][gemini - 1 - j];
        gomugomu[i][gemini - 1 - j] = para;
    }
}
}
public static void      paradoxa180     (int[][] gomugomu){
    paradoxa90(gomugomu);
    paradoxa90(gomugomu);
}
public static void      paradoxa270     (int[][] gomugomu){
    paradoxa90(gomugomu);
    paradoxa90(gomugomu);
    paradoxa90(gomugomu);
}

public static int       BanditTrick     (Scanner intel, int DELTA) {

    int i, j;
    int tiwaz = 0;
    int ukko = -2;
    int ying = 0;
    int yang = 0;

    int[] essai = new int[4];
    int[] frequencecachee = new int[4];

    // tableau essai            used
    // tableau frequencecachee  used

    if (DELTA == 0){
        System.out.println("Pour trouver les coordonnées du mastodonte il faut d'abord réussir à trouver la fréquence sur laquelle ils discutent :");
                System.out.println("Pour ça on a développé un logiciel de traque c'est comme un mastermind, c'est tipar !");
    }

    if (DELTA == 1){
        System.out.println("ptit mastermind tu connais");
         }

         
    // Génération de la fréquence cachée
    for (i = 0; i < 4; i++) {
        frequencecachee[i] = (int)(Math.random()*10);
    }

    while (tiwaz <= 13) {

        ying = 0;
        yang = 0;

        boolean[] essaiUsed = new boolean[4];
        boolean[] frequencecacheeUsed = new boolean[4];

        // remplir essai
        for (i = 0; i < 4; i++) {

            System.out.println("devine un chiffre (0 à 9) : ");

                if (intel.hasNextDouble()) {
                    double value = intel.nextDouble();

                        // si c'est un entier déguisé
                        if (value == (int) value) {
                        // entier

                                ukko = (int)value;
                                if(ukko == 67) return 1;

                                if (ukko > 9 || ukko < 0) {
                            System.out.println("chef fait un effort");
                            i--; continue;
                        }

                                essai[i] = ukko;
                                continue;
                            }

                        // vrai double
                    codec(intel, null, null, 6, value, 2);
                    System.out.println("devine un chiffre (0 à 9) : "); i--;
                    continue;
                }


                else {
                    // ni double ni int ça décampe
                    intel.next();
                    System.out.println("chef fait un effort");
                    i--;
                    continue;
                }

                
        

        }

        // on voit les sages (bien placés)
        for (i = 0; i < 4; i++) {
            if (essai[i] == frequencecachee[i]) {
                ying++;
                essaiUsed[i] = true;
                frequencecacheeUsed[i] = true;
            }
        }

        // on voit ceux qui sont pas sages (mal placés)
        for (i = 0; i < 4; i++) {
            if (essaiUsed[i]) continue;

            for (j = 0; j < 4; j++) {
                if (!frequencecacheeUsed[j] && (essai[i] == frequencecachee[j])) {
                    yang++;
                    frequencecacheeUsed[j] = true;
                    break;
                }
            }
        }

        System.out.println("Bien placés : " + ying + ", Mal placés : " + yang);

        if (ying == 4) {
            System.out.println("on a trouvé la fréquence on pourra le localiser facilement, le plus dur reste à faire");
            return 1;
        }

        tiwaz++;
    }

    System.out.println("on a échoué, impossible d'aller plus loin");
    return 0;
}
public static int[]     codec           (Scanner intel, int[][] hmC2, int[]compt, int RHO, double frequence, int VIRGO){

    boolean BrandNewDays = true;
    int Jaldabaoth;
    int[] ADC = {0,0};

/*

    Jaldabaoth = (int)(Math.random()*3 + 1);
    switch (Jaldabaoth){
        case 1 :
    }

*/



tselinoyarsk:
while(BrandNewDays){

    if(frequence == 000.01){
        System.out.println( "   Les fréquences disponibles sont :"  );
        System.out.println( "       000.01 : Annuaire"              );
        System.out.println( "       142.25 : Li Mao"                );
        System.out.println( "       144.48 : Sam Fisherman"         );
        System.out.println( "       145.20 : Gofor D. Milk"         );
        System.out.println( "       148.94 : Second Maitre Radahn"  );

            System.out.println(". . .");
            frequence = intel.nextDouble();
            break tselinoyarsk;

    }
    if(frequence == 142.25){
        System.out.println("\n\n\nLi Mao :");
        
        
        Jaldabaoth = (int)(Math.random()*2 + 1);
            switch (Jaldabaoth){
            case 1 : 
                System.out.println("Agent, voulez vous femer le codec ? Sachez, pour vos combats, qu'il est sage de battre en retraite quand nécessaire");
                System.out.println("100 - Non"                        );
                System.out.println("200 - Oui"                        );
                    ADC[0] = intel.nextInt();

                        if(ADC[0] == 200){return ADC;}
                        if(ADC[0] == 100){
                            System.out.println("Soit, bonne chance agent. Sun Tzu disait dans l'Art de la Guerre que le soldat expérimenté n'avance seulement quand il est sûr de sa direction. Ceci renvoie bien à l'idée que, surtout dans ce terrain qu'est la guerre, il ne faut faire de progressions que quand on ne peut pas être distrait par n'importe quel paramètre, sinon on se perd.");
                            System.out.println(". . .");
                            frequence = intel.nextDouble();
                            break tselinoyarsk;
                            } break;
            case 2 : 
                System.out.println("Souhaitez vous retournez à votre situation ?");
                System.out.println("100 - Non"                        );
                System.out.println("200 - Oui"                        );
                    ADC[0] = intel.nextInt();

                        if(ADC[0] == 200){return ADC;}
                        if(ADC[0] == 100){
                            System.out.println("Qu'il en soit ainsi agent. Pendant que vuos combattez, je regarde un dessin animé assez agé avec des héros qui portent des armures inspirées directement des constellations du ciel, j'aime beaucoup cette esthétique et les valeurs qui y sont transmises. J'espère que vous pourrez le regarder :3");
                            System.out.println(". . .");
                            frequence = intel.nextDouble();
                            break tselinoyarsk;
                            } break;


    
    }
    }
    
    if(VIRGO !=2){
    if(frequence == 144.48){
        System.out.println("\n\n\nSam Fisherman :");
        
        Jaldabaoth = (int)(Math.random()*2 + 1);
            switch (Jaldabaoth){
            case 1 :
                System.out.println("Recrue, tu veux qu'on te suggère un case ?");
                System.out.println("100 - Non"                        );
                System.out.println("500 - Oui"                        );
                    ADC[0] = intel.nextInt();

                        if(ADC[0] == 500){
                            
                            
                            int[][] haki = heatmapMAKER(hmC2, compt, VIRGO);
                            ADC = suggestionTIR(haki);
                            
                            System.out.println("on te recommande cette case : " + ADC[0] + ADC[1]);
                            return ADC;
                        }


                        
                        if(ADC[0] == 100){
                            System.out.println("Alors comme ça ça veut jouer beau jeu ? Et bien fonce gamin, montre leur ce que c'est qu'un homme un vrai !");
                            System.out.println(". . .");
                            frequence = intel.nextDouble();
                            break tselinoyarsk;
                            } break;

            case 2 :
                System.out.println("Bonhomme, tu veux un coup de pouce ?");
                System.out.println("100 - Non"                        );
                System.out.println("500 - Oui"                        );
                    ADC[0] = intel.nextInt();

                        if(ADC[0] == 500){
                            
                            
                            int[][] haki = heatmapMAKER(hmC2, compt, VIRGO);
                            ADC = suggestionTIR(haki);
                            
                            System.out.println("cette tuile là elle a l'air sympathique : " + ADC[0] + ADC[1]);
                            return ADC;
                        
                        } 
                        if(ADC[0] == 100){
                            System.out.println("Et c'est qu'il en est fier en plus, mais c'est bien tu peux l'être.");

                            System.out.println(". . .");
                            frequence = intel.nextInt();
                            break tselinoyarsk;
                            } break;

                    



                    }






}
    }

    if(frequence == 145.20){
        System.out.println("\n\n\n Gofor D. Milk :");
        
        switch (RHO){
            case 0 : 
            Jaldabaoth = (int)(Math.random()*3 + 1);
                switch (Jaldabaoth){
                    case 1 :
                        System.out.println("Les souvenirs me submergent, il s'est passé tant de choses dans cette base d'entrainement : je me souviens de la fois où un novice avait tiré dans la réserve de munition, l'explosion a été tellement forte qu'elle a été entendue jusqu'au Texas."); break;
                
                    case 2 :
                        System.out.println("Vous voir vous entrainer ici me fait penser à la fois où le gouvernement a remarqué et a saisi une taupe qui vendait des informations à l'ennemi, il y avait envoyé des assas- oula j'en ai peut etre trop dit vous n'avez rien entendu n'est ce pas ??"); break;
                
                    case 3 :
                        System.out.println("Tenez, vous voyez les cabanes de pêcheurs sur le rivage de la baie ? Il s'agit d'un ancien village que le gouvernement a délocalisé à des fins d' \" d'intérêt public\", si vous voulez mon avis il doit s'agir plus de ne pas avouer qu'ils s'étaient trompés sur la localisation de la base."); break;
                
                
        }break;

            case 1 : 
                Jaldabaoth = (int)(Math.random()*3 + 1);
                    switch (Jaldabaoth){
                        case 1 :
                            System.out.println("Olala j'en croit pas mes yeux, vous avez dans votre flotte de véritables légendes de la marine américaine ! Je perdrai mon temps à tous vous les citer, mais outre le fait qu'ils soient tous splendides, ils ont tous un palmarès qui relève du mythe..."); break;
                
                        case 2 :
                            System.out.println("LA DANS VOTRE FLOTTE REGARDEZ, il y a le USS TEXAS !! Ce bateau était l'une des clés de voûte de la réussite du débarquement en normandie, en juin 1944. Son capitaine a très ingénieusement utilisé les ballast afin de pouvoir tirer plus loin dans la campagne normande, et donc de couvrir les soldats débarquant."); break;
                
                        case 3 :
                            System.out.println("Outre la mythicité de votre flotte, votre opération vous a mené sur les traces de la libération du Pacifique par notre pays pendant la 2e partie de la 2nde Guerre Mondiale, je ne sais pas si vous vous rendez compte de l'immense écho historique qui est en train de se produire."); break;
                
            
        }break;
            case 2 : 
                Jaldabaoth = (int)(Math.random()*3 + 1);
                    switch (Jaldabaoth){
                        case 1 :
                            System.out.println("Agent, vous vous situez à coté de l'île de Shadow Moses, un de nos ancien complexe militaire secret. Dedans y était conçu un prototype de véhicule blindé pouvant lancer des têtes nuclaires et marchant sur 2 jambes, ce qui lui aurait permit une mobilité infinie. Toutefois il a été récemment pris d'assaut par un groupe de rebelle, d'où votre présence ici."); break;
                
                        case 2 :
                            System.out.println("Vous savez, j'ai été ami pendant ma foi pas mal de temps avec celui qui gérait le projet, il s'appelait Sokolov. Il a trahi sa terre, l'URSS pour venir travailler chez nous il y a déja 40 ans, lorse que je n'était même pas encore né. Parmi toute les péripéties qu'il a connu, il a notamment rencontré un agent secret qui portait le nom de code de \"Naked Snaked\". Assez fou comme histoire non ?"); break;
                
                        case 3 :
                            System.out.println("Le brouillard présent ici est l'une de nos inventions afin de couvrir les activités du complexe secret. Cependant, les rebelles ont complètement détraqué la machine à brouillard, le rendant permanent pour le moment."); break;
                

        }break;
                    
            case 3 : 
                Jaldabaoth = (int)(Math.random()*3 + 1);
                    switch (Jaldabaoth){
                        case 1 :
                            System.out.println("Vous voilà donc dans la jungle tadjik de Tselinoyarsk. Je sais que ça doit vous surprendre de voir une jungle ici, mais gardez à l'esprit que il s'agit d'un ancien laboratoire soviétique, ils ont pu changer le climat à leur guise, notamment que cette région du monde est naturellement humide et chaude."); break;
                
                        case 2 :
                            System.out.println("Ici s'est joué le destin du monde : vous vous souvenez du projet de véhicule nucléaire bipède dont je vous ai parlé sur la dernière mission ? Et bien les soviétiques ont eu une idée similaire pendant la guerre froide, faire un tank sur vis avec un moteur à réaction sur l'arrière. C'est alors que le même agent qu'a rencontré mon ami Solokov entre en scène et détruit cette machine pour de bon.x"); break;
                
                        case 3 :
                            System.out.println("Faites attention à la faune et à la flore ici, il y a un grand nombre d'espèces de synthèse créées en laboratoire, telle que une fleur qui est létale par le simple toucher, ou bien des gavials qui nagent librement."); break;
                

        }break;







    
    
    
    
    
            case 4 : 
                Jaldabaoth = (int)(Math.random()*2 + 1);
                    switch (Jaldabaoth){
                        case 1 :
                            System.out.println("Les locaux appellent cette mer la bouche du diable, vous pouvez comprenez pourquoi ils ne l'empruntent qu'en dernier recours absolu. On pense que ce climat est dû à la rencontre de très forts courants marins et aériens, qui se retrouvent amplifiés par la topographie, mais ce n'est qu'une théorie comme on arrive pas à mener des recherches convenables sur ce climat à cause de celui ci."); break;
                
                        case 2 :
                            System.out.println("Agent, vous voyez la foudre qui s'abat ici ? Avec notre équipe, on l'a estimée à plus de 500 000 V, de quoi rivaliser avec Ener. Alors si vous voulez pas finir en poulet grillé, vous avez intérêt à être efficace."); break;
                

        }break;
    
            case 5 : 
                Jaldabaoth = (int)(Math.random()*3 + 1);
                    switch (Jaldabaoth){
                        case 1 :
                            System.out.println("La roche de cette région est très riche en fer, c'est ce qui donne cette aspect sanglant à l'eau. Je sais que cela n'est pas très gai mais vous devez réussir à passer outre, pensez à la mission."); break;
                            
                        case 2 :
                            System.out.println("Et bien ça pour une surprise ! Les mines que nos ennemis ont posé ici sont bourré d'explosifs lourds mais sont alourdies par un brouilleur très puissant. Je ne sais pas quelle était l'intention derrière cette initiative mais en tant qu'ingénieur je trouve ça très peu commode."); break;
                
                        case 3 :
                            System.out.println("*vous entendez un grésillement léger ainsi que quelques bribes de paroles :* Il . . . . . . tacle habile, il avance . . . . . . et c'est un penalty . . . . . . . la balle. *il doit être occupé*"); break;
                

        }break;
            case 6 : 
                Jaldabaoth = (int)(Math.random()*2 + 1);
                    switch (Jaldabaoth){
                        case 1 :
                            System.out.println("Agent, si vous réussissez à battre ce mastodonte par vous même, vous allez rentrer dans les livres d'histoire ! On parle là d'un colosse de 300m, armé d'innombrables batteries de 9mm, de .50, et même de 38cm."); break;
                
                        case 2 :
                            System.out.println("Vous êtes face à un réel chef-d'oeuvre d'ingénierie militaire, c'est un miracle qu'un behemoth aussi gros puisse flotter et être fonctionnel, il a un équipage de l'ordre de la d'hommes."); break;
                
        }break;

            case 7 : 
                Jaldabaoth = (int)(Math.random()*3 + 1);
                    switch (Jaldabaoth){
                        case 1 :
                            System.out.println("Vous voila donc pour votre dernière mission, l'ennemi décide d'utiliser toute les réserves qui lui reste, vous devrez faire face à des mines, du matériel légendaire ainsi qu'une météo tartarienne."); break;
                
                        case 2 :
                            System.out.println("Même si nous avons affaire à un ennemi profondément inhumain, il faut bien reconnaitre qu'il a du goût : il vous a mené spécifiquement ici afin d'accomplir son baroud d'honneur, c'est ici, sur ces eaux, que nombre d'explorateurs sont passés, y compris un jeune coiffé d'un chapeau de paille . . ."); break;
                
        }break;











            case 8 :
                System.out.println(". . ."); break;
            }
            System.out.println(". . .");
            frequence = intel.nextDouble();
            continue tselinoyarsk;

        }
    if(frequence == 148.94){
                System.out.println("\n\n\nGénéral Radahn :");
        
        switch (RHO){
            case 0 : 
                            System.out.println("Vous avez intérêt à vous débrouiller tout seul pour cette mission ! Si vous avez le malheur d'échouer comptez pas sur moi pour vous repêcher."); break;

        

            case 1 : 
                Jaldabaoth = (int)(Math.random()*3 + 1);
                    switch (Jaldabaoth){
                        case 1 :
                            System.out.println("Les huiles du QG vous ont donné ces ruines pour combattre avec... Bon dieu je sais pas ce que vous avez fait pour mériter ça mais vous avez du y aller non ?"); break;
                
                        case 2 :
                            System.out.println("Soyez pas destabilisé par le détraquage, de mon temps on faisait sans radars juste avec une feuille, y'a pas de raison pour que vous puissiez pas en faire autant."); break;
                
                        case 3 :
                            System.out.println("Essayez d'être le plus efficace possible dans les tirs, les obus ont terriblement mal vieilli et menacent d'exploser d'une part DANS le canon et d'autre part LE canon."); break;
                
            
        }break;
            case 2 : 
                System.out.println("Mais quelle purée de pois non d'un petit bonhomme ! C'est un brouillard à couper au couteau . . .  Faites comme je vous ai dit plutot avec une feuille et un crayon et ça devrait aller sans trop de soucis."); break;
                    
            case 3 : 
                Jaldabaoth = (int)(Math.random()*2 + 1);
                    switch (Jaldabaoth){
                        case 1 :
                            System.out.println("Ils sont sacrément forts ces soviets mine de rien, ils ont réussi à flinguer et à écraser complètement tout un écosystème. Faites bien gaffe ici vous êtes en effectifs lourdement réduits, la jungle ne pardonne pas."); break;
                
                        case 2 :
                            System.out.println("Gardez à l'esprit que l'ennemi aussi est contraint aux mêmes limites materielles que vous, vous avez largement vos chances."); break;
                

        }break;







    
    
    
    
    
            case 4 : 
                Jaldabaoth = (int)(Math.random()*2 + 1);
                    switch (Jaldabaoth){
                        case 1 :
                            System.out.println("Mon vieux, qu'est ce que vous faites ici déja, c'est une zone à éviter absolument. La tempête bouge complètement nos positions ainsi que celles de l'ennemi, on est littéralement à l'Ouest, même moi j'ai du mal."); break;
                
                        case 2 :
                            System.out.println("Ce maudit vent peut peut être nous être utile, essayez d'anticiper u*n éventuel écart afin de pouvoir faire mouche quoi qu'il advienne."); break;
                

        }break;
    
            case 5 : 
                Jaldabaoth = (int)(Math.random()*3 + 1);
                    switch (Jaldabaoth){
                        case 1 :
                            System.out.println("Même la mer en a marre qu'on la souille, elle saigne . . . Faites vites, vous voulez ? "); break;
                            
                        case 2 :
                            System.out.println("L'ingénieur derrière ces mines a du acheter son diplôme sur snap, elles possèdent une grosse défaillance : l'ennemi ne sait pas où elles peuvent être ni combien elles sont, contrairement à nous, essayez de les utiliser à notre avantage."); break;
                
                        case 3 :
                            System.out.println("*vous entendez un hurlement lointain à travers la radio* GOOOOOOOTTTTTTTTTOOOOOOOOOOOO ARRETEZ DONT DE FLEMMARDER ET METTEZ VOUS AU TRAVAIL, ET QUE CA SAUTE ! SINON JE VAIS T'EMMENER FAIRE UNE ETUDE SUR LE GOUT DE L'EAU DE MER"); break;
                

        }break;
            case 6 : 
                Jaldabaoth = (int)(Math.random()*2 + 1);
                    switch (Jaldabaoth){
                        case 1 :
                            System.out.println("Ola, on est tombé sur un sacré gros morceau : exploitez le fait qu'il soit aussi large que la muraille de Chine et quadrillez intelligemment le plateau."); break;
                
                        case 2 :
                            System.out.println("C'est quand il veut pour toucher le fond ce gros loustic, sa taille est sa faiblesse."); break;
                
        }break;

            case 7 : 
                Jaldabaoth = (int)(Math.random()*3 + 1);
                    switch (Jaldabaoth){
                        case 1 :
                            System.out.println("Allez champion, réutilise ce que je t'ai dit depuis le début on les connait ces paramètres, tu peux le faire tu représentes l'espoir que j'attendais depuis tellement longtemps dans cette vieille marine !");
                
                        case 2 :
                            System.out.println("* vous entendez un battement de coeur, qui s'accompagne soudainement d'un tambour, puis d'un rythme effréné aux percussions, un frisson vous parcourt : quelque chose vous dit qu'il s'agit des Tambours de la Libération . . . *"); break;
                
        }break;

            case 8 : 
                System.out.println(". . ."); break;
    }
            System.out.println(". . .");
            frequence = intel.nextDouble();
            break tselinoyarsk;

        }
    else                   {
        System.out.println(". . .");
         break;}

        
        
}

return ADC;

}





public static boolean   placementPossiblepourplacerIA   (int[][] sea, int alpha, int beta, int ORI, int taille) {
    // Déclaration des variables
    int gamma = sea.length;
    int kappa, iota, mu;
    int r, c, rr, cc;
    boolean placementOK = true;

    // Vérifie dépassement
    if (ORI == 0 && beta + taille > gamma) placementOK = false; // horizontal
    if (ORI == 1 && alpha + taille > gamma) placementOK = false; // vertical

    // Vérifie chaque case du bateau
    for (kappa = 0; kappa < taille && placementOK; kappa++) {
        r = alpha;
        c = beta;
        if (ORI == 1) r = alpha + kappa;
        if (ORI == 0) c = beta + kappa;

        // Case hors sea
        if (r < 0 || r >= gamma || c < 0 || c >= gamma) {
            placementOK = false;
        } 
        else     
            {
            // Case déjà occupée ou torpillée
            if (sea[r][c] == 1 || sea[r][c] == -2 || sea[r][c] == -3 || sea[r][c] == -1) {
                placementOK = false;
            }
            // Vérifie proximité (cases autour)
            for (iota = -1; iota <= 1; iota++) {
                for (mu = -1; mu <= 1; mu++) {
                    rr = r + iota;
                    cc = c + mu;
                    if (rr >= 0 && rr < gamma && cc >= 0 && cc < gamma) {
                        if (sea[rr][cc] == 1 || sea[r][c] == -2 || sea[r][c] == -3) {
                            placementOK = false;
                        }
                    }
                }
            }
        }
    }

    return placementOK;
}
public static int[][]   placerBateauxIA                 (ModeleBateau[] modeles, int[][] gomugomu1, int[][] gomugomu2, int oxomoco)  {
        int n, r, c, k;
        int A = 0;
        int B = 0;
        int ori = 0;
        int gamma = gomugomu1.length;



        
for (ModeleBateau modele : modeles) {
    for (n = 0; n < modele.getQuantite(); n++) {

        boolean placementOK = false;

        while (!placementOK) {
            A = (int)(Math.random()*gamma);
            B = (int)(Math.random()*gamma);

            ori = (int)(Math.random()*2);

            if(placementPossiblepourplacerIA(gomugomu1, A, B, ori, modele.getTaille())){
                placementOK = true;}


        // Si tout est OK, => sort de la boucle while

        }
        if (placementOK == true) {
                for (k = 0; k < modele.getTaille(); k++) {
                    r = A;
                    c = B;
                    if (ori == 1) r = A + k;
                    if (ori == 0) c = B + k;
                    gomugomu1[r][c] = 1;
                    gomugomu2[r][c] += 1;
                
            }
    }
}
}

if(oxomoco == 1){
System.out.println("\n Tous les bateaux sont placés ! La partie peut commencer !");
}
return(gomugomu1);
}

public static int[][]   placerBateauxJOUEUR             (Scanner intel,ModeleBateau[] modeles, int[][] gomugomu, int bip, int RHO) {
        int a, b, A, B, i, j, n, r, c, cc, rr, k, L;
        int ori = 3;

        
        System.out.println("===: PLACEMENT DES BATEAUX ékip n°" + bip + ": ===");
iDroid(gomugomu);
for (ModeleBateau modele : modeles) {
    for (n = 0; n < modele.getQuantite(); n++) {

        boolean placementOK = false;

        while (!placementOK) {
            System.out.println("\n: placez " + modele.getNom() + " n°" + (n + 1));
            System.out.print("Ligne de départ : ");
            
            
            
                if (intel.hasNextDouble()) {
                double value = intel.nextDouble();

                        // si c'est un entier déguisé
                        if (value == (int) value) {
                    
                            // entier

                                a = (int)value;
                                A = a - 1;

                        }
            
                        else{
                        // vrai double
                    codec(intel, null, null, RHO, value, 2);
                    System.out.print("Ligne de départ : ");
                    continue;
                        }
                }
                else {
                    // ni double ni int ça décampe
                    intel.next();
                    System.out.println("chef fait un effort");
                    continue;
                }

            
            
            
            
                System.out.print("Colonne de départ : ");
                if (intel.hasNextDouble()) {
                double value = intel.nextDouble();

                        // si c'est un entier déguisé
                        if (value == (int) value) {
                    
                            // entier

                                b = (int)value;
                                B = b - 1;
                        }
            
                        else{
                        // vrai double
                    codec(intel, null, null, RHO, value, 2);
                    System.out.print("Ligne de départ : ");
                    continue;
                        }
                }
                else {
                    // ni double ni int ça décampe
                    intel.next();
                    System.out.println("chef fait un effort");
                    continue;
                }

            
            
            while (ori != 0 && ori != 1){
            System.out.print("Orientation ? (0 = horizontal, 1 = vertical) : ");

            if (intel.hasNextDouble()) {
                double value = intel.nextDouble();

                        // si c'est un entier déguisé
                        if (value == (int) value) {
                    
                            // entier

                                a = (int)value;
                                A = a - 1;

                                if(ori != 1 || ori != 0){
                                    System.out.println("nan mais on a demandé soit 1 soit 0 pas un truc perdu");
                                    continue;
                                }
                                

                        }
            
                        else{
                        // vrai double
                    codec(intel, null, null, RHO, value, 2);
                    System.out.print("orientation stp");
                    continue;
                        }
                }
            else {
                    // ni double ni int ça décampe
                    intel.next();
                    System.out.println("chef fait un effort");
                    continue;
                }

            ori = intel.nextInt();
            }

            L = gomugomu.length;
            boolean dépassementOK =         true;
            boolean dépassementOrigineOK =  true;
            boolean chevauchementOK =       true;
            boolean proximitéOK =           true;

            // Vérifie dépassement
            if (ori == 0 && B + modele.getTaille() >    L) dépassementOK = false;
            if (ori == 1 && A + modele.getTaille() >    L) dépassementOK = false;
            //check dépassement aux coordonnées initiales
            if(A < 0 || B < 0 || A >= L || B >=         L) dépassementOrigineOK = false;
            // Vérifie chaque case du bateau
            for ( k = 0; k < modele.getTaille(); k++) {
                r = A;
                c = B;
                if (ori == 1) r = A + k;
                if (ori == 0) c = B + k;

                if (r >= 0 && r < L && c >= 0 && c < L && dépassementOrigineOK) {
                    if (gomugomu[r][c] == 1) chevauchementOK = false;

                    // Vérifie proximité
                    for (i = -1; i <= 1; i++) {
                        for (j = -1; j <= 1; j++) {
                            rr = r + i;
                            cc = c + j;
                            if (rr >= 0 && rr < L && cc >= 0 && cc < L) {
                                if (gomugomu[rr][cc] == 1) proximitéOK = false;
                            }
                        }
                    }
                }
            }

            // Affiche les messages d'erreur
            if (!dépassementOK || !dépassementOrigineOK) 
            System.out.println("le bateau dépasse du sea ou le point de départ est incorrect.");
            if (!chevauchementOK) 
            System.out.println("il y a déjà un bateau à cet endroit.");
            if (!proximitéOK) 
            System.out.println("le bateau est trop proche d’un autre (ils ne doivent pas se toucher).");
        
            // Si tout est OK, place le bateau
            if (dépassementOK && chevauchementOK && proximitéOK && dépassementOrigineOK) {
                placementOK = true;
                for (k = 0; k < modele.getTaille(); k++) {
                    r = A;
                    c = B;
                    if (ori == 1) r = A + k;
                    if (ori == 0) c = B + k;
                    gomugomu[r][c] = 1;
                }
                System.out.println("✅ Bateau placé !");
                iDroid(gomugomu);
            }
        }
    }
}

return(gomugomu);
}

public static void      tourJC   (Scanner intel, int[][] seaC, int[][] seaD, int[][] hmC1, int[][] hmC2, int[][] hmD1,int[][] hmD2,  int[] tourPARAd, int[] lighthouse, int GEMINI,int[] compt,int VIRGO,boolean coordonnéesOKd, int RHO, int[] PSI)
{


int c = 1; int d = 1; int C = 1; int D = 1;
int demise = 2;
int calamity = -2;
int WonderOfU = 5;
boolean belenus = false;
boolean mot = false;
int lebronjames;
int behemoth;
int frostclaw;
boolean Cinxia = true;










zanzibar:
    while (!coordonnéesOKd) {


    //jeu sous Ghosts of Void
        if(RHO == 1 || PSI[0] == 2){
            
            if(!belenus){
            demise = (int)(Math.random()*20);
            belenus = true;}

            if(demise <= 5){System.out.println("les radars sont H.S., il faudra faire sans");}
            
            else{ 
    
if(!mot){
    calamity = (int)(Math.random()*20);

    if(calamity >= 15){

        WonderOfU = (int)(Math.random()*12) + 1; // 12 combinaisons

        switch(WonderOfU){

            case 1 :  { paradoxa90(seaC);  paradoxa90(hmC1);  paradoxa90(hmC2);  }
            case 2 :  { paradoxa180(seaC); paradoxa180(hmC1); paradoxa180(hmC2); }
            case 3 :  { paradoxa270(seaC); paradoxa270(hmC1); paradoxa270(hmC2); }

            case 4 :  { paradoxa90(seaC);  paradoxa180(hmC1); paradoxa180(hmC2); }
            case 5 :  { paradoxa180(seaC); paradoxa90(hmC1);  paradoxa90(hmC2);  }

            case 6 :  { paradoxa270(seaC); paradoxa180(hmC1); paradoxa180(hmC2); }
            case 7 :  { paradoxa180(seaC); paradoxa270(hmC1); paradoxa270(hmC2); }

            case 8 :  { paradoxa90(seaC);  paradoxa270(hmC1); paradoxa270(hmC2); }
            case 9 :  { paradoxa270(seaC); paradoxa90(hmC1);  paradoxa90(hmC2);  }

            case 10 : {                   paradoxa90(hmC1);  paradoxa90(hmC2);   }
            case 11 : {                   paradoxa180(hmC1); paradoxa180(hmC2);  }
            case 12 : {                   paradoxa270(hmC1); paradoxa270(hmC2);  }
        }

    }

    mot = true;
}


        System.out.println("Votre sea :");
        iDroid(seaC);   //plateau total J1
        System.out.println();
        System.out.println("Votre état de progression :");
        iDroid(hmD1);    //plateau du j2 en cours de découverte
        System.out.println();
    
        }
    
    }

    //jeu sous ame no sagiri
        if(RHO == 2 || PSI[0] == 1){
            System.out.println("le brouillard parasite complètement les radars, il faudra se débrouiller sans.");
        }

    //jeu sous clima tact
        if(RHO == 4 || PSI[3] == 1){

        behemoth = (int)(Math.random()*20);
        if(behemoth >= 13){
            System.out.println("La tempête réorganise le terrain a sa manière, dans le jargon on appelle quelqu'un qui remofifie les choses quand elle le veut et comment elle le veut une ta- nan pardon");
            WonderOfU = (int)(Math.random()*3 + 1);
                            switch(WonderOfU){
                                case 1 : paradoxa90     (seaC); paradoxa90     (hmC1); paradoxa90     (hmC2); break;
                                case 2 : paradoxa180    (seaC); paradoxa180    (hmC1); paradoxa180    (hmC2);break;
                                case 3 : paradoxa270    (seaC); paradoxa270    (hmC1); paradoxa270    (hmC2);break;
                                }

                        }


        System.out.println("Votre sea :");
        iDroid(seaC);   //plateau total J1
        System.out.println();
        System.out.println("Votre état de progression :");
        iDroid(hmD1);    //plateau du j2 en cours de découverte
        System.out.println();

        }

    //jeu normal
        if(RHO == 0){
        System.out.println("Votre sea :");
        iDroid(seaC);   //plateau total J1
        System.out.println();
        System.out.println("Votre état de progression :");
        iDroid(hmD1);    //plateau du j2 en cours de découverte
        System.out.println();
        }




while (Cinxia) {
System.out.println("Indiquez la case que vous voulez torpiller (ligne puis colonne) :");
    // si réel -> ptit appel radio
    
            if (intel.hasNextDouble()) {
                double value = intel.nextDouble();

                        // si c'est un entier déguisé
                        if (value == (int) value) {
                    
                                                    // entier
                                                    c = (int)value;
                                                    C = c - 1;
                                                        if (C < 0 || C >= GEMINI) {
                                    System.out.println("Coordonnées impossibles, recommencez !");
                                    continue;
                                }

                        }
                
                        else{
                        // vrai double
                    codec(intel, hmD2, compt, RHO, value, VIRGO);
                    System.out.println("ligne de départ eh : ");
                    continue;
                        }
                }
            else {
                    // ni double ni int ça décampe
                    intel.next();
                    System.out.println("chef fait un effort");
                    continue;
                }

System.out.println("2e coordonnée wsh");

            if (intel.hasNextDouble()) {
                double value = intel.nextDouble();

                        // si c'est un entier déguisé
                        if (value == (int) value) {
                    
                            // entier

                                d = (int)value;
                                D = d - 1;
                                    if (D < 0 || D >= GEMINI) {
                                    System.out.println("Coordonnées impossibles, recommencez !");
                                    continue;
                                }

                        }
            
                        else{
                        // vrai double
                    codec(intel, hmD2, compt, RHO, value, VIRGO);
                    System.out.println("ligne de départ eh : ");
                    continue;
                        }
                }
            else {
                    // ni double ni int ça décampe
                    intel.next();
                    System.out.println("chef fait un effort");
                    continue;
                }

            }

        C = c - 1;
        D = d - 1;

        // Vérification des coordonnées
        if (C < 0 || C >= GEMINI || D < 0 || D >= GEMINI) {
            System.out.println("Coordonnées impossibles, recommencez !");
            continue;
        }


        //ruine
        if(RHO == 1 || PSI[1] == 1){lebronjames =  JikiJikiNoMi(seaC, hmC1, hmC2, lighthouse, compt, VIRGO, 1);
            if(lebronjames == 0){continue zanzibar;}
        }
        
        //foudre
        if(RHO == 4 || PSI[2] == 1){               RaimeNoHaki (seaC, hmC1, hmC2, lighthouse, compt, VIRGO, 1);}

        //vent
        if(RHO == 4 || PSI[4] == 1){
            frostclaw = (int)(Math.random()*8);
                if(frostclaw == 3){
                    System.out.println("encore un coup de ces vents, notre tir est dévié");
                    int[] YAMATO = FAIRYSPHERE(C, D, seaD, 0);
                        C = YAMATO[0];
                        D = YAMATO[1];
                    }
                }

        
        //TIR RAHHHHHHHH R1+Δ   
        MesaPrime(seaD, hmD1, hmD2, C, D, lighthouse, compt, tourPARAd, VIRGO, 1, calamity, WonderOfU, 0);
    }
    }
public static void      tour     (Scanner intel, int[][] seaA, int[][] seaB, int[][] hmB, int[][] hmB2, int[][] hmA1, int[][] hmA2, int DIFFICULTE, int RHO, int p, int[] PSI, int Delta) {
    
    int SUPER, DiableJambe, OM;
    int[] compt; int[] lighthouse;

    if(RHO == 3)            {compt      = new int[]{0, 0, 4, 0, 0, 0, 4, 0, 0, 0};
                            lighthouse  = new int[]{8, 8};                      }

    if(RHO == 6 && p == 2)  {compt      = new int[]{1, 4, 3, 2, 0, 0, 0, 0, 0, 1};
                            lighthouse  = new int[]{20, 8};                     }

    if(RHO == 6 && p == 3)  {compt      = new int[]{1, 4, 3, 2, 1, 0, 3, 2, 0, 0};
                            lighthouse  = new int[]{20, 20};                    }

    else                    {compt      = new int[]{1, 4, 3, 2, 1, 4, 3, 2, 0, 0};
                            lighthouse  = new int[]{20, 20};                    }


    int[] TOURPARA = {1};
    int[] ChassePartie = {3,3,3,3,3,3};
    int[] thunderjaw = {1};

    int alpha, beta;
    int A = 5, B = 5;
    int gemini = seaA.length;
    boolean coordonnéesOK = false;

if(RHO == 6 && p == 2){

outerheaven:
    while (lighthouse[0] > 0 && lighthouse[1] > 0) {
        System.out.println("Tour n° " + TOURPARA[0]);
        for (OM = 0; OM < 40; OM++) { System.out.println("|"); }

        // --- TOUR JOUEUR 1 ---
        if(TOURPARA[0] % 4 == 1)    {
        coordonnéesOK = false;
            tourJC(intel, seaA, seaB, hmA1, hmA2, hmB, hmB2, TOURPARA, lighthouse, gemini, compt, 4, coordonnéesOK, RHO, PSI);
        }
        

        // --- TOUR J2 NORMAL
        if (TOURPARA[0] % 4 != 1 && TOURPARA[0] % 14 != 0){
            RailJack(intel, seaA, seaB, hmA1, hmA2, hmB, hmB2, ChassePartie, thunderjaw, lighthouse, compt, TOURPARA, DIFFICULTE, RHO, PSI);
        }
        // --- TOUR J2 SPECIAL
        if (TOURPARA[0] % 14 == 0){

            if(DIFFICULTE == 1 || DIFFICULTE == 2) {
            coordonnéesOK = false;
            while (!coordonnéesOK) {
                A = (int)(Math.random() * gemini);
                B = (int)(Math.random() * gemini);

                if (A < 0 || A >= gemini || B < 0 || B >= gemini) continue;
        
        BrammaKuva(seaA, hmA1, hmA2, A, B, lighthouse, compt, TOURPARA, 0);
        TOURPARA[0]++;
        continue outerheaven;
        
}
            }
        
            if(DIFFICULTE == 3) {
                
                while (!coordonnéesOK) {
                    for (alpha = 0; alpha < gemini; alpha++) {
                        for (beta = 0; beta < gemini; beta++) {
                            if (seaA[alpha][beta] == -2) {
                                if ((PepinLeBref(alpha, beta, hmA2) == 1) && (nutcracker(alpha, beta, hmA2)==0)){
                                    A  = alpha ;
                                    B  = beta  ;

                                    BrammaKuva(seaA, hmA1, hmA2, A, B, lighthouse, compt, TOURPARA, 0);
                                    continue outerheaven;
                                    
                                }

                                if ((PepinLeBref(alpha, beta, hmA2) == 0) && (nutcracker(alpha, beta, hmA2)==0)){
                                    A  = alpha;
                                    B  = beta;

                                    BrammaKuva(seaA, hmA1, hmA2, A, B, lighthouse, compt, TOURPARA, 0);
                                    TOURPARA[0]++;
                                    continue outerheaven;

                                }
                }
            }
        }
                    // si y'a un -2 par ruine ou par foudre ou par mine l'ordi va direct chercher autour

                    int[][] haki = heatmapMAKER(hmA2, compt, 0);
                    int[] coordonnees = suggestionTIR(haki);
                    A = coordonnees[0]; B = coordonnees[1];



                    if (A < 0 || A >= gemini || B < 0 || B >= gemini || hmA2[A][B] == -3) {
                        continue;}
             

                BrammaKuva(seaA, hmA1, hmA2, A, B, lighthouse, compt, TOURPARA, 0);
                TOURPARA[0]++;                
                continue outerheaven;


                    }
                }
         
            if(DIFFICULTE == 0) {
                coordonnéesOK = false;
                tourJC(intel, seaB, seaA, hmB, hmB2, hmA1, hmA2, TOURPARA, lighthouse, gemini, compt, 0, coordonnéesOK, RHO, PSI);  
                //A c'est le plateau adverse FORCEMENT
            }
        }


        if (lighthouse[0] <= 0) System.out.println("l'équipe 2 a win gg à eux");
        if (lighthouse[1] <= 0) System.out.println("l'équipe 1 a win bien ouej *emoji flamme*");seaA[1][1]=100;
    }}
if(RHO == 6 && p == 3){
    while (lighthouse[0] > 0 && lighthouse[1] > 0) {
        System.out.println("Tour n° " + TOURPARA[0]);
        for (OM = 0; OM < 40; OM++) { System.out.println("|"); }

        // --- TOUR JOUEUR 1 ---
        if(TOURPARA[0] % 2 == 1)    {
        coordonnéesOK = false;
            tourJC(intel, seaA, seaB, hmA1, hmA2, hmB, hmB2, TOURPARA, lighthouse, gemini, compt, 4, coordonnéesOK, RHO, PSI);
        }
        
        // --- TOUR J2 ---
        if (TOURPARA[0] % 2 == 0)   {
            RailJack(intel, seaA, seaB, hmA1, hmA2, hmB, hmB2, ChassePartie, thunderjaw, lighthouse, compt, TOURPARA, DIFFICULTE, RHO, PSI);

        }

        if (lighthouse[0] <= 0) System.out.println("l'équipe 2 a win gg à eux");
        if (lighthouse[1] <= 0) System.out.println("l'équipe 1 a win bien ouej *emoji flamme*"); seaA[1][1]=100;
    }}
else{
    while (lighthouse[0] > 0 && lighthouse[1] > 0) {

        for (OM = 0; OM < 40; OM++) { System.out.println("|"); }
        System.out.println("Tour n° " + TOURPARA[0]);


        // --- TOUR JOUEUR 1 ---
        if(TOURPARA[0] % 2 == 1)    {
        coordonnéesOK = false;
            tourJC(intel, seaA, seaB, hmA1, hmA2, hmB, hmB2, TOURPARA, lighthouse, gemini, compt, 4, coordonnéesOK, RHO, PSI);
        }
        
        for (OM = 0; OM < 40; OM++) { System.out.println("|"); }
        System.out.println("Tour n° " + TOURPARA[0]);
        
        // --- TOUR J2 ---
        if (TOURPARA[0] % 2 == 0)   {
            RailJack(intel, seaA, seaB, hmA1, hmA2, hmB, hmB2, ChassePartie, thunderjaw, lighthouse, compt, TOURPARA, DIFFICULTE, RHO, PSI);

        }

        if (lighthouse[0] <= 0) System.out.println("l'équipe 2 a win gg à eux");
        if (lighthouse[1] <= 0) System.out.println("l'équipe 1 a win bien ouej *emoji flamme*"); seaA[1][1]=100;
    }}

}




///////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////








public static void main (String[] args){

Scanner intel = new Scanner(System.in);

    int FortunateSon = 1;
    int p = 67;

    int MadeInHeaven = 67;

        int[][] sea1  =   new int[10][10];
        int[][] sea2  =   new int[10][10];

        int[][] hm1A  =   new int[10][10];
        int[][] hm1B  =   new int[10][10];
        int[][] hm2   =   new int[10][10];
        int[][] hm2B  =   new int[10][10];

LaboratoryOfSorrow:
while(MadeInHeaven != 0){

    int Xhi= 20;
    int Rho = 20;
    int Phi = 20;
    int[] Psi = {20,20,20,20,20,20,20,20};

    int Delta = 20;

    boolean hepit = true;
    boolean taranis = true;

    boolean p1token = false;
    boolean p2token = false;
    boolean p3token = false;
    
    MadeInHeaven = 67;

    

   // blablabli sur le choix du jeu
while(Delta != 0 && Delta != 1){

System.out.println("BIENVENUE DANS NOTRE JEU DE BATAILLE NAVALE\n\n\n");
System.out.println("Voulez vous jouer à la campagne, ou bien en jeu rapide ?");
System.out.println("0 - Campagne ");
System.out.println("1 - Jeu rapide");

    if (intel.hasNextInt()) {
    Delta = intel.nextInt();
} 
    else {
    System.out.println("chef ça va être long si tu commences à me rentrer autre chose que des nombres, allez choisit stp");
    intel.next();
    continue;
}

}


// \n lebronjames

//CHOIX MISSION
while (Rho < 0 || Rho > 8){
System.out.println("\nChoissisez la mission voulue parmi :");
System.out.println("0 - \"Ground Zeroes\" ");
System.out.println("1 - \"Ghosts of Void\" ");
System.out.println("2 - \"Ame-no-Sagiri\"");
System.out.println("3 - \"Snake Eater\"");
System.out.println("4 - \"Clima Tact\"");
System.out.println("5 - \"Path of Pain\"");
System.out.println("6 - \"Metal Gear Solid Rex\"");
System.out.println("7 - \"Final Destination\"");
System.out.println("8 - \"Never Fade Away\"");


    if (intel.hasNextInt()) {
    Rho = intel.nextInt();
} 
    else {
    System.out.println("chef ça va être long si tu commences à me rentrer autre chose que des nombres, allez choisit stp");
    intel.next();
    continue;
}


}

// mode jeu (choix type adversaire)
while(Phi != 0 && Phi != 1 && Phi != -1){
System.out.println("\nChoissisez le mode de jeu :");
System.out.println("0 - Joueur contre Joueur");
System.out.println("1 - Joueur contre IA");


    if (intel.hasNextInt()) {
    Phi = intel.nextInt();
} 
    else {
    System.out.println("chef ça va être long si tu commences à me rentrer autre chose que des nombres, allez choisit stp");
    intel.next();
    continue;
}



}

// si mission spéciale choix des contraintes
if (Rho == 8){

    System.out.println("\nPuissant coquin ! Choisit donc les contraintes que tu veux t'imposer (0 pour non, 1 pour oui, et 2 pour 2e choix si 2e choix)");

    while (Psi[0] != 0 && Psi[0] != 1 && Psi[0] != 2)   {System.out.println("A - Brouillard ? --- A' - Détraquage ?");       
            if (intel.hasNextInt()) {
            Psi[0] = intel.nextInt();
} 
            else {
            System.out.println("chef ça va être long si tu commences à me rentrer autre chose que des nombres, allez choisit stp");
            intel.next();
            continue;
            }
}
    while (Psi[1] != 0 && Psi[1] != 1)                  {System.out.println("B - Ruine ?");                                  
            if (intel.hasNextInt()) {
            Psi[1] = intel.nextInt();
} 
            else {
            System.out.println("chef ça va être long si tu commences à me rentrer autre chose que des nombres, allez choisit stp");
            intel.next();
            continue;
            }

    }
    while (Psi[2] != 0 && Psi[2] != 1)                  {System.out.println("C - Foudre ?");                                 
            if (intel.hasNextInt()) {
            Psi[2] = intel.nextInt();
} 
            else {
            System.out.println("chef ça va être long si tu commences à me rentrer autre chose que des nombres, allez choisit stp");
            intel.next();
            continue;
            }

    }
    while (Psi[3] != 0 && Psi[3] != 1)                  {System.out.println("D - Cyclone ?");                                
            if (intel.hasNextInt()) {
            Psi[4] = intel.nextInt();
} 
            else {
            System.out.println("chef ça va être long si tu commences à me rentrer autre chose que des nombres, allez choisit stp");
            intel.next();
            continue;
            }
}
    while (Psi[4] != 0 && Psi[4] != 1)                  {System.out.println("E - Vent ?");                                   
            if (intel.hasNextInt()) {
            Psi[5] = intel.nextInt();
} 
            else {
            System.out.println("chef ça va être long si tu commences à me rentrer autre chose que des nombres, allez choisit stp");
            intel.next();
            continue;
            }

    }
    while (Psi[5] != 0 && Psi[5] != 1)                  {System.out.println("F - Mines ?");                                  
            if (intel.hasNextInt()) {
            Psi[6] = intel.nextInt();
} 
            else {
            System.out.println("chef ça va être long si tu commences à me rentrer autre chose que des nombres, allez choisit stp");
            intel.next();
            continue;
            }

    }
    
    }

// si ia choix difficulté ia
if (Phi == 1){
    while (Xhi != 1 && Xhi != 2 && Xhi != 3) {
        
    System.out.println("\nFIEFFE COQUIN ! Choissisez la difficulté de l'IA en traque :");
    System.out.println("1 - Facile ");
    System.out.println("2 - Normal ");
    System.out.println("3 - Il est très salé le serrano ");

            if (intel.hasNextInt()) {
            Xhi = intel.nextInt();
} 
            else {
            System.out.println("chef ça va être long si tu commences à me rentrer autre chose que des nombres, allez choisit stp");
            intel.next();
            continue;
            }

    }
}







if(Delta == 1){
    switch (Rho) {

        case 0:
            System.out.println("Mai 2036, Île fictive de Oq'nela, quelque part dans les Caraïbes.\n");
            System.out.println("Vous êtes un jeune sous-officier prometteur de la marine.");
            System.out.println("Un homme âgé, casquette de marin brodée d'or, vous fait signe d'approcher.");
            System.out.println("Il semble déjà agacé.");
            System.out.println("\n« Jeune, je suis le Second Maître Radahn. Tu seras sous mes ordres pour cette mission, *marmonnant* j'espère que ça ira vite. »");
            System.out.println("\nMISSION 0 — « Ground Zeroes » : Terrain d'entraînement opérationnel.");
            break;

        case 1:
            System.out.println("MISSION 1 — Ghosts of Void », quelque part dans le Pacifique Ouest.\n");
            System.out.println("« On nous a affecté des ruines flottantes, des navires qui ont déja trop vécu et qui auraient mérité d'être au chaud dans un musée »");
            System.out.println("Le matériel est usé, capricieux, et dangereux.");
            System.out.println("On est dans le Pacifique Ouest, si tu connais tes cours d'histoires ça devrait t'évoquer des jolis souvenirs. »");
            System.out.println("Radahn vous apostrophe : « Si un moteur explose, c’est toi qui plonges pour le récupérer. »");
            break;

        case 2:
            System.out.println("MISSION 2 — « Ame no Sagiri », vers l'Alaska\n");
            System.out.println("L'opération se déroulera autour d'une vieille base militaire secrète américaine datant de la guerre froide, perdue dans les glaces.");
            System.out.println("Des rebelles ont pris le contrôle et y ont dérèglé la machine à brouillard, étudiée là bas.");
            System.out.println("« On n'y voit pas à 3 mètres, alors fait gaffe à la barre ça sera pour ta pomme si il doit y avoir des réparations » dit alors Radahn, d'un ton rieur." );
            break;

        case 3:
            System.out.println("MISSION 3 — « SNAKE EATER » Jungle de Tselinoyarsk, Sud du Tadjikistan.\n");
            System.out.println("Vous voyez Radahn être momentanément paralysé par la vue de la jungle, puis reprendre normalement sa marche habituelle");
            System.out.println("Vous l'entendez murmurer : « Quelle boucherie le Vietnam . . ., je m'y ferai jamais à cette maudite jungle.»");
            break;

        case 4:
            System.out.println("MISSION 4 — « Clima Tact », vers le passage de Drake.\n");
            System.out.println("Vous entendez Radahn vous hurler pour couvrir le vent : « Si tu tombes à l’eau, je viens pas te chercher ! »");
            break;

        case 5:
            System.out.println("MISSION 5 — « Path of Pain », POSITION TOP SECRETE .\n");
            break;

        case 6:
            System.out.println("MISSION 6 — « Le Mastodonte ». A DETERMINER\n");
            System.out.println("Un colosse ennemi rôde dans le Pacifique, vous devrez d'abord intercepter l'une de ses communications afin de pouvoir remonter à lui, et l'affronter.");
            System.out.println("Vous voyez que Radahn aborde un air trop serieux pour lacher n'importe quel mot");
            break;

        case 7:
            System.out.println("MISSION 7 — « Final Destination », quelque part au millieu du Pacifique.\n");

            System.out.println("Vous surprenez Radahn esquisser un sourire : « On les aura c'est moi qui te le dit !");
            break;

    }
}

//remplissages à vide tableaux
if(Rho == 3){
        sea1  =   new int[5][5];
        sea2  =   new int[5][5];

        hm1A  =   new int[5][5];
        hm1B  =   new int[5][5];
        hm2   =   new int[5][5];
        hm2B  =   new int[5][5];

        flotteActive1 = modelesSNAKEEATER;
        flotteActive2 = modelesSNAKEEATER;
}
if(Rho == 6){
        sea1  =   new int[10][10];
        sea2  =   new int[10][10];

        hm1A  =   new int[10][10];
        hm1B  =   new int[10][10];
        hm2   =   new int[10][10];
        hm2B  =   new int[10][10];
    
    
    
    flotteActive1 = modeles;
        flotteActive2 = modelesMETALGEAR;

}
else{
        sea1  =   new int[10][10];
        sea2  =   new int[10][10];

        hm1A  =   new int[10][10];
        hm1B  =   new int[10][10];
        hm2   =   new int[10][10];
        hm2B  =   new int[10][10];

        flotteActive1 = modeles;
        flotteActive2 = modeles;
}



//BOUCLE DE JEU RAHHHHHHHHHHHHH
bigshell:
while(hepit){
    if (Rho == 6)               FortunateSon = BanditTrick(intel, Delta);
        else p1token = true;
    if (FortunateSon == 1)      {p1token = true;}

    if (Rho == 7)               {Psi[0] = 2; Psi[1] = 1; Psi[2] = 1; Psi[3] = 1; Psi[4] = 1; Psi[5] = 1;}



    if (p1token){

        // Initialisation du tableau  
    whiteout(sea1); whiteout(sea2);
    whiteout(hm1A); whiteout(hm1B); whiteout(hm2); whiteout(hm2B);

if(Delta == 1){
    switch (Rho) {

        case 0:
            System.out.println("Mai 2036, Île fictive de Oq'nela, quelque part dans les Caraïbes.\n");
            System.out.println("Vous êtes un jeune sous-officier prometteur de la marine.");
            System.out.println("Un homme âgé, casquette de marin brodée d'or, vous fait signe d'approcher.");
            System.out.println("Il semble déjà agacé.");
            System.out.println("\n« Jeune, je suis le Second Maître Radahn. Tu seras sous mes ordres pour cette mission, *marmonnant* j'espère que ça ira vite. »");
            System.out.println("\nMISSION 0 — « Ground Zeroes » : Terrain d'entraînement opérationnel.");
            break;

        case 1:
            System.out.println("MISSION 1 — Ghosts of Void », quelque part dans le Pacifique Ouest.\n");
            System.out.println("« On nous a affecté des ruines flottantes, des navires qui ont déja trop vécu et qui auraient mérité d'être au chaud dans un musée »");
            System.out.println("Le matériel est usé, capricieux, et dangereux.");
            System.out.println("On est dans le Pacifique Ouest, si tu connais tes cours d'histoires ça devrait t'évoquer des jolis souvenirs. »");
            System.out.println("Radahn vous apostrophe : « Si un moteur explose, c’est toi qui plonges pour le récupérer. »");
            break;

        case 2:
            System.out.println("MISSION 2 — « Ame no Sagiri », vers l'Alaska\n");
            System.out.println("L'opération se déroulera autour d'une vieille base militaire secrète américaine datant de la guerre froide, perdue dans les glaces.");
            System.out.println("Des rebelles ont pris le contrôle et y ont dérèglé la machine à brouillard, étudiée là bas.");
            System.out.println("« On n'y voit pas à 3 mètres, alors fait gaffe à la barre ça sera sur ton compte si il doit y avoir des réparations » dit alors Radahn, d'un ton rieur." );
            break;

        case 3:
            System.out.println("MISSION 3 — « SNAKE EATER » Jungle de Tselinoyarsk, Sud du Tadjikistan.\n");
            System.out.println("Vous voyez Radahn être momentanément paralysé par la vue de la jungle, puis reprendre normalement sa marche habituelle");
            System.out.println("Vous l'entendez murmurer : « Quelle boucherie le Vietnam . . ., je m'y ferai jamais à cette maudite jungle.»");
            break;

        case 4:
            System.out.println("MISSION 4 — « Clima Tact », vers le passage de Drake.\n");
            System.out.println("Vous entendez Radahn vous hurler pour couvrir le vent : « Si tu tombes à l’eau, je viens pas te chercher ! »");
            break;

        case 5:
            System.out.println("MISSION 5 — « Path of Pain », POSITION TOP SECRETE .\n");
            break;

        case 6:
            System.out.println("MISSION 6 — « Le Mastodonte ». A DETERMINER\n");
            System.out.println("Un colosse ennemi rôde dans le Pacifique, vous devrez d'abord intercepter l'une de ses communications afin de pouvoir remonter à lui, et l'affronter.");
            System.out.println("Vous voyez que Radahn aborde un air trop serieux pour lacher n'importe quel mot");
            break;

        case 7:
            System.out.println("MISSION 7 — « Final Destination », quelque part au millieu du Pacifique.\n");

            System.out.println("Vous surprenez Radahn esquisser un sourire : « On les aura c'est moi qui te le dit champ");
            break;

    }
}

}


    if (Phi ==  0)              {placerBateauxJOUEUR(intel, flotteActive1, sea1, 1, Rho)   ;   placerBateauxIA(flotteActive2, sea2, hm2, 1);       }
    if (Phi == -1)              {placerBateauxIA    (flotteActive1, sea1, hm1A, 0)             ;   placerBateauxIA( flotteActive2, sea2, hm2, 1);       }
    if (Phi ==  1)              {placerBateauxJOUEUR(intel, flotteActive1, sea1, 1, Rho)   ;   placerBateauxJOUEUR(intel, flotteActive2, sea2, 2, Rho); }

    if (Rho == 5 || Psi[5] == 1)              {STAR(sea1); STAR(sea2);}

    whiteout(hm1A); whiteout(hm2);


while(taranis){
    if (Phi == -1 || Phi == 0)  {tour(intel, sea1, sea2, hm2, hm2B, hm1A, hm1B, 0, Rho, p, Psi, Delta);}
    if (Phi == 1 )              {tour(intel, sea1, sea2, hm2, hm2B, hm1A, hm1B, Xhi, Rho, p, Psi, Delta);}
    break;
    }

    

if(sea1[1][1] == 100) p2token=true;
if(p2token){
    p=3;
    flotteActive1 = modeles;
    flotteActive2 = modeles;

    continue bigshell;
}


break;
    }


while(MadeInHeaven != 1 && MadeInHeaven != 0){
System.out.println("Voulez vous continuer à jouer ?");
System.out.println("0 - Non ");
System.out.println("1 - OUI ");

            if (intel.hasNextInt()) {
            MadeInHeaven = intel.nextInt();
} 
            else {
            System.out.println("chef ça va être long si tu commences à me rentrer autre chose que des nombres, allez choisit stp");
            intel.next();
            continue;
            }
        }
    }

intel.close();

System.out.println("merci d'avoir joué <3");

}

}
