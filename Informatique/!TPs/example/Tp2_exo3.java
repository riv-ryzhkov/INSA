
public class Tp2_exo3 {

    public static void main(String[] args) {

        float a=Lire.f();
        float b=Lire.f();
        
   
        
        if(a==0 && b==0 )
                System.out.println("produit et somme nuls");
        
        else if (a>0 & b>0){
                System.out.println("le produit est positif");
            if(a>b)
                System.out.println("a-b est positif");
            else
                System.out.println("a-b est negatif");
        }
        else if (a<0 & b<0){
                System.out.println("produit est positif");
            if(a>b)
                System.out.println("a-b est positif");
            else
                System.out.println("a-b est negatif");
        }
        else if (a>0 & b<0 ){
            System.out.println("le produit est négatif");
            System.out.println("a-b est positif");
        }
        else{ 
            
            System.out.println("le produit est negatif");
            System.out.println("a-b est negatif");
        }    
            
            }
    
    
}
