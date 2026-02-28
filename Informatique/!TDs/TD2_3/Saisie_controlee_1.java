public class Saisie_controlee_1 {
    public static void main(String[] args) {
        int nombre;
        
        System.out.print("donner un entier :");
        nombre = Lire.i();
        
        while (nombre > 20 || nombre < 1){
            System.out.print("donner un entier :");
            nombre = Lire.i();
        }
        
        System.out.println("==========================");
        System.out.println("      le nombre = " + nombre);
        System.out.println("========= FIN ============");
    }
}
