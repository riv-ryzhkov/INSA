

public class TP1a {
	
	public static void main (String[] args) {
		int annee;
		
		System.out.print("annee =");
		annee = Lire.i();
		
		if (annee%4 == 0 && annee%100 != 0 || annee%400 == 0)
			System.out.println("année est bissextile");
		else
			System.out.println("année n'est pas bissextile");
		
		
		
	}
}

