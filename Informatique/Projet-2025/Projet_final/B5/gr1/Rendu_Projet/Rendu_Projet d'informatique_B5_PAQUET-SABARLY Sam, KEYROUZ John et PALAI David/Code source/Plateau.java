import java.util.ArrayList;
import java.util.Random;

// Classe représentant le plateau de jeu (Grille 10x10)
public class Plateau {

    // Taille fixe du plateau
    private int taille = 10;

    // Ce qu'on affiche : ~, X, O, B, #
    private char[][] grille;

    // La liste des navires vivants ou morts (pour vérifier la défaite)
    private ArrayList<Navire> flotte = new ArrayList<>();

    // La grille logique : permet de savoir QUEL objet Navire est sur quelle case.
    // Indispensable pour dire "Coulé CROISEUR" au lieu de juste "Coulé".
    private Navire[][] grilleNavires = new Navire[taille][taille];

    // CONSTRUCTEUR
    public Plateau() {
        this.grille = new char[taille][taille];
        initialiserPlateau();
    }

    // Remplit le plateau d'eau (~) au début
    private void initialiserPlateau() {
        for (int i = 0; i < taille; i++) {
            for (int j = 0; j < taille; j++) {
                grille[i][j] = '~';
            }
        }
    }

    // --- GESTION DU PLACEMENT DES NAVIRES ---

    // Tente de placer un navire. Renvoie TRUE si réussi, FALSE si impossible.
    public boolean placerNavire(Navire navire, int x, int y, boolean horizontal) {
        int t = navire.getTaille();

        // 1. Vérification : Est-ce que le bateau dépasse du cadre ?
        if (horizontal) {
            if (x + t > taille) return false;
        } else {
            if (y + t > taille) return false;
        }

        // 2. Vérification : Collisions ET Règle de non-contact (Diagonales incluses)
        for (int i = 0; i < t; i++) {
            int cx = horizontal ? x + i : x;
            int cy = horizontal ? y : y + i;

            // On vérifie la case elle-même et ses voisins (3x3 autour)
            if (!estZoneLibre(cx, cy)) {
                return false; // Il y a un bateau trop près ou dessus
            }
        }

        // 3. Placement effectif (Si tout est bon)
        for (int i = 0; i < t; i++) {
            if (horizontal) {
                grille[y][x + i] = 'B'; // Marque visuelle (Bateau)
                grilleNavires[y][x + i] = navire; // Lien logique vers l'objet Navire
            } else {
                grille[y + i][x] = 'B';
                grilleNavires[y + i][x] = navire;
            }
        }
        flotte.add(navire); // On ajoute le navire à la liste de la flotte
        return true;
    }

    // Vérifie qu'une case et ses 8 voisins sont vides (pour la règle de placement)
    private boolean estZoneLibre(int cx, int cy) {
        for (int dy = -1; dy <= 1; dy++) {
            for (int dx = -1; dx <= 1; dx++) {
                int nx = cx + dx;
                int ny = cy + dy;

                // Si on est dans le plateau
                if (nx >= 0 && nx < taille && ny >= 0 && ny < taille) {
                    if (grille[ny][nx] != '~') {
                        return false; // Une case voisine est occupée !
                    }
                }
            }
        }
        return true;
    }

    // Place un navire au hasard (utilisé par l'IA ou le mode automatique)
    public void placerNavireAleatoirement(Navire navire) {
        Random rand = new Random();
        boolean place = false;
        while (!place) {
            int x = rand.nextInt(taille);
            int y = rand.nextInt(taille);
            boolean horizontal = rand.nextBoolean();
            place = placerNavire(navire, x, y, horizontal);
        }
    }

    // --- GESTION DES TIRS ---

    // Méthode principale appelée quand un joueur tire
    public String recevoirTir(int x, int y) {
        if (x < 0 || x >= taille || y < 0 || y >= taille) return "HORS_CADRE";

        char c = grille[y][x];

        // CAS 1 : Tir dans l'eau (~) ou sur une zone morte (#)
        if (c == '~' || c == '#') {
            grille[y][x] = 'O'; // Marque le tir manqué
            return "MANQUE";
        }
        // CAS 2 : Tir sur un bateau (B)
        else if (c == 'B') {
            grille[y][x] = 'X'; // Marque le tir touché
            Navire n = grilleNavires[y][x]; // On récupère l'objet Navire touché

            if (n != null) {
                n.estTouche(); // On blesse le navire

                // Si le navire est mort
                if (n.estCoule()) {
                    // Stratégie : On marque l'eau autour comme "inutile" (#) pour gagner du temps
                    marquerEauAutour(n);
                    return "COULE " + n.getNom(); // Renvoie ex: "COULE Croiseur"
                }
            }
            return "TOUCHE";
        }
        return "DEJA_JOUE"; // Si on tire sur X ou O
    }

