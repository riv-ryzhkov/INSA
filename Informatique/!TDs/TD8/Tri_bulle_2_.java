public class Tri_bulle_2_ {
    public static void main(String[] args) {

        System.out.print(" donner la taille du tableau :");
        int n = Lire.i();
        int[] tab = new int[n];

        saisie(tab, n);
        
        System.out.println("============================");
        affiche(tab, n);
        System.out.println("-----------------------------");

        //~ while (!verifier_trier(tab, n)){
        while (verifier_trier(tab, n) == false){
            for (int i=1; i<n; i++){
                if (tab[i]<tab[i-1]){
                    permut(tab, i, i-1);
					affiche(tab, n);
				    System.out.println(".......................................");
            }
		}
		affiche(tab, n);
		System.out.println("verification");
        }
        System.out.println("*******************");
        affiche(tab, n);



    }

    public static void saisie (int[] tab, int n){
        for (int i=0; i<n; i++){
            //~ System.out.print("donner une valeur tab[" + i + "]= ");
            //~ tab[i] = Lire.i();
            
            tab[i] = (int) (1 + Math.random()*99);
        }
    }


    public static boolean verifier_trier(int[] tab, int n){
        int i = 0;
        while (i<n-1 && tab[i]<tab[i+1])
            i++;
        //~ return i>=n-2;
        if (i>=n-2)
            return true;
        else
            return false;
    }


    public static void permut(int[] tab, int ind1, int ind2){
        int temp;
        temp = tab[ind1];
        tab[ind1] = tab[ind2];
        tab[ind2] = temp;
    }


    public static void affiche(int[] tab, int n){
        for (int i=0; i<n; i++)
            System.out.print(tab[i] + " \t");
        System.out.println();
    }
}
