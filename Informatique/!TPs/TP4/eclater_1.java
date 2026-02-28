
public class eclater_1 {
    public static void main(String[] args) {
        int n, x=0, y=0, i;

        System.out.print("donner la taille des deux tableau: ");
        n = Lire.i();

        int[] T = new int[n];
        int[] TP = new int[n];
        int[] TN = new int[n];

        System.out.println("\n\n============== T ===========================  " + n);
        for (i=0; i<n; i++){
            T[i] = (int) (Math.random() * 20 - 10);
            System.out.print(T[i]+" ");
		}
 
        for (i=0; i<n; i++){
            if (T[i] > 0){
                TP[x] = T[i];
                x++;
            }else if (T[i] < 0){
                TN[y] = T[i];
                y++;
            }else{
				TP[x] = T[i];
                x++;
				TN[y] = T[i];
                y++;
			} 
        }

        System.out.println("\n\n\n============== TP ===========================  " + x);
        for (i=0; i<x; i++)
            System.out.print(TP[i] + " ");

        System.out.println("\n\n\n============== TN ===========================  " + y);
        for (i=0; i<y; i++)
            System.out.print(TN[i] + " ");
        }
    }

