public class Nombres_amis_2  {
    public static void main(String[] args) {
        
        int n, diviseur_n, m, diviseur_m;
        
        for (n = 1; n <= 100000; n++) {
            diviseur_n = 0;
            diviseur_m = 0;
            
            for ( m = 1; m <= n/2; m++) {
                if (n % m == 0) {
                    diviseur_n += m;
                }
            }
            
            if (diviseur_n < n) {
                for ( m = 1; m <= diviseur_n/2; m++) {
                    if (diviseur_n % m == 0)
                        diviseur_m += m;
                }
            }
            if (diviseur_m == n){
                System.out.println("Nombres amis :  " + diviseur_n + " <-> " + n);
            }
        }
    }
}
