public class Trinome_du_second_degre_3 {
    public static void main(String[] args) {
        int a, b, c;
        float d;
        System.out.print("donner a = ");
        a = Lire.i();
        System.out.print("donner b = ");
        b = Lire.i();
        System.out.print("donner c = ");
        c = Lire.i();
        d = delta(a, b, c);
        affiche(a, b, d);
    }

    public static float delta(float a, float b, float c){
        return (b * b - 4 * a * c);
    }

    public static void affiche(float a, float b, float resultat){
        System.out.println("---------------------------------");
        if (resultat < 0)
            System.out.println("pas de solution dans R");
        else if (resultat == 0) {
            System.out.println("x1 = x2 = " + (-b/(2*a)));
        }
        else{
            System.out.println("x1 = " + (-b-Math.sqrt(resultat)/(2*a)));
            System.out.println("x2 = " + (-b+Math.sqrt(resultat)/(2*a)));
        }
    }
}
