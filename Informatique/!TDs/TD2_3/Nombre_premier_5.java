public class Nombre_premier_5 {
    public static void main(String[] args) {
        int n, i=2;
        boolean resultat=true;
        System.out.print("Entrer un entier positif : ");
        n = Lire.i();
        
        while (n <= 0){
            System.out.print("Entrer un entier positif : ");
            n = Lire.i();
        }

        //~ while (i <= n/2) {
            //~ if (n % i == 0) {
                //~ resultat = false;
                //~ System.out.println(i + " -> " + n);
                //~ break;
            //~ }
            //~ i++;
        //~ }
        
        
        for (i=2; i<= n/2; i++) {
            if (n % i == 0) {
                resultat = false;
                System.out.println(i + " -> " + n);
                break;
            }
            i++;
        }        
        
        
        if (resultat == true) {
            System.out.println(n + " -> C'est un nombre premier");
        } else {
            System.out.println(n + " -> Ce n'est pas un nombre premier");
        }
        
        
    }
}
