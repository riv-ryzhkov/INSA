public class systeme_dequations_lineaires_4 {
    public static void main(String[] args) {
        System.out.print("donner n = ");
        int n = Lire.i();
        
        float[] b = new float[n];
        float[] x = new float[n];
        float[][] a = new float[n][n];
        
        my_lire(a, b, n);
        
        affiche(a, b, n);
        
        resolution(a, b, x, n);
        
        affiche_x(x, n);
    }

    public static void my_lire(float[][] a, float[] b, int n) {
        System.out.println("Donner un vecteur b:");
        for (int i = 0; i < n; i++){
            System.out.print("b[" + i + "]= ");
            b[i] = Lire.i();
        }
        System.out.println("-----------------------------");
        System.out.println("Donner une matrice A:");
        for (int i = 0; i < n; i++)
            for (int j = 0; j < n; j++) {

                if(i < j){
                   a[i][j] = 0;
                }
                else {
                    System.out.print("Donner l'element A[" + i + "][" + j + "]= ");
                    a[i][j] = Lire.i();
                }
//                if ((i < j && a[i][j] != 0)) {
//                    System.out.println("donner l'élément nul pour que A soit triangulare inférieur");
//                    j--;
//                }
            }
    }


    public static void resolution(float[][] a, float[] b, float[] x, int n){
        int i, j;
        float s;
        x[0] = b[0]/a[0][0];
        for (i=1; i<n; i++) {
            s = 0;
            for (j = 0; j < i; j++)
                s += a[i][j] * x[j];
            x[i] = (b[i]-s)/a[i][j];
        }
    }


    public static void affiche(float[][] a, float[] b, int n){
        System.out.println("======== b ======================");
        for (int i=0; i<n; i++)
            System.out.print(b[i] + " \t");
            
        System.out.println("\n======== A ======================");
        for (int i=0; i<n; i++) {
            for (int j = 0; j < n; j++)
                System.out.print(a[i][j] + " \t");
            System.out.println();
        }
        System.out.println("=================================");
    }


    public static void affiche_x(float[] x, int n){
        System.out.println("======== x ======================");
        for (int i=0; i<n; i++)
            System.out.print(x[i] + " \t");
        System.out.println("\n=================================");
    }
}
