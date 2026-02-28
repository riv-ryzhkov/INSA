public class Somme_avec_boucle_3 {
    public static void main(String[] args) {
        int n, som=0;
        
        System.out.print("donnez un entier n = ");
        n = Lire.i();
        
        
        for (int i=1; i <= n; i++)
            som += i;
            
            
        //~ while (n > 0){
			//~ som += n;
			//~ n --;
		//~ }    
        
            
        System.out.println("la somme est égale à " + som);
    }
}
