
public class Premier_Palindrome_5_ {
	
    public static void main(String[] args) {
        for (int j=1; j<=50; j++) {
            System.out.print(j + "'ieme = ");
            est_premier_palindrome(j);
        }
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
		int taille = length(n);
        for (int i=taille-1; i>=0; i--){
            T[i] = n % 10;
            n = n / 10;
        }
	}


	public static boolean est_palindrome(int n, int[] T){
        int i=0;
        int taille = length(n);
        while (i <= taille/2 && T[i] == T[taille-1-i]){
            i++;
        }
        if (i > taille/2)
            return true;
        else
            return false;
    }



    public static boolean est_premier(int n){
        int i = 2;
        while (i<=n/2 && n%i != 0) {
            i++;
        }
        if (i > n/2)
            return true;
        else
            return false;
    }



    public static void est_premier_palindrome(int j) {
        int i, n = 0;
        int[] T = new int[100];
        for (i = 1; i <= j; i++) {
            n++;
            chiffre(n, T);
            while (est_palindrome(n, T) == false || est_premier(n) == false) {
                n++;               
                chiffre(n, T);
            }
        }
        System.out.println(n);
    }
      
}







