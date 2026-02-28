public class Racine_carree_10 {
    public static void main(String[] args) {
		
        final double eps=0.00001;
        double a, x0, xn;
        int count=1;

        System.out.print("Entrer la valeur de a : ");
        a = Lire.d();
        
        x0 = (1+a)/2;
        xn = 0.5*(x0 + a/x0);

        while (Math.abs((xn-x0)/xn) >= eps){
            x0 = xn;
            xn = 0.5*(x0 + a/x0);
            count++;
        }
        System.out.println("Racine carrée de " + a + " est égale à :" + xn);
        System.out.println(count+"  Racine carrée de 2.0 (exacte)    :" + Math.sqrt(2));
        

    }
}
