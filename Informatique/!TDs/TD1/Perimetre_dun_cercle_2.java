public class Perimetre_dun_cercle_2 {
    public static void main(String[] args) {
        final float PI = 3.14f;
        float r, p, s;
        
        System.out.print("Entrez le rayon du cercle : ");
        r = Lire.f();
        
        p = 2 * PI * r;
        s = PI * r * r;
        
        System.out.println("Périmètre = " + p + "   Surface = " + s);

    }
}
