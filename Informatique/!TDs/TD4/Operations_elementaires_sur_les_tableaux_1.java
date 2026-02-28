
public class Operations_elementaires_sur_les_tableaux_1 {
    public static void main(String[] args) {
        int[] T = new int[250];
        int taille, i;

        System.out.print("La taille du tableau : ");
        taille = Lire.i();
        
        for (i=0; i<taille; i++){
            System.out.print("donner T[" + i + "] : ");
            T[i] = Lire.i();
        }
        System.out.println("==================================");




        for (i=0; i<taille; i++)
            System.out.println("T[" + i + "] = " + T[i]);

        System.out.println("==================================");




        for (i=0; i<taille; i++)
            System.out.print(T[i] + " ");
        System.out.println("\n========================");





        float somme=0, produit=1, moyenne;
        for (i=0; i<taille; i++){
            somme += T[i];
            produit *= T[i];
        }
        moyenne = somme / taille;
        System.out.println("somme = " + somme);
        System.out.println("produit = " + produit);
        System.out.println("moyenne = " + moyenne);
        System.out.println("==================================");




        float min=T[0], max=T[0];
        for (i=0; i<taille; i++){
            if (T[i] < min)
                min = T[i];
            if (T[i] > max)
                max = T[i];
        }
        System.out.println("min = " + min);
        System.out.println("max = " + max);
        System.out.println("==================================");





        int temp;
        for (i=0; i<taille/2; i++){
            temp = T[i];
            T[i] = T[taille-1-i];
            T[taille-1-i] = temp;
        }

        for (i=0; i<taille; i++)
            System.out.print(T[i] + " ");
        System.out.println("\n========================");



        int elm, resultat=0, pos=-1;
        System.out.print("donner un element à rechercher: ");
        elm = Lire.i();
        for (i=0; i<taille; i++) {
            if (elm == T[i]) {
                resultat = 1;
                pos = i;
                break;
            }
        }

        if (resultat != 0){
            System.out.println("element se trouve à la position " + pos);
        }else {
            System.out.println("pas dans le tableau");
        }




    }
}
