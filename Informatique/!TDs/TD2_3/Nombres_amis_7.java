public class Nombres_amis_7  {
    public static void main(String[] args) {
		
        int i, j, n, diviseur_n, m, diviseur_m;
        
        for (n = 1; n <= 100000; n++) {
            diviseur_n = 0;
            diviseur_m = 0;
            
            for (i = 1; i <= n/2; i++) {
                if (n % i == 0)
                    diviseur_n += i;
            }

			m = diviseur_n;
            
            if (m < n) 
            
            for (j = 1; j <= m/2; j++) {
                if (m % j == 0)
                    diviseur_m += j;
            }
           
            if (diviseur_m == n)
				System.out.println(m + " et " + n + " sont deux nombres amis");
	    }
    }
}
        
        
        
        
        
        
        
            //~ for (n = 1; n <= 10000; n++) {
            //~ diviseur_n = 0;
            
            //~ for (i = 1; i <= n/2; i++) {
                //~ if (n % i == 0) {
                    //~ diviseur_n += i;
                //~ }
            //~ }

            //~ m = diviseur_n;
            //~ diviseur_m = 0;
            //~ if (m < n)
            //~ for (j = 1; j <= m/2; j++) {
                //~ if (m % j == 0)
                    //~ diviseur_m += j;
            //~ }

            //~ if (n == diviseur_m && m == diviseur_n && n != m){
                //~ System.out.println("!!!!!!!!!!!!!!!!!!!!!!!!!!!");
                //~ System.out.println(n + "<->" + m);
                //~ System.out.println("n = " + n);
                //~ System.out.println("div_n = " + diviseur_n);
                //~ System.out.println("m = " + m);
                //~ System.out.println("div_m = " + diviseur_m);
            //~ }
        //~ }
        

        
    //~ }
//~ }
