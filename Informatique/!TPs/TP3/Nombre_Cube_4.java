public class Nombre_Cube_4 {
    public static void main(String[] args) {
        
        int a, b, c;
        
        for (int i = 2; i<1000; i++){
            c = i % 10;
            b = (i / 10) % 10;
            a = i / 100;
            if (i == a * a * a + b * b * b + c * c * c)
                System.out.println(i);
        }
    }
}