    // Vérifie si TOUS les navires sont coulés (Fin de partie)
    public boolean estDefaite() {
        for (Navire n : flotte) {
            if (!n.estCoule()) return false; // S'il en reste un vivant, ce n'est pas fini
        }
        return true;
    }

    // --- AFFICHAGE ---

    // Affiche le plateau pour l'adversaire (Cache les bateaux 'B')
    public void afficherCache() {
        System.out.println("   1 2 3 4 5 6 7 8 9 10");
        for (int i = 0; i < taille; i++) {
            if (i + 1 < 10) System.out.print(" " + (i + 1) + " ");
            else System.out.print((i + 1) + " ");

            for (int j = 0; j < taille; j++) {
                char c = grille[i][j];

                if (c == 'X') System.out.print(Couleur.ROUGE + "X " + Couleur.RESET);
                else if (c == 'O') System.out.print(Couleur.CYAN + "O " + Couleur.RESET);
                else System.out.print(Couleur.FOND_BLEU + "  " + Couleur.RESET); // Cache les B et les # sous du bleu
            }
            System.out.println();
        }
    }

    // Affiche TOUT (Pour le joueur ou pour débugger)
    public void afficher() {
        System.out.println("   1 2 3 4 5 6 7 8 9 10");
        for (int i = 0; i < taille; i++) {
            if (i + 1 < 10) System.out.print(" " + (i + 1) + " ");
            else System.out.print((i + 1) + " ");

            for (int j = 0; j < taille; j++) {
                char c = grille[i][j];
                if (c == 'B') System.out.print(Couleur.VERT + "B " + Couleur.RESET);
                else if (c == 'X') System.out.print(Couleur.ROUGE + "X " + Couleur.RESET);
                else if (c == 'O') System.out.print(Couleur.CYAN + "O " + Couleur.RESET);
                else System.out.print(Couleur.FOND_BLEU + "  " + Couleur.RESET);
            }
            System.out.println();
        }
    }

    public char getCase(int x, int y) { return grille[y][x]; }

    // --- INTELLIGENCE ARTIFICIELLE & SUGGESTION ---

    // C'est le CERVEAU de l'aide (Touche 99)
    public int[] suggererMeilleurCoup() {

        // ETAPE 1 : CHASSE (Finir un bateau blessé)
        // On scanne le plateau à la recherche d'un 'X' non coulé
        for (int y = 0; y < taille; y++) {
            for (int x = 0; x < taille; x++) {
                if (grille[y][x] == 'X') {
                    Navire n = grilleNavires[y][x];
                    if (n != null && n.estCoule()) continue; // On ignore les épaves

                    // Si on a deux X alignés (X X), on tire dans la continuité
                    if (y + 1 < taille && grille[y+1][x] == 'X') { // Vertical
                        if (estTirable(x, y - 1)) return new int[]{x, y - 1};
                        if (estTirable(x, y + 2)) return new int[]{x, y + 2};
                    }
                    if (x + 1 < taille && grille[y][x+1] == 'X') { // Horizontal
                        if (estTirable(x - 1, y)) return new int[]{x - 1, y};
                        if (estTirable(x + 2, y)) return new int[]{x + 2, y};
                    }
                }
            }
        }

        // ETAPE 2 : CIBLAGE (Tirer autour d'un premier impact)
        for (int y = 0; y < taille; y++) {
            for (int x = 0; x < taille; x++) {
                if (grille[y][x] == 'X') {
                    Navire n = grilleNavires[y][x];
                    if (n != null && n.estCoule()) continue;

                    // On essaie les 4 directions autour du X
                    int[][] dirs = {{0, 1}, {0, -1}, {1, 0}, {-1, 0}};
                    for (int[] d : dirs) {
                        int dx = x + d[0], dy = y + d[1];
                        if (estTirable(dx, dy)) return new int[]{dx, dy};
                    }
                }
            }
        }

        // ETAPE 3 : PROBABILITÉS (Si aucun indice sur le plateau)
        return calculerMeilleureProbabilite();
    }

    // Vérifie si une case est valide pour un tir (Eau ou Bateau caché)
    private boolean estTirable(int x, int y) {
        if (x < 0 || x >= taille || y < 0 || y >= taille) return false;
        char c = grille[y][x];
        // On ne tire que si c'est INCONNU (~ ou B)
        return c == '~' || c == 'B';
    }

