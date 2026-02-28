import java.util.Arrays;

public class Somme_de_deux_matrices_1 {
    public static void main(String[] args) {
		
        int n, m;
        System.out.print("La longueur des matrices T1 et T2 (n) : ");
        n = Lire.i();
        
        System.out.print("La largeur des matrices T1 et T2 (m) : ");
        m = Lire.i();

        int[][] T1 = new int[n][m];
        int[][] T2 = new int[n][m];
        int[][] T3 = new int[n][m];



        //~ for (int i=0; i<n; i++){
            //~ for (int j=0; j<m; j++){
                //~ System.out.print("T1[" + i + "][" + j + "] = ");
                //~ T1[i][j] = Lire.i();
            //~ }
        //~ }
        //~ System.out.println("\n=======================================");

        //~ for (int i=0; i<n; i++){
            //~ for (int j=0; j<m; j++){
                //~ System.out.print("T2[" + i + "][" + j + "] = ");
                //~ T2[i][j] = Lire.i();
            //~ }
        //~ }
        
       
        
        
        
        for (int i=0; i<n; i++)
            for (int j=0; j<m; j++)
                T1[i][j] = (int) (Math.random()*20);

        for (int i=0; i<n; i++)
            for (int j=0; j<m; j++)
                T2[i][j] = (int) (Math.random()*20);
            
       
        
        
        
        
        
        System.out.println("\n============ T1 ========================");

        for (int i=0; i<n; i++)
            System.out.println(Arrays.toString(T1[i]));
        System.out.println("\n============= T2 =======================");
        for (int i=0; i<n; i++)
            System.out.println(Arrays.toString(T2[i]));
        System.out.println("\n============== T3 ======================");

        for (int i=0; i<n; i++) {
            for (int j = 0; j < m; j++)
                T3[i][j] = T1[i][j] + T2[i][j];
        }
        for (int i=0; i<n; i++)
            System.out.println(Arrays.toString(T3[i]));
        System.out.println("\n=======================================");

    }

}
