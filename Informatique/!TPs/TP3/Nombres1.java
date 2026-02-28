


public class Nombres1 {
    public static void main(String[] args) {
        int n, i, j;
        System.out.println("Entrez n : ");
        n = Lire.i();
        System.out.println("Entrez l'indice de la chifre à partir de la fin : ");
        i = Lire.i();
        for (j=0; j<i; j++){
			n = n/10;
		}
		System.out.print(" La chifre  "+i+" = "+(n%10));
	}
}

