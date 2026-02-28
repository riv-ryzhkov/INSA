public class Modelettre {
    public static int[] Modelettre(int[] scoresjoueurs, String[] nomsjoueurs, String[] dictionnaire, int nombredemanche) {
        //intro de la manche
        try {Thread.sleep(1000);} catch (Exception e) {}
        System.out.println("\nCeci est une manche de Lettres");
        try {Thread.sleep(1000);} catch (Exception e) {}
        System.out.println(nomsjoueurs[nombredemanche%2] + " : Donnez le nombre de voyelles voulues"); //alterne quel joueur doit donner le nombre de voyelles en fonction du nombre de manche
        int nombrevoyelles = Lire.i();
        char[] Lettresdispo = Tiragelettresaleatoires.tiragelettresaleatoires(nombrevoyelles);
        System.out.println("Les 10 lettres que vous pouvez utiliser sont :");
        for (int i = 0; i < 10; i++) {
            try {Thread.sleep(500);} catch (Exception e) {} //affiche une lettre toutes les 0,5 sec
            System.out.print(Lettresdispo[i] + " ");  
        }
        try {Thread.sleep(500);} catch (Exception e) {}
        System.out.println("\nVous avez 30 secondes pour trouver une solution");
        try {
            Thread.sleep(30000); //attends les 30 sec de reflexion
        } catch (Exception e) {}
        String mot = "";
        boolean verifmot = false;
        for (int i = 0; i < 2; i++) {
            System.out.println(nomsjoueurs[i] + " quel mot as-tu trouvé ? (A donner sans les accents)");
            mot = Lire.S();
            if (Motvalable.Motvalable(mot, Lettresdispo)) { //verifie si le joueur a pu former ce mot avec les lettres dispos
                if (Verifmot.verifmot(mot, dictionnaire)) { //vérfie si ce mot existe
                    System.out.println("Ce mot existe vous gagnez " + mot.length() + " points"); 
                    scoresjoueurs[i] += mot.length(); //le score augmente du nombre de lettres utilisées
                } else {
                    System.out.println("Ce mot n'existe pas donc vous gagnez 0 point");
                }
            } else {
                System.out.println("Le mot proposé n'est pas valable vous gagnez 0 point");
            }
        }
        String meilleurmotpossible = Meilleurmotpossible.Meilleurmotpossible(Lettresdispo, dictionnaire); //trouve le meilleur mot
        if (!meilleurmotpossible.isEmpty()) { //verifie qu il y est un mot
            System.out.println("Avec ce tirage le meilleur mot qu'on pouvait obtenir était : " + meilleurmotpossible);
        } else {
            System.out.println("Ce tirage ne permettait pas de faire de mot");
        }
        return scoresjoueurs;
        }
}
