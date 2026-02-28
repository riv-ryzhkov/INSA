
public class Recherche_2 {
     public static void main(String[] args) {
         int i, j, col, lig, a;
         boolean v = false;
         
         System.out.print ("donnez le nombre de ligne : ");
         lig = Lire.i();
         
         System.out.print("donnez le nombre de colonne : ");
         col = Lire.i();
         
         int[][] matrice = new int[lig][col];
                 
         for(i=0; i<lig; i++){
             for(j=0; j<col; j++){
                 //~ System.out.print("donnez matrice["+i+"]["+j+"] = ");
                 //~ matrice[i][j] = Lire.i();
                 
                 matrice[i][j] = (int) (Math.random()*20);
             }
         }







         System.out.println("..................................................");
         for(i=0; i<lig; i++){
            for(j=0; j<col; j++){
                System.out.print(matrice[i][j]+"\t");
			}
                
            System.out.println();

         }
         System.out.println("..................................................");

         System.out.print("donnez a : ");
         a = Lire.i();
         
         for(i=0; i<lig; i++){
             for(j=0; j<col; j++){
                 if (a==matrice[i][j]){
                     v=true;
                     System.out.println("\nla position est ("+ i + "," +j+")" );
                 }
             }
         }
         
         if(!v)
             System.out.println("\n"+a+"   n'est pas dans la matrice" );
     }
}

