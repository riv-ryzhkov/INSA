


public class loterie {
	
	public static void remplir (int[] tab1, int n){
		
		for (int i=0; i<n;i++){
			tab1[i]=i+1;			
			}
		
		}
	
	public static int tirer(int[] tab1, int n){
		int tirage = 0;
		while (tirage==0){
			tirage =  tab1[((int)(Math.random()*n))+1];
			}
		return tirage;
		}
	
	public static void zero(int[]tab1,int ind){
		
		tab1[ind]=0;
		
		}
	
	public static void affiche(int[]tab2,int m){
		for(int i=0; i<m;i++){
			System.out.println(tab2[i]);	
					}
				}
	
	public static void main (String[] args) {
		int n,m,tire;
		int[]tab1,tab2;
		System.out.println("Donner le nombre de boules");
		n = Lire.i();
		System.out.println("Donner le nombre de tirages");
		m = Lire.i();
		tab1 = new int[n];
		tab2 = new int[m];
		remplir(tab1, n);
		for(int i=0;i<m;i++){
			tire=tirer(tab1,n  );
			tab2[i]=tire;
			zero(tab1,tire-1);
			}
		affiche(tab2,m);	
			
	}
}

