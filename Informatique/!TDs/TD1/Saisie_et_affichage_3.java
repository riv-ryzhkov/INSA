public class Saisie_et_affichage_3 {
    public static void main(String[] args) {

        String nom, prenom;
        
        System.out.print("donnez nom : ");
        nom = Lire.S();
        
        System.out.print("donnez prenom :");
        prenom = Lire.S();
        
        System.out.println("Bonjour, " + prenom + " " + nom + "!");
    }
}
