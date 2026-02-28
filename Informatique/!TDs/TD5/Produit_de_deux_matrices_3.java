import java.util.Arrays;

public class Produit_de_deux_matrices_3 {
    public static void main(String[] args) {
		
        int n, m, p, i, j;
        
        System.out.print("donner le nombre de lignes de M1 : ");
        n = Lire.i();

        System.out.print("donner le nombre de colonnes de M1, \n" +
        "qui doit être egal au nombre de lignes de M2 : ");
        m = Lire.i();

        System.out.print("donner le nombre de colonnes de M2 :");
        p = Lire.i();

        int[][] M1 = new int[n][m];
        int[][] M2 = new int[m][p];
        int[][] M3 = new int[n][p];

        //~ for (i=0; i<n; i++)
            //~ for (j=0; j<m; j++) {
                //~ System.out.print("M1[" + i + "][" + j + "] = ");
                //~ M1[i][j] = Lire.f();
            //~ }
        //~ System.out.println("\n========================================");



        //~ for (i=0; i<m; i++)
            //~ for (j=0; j<p; j++) {
                //~ System.out.print("M2[" + i + "][" + j + "] = ");
                //~ M2[i][j] = Lire.f();
            //~ }




        for (i=0; i<n; i++)
            for (j=0; j<m; j++) 
                M1[i][j] = (int) (Math.random()*10);

        for (i=0; i<m; i++)
            for (j=0; j<p; j++) 
                M2[i][j] = (int) (Math.random()*10);






        System.out.println("\n============= M1 =======================");
        for (i=0; i<n; i++)
            System.out.println(Arrays.toString(M1[i]));

        System.out.println("\n============= M2 =======================");
        for (i=0; i<m; i++)
            System.out.println(Arrays.toString(M2[i]));

        for (i=0; i<n; i++)
            for (j=0; j<p; j++) {
                M3[i][j] = 0;
                for (int k=0; k<m; k++)
                    M3[i][j] += M1[i][k]*M2[k][j];
            }

        System.out.println("\n============= M3 =======================");
        for (i=0; i<n; i++)
            System.out.println(Arrays.toString(M3[i]));


    }
}
