public class Modechiffre {
    public static int[] modechiffre(int[] scoresjoueurs, String[] nomsjoueurs) {
    int nombres[] = GenerateurValeursAleatoires.choisirValeursAleatoires(); //génère les nombres à utiliser
    int cible = GenerateurNombrecible.genererNombrecible(); //génère le nombre cible
    String chemin = "";
    //intro de la manche
    try {Thread.sleep(500);} catch (Exception e) {}
    System.out.println("\nCeci est une manche de chiffre");
    try {Thread.sleep(1000);} catch (Exception e) {}
    System.out.println("le nombre à atteindre est " + cible);
    try {Thread.sleep(1000);} catch (Exception e) {}
    System.out.println("Les 6 nombres que vous pouvez utiliser sont :");
    try {Thread.sleep(1000);} catch (Exception e) {}
    for (int i = 0; i < 6; i++) {
        try {Thread.sleep(500);} catch (Exception e) {} //affiche un nombre toutes les 0,5 sec
        System.out.print(nombres[i] + " ");
    }
    try {Thread.sleep(500);} catch (Exception e) {}
    System.out.println("\nVous avez 30 secondes pour trouver une solution ou se rapprocher le plus possible de la cible");
    try {
        Thread.sleep(30000); //attends les 30 sec de reflexion
    } catch (Exception e) {}
    for (int i = 0; i < 2; i++) {
        scoresjoueurs[i] = Calculjoueur.calculjoueur(scoresjoueurs[i], nomsjoueurs[i], nombres, cible); //demande a chaque joueur son résulta
    }
    System.out.println("Solutions :");
    String resultat = CalculateurNombreCible.atteindreCible(nombres, cible); 
    System.out.println(resultat); //indique la solution si elle existe
    return scoresjoueurs;  
    }
}
