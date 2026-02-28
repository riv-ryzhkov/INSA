public class Factorielle_4 {
	
    public static void main(String[] args) {
        int resultat=1, n;

        System.out.print("donnez un entier n= ");
        n=Lire.i();
 
 
        
        for (int i =2; i <= n; i++) {
            
            resultat *= i;
            System.out.println("Factoriel " + i + "! = " + resultat);
        }

    
  
        
        //~ while (n>1) {
            //~ resultat *= n;
            //~ n--;
            //~ System.out.println(resultat + " * " + n + "!" );
            
        //~ }



        System.out.println("\nla factoriel est égale à   " + resultat);
    } 
    
    
    
}
	
