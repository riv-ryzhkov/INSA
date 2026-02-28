public class Tp1_2 {
    public static void main(String[] args) {
        float taille, poids, imc;
        char s;

        System.out.println("donner votre taille en mêtre : ");
        taille = Lire.f();
        
        System.out.println("donner votre poids en kg : ");
        poids = Lire.f();

        imc = poids / (taille*taille);
        
        System.out.println("donner votre sexe (m ou f): ");
        s = Lire.c();

        //~ if ((imc == 22.7 && s == 'm') || (imc == 22.4 && s == 'f')){
        if ((Math.abs(imc-22.7)<0.3 && s == 'm') || (Math.abs(imc-22.4)<0.3 && s == 'f')){
        
            System.out.println("L'IMC calculé est de " + imc + " il est normal");
        } else {
            System.out.println("L'IMC calculé est de " + imc + " il est anormal");
        }
    }
}
