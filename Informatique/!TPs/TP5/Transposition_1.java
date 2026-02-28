
public class Transposition_1 {
   public static void main(String[] args) {
	   
	   int temp, i, j, n;
	   
       System.out.print("donnez le nombre de ligne(colonne) : ");
       n = Lire.i();

       int[][] matrice = new int[n][n];
 
       for(i=0; i<n; i++){
            for(j=0; j<n; j++) {
                //~ System.out.print("donnez matrice[" + i + "][" + j + "]=");
                //~ matrice[i][j] = Lire.i();
                
               matrice[i][j] = (int) (Math.random()*10);
            }
       }
       
       System.out.println("\n\n====== Matrice ==============");
       for(i=0; i<n; i++){
            for(j=0; j<n; j++){
                System.out.print(matrice[i][j]+"\t");
            }
            System.out.println();
       }
     
       for(i=0; i<n; i++){
            for(j=i+1;j<n;j++) {
						 temp = matrice[i][j];
                matrice[i][j] = matrice[j][i];
                matrice[j][i] = temp;
            }
       }
       
       System.out.println("\n\n====== Transposition =======");
       for(i=0; i<n; i++){
            for(j=0; j<n; j++){
                System.out.print(matrice[i][j]+"\t");
            }
            System.out.println();
       }
   }
}
