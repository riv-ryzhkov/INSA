public class Permutation_de_deux_variables_4 {
    public static void main(String[] args) {
        

        
        float a, b, temp;
        
        System.out.print("donnez a = ");
        a = Lire.f();
        
        System.out.print("donnez b = ");
        b = Lire.f();
        
        temp = a;
        a = b;
        b = temp;
        
        System.out.println("a = " + a);
        System.out.println("b = " + b);
    }
}
