
public class charAt {
    public static void main(String[] args) {
        
        String S;
        int i;
                
        System.out.print("donnez le mot : ");
        S = Lire.S();
        
        int longueur = S.length();

        for (i=0; i<longueur; i++) {

            System.out.println(i + " -> " + S.charAt(i));
         }
   }
}
