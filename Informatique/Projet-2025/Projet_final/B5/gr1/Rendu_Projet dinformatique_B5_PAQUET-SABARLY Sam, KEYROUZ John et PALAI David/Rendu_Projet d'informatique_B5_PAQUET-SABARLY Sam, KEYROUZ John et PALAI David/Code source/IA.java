import java.util.ArrayList;
import java.util.Random;

// Classe représentant l'intelligence artificielle (Amiral Nelson)
public class IA {

    // Le nom de l'IA ("Amiral Nelson") pour l'affichage
    private String nom;

    // Liste des cibles prioritaires : quand l'IA touche un bateau, elle stocke ici les cases voisines à viser au prochain tour
    private ArrayList<int[]> tirsPrioritaires;

    // Générateur de nombres aléatoires
    private Random random;

    // Niveau : 1 (Facile), 2 (Moyen/Damier), 3 (Difficile/Chasseur)
    private int niveauDifficulte;

    // Stocke le résultat du dernier tir ("TOUCHE", "COULE", etc.) pour s'adapter
    private String dernierResultat;

    // CONSTRUCTEUR : Initialise l'IA au début de la partie
    public IA(String nom, int niveauDifficulte) {
        this.nom = nom;
        this.tirsPrioritaires = new ArrayList<>(); // Liste vide au départ
        this.random = new Random();
        this.niveauDifficulte = niveauDifficulte;
        this.dernierResultat = "";
    }

    // Getter pour récupérer le nom dans Main
    public String getNom() {
        return nom;
    }

    // --- MÉTHODE PRINCIPALE  ---
    public int[] jouerTour(Plateau plateauAdverse) {
        int x, y;

        // --- STRATÉGIE 1 : MODE "CHASSEUR" (Uniquement Niveau 3) ---
        // Si on a des cibles prioritaires (parce qu'on a touché un navire au tour d'avant), on tire dessus.
        if (niveauDifficulte == 3 && !tirsPrioritaires.isEmpty()) {
            int[] coord = tirsPrioritaires.remove(0); // On prend la première cible de la liste
            x = coord[0];
            y = coord[1];
        }
        else {
            // --- STRATÉGIE 2 : MODE "RECHERCHE" (Quand on ne sait pas où sont les bateaux) ---
            // On cherche une case au hasard, mais intelligemment.

            boolean coordValide = false;
            x = 0;
            y = 0;
            int tentatives = 0;

            // Boucle tant qu'on n'a pas trouvé une case valide
            while (!coordValide) {
                x = random.nextInt(10); // De 0 à 9
                y = random.nextInt(10); // De 0 à 9
                tentatives++;

                // OPTIMISATION NIVEAU 2 (DAMIER) :
                // On ne vise que les cases "paires".
                // Mathématiquement, on est obligé de toucher les bateaux qui sont >= 2 cases.
                if (niveauDifficulte == 2 && tentatives < 100) {
                    if ((x + y) % 2 != 0) continue; // Si case impaire, on recommence
                }

                // VÉRIFICATION DE LA CASE :
                char c = plateauAdverse.getCase(x, y);

                // On valide la coordonnée SEULEMENT si :
                // Ce n'est pas déjà un tir manqué ('O'), pas déjà un bateau touché ('X'), pas une zone interdite autour d'un coulé ('#')
                if (c != 'O' && c != 'X' && c != '#') {
                    coordValide = true;
                }
            }
        }

        // --- EXÉCUTION DU TIR ---
        // On envoie le missile sur le plateau de l'adversaire
        dernierResultat = plateauAdverse.recevoirTir(x, y);

        // Sécurité : Si par malchance l'IA tire sur une case déjà jouée (bug), elle rejoue immédiatement
        if (dernierResultat.equals("DEJA_JOUE")) {
            return jouerTour(plateauAdverse);
        }

        // --- ANALYSE DU RÉSULTAT (Cerveau du Niveau 3) ---
        // Une fois le tir fait, l'IA réfléchit pour le PROCHAIN tour.
        if (niveauDifficulte == 3) {

            if (dernierResultat.startsWith("COULE")) {
                // Si on a COULÉ le navire :
                // On vide la liste des cibles prioritaires, car on sait que les cases autour sont de l'eau (#).
                // L'IA repassera en mode "Recherche" au prochain tour.
                tirsPrioritaires.clear();
            }
            else if (dernierResultat.equals("TOUCHE")) {
                // Si on a juste TOUCHÉ (mais pas coulé) :
                // On doit deviner dans quelle direction est le bateau.

                boolean horizontal = false;
                boolean vertical = false;

                // On regarde si on avait déjà touché un bout de bateau à Gauche ou Droite
                if (estBateauTouche(x - 1, y, plateauAdverse) || estBateauTouche(x + 1, y, plateauAdverse)) {
                    horizontal = true; // Alignement Horizontal confirmé
                }
                // On regarde si on avait déjà touché un bout en Haut ou Bas
                else if (estBateauTouche(x, y - 1, plateauAdverse) || estBateauTouche(x, y + 1, plateauAdverse)) {
                    vertical = true; // Alignement Vertical confirmé
                }

                // MISE À JOUR DES FUTURES CIBLES :
                if (horizontal) {
                    // Si le bateau est horizontal, on ajoute les voisins Gauche/Droite à la liste prioritaire
                    ajouterVoisin(x - 1, y, plateauAdverse);
                    ajouterVoisin(x + 1, y, plateauAdverse);
                }
                else if (vertical) {
                    // Si vertical, on ajoute Haut/Bas
                    ajouterVoisin(x, y - 1, plateauAdverse);
                    ajouterVoisin(x, y + 1, plateauAdverse);
                }
                else {
                    // Si c'est le tout premier impact (pas d'alignement connu), on vise les 4 directions
                    ajouterVoisin(x, y - 1, plateauAdverse); // Haut
                    ajouterVoisin(x, y + 1, plateauAdverse); // Bas
                    ajouterVoisin(x - 1, y, plateauAdverse); // Gauche
                    ajouterVoisin(x + 1, y, plateauAdverse); // Droite
                }
            }
        }

        // On retourne les coordonnées jouées pour l'affichage dans le Main
        return new int[]{x, y};
    }

    // Méthode utilitaire pour ajouter une coordonnée à la liste prioritaire si elle est valide
    private void ajouterVoisin(int x, int y, Plateau p) {
        // On vérifie qu'on ne sort pas du plateau (0-9)
        if (x >= 0 && x < 10 && y >= 0 && y < 10) {
            char c = p.getCase(x, y);
            // On ajoute SEULEMENT si la case est inconnue (ni O, ni X, ni #)
            if (c != 'O' && c != 'X' && c != '#') {
                tirsPrioritaires.add(new int[]{x, y});
            }
        }
    }

    public String getDernierResultat() {
        return dernierResultat;
    }

    // Vérifie si une case contient un bout de bateau touché ('X')
    private boolean estBateauTouche(int x, int y, Plateau p) {
        if (x >= 0 && x < 10 && y >= 0 && y < 10) {
            return p.getCase(x, y) == 'X';
        }
        return false;
    }
}