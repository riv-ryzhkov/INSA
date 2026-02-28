import java.util.Arrays;

public class eclater_4 {
    public static void main(String[] args) {


        int n, x=0, y=0, i;

        System.out.print("donner la taille des deux tableau: ");
        n = Lire.i();

        int[] T = new int[n];
        int[] TP = new int[n];
        int[] TN = new int[n];

        for (i=0; i<n; i++)
            T[i] = (int) (Math.random() * 10 - 5);

        System.out.println("================================================");
        System.out.println(Arrays.toString(T));

        for (i=0; i<n; i++){
            if (T[i] < 0){
                TN[x] = T[i];
                x++;
            } else if (T[i] > 0) {
				TP[y] = T[i];
                y++;
				}
            
            else{
                TP[y] = T[i];
                y++;
                TN[x] = T[i];
                x++;
            }
        }

        System.out.println("\n============== TP ==================");
        for (i=0; i<y; i++)
            System.out.print(TP[i] + " ");
        System.out.println("\n============== TN ==================");
        for (i=0; i<y; i++)
            System.out.print(TN[i] + " ");

        }
    }

