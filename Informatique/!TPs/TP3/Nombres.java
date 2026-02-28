public class Nombres {
    public static void main(String[] args) {
        int n, a, b, c;
        System.out.println("Entre n : ");
        n = Lire.i();
        
        while(n>0){
			
			System.out.print(n%10+" -> ");
			n /= 10;
		}
        
    }
}
