public class Nombres_parfaits_8 {
    public static void main(String[] args) {
		
        int i, j, somme;
        
        for (i=1; i<=1000; i++){
            somme = 0;
            for (j=1; j<=(i/2); j++){
                if(i % j == 0){
                    somme += j;
				}
            }
            if (somme == i)
                System.out.println(i + "\t - est un nombre parfait");
        }
    }
}
