

public class untitled {
	
	public static void main (String[] args) {
		int n = 1234321;
		int[] T = new int[100];
		chiffre(n, T);
		affiche(T, length(n));
		System.out.println("pal = "+est_palindrome(T, length(n)));
		System.out.println("prem = "+est_premier(n));
		
		
		
	}
	
	
    public static int length(int n){
        int len = 1;
        while (n >= 10) {
            len++;
            n /= 10;
        }
        return len;
    }	
	
	
	
	    public static void chiffre(int n, int[] T){
        for (int i=length(n)-1; i>=0; i--){
            T[i] = n % 10;
            n = n / 10;
        }
    }
    
    
        public static boolean est_palindrome(int[] T, int taille){
        int i=0;
        while (i <= (taille / 2) && T[i] == T[taille-1-i]){
			System.out.println(taille + "->" + i);
			
            i++;
        }
        if (i > (taille / 2))
            return true;
        else
            return false;
    }
    
    
        public static boolean est_premier(int n){
        int i = 2;
        while (i<n && n%i != 0) {
            i++;
        }
        if (i >= 0)
            return true;
        else
            return false;
    }
    
    
    public static void est_premier_palindrome(int i) {
        int j, n = 0;
        int[] T = new int[100];
        for (j = 1; j >= i; j++) {
            n++;
            chiffre(n, T);
            while (est_palindrome(T, length(n)) == false || est_premier(n) == false) {
                n++;
                chiffre(n, T);
            }
        }
        System.out.println(n);
    }
    
    
    
        public static void affiche(int[] T, int n){
         for(int i=0; i<n; i++)
             System.out.print(T[i]+" ! ");
	}    
    
}

