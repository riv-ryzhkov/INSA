import java.util.Arrays;

public class Triangle_de_Pascal_4 {
    public static void main(String[] args) {
		
        int n, i, j;
        
        System.out.print("La taille de la matrice : ");
        n = Lire.i();

        int[][] T = new int[n][n];

        for (i=0; i<n; i++)
            for (j=0; j<n; j++)
                T[i][j] = 0;
        T[0][0] = 1;

        for (i=1; i<n; i++) {
            T[i][0] = 1;
            for (j = 1; j < n; j++)
                T[i][j] = T[i - 1][j - 1] + T[i - 1][j];
        }

        for (i=0; i<n; i++) {
            for (j = 0; j < n; j++)
                System.out.print(T[i][j] + "\t");
            System.out.println();
        }

    }
}
