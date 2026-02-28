public class Tp2_exo2 {
    public static void main(String[] args) {
		
		float longueur, largeur, hauteur, dimension;
		int nombre;
		
        System.out.print("donner la longueur de la pièce : ");
        longueur = Lire.f();
        
        System.out.print("donner la largeur de la pièce : ");
        largeur = Lire.f();
        
        System.out.print("donner la hauteur de la pièce : ");
        hauteur = Lire.f();
        
        dimension = longueur * largeur * hauteur;
        
        if(dimension % 6 == 0){
			nombre = (int)dimension/6;
		}
		else{
			nombre = (int)dimension/6 + 1;
		}
		
        System.out.println("le nombre de radiateurs = " + nombre);
        
    }
    
}