    // Algorithme avancé de calcul de probabilités
    private int[] calculerMeilleureProbabilite() {
        int[][] score = new int[taille][taille];
        int meilleurScore = -1;
        int[] meilleurCoup = {-1, -1};

        // 1. On cherche la taille du plus gros bateau ennemi encore en vie
        int maxTailleRestante = 0;
        for (Navire n : flotte) {
            if (!n.estCoule() && n.getTaille() > maxTailleRestante) {
                maxTailleRestante = n.getTaille();
            }
        }

        // 2. REPLI STRATÉGIQUE (Boucle anti-blocage)
        // On essaie de placer le bateau MAX. Si impossible, on essaie la taille en dessous.
        for (int t = maxTailleRestante; t >= 1; t--) {
            score = new int[taille][taille]; // Reset des scores
            boolean placeTrouvee = false;

            // On simule le placement de tous les bateaux de taille 't' partout sur la grille
            for (Navire n : flotte) {
                if (!n.estCoule() && n.getTaille() >= t) {
                    for (int y = 0; y < taille; y++) {
                        for (int x = 0; x < taille; x++) {
                            // Si le bateau rentre Horizontalement, on augmente le score des cases
                            if (peutPlacerFictif(x, y, t, true)) {
                                for (int k = 0; k < t; k++) score[y][x + k]++;
                                placeTrouvee = true;
                            }
                            // Si le bateau rentre Verticalement
                            if (peutPlacerFictif(x, y, t, false)) {
                                for (int k = 0; k < t; k++) score[y + k][x]++;
                                placeTrouvee = true;
                            }
                        }
                    }
                }
            }
            // Si on a trouvé au moins une possibilité pour cette taille, on garde ce résultat !
            if (placeTrouvee) break;
        }

        // 3. Sélection de la meilleure case (celle avec le plus gros score)
        for (int y = 0; y < taille; y++) {
            for (int x = 0; x < taille; x++) {
                char c = grille[y][x];
                // IMPORTANT : On autorise le tir sur 'B' (bateau caché) car l'IA ne sait pas qu'il est là
                if ((c == '~' || c == 'B') && score[y][x] > meilleurScore) {
                    meilleurScore = score[y][x];
                    meilleurCoup[0] = x;
                    meilleurCoup[1] = y;
                }
            }
        }

        // Sécurité ultime (si le plateau est quasi plein et que l'algo ne trouve rien)
        if (meilleurCoup[0] == -1) {
            for(int y=0; y<taille; y++) {
                for(int x=0; x<taille; x++) {
                    char c = grille[y][x];
                    if(c == '~' || c == 'B') return new int[]{x,y};
                }
            }
        }

        return meilleurCoup;
    }

    // Vérifie si un bateau "imaginaire" peut rentrer à une position (pour les probabilités)
    private boolean peutPlacerFictif(int x, int y, int tailleNavire, boolean horizontal) {
        // 1. Vérif Limites
        if (horizontal) {
            if (x + tailleNavire > taille) return false;
        } else {
            if (y + tailleNavire > taille) return false;
        }

        // 2. Vérif Collisions
        for (int i = 0; i < tailleNavire; i++) {
            int cx = horizontal ? x + i : x;
            int cy = horizontal ? y : y + i;

            // Appelle la vérification intelligente (qui ignore les 'O' mais respecte les 'X')
            if (!verificationZoneSuggestion(cx, cy)) return false;
        }
        return true;
    }

    // Règle de placement pour la suggestion (On autorise le contact avec les 'O')
    private boolean verificationZoneSuggestion(int cx, int cy) {
        // La case visée doit être libre (Eau ou Bateau caché)
        char actuelle = grille[cy][cx];
        if (actuelle != '~' && actuelle != 'B') return false;

        // On vérifie les voisins
        for (int dy = -1; dy <= 1; dy++) {
            for (int dx = -1; dx <= 1; dx++) {
                int nx = cx + dx;
                int ny = cy + dy;

                if (nx >= 0 && nx < taille && ny >= 0 && ny < taille) {
                    char c = grille[ny][nx];

                    // On interdit de coller un bateau imaginaire contre un VRAI bateau touché (X) ou coulé (#)
                    // MAIS on autorise de le coller contre un tir manqué (O).
                    if (c == 'X' || c == '#') {
                        return false;
                    }
                }
            }
        }
        return true;
    }

    // --- STRATÉGIE "EAU SECRÈTE" ---
    // Quand un bateau est coulé, on marque automatiquement l'eau autour avec '#'
    // Cela permet à l'IA de ne plus jamais tirer autour inutilement.
    private void marquerEauAutour(Navire n) {
        for (int y = 0; y < taille; y++) {
            for (int x = 0; x < taille; x++) {
                // On retrouve toutes les cases du navire coulé
                if (grilleNavires[y][x] == n) {
                    // On marque les 8 voisins
                    for (int dy = -1; dy <= 1; dy++) {
                        for (int dx = -1; dx <= 1; dx++) {
                            int nx = x + dx;
                            int ny = y + dy;

                            if (nx >= 0 && nx < taille && ny >= 0 && ny < taille) {
                                // Si c'est de l'eau vierge (~), elle devient une zone morte (#)
                                if (grille[ny][nx] == '~') {
                                    grille[ny][nx] = '#';
                                }
                            }
                        }
                    }
                }
            }
        }
    }
}