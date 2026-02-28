
public class func {
	public static void main(String[] args) {
		
		int n;
		float m;
		 
		n = int_random();
		System.out.println("Le 1 resultat de int_random : " + n);

		n = int_random();
		System.out.println("Le 2 resultat de int_random : " + n);
		
		System.out.println("Le 3 resultat de int_random : " + int_random());

		
		m = fl_random();
		System.out.println("\n\nLe 1 resultat de fl_random : " + m);
		m = fl_random();
		System.out.println("Le 2 resultat de fl_random : " + m);

		
		System.out.println("\n\nLe 1 resultat de bool_random : " + bool_random());
		System.out.println("Le 2 resultat de bool_random : " + bool_random());
		System.out.println("Le 3 resultat de bool_random : " + bool_random());

		
		n = n_random(100);
		System.out.println("\n\nLe 1 resultat de n_random : " + n);
		
		System.out.println("Le 2 resultat de n_random : " + n_random(-20));
		
    }


    public static int int_random(){
		return (int)(Math.random()*20);
    }
    
    public static float fl_random(){
		return (float)(Math.random()*20);
    }
    
    public static boolean bool_random(){
		if (Math.random() < 0.5)
			return true;
		else
			return false;
    }
    
    public static int n_random(int n){
		return (int)(Math.random()*n);
    }
}

    



			


	


    










