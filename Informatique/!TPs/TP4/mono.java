
public class mono {
    public static void main(String[] args) {
		
        int n, x=0, y=0, i;

        System.out.print("donner la taille des deux tableau: ");
        n = Lire.i();

        int[] T = new int[n];
        int[] TP = new int[n];
        int[] TN = new int[n];

		for (i=0; i<n; i++){
			T[i] = (int) (Math.random() * 20 - 10);
			System.out.print(T[i] + "  ");
		}
			
		


















        //~ System.out.print("\n\ndonnez  T[0] =  ");
        //~ T[0] = Lire.i();
        
        //~ System.out.print("\n\nT[0] = " + T[0]);
        
        }
    }

