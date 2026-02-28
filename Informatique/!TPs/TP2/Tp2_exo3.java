
public class Tp2_exo3 {
    public static void main(String[] args) {

        float a, b;
        
        System.out.print("a = ");
        a = Lire.f();
        
		System.out.print("b = ");
		b = Lire.f();
        
        if (a == 0 || b == 0)
			System.out.println("Le produit est nul");

		else if (a>0 && b>0 || a<0 && b<0)
            System.out.println("le produit est positif");
        else 
            System.out.println("le produit est negatif");
            
                
        if (a>b){
            System.out.println("a-b est positif");

        }else if (a<b)
            System.out.println("a-b est negatif");
        else
            System.out.println("a-b est nul");
    }

}
