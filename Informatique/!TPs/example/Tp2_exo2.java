/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package tp1;

/**
 *
 * @author asamet01
 */
public class Tp2_exo2 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
        System.out.println("donner la longueur de la pièce");
        float longueur=Lire.f();
        System.out.println("donner la largeur de la pièce");
        float largeur=Lire.f();
        System.out.println("donner la hauteur de la pièce");
        float hauteur=Lire.f();
        float dimension=longueur*largeur*hauteur;
        int nbre=(int)dimension/6;
        System.out.println(nbre);
        
    }
    
}
