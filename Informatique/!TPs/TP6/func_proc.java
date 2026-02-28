
public class func_proc {
	public static void main(String[] args) {
		
	
		int n = taille();
		
		System.out.println("la taille du tableau : " + n);
		
		
		
		
		
		
		int[] Tab = new int[n];

		saisie(Tab,n);
		
		System.out.println("\n\n===========le tableau:=============================");


        affiche(Tab,n);
        System.out.println("====================================================");
        System.out.println();

    }


    public static int taille(){
		return (int)(5 + Math.random()*15);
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

}

    



			


	


    










