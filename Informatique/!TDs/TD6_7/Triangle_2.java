public class Triangle_2 {
    public static void main(String[] args) {
        int a, b, c;
        boolean result;
        
        System.out.print("donner a = ");
        a = Lire.i();
        
        System.out.print("donner b = ");
        b = Lire.i();
        
        System.out.print("donner c = ");
        c = Lire.i();
        
        result = triangle(a, b, c);
        System.out.println("=========================");
        if (result)
            System.out.println("le triangle existe!");
        else
            System.out.println("le triangle n'existe pas!");

    }

    public static boolean triangle(int a, int b, int c){

        if ((a*a == b*b + c*c) || (b*b == a*a + c*c) || (c*c == a*a + b*b))
            return true;
        else
            return false;
    }
}
