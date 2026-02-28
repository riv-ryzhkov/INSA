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
public class TP2_exo1 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
         System.out.println("donner une année");
        int annee=Lire.i();
        if((annee%4==0 & annee%100!=0) | (annee%400==0))
        {
        System.out.println("annee bissextile");
        }
        else
            System.out.println("annee non bissextile");
            
    }
    
}
