
public class Dicho_2 {
    public static void main(String[] args) {
		
        int i, compt=1;
        
        System.out.print("donnez la taille du tableau : ");
        int n = Lire.i();
        
        int[] T = new int[n];
        
        //generer aleatoirement le tableau trié
        T[0] = 1;
        System.out.print("\n\n! " + T[0] + " ! ");
        for(i=1; i<n; i++){
			T[i] = T[i-1] + (int)(i + Math.random()*5);
			System.out.print(T[i] + " ! ");
        }
        
        System.out.print("\n\n\ndonnez un elt à recherche : ");
        int elt = Lire.i();
        
        int milieu = (n-1)/2;
        int debut = 0;
        int fin = n-1;
        
        while (T[milieu] != elt && fin > debut){
			compt++;
			if (elt > T[milieu]){
				debut = milieu + 1;
			}
			else if (elt < T[milieu]){
				fin = milieu - 1;
			}
			
			milieu = (debut + fin) / 2;
        }
        
       if (T[milieu] == elt){
			System.out.println("\n\nelement à la position "+ milieu + ".     Compt = " + compt);
        }
        else{
			System.out.println("\n\nelement pas dans le tableau.    Compt = " + compt);
        }
    }
    
}
