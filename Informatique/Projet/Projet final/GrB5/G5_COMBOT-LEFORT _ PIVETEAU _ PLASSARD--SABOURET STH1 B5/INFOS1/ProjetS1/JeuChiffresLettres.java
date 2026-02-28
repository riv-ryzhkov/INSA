import java.util.ArrayList;

public class JeuChiffresLettres {
    private Joueur joueur1;
    private Joueur joueur2;
    private ModeChiffres modeChiffres;
    private ModeLettres modeLettres;
    private int nombreManches;
    private Chronometre chronometre;

    public JeuChiffresLettres() {
        this.modeChiffres = new ModeChiffres();
        this.modeLettres = new ModeLettres();
        this.chronometre = new Chronometre();
    }

    public void demarrerJeu() {
        System.out.println("Bienvenue au jeu Des Chiffres et Des Lettres !");
        
        System.out.print("Combien de manches souhaitez-vous jouer ? ");
        this.nombreManches = Lire.i();
        
        System.out.print("Temps souhaité pour le mode Chiffres (en secondes) : ");
        long tempsChiffres = Lire.i() * 1000;
        
        System.out.print("Temps souhaité pour le mode Lettres (en secondes) : ");
        long tempsLettres = Lire.i() * 1000;
        
        System.out.print("Entrez le nom du premier joueur : ");
        String nomJoueur1 = Lire.S();
        this.joueur1 = new Joueur(nomJoueur1);
        
        System.out.print("Entrez le nom du deuxième joueur : ");
        String nomJoueur2 = Lire.S();
        this.joueur2 = new Joueur(nomJoueur2);
        
        for (int manche = 1; manche <= nombreManches; manche++) {
            System.out.println("\nManche " + manche);
            
            if (manche % 2 == 1) {
                jouerMancheChiffres(tempsChiffres);
            } else {
                jouerMancheLettres(tempsLettres);
            }
            
            afficherScores();
            System.out.println("******************************************************************************");
        }
        
        determinerVainqueur();
    }

    private void jouerMancheChiffres(long tempsLimite) {
        System.out.println("Mode Chiffres");
        modeChiffres.genererNombres();
        System.out.println("Nombre cible : " + modeChiffres.getNombreCible());
        System.out.println("Nombres disponibles : " + modeChiffres.getNombresDisponiblesString());

        jouerTourChiffres(joueur1, tempsLimite);
        jouerTourChiffres(joueur2, tempsLimite);
    }

    private void jouerTourChiffres(Joueur joueur, long tempsLimite) {
        System.out.println(joueur.getNom() + ", c'est à vous (" + (tempsLimite/1000) + " secondes maximum)");
        System.out.println("Entrez vos calculs étape par étape sous la forme : nombre1 operateur nombre2");
        System.out.println("Exemple : 5 * 2");
        System.out.println("Tapez '=' quand vous avez terminé");
        
        chronometre.demarrer();
        ArrayList<Integer> nombresDisponibles = new ArrayList<>();
        for (int nombre : modeChiffres.getNombresDisponibles()) {
            nombresDisponibles.add(nombre);
        }
        
        int resultatFinal = 0;
        
        while (true) {
            if (chronometre.getTempsEcoule() > tempsLimite) {
                System.out.println("Temps écoulé !");
                return;
            }
            
            System.out.print("Calcul (ou '=' pour terminer) : ");
            String etape = Lire.S();
            
            if (etape.equals("=")) {
                break;
            }
            
            String[] elements = etape.split(" ");
            if (elements.length == 3) {
                try {
                    int nombre1 = Integer.parseInt(elements[0]);
                    int nombre2 = Integer.parseInt(elements[2]);
                    String operateur = elements[1];
                    
                    if (!nombresDisponibles.contains(nombre1) || !nombresDisponibles.contains(nombre2)) {
                        System.out.println("Nombres non disponibles !");
                        continue;
                    }
                    
                    nombresDisponibles.remove(Integer.valueOf(nombre1));
                    nombresDisponibles.remove(Integer.valueOf(nombre2));
                    
                    switch (operateur) {
                        case "+": resultatFinal = nombre1 + nombre2; break;
                        case "-": resultatFinal = nombre1 - nombre2; break;
                        case "*": resultatFinal = nombre1 * nombre2; break;
                        case "/": 
                            if (nombre2 == 0) {
                                System.out.println("Division par zéro impossible!");
                                continue;
                            }
                            resultatFinal = nombre1 / nombre2; 
                            break;
                        default:
                            System.out.println("Opérateur non valide");
                            continue;
                    }
                    nombresDisponibles.add(resultatFinal);
                    System.out.println("= " + resultatFinal);
                    System.out.println("Nombres disponibles : " + nombresDisponibles);
                    
                } catch (NumberFormatException e) {
                    System.out.println("Format invalide. Utilisez : nombre1 operateur nombre2");
                }
            } else {
                System.out.println("Format invalide. Utilisez : nombre1 operateur nombre2");
            }
            
        }
        
        chronometre.arreter();
        int points = modeChiffres.calculerPoints(resultatFinal);
        joueur.ajouterPoints(points);
        System.out.println("Points gagnés : " + points);
        System.out.println("");
    }

    private void jouerMancheLettres(long tempsLimite) {
        System.out.println("Mode Lettres");
        modeLettres.genererLettres();
        System.out.println("Lettres disponibles : " + modeLettres.getLettresDisponiblesString());

        jouerTourLettres(joueur1, tempsLimite);
        jouerTourLettres(joueur2, tempsLimite);
        
        String motLePlusLong = modeLettres.trouverMotLePlusLong();
        System.out.println("\nLe mot le plus long possible était : " + motLePlusLong + 
                          " (" + motLePlusLong.length() + " lettres)");
    }

    private void jouerTourLettres(Joueur joueur, long tempsLimite) {
        System.out.println(joueur.getNom() + ", c'est à vous (" + (tempsLimite/1000) + " secondes maximum) :");
        chronometre.demarrer();
        String mot = Lire.S();
        long tempsEcoule = chronometre.getTempsEcoule();
        chronometre.arreter();

        if (tempsEcoule > tempsLimite) {
            System.out.println("Temps écoulé !");
            return;
        }

        if (modeLettres.verifierMot(mot)) {
            int points = mot.length();
            joueur.ajouterPoints(points);
            System.out.println("Mot valide ! Points gagnés : " + points);
        } else {
            System.out.println("Mot non valide. 0 point.");
        }
    }

    private void afficherScores() {
        System.out.println("Scores :");
        System.out.println(joueur1.getNom() + " : " + joueur1.getScore());
        System.out.println(joueur2.getNom() + " : " + joueur2.getScore());
    }

    private void determinerVainqueur() {
        System.out.println("\nFin du jeu !");
        if (joueur1.getScore() > joueur2.getScore()) {
            System.out.println("Le vainqueur est " + joueur1.getNom() + " avec " + joueur1.getScore() + " points !");
        } else if (joueur2.getScore() > joueur1.getScore()) {
            System.out.println("Le vainqueur est " + joueur2.getNom() + " avec " + joueur2.getScore() + " points !");
        } else {
            System.out.println("Égalité ! Les deux joueurs ont " + joueur1.getScore() + " points.");
        }
    }

    public static void main(String[] args) {
        JeuChiffresLettres jeu = new JeuChiffresLettres();
        jeu.demarrerJeu();
    }
}
