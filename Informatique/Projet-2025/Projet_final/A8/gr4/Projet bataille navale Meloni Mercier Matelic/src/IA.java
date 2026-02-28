import java.util.ArrayList;
import java.util.List;
import java.util.Random;
import java.util.Stack;

public class IA extends Joueur {
    private Random random = new Random();
    private boolean modeExpert;
    private List<Coordonnee> tirsEffectues = new ArrayList<>(); // liste qui enregistre les tirs effectués
    private Stack<Coordonnee> ciblesPotentielles = new Stack<>(); // Pour l'algorithme de Chasse-Ciblage

    /* Constructeur */
    public IA(boolean modeExpert) {
        //child de joueur
        super("Ordinateur (" + (modeExpert ? "Expert" : "Facile") + ")"); // def le nom du child, if modeExpert == True : "Ordinateur (Expert)" else ...
        this.modeExpert = modeExpert;
    }

    /**
     * Placement automatique des navires (Aléatoire pour les deux modes)
     */
    @Override
    public void placerNavires() {
        for (Navire n : flotte) {
            boolean place = false;
            while (!place) {
                int x = random.nextInt(10);
                int y = random.nextInt(10);
                boolean horizontal = random.nextBoolean();

                if (grille.peutPlacer(x, y, n.getTaille(), horizontal)) {
                    grille.placer(n, x, y, horizontal);
                    place = true;
                }
            }
        }
    }

    /**
     * Logique de tir de l'IA
     */
    @Override
    public Coordonnee choisirCible() {
        Coordonnee cible;

        if (modeExpert && !ciblesPotentielles.isEmpty()) {
            // MODE CIBLAGE : On tire sur les cases adjacentes à un succès
            for (Coordonnee c : ciblesPotentielles) {
                System.out.print(c.toString() + " ");
            }
            System.out.println(); // Saut de ligne

            cible = ciblesPotentielles.pop();
        } else {
            // Tir aléatoire sur une case non visitée
            do {
                cible = new Coordonnee(random.nextInt(10), random.nextInt(10));
            } while (dejaTire(cible));
        }

        tirsEffectues.add(cible);
        return cible;
    }

    /**
     * L'IA analyse le résultat pour ajuster sa stratégie (Expert uniquement)
     */
    @Override // override la methode analyserResultat de la classe parent Joueur
    public void analyserResultat(Coordonnee cible, String resultat) {
        // Si l'IA voit qu'elle a touché ou coulé un navire adverse
        if (modeExpert && (resultat.contains("Touché") || resultat.contains("Coulé"))) {
            ajouterAdjacentes(cible);
        }
    }

    /* methode pour ajouter les coord adj à la pile ciblesPotentielles si touché */
    private void ajouterAdjacentes(Coordonnee c) {
        int[][] directions = {{0, 1}, {0, -1}, {1, 0}, {-1, 0}};
        for (int[] d : directions) {
            int nx = c.getX() + d[0];
            int ny = c.getY() + d[1];

            // On vérifie : 
            // 1. Limites grille 
            // 2. Pas déjà tiré 
            // 3. Pas déjà prévu dans la pile de ciblage
            if (nx >= 0 && nx < 10 && ny >= 0 && ny < 10) {
                Coordonnee adj = new Coordonnee(nx, ny);
                if (!dejaTire(adj) && !estDejaDansPile(adj)) {
                    ciblesPotentielles.push(adj);
                }
            }
        }
    }

    private boolean estDejaDansPile(Coordonnee adj) {
        for (Coordonnee c : ciblesPotentielles) {
            if (c.getX() == adj.getX() && c.getY() == adj.getY()) return true;
        }
        return false;
    }

    private boolean dejaTire(Coordonnee c) {
        for (Coordonnee t : tirsEffectues) {
            if (t.getX() == c.getX() && t.getY() == c.getY()) return true;
        }
        return false;
    }
}