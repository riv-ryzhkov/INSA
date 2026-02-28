
public class proc {
	public static void main(String[] args) {
		
		my_print();
		
		salut("Pier");
		
		salut(Lire.S());

		 
		my_affiche();
		my_affiche();


		int n;
		
		System.out.print("\nDonnez n : ");
		n = Lire.i();
		n_affiche(n);

		System.out.print("\nDonnez n : ");
		n = Lire.i();
		n_affiche(n);
		
		my_affiche();
		n_affiche(20);
    }
   
    public static void my_print(){
		System.out.print("Hello, world!");
		System.out.println("\n");
    }
    
    public static void salut(String name){
		System.out.print("Salut, " + name + "!");
		System.out.println("\n");
    }
    
  
  
  
  
    
    public static void n_affiche(int n){
		for (int i=0; i<n; i++)
			System.out.print(":-) ");
		System.out.println("\n");
    }
    
    public static void my_affiche(){
		for (int i=0; i<5; i++)
			System.out.print("<=> ");
		System.out.println("\n");
    }
    


}

    



			


	


    










