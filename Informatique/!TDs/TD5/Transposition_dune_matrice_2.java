import java.util.Arrays;

public class Transposition_dune_matrice_2 {
    public static void main(String[] args) {
		
        int i, j, n, x;

        
        System.out.print("La taille de la matrice : ");
        n = Lire.i();

        int[][] T = new int[n][n];
        int[][] Tr = new int[n][n];

       
        //~ for (i=0; i<n; i++)
            //~ for (j=0; j<n; j++) {
                //~ System.out.print("T[" + i + "][" + j + "] = ");
                //~ T[i][j] = Lire.i();
            //~ }
            
        
        
        for (i=0; i<n; i++)
            for (j=0; j<n; j++)
                T[i][j] = (int) (Math.random()*10);
            
            
            
            
        System.out.println("\n============= T =======================");
        for (i=0; i<n; i++)
            System.out.println(Arrays.toString(T[i]));


        for (i=0; i<n; i++)
            for (j=i+1; j<n; j++) {
                x = T[i][j];
                T[i][j] = T[j][i];
                T[j][i] = x;
            }

        System.out.println("\n============= T transp =================");
        for (i=0; i<n; i++)
            System.out.println(Arrays.toString(T[i]));

        for (i=0; i<n; i++)
            for (j=0; j<n; j++) {
                Tr[j][i] = T[i][j];
            }

        System.out.println("\n============= Tr =======================");
        for (i=0; i<n; i++)
            System.out.println(Arrays.toString(Tr[i]));

    }
}
