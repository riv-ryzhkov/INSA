// import java.lang.reflect.Array;
import java.util.Arrays;

public class Union_intersection_2 {
    public static void main(String[] args) {
        int n, i;

        System.out.print("donner la taille des deux tableau: ");
        n = Lire.i();

        int[] T1 = new int[n];
        int[] T2 = new int[n];
        int[] Union = new int[2*n];
        int[] Inter = new int[n];

        System.out.println("donner les elements de T1 : ");
        for (i=0; i<n; i++){
            System.out.print("T1[" + i + "] = ");
            T1[i] = Lire.i();
        }

        System.out.println("\ndonner les elements de T2 : ");
        for (i=0; i<n; i++){
            System.out.print("T2[" + i + "] = ");
            T2[i] = Lire.i();

            Union[i] = T1[i];
        }


        System.out.println("================================");
        System.out.println(Arrays.toString(T1));
        System.out.println(Arrays.toString(T2));


        int j=0, k=0, m=n;
        for (i=0; i<n; i++){
            j = 0;
            while (j<n && T2[i] != T1[j])
                j++;
            if (j>=n){
                Union[m] = T2[i];
                m++;
            }else {
                Inter[k] = T2[i];
                k++;
            }
        }


        System.out.println("========= Inter =======================");
        for (i=0; i<k; i++)
            System.out.print(Inter[i] + " ");
        System.out.println("\n======= Union =========================");
        for (i=0; i<m; i++)
            System.out.print(Union[i] + " ");
        System.out.println("\n=======================================");

    }
}
