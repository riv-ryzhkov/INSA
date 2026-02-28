import java.util.Arrays;

public class occurrence_3 {
    public static void main(String[] args) {
        int n, x, count=0, i;

        System.out.print("donner la taille des deux tableau: ");
        n = Lire.i();

        int[] T = new int[n];

        for (i=0; i<n; i++)
            T[i] = (int) (Math.random() * 10);

        System.out.print("donner X : ");
        x = Lire.i();

        for (i=0; i<n; i++){
            if (T[i] == x)
                count++;
        }

        System.out.println("===============================");
        System.out.println(Arrays.toString(T));
        System.out.println("===============================");
        System.out.println(x + " apparaît " + count + " fois dans la matrice");

    }
}
