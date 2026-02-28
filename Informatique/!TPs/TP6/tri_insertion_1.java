
public class tri_insertion_1 {
	public static void main(String[] args) {
		
		System.out.print("donnez la taille du tableau : ");
		int n = Lire.i();
		int[] Tab = new int[n];

		saisie(Tab,n);
		
		System.out.println("\n le tableau:  ");
		System.out.println("========================================");
        System.out.println();

		int pos, val;
        for(int i=1; i<n; i++){
            val = Tab[i];
            pos = recherche_position(Tab,  i, val);
            decaler( Tab, pos, i, n);
			Tab[pos] = val;
        }
        
        System.out.println("Le tableau trie :");
        affiche(Tab,n);
    }


    public static void saisie(int[] T, int n){
		for(int i=0; i<n; i++)
			T[i] = (int)(Math.random()*100);
    }

    public static void affiche(int[] T, int n){
         for(int i=0; i<n; i++)
             System.out.print(T[i]+" | ");
		System.out.println();
	}


    public static int recherche_position(int[] T, int pos, int val){
        int i=0;
        while(T[i]<val && i<=pos){
            i++;
        }
        return (i);
    }

    public static void decaler(int[] T, int pos1, int pos2, int n){
		affiche(T, n);
		System.out.println(pos1 + " <-- " + pos2 + " (" + T[pos2] + ")");
        for(int i=pos2; i>=pos1+1; i--){
            T[i] = T[i-1];
        }
    }


}
			


	


    







	//~ public static void main(String[] args) {

		//~ int pos, val;
		
		//~ System.out.print("donnez la taille du tableau : ");
		//~ int n = Lire.i();
		
		//~ int[] Tab = new int[n];

		//~ saisie(Tab,n);
		
		//~ System.out.println("\nle tableau:  ");
        //~ affiche(Tab,n);

        //~ for(int i=1; i<n; i++){
            //~ val = Tab[i];
            //~ pos = recherche_position(Tab,  i, Tab[i]);
            
        //~ System.out.println("\n\n===================================");         
        //~ affiche(Tab,n);
        
        //~ decaler( Tab, pos, i, n);
        //~ System.out.println();
        //~ affiche(Tab,n);
        
        //~ System.out.print("     " + val);
        //~ Tab[pos] = val;
        //~ System.out.println();
        //~ affiche(Tab,n);
        
        //~ }
        
        //~ System.out.println("\n\nLe tableau trié :");
        //~ affiche(Tab,n);
    //~ }

//~ }
