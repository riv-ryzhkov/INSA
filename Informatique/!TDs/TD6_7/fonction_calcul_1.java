public class fonction_calcul_1 {
    public static void main(String[] args) {
        int a, k;
        for (k=-2; k<=2; k++) {
            a = calcul(k);
            System.out.println("a = " + a);
        }
    }

    public static int calcul(int x){
        int y;
        y = x * x;
        return y;
    }
}
