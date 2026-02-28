
public class Min_et_max_2 {
    public static void main(String[] args) {
        int rang_min=1, rang_max=1, rang=1, min, max, n;
        
        System.out.print("donnez un entier n ou 0 = ");
        n = Lire.i();
        
        min = n;
        max = n;
        
        while (n != 0){
			
            if (n<min){
                min = n;
                rang_min = rang;
            } else if (n>max) {
                max = n;
                rang_max = rang;
            }
            
            System.out.print("donnez un entier n ou 0 = ");
            n = Lire.i();
            rang++;
        }
        
        System.out.println("minimum = " + min);
        System.out.println("rang de minimum = " + rang_min);
        System.out.println("maximum = " + max);
        System.out.println("rang de maximum = " + rang_max);
    }
}
