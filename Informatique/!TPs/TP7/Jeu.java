import java.util.Arrays;

public class Jeu {
    public static void main(String[] args) {
		
		System.out.print("entrez le nombre de jeux : ");
		int n_jeux = Lire.i();
        int user_count=0, ord_count=0;
        
        int[] user = new int[n_jeux];
        int[] ord = new int[n_jeux];

        System.out.print("choisissez le jeu (1-ord/user; 2-user/ord) : ");
        int jeux = Lire.i();
        
        if (jeux == 1){
            for (int i=0; i<n_jeux; i++)
                user[i] = ord_sage();
            for (int i=0; i<n_jeux; i++)
                ord[i] = user_sage();
        } 
        else if (jeux == 2) {
            for (int i=0; i<n_jeux; i++)
                ord[i] = user_sage();
            for (int i=0; i<n_jeux; i++)
                user[i] = ord_sage();
        }
        else
            System.out.println("GAME OVER! (((");



        for (int i=0; i<n_jeux; i++)
            user_count += user[i];
        for (int i=0; i<n_jeux; i++)
            ord_count += ord[i];

        System.out.println("-----------------------------------------");
        System.out.println("\n\nLe RESULTAT:");
        System.out.print("\nL'utilisateur : ");
        affiche(user, n_jeux);
        System.out.print(" --> " + user_count);
        System.out.print("\nL'ordinateur : ");
        affiche(ord, n_jeux);
        System.out.print(" --> " + ord_count);
        System.out.println("\n==========================================");
        
        if(user_count<=ord_count)
            System.out.println("l'utilisateur a gagne ! BRAVO!!!!!!!");
        else
            System.out.println("L'ordinateur a gagne ! Désolé...");
    }


    public static void affiche(int[] T, int n){
         System.out.print(T[0]);
         for(int i=1; i<n; i++)
             System.out.print(" + "+T[i]);
	}



    public static int user_choisir(){
        System.out.print("Donnez le nombre (1...100) : ");
        return Lire.i();
    }


    public static char usr_verifier(){
        System.out.println("donnez une réponse ('=', '<', '>' : ");
        return Lire.c();
    }


    //~ l’ordinateur est le sage et vous êtes le devin.
    public static int ord_sage(){
        int secret_num = (int) (1+ Math.random() * 99);
        int num = user_choisir();
        int count = 1;
        while (num != secret_num){
            if (num < secret_num)
                System.out.println("le nombre à découvrir est plus grand que le nombre proposé >>>>>");
            else {
                System.out.println("le nombre à découvrir est plus petit que le nombre proposé <<<<<");
            }
            num = user_choisir();
            count++;
        }
        System.out.println("le nombre est découvert!");
        System.out.println("le nombre de coups = " + count);
        return count;
    }


    //~ vous êtes le sage et l’ordinateur est le devin.
    public static int user_sage(){   
        int count = 0;
        System.out.println("choisissez un nombre que le devin doit découvrir (1...100)!");
        int gauche = 1; // Index de gauche
        int droite = 100; // Index de droite
        char target = '<';

        while (gauche <= droite && target != '=') {
            int milieu = gauche + (droite - gauche) / 2; // Calculer l'index du milieu

            // Vérifier si la valeur recherchée est présente à l'index du milieu
            System.out.print("L'ordinateur choisit le nombre : " + milieu + "\n");
            count++;
            target = usr_verifier();
            if (target == '<')
                droite = milieu - 1;
            else if (target == '>') 
                gauche = milieu + 1;
            else if (target == '=')
                System.out.println("Votre nombre est = " + milieu);
            else
                System.out.println("Votre réponse n'est pas correcte!");
        }
        System.out.println("le nombre est découvert!");
        System.out.println("le nombre de coups = " + count);
        return count;
    }
}
