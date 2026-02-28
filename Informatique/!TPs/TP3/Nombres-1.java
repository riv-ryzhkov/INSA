public class Nombres-1 {
    public static void main(String[] args) {
        int n, i;
        System.out.println("Entrez n : ");
        n = Lire.i();
                System.out.println("Entrez le numero de la chifre à partir de la fin : ");
        i = Lire.i();
        
		System.out.print(" La chifre  "+i+" = "+(n/(i*10)%10);

		}
        
    }
}
