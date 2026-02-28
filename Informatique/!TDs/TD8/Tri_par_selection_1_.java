public class Tri_par_selection_1_ {
    public static void main(String[] args) {
        int indice, n, i;
        System.out.print(" donner la taille du tableau :");
        n = Lire.i();
        int[] NOTE = new int[n];

        saisie(NOTE, n);
        System.out.println("\n================================================================================");
        affiche(NOTE, n);
        System.out.println("\n--------------------------------------------------------------------------------");

        for (i=0; i<=n-2; i++){
            indice = min(NOTE , i, n);
            permut(NOTE, indice, i, n);
        }
        affiche(NOTE, n);
    }


    public static void saisie (int[] NOTE, int n){
        for (int i=0; i<n; i++){
            //~ System.out.print("donner une valeur NOTE[" + i + "]= ");
            //~ NOTE[i] = Lire.i();
            
            NOTE[i] = (int) (1 + Math.random()*99);
            
            
        }
    }


    public static int min(int[] NOTE, int debut, int n){
        int minimum = debut;
        for (int i = debut+1; i<n; i++){
            if (NOTE[i] < NOTE[minimum])
                minimum = i;
        }
        return minimum;
    }


    public static void permut(int[] NOTE, int ind1, int ind2, int n){
        int temp;
        System.out.println(NOTE[ind2] + " <-> " + NOTE[ind1]);
        affiche(NOTE, n);
        temp = NOTE[ind1];
        NOTE[ind1] = NOTE[ind2];
        NOTE[ind2] = temp;
    }


    public static void affiche(int[] NOTE, int n){
        for (int i=0; i<n; i++)
            System.out.print(NOTE[i] + " \t");
        System.out.println();
        System.out.println("...................................................................................................");
    }
}
