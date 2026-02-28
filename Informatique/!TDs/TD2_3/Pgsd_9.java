public class Pgsd_9 {
    public static void main(String[] args) {
        int a, b;
        
        System.out.print("Entrer la valeur de A : ");
        a = Lire.i();
        
        System.out.print("Entrer la valeur de B : ");
        b = Lire.i();
        
        System.out.println("\nPGSD de " + a + " et " + b + " :\n");

        while (a != b){

            if (a < b) {
                b = b - a;
            }else{
                a = a - b;
            }
			System.out.println("A = " + a + "  B = " + b);
        }
        System.out.println("\nPGSD = " + a);
    }
}
