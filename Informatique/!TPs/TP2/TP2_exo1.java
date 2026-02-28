

public class TP2_exo1 {
    public static void main(String[] args) {
        int annee;
        
        System.out.print("donner une année : ");
        annee = Lire.i();
        
        if(annee % 4 == 0 && annee % 100 != 0 || (annee % 400 == 0)){
        	System.out.println("annee bissextile");
        }else{
            System.out.println("annee non bissextile");
		}
	}
}
