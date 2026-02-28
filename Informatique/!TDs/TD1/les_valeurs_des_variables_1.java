public class les_valeurs_des_variables_1 {
    public static void main(String[] args) {
        int a, b, c;
        
        a = 5;
        b = 2;
        c = a * b + 5;
        b = a + b - 3;
        a = c;

        //~ System.out.println("a = " + a);
        //~ System.out.println("b = " + b);
        //~ System.out.println("c = " + c);

        System.out.println("La variable A vaut " + a + " !");
        System.out.println("La variable B vaut " + b + " et la variable C vaut " + c + ".");
    }
}
