
public class Frequence_5 {

	public static void main(String[] args) {

		int i, j, k, compt;

		System.out.println("La taille de la matrice :");
		int n = Lire.i();
		int m = Lire.i();
		
		int [][] Mat = new int [n][m];
		int [] freq = new int [20];
		
		System.out.print("donnez la fréquence minimale : ");
		int frequence = Lire.i();
		
		int taille = 0;
		for(i=0;i<n;i++) {
			for(j=0;j<m;j++) {
				Mat[i][j] = (int) (Math.random()*20);
//				vérifier si un élément Mat[i][j] est dans un tableau freq
				k = 0;
				while (k<taille && Mat[i][j] != freq[k])
					k++;
				if(k >= taille) {
					freq[taille] = Mat[i][j];
					taille++;
				}
			}
		}
		
		System.out.println("Voci votre matrice");
		for(i=0;i<n;i++) {
			for(j=0;j<m;j++) {
				System.out.print(Mat[i][j]+" \t");
			}
			System.out.println();
		}

		System.out.println("====================================");
		System.out.println("Les éléments ");
		for(i=0;i<taille;i++) {
			System.out.print(freq[i]+ " ");
		}
		System.out.println("\n====================================");
		
//		compter combien de fois un élément est présent dans un tableau
		for(k=0; k<taille; k++) {
			compt = 0;
			for (i=0; i<n; i++) {
				for(j=0; j<m; j++) {
					if(Mat[i][j] == freq[k])
						compt++;
				}
			}
			
			if(compt<frequence) {
				for(int l=k; l<taille-1; l++) {
					freq[l] = freq[l+1];
				}
				taille--;
				k--;
			}
		}
		
		System.out.println();
		
		System.out.println("Les éléments fréquents :");
		for(i=0; i<taille; i++) {
			System.out.print(freq[i]+ " ");
		}
	}
}
