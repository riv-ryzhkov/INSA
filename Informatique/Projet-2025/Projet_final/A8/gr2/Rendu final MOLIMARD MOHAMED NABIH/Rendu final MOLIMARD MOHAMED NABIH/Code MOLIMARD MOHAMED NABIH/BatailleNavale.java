import java.util.*;

// ============================================================================
// CLASSE PRINCIPALE - Point d'entrée du programme
// ============================================================================
public class BatailleNavale {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        // Affichage du menu principal
        System.out.println("\n================================");
        System.out.println("    BATAILLE NAVALE");
        System.out.println("================================\n");
        System.out.println("1. Joueur vs Joueur");
        System.out.println("2. Joueur vs Ordinateur");
        System.out.print("\nVotre choix : ");
        
        int choix = lireEntier(scanner, 1, 2);
        
        // Création et démarrage du jeu
        boolean modeJvJ = (choix == 1);
        Jeu jeu = new Jeu(modeJvJ);
        jeu.demarrer(scanner);
    }
    
    // Méthode pour lire un entier avec vérification
    static int lireEntier(Scanner scanner, int min, int max) {
        while (true) {
            try {
                int valeur = Integer.parseInt(scanner.nextLine());
                if (valeur >= min && valeur <= max) {
                    return valeur;
                }
                System.out.print("Entrez un nombre entre " + min + " et " + max + " : ");
            } catch (NumberFormatException e) {
                System.out.print("Entree invalide. Reessayez : ");
            }
        }
    }
}

// ============================================================================
// CLASSE NAVIRE - Représente un bateau
// ============================================================================
class Navire {
    String nom;              // Nom du navire (ex: "Cuirassé")
    int taille;              // Nombre de cases qu'il occupe
    List<Case> cases;        // Liste des cases occupées
    
    Navire(String nom, int taille) {
        this.nom = nom;
        this.taille = taille;
        this.cases = new ArrayList<>();
    }
    
    // Vérifie si le navire est complètement coulé
    boolean estCoule() {
        for (Case c : cases) {
            if (!c.touchee) {
                return false;
            }
        }
        return true;
    }
    
    // Place le navire sur la grille
    void placer(int ligne, int colonne, boolean horizontal) {
        cases.clear();
        for (int i = 0; i < taille; i++) {
            if (horizontal) {
                cases.add(new Case(ligne, colonne + i));
            } else {
                cases.add(new Case(ligne + i, colonne));
            }
        }
    }
}

// ============================================================================
// CLASSE CASE - Représente une case de la grille
// ============================================================================
class Case {
    int ligne;
    int colonne;
    boolean touchee;    // true si cette case a été touchée par un tir
    
    Case(int ligne, int colonne) {
        this.ligne = ligne;
        this.colonne = colonne;
        this.touchee = false;
    }
    
    // Compare deux cases (utile pour vérifier si elles sont identiques)
    @Override
    public boolean equals(Object obj) {
        if (!(obj instanceof Case)) {
            return false;
        }
        Case autre = (Case) obj;
        return this.ligne == autre.ligne && this.colonne == autre.colonne;
    }
}

// ============================================================================
// CLASSE GRILLE - Représente le plateau de jeu d'un joueur
// ============================================================================
class Grille {
    static final int TAILLE = 10;           // Grille 10x10
    char[][] grille;                         // Contenu de la grille
    List<Navire> navires;                    // Liste des navires
    boolean[][] tirs;                        // Cases déjà tirées
    
    Grille() {
        grille = new char[TAILLE][TAILLE];
        navires = new ArrayList<>();
        tirs = new boolean[TAILLE][TAILLE];
        
        // Initialiser la grille avec de l'eau (.)
        for (int i = 0; i < TAILLE; i++) {
            for (int j = 0; j < TAILLE; j++) {
                grille[i][j] = '.';
            }
        }
    }
    
    // Crée la flotte complète selon les règles
    void initialiserFlotte() {
        navires.add(new Navire("Cuirasse", 4));
        navires.add(new Navire("Croiseur-1", 3));
        navires.add(new Navire("Croiseur-2", 3));
        navires.add(new Navire("Destroyer-1", 2));
        navires.add(new Navire("Destroyer-2", 2));
        navires.add(new Navire("Destroyer-3", 2));
        navires.add(new Navire("Torpilleur-1", 1));
        navires.add(new Navire("Torpilleur-2", 1));
        navires.add(new Navire("Torpilleur-3", 1));
        navires.add(new Navire("Torpilleur-4", 1));
    }
    
    // Vérifie si on peut placer un navire à cette position
    boolean placementValide(Navire navire, int ligne, int colonne, boolean horizontal) {
        // Vérifier les limites de la grille
        if (horizontal && colonne + navire.taille > TAILLE) {
            return false;
        }
        if (!horizontal && ligne + navire.taille > TAILLE) {
            return false;
        }
        
        // Vérifier qu'il n'y a pas de collision ou contact (même diagonal)
        for (int i = 0; i < navire.taille; i++) {
            int lig = horizontal ? ligne : ligne + i;
            int col = horizontal ? colonne + i : colonne;
            
            // Vérifier la case et ses 8 voisins
            for (int deltaLig = -1; deltaLig <= 1; deltaLig++) {
                for (int deltaCol = -1; deltaCol <= 1; deltaCol++) {
                    int nouvelleLig = lig + deltaLig;
                    int nouvelleCol = col + deltaCol;
                    
                    // Si la case est dans la grille et contient déjà un navire
                    if (nouvelleLig >= 0 && nouvelleLig < TAILLE && 
                        nouvelleCol >= 0 && nouvelleCol < TAILLE) {
                        if (grille[nouvelleLig][nouvelleCol] == 'N') {
                            return false;
                        }
                    }
                }
            }
        }
        return true;
    }
    
    // Place le navire sur la grille
    void placerNavire(Navire navire, int ligne, int colonne, boolean horizontal) {
        navire.placer(ligne, colonne, horizontal);
        for (Case c : navire.cases) {
            grille[c.ligne][c.colonne] = 'N';  // N = Navire
        }
    }
    
    // Effectue un tir sur une case
    String tirer(int ligne, int colonne) {
        // Vérifier si déjà tiré
        if (tirs[ligne][colonne]) {
            return "DEJA";
        }
        
        tirs[ligne][colonne] = true;
        
        // Vérifier si un navire est touché
        for (Navire navire : navires) {
            for (Case c : navire.cases) {
                if (c.ligne == ligne && c.colonne == colonne) {
                    c.touchee = true;
                    
                    // Vérifier si le navire est coulé
                    if (navire.estCoule()) {
                        return "COULE:" + navire.nom;
                    }
                    return "TOUCHE";
                }
            }
        }
        
        return "EAU";
    }
    
    // Vérifie si tous les navires sont coulés
    boolean tousNaviresCoulés() {
        for (Navire navire : navires) {
            if (!navire.estCoule()) {
                return false;
            }
        }
        return true;
    }
    
    // Affiche la grille avec la liste des navires à droite
    void afficher(boolean masquerNavires, Grille grilleAdverse) {
        System.out.println();
        
        // En-tête des colonnes
        System.out.print("    ");
        for (int i = 0; i < TAILLE; i++) {
            System.out.print(i + "  ");
        }
        System.out.println();
        
        // Ligne de séparation
        System.out.print("  +");
        for (int i = 0; i < TAILLE; i++) {
            System.out.print("---");
        }
        System.out.println("+");
        
        // Contenu de la grille avec infos navires à droite
        for (int i = 0; i < TAILLE; i++) {
            System.out.print((char)('A' + i) + " | ");
            
            for (int j = 0; j < TAILLE; j++) {
                if (!tirs[i][j]) {
                    // Case non tirée
                    if (masquerNavires && grille[i][j] == 'N') {
                        System.out.print(".  ");  // Masquer les navires adverses
                    } else {
                        System.out.print(grille[i][j] + "  ");
                    }
                } else {
                    // Case tirée
                    if (grille[i][j] == 'N') {
                        System.out.print("X  ");  // Navire touché
                    } else {
                        System.out.print("O  ");  // Tir dans l'eau
                    }
                }
            }
            
            // Afficher les infos navires à droite (seulement si grille adverse)
            if (masquerNavires && grilleAdverse != null && i < navires.size()) {
                Navire n = navires.get(i);
                if (n.estCoule()) {
                    System.out.print("|  [X] " + n.nom);
                } else {
                    System.out.print("|  [ ] " + n.nom);
                }
            }
            
            System.out.println();
        }
        
        // Ligne de séparation finale
        System.out.print("  +");
        for (int i = 0; i < TAILLE; i++) {
            System.out.print("---");
        }
        System.out.println("+");
        
        // Légende
        System.out.println("\nLegende : . = Eau  N = Navire  X = Touche  O = Rate");
    }
    
    // Affiche les règles du jeu
    static void afficherRegles() {
        System.out.println("\n================================");
        System.out.println("       REGLES DU JEU");
        System.out.println("================================");
        System.out.println("\n1. PLATEAU :");
        System.out.println("   - Grille 10x10 (lignes A-J, colonnes 0-9)");
        System.out.println("\n2. PLACEMENT DES NAVIRES :");
        System.out.println("   - Placement horizontal ou vertical");
        System.out.println("   - Pas de contact entre navires (meme en diagonale)");
        System.out.println("\n3. DEROULEMENT :");
        System.out.println("   - Tour a tour, chaque joueur tire sur une case");
        System.out.println("   - TOUCHE : le joueur rejoue");
        System.out.println("   - A L'EAU : c'est au tour de l'adversaire");
        System.out.println("   - COULE : le navire est entierement detruit");
        System.out.println("\n4. VICTOIRE :");
        System.out.println("   - Premier joueur a couler tous les navires adverses");
        System.out.println("\n================================\n");
    }
    
    // Affiche la liste des navires
    static void afficherListeNavires() {
        System.out.println("\n================================");
        System.out.println("      LISTE DES NAVIRES");
        System.out.println("================================");
        System.out.println("\n1 x Cuirasse (4 cases)");
        System.out.println("2 x Croiseurs (3 cases chacun)");
        System.out.println("3 x Destroyers (2 cases chacun)");
        System.out.println("4 x Torpilleurs (1 case chacun)");
        System.out.println("\nTOTAL : 10 navires, 20 cases");
        System.out.println("\n================================\n");
    }
}

// ============================================================================
// CLASSE JOUEUR (abstraite) - Classe de base pour tous les joueurs
// ============================================================================
abstract class Joueur {
    String nom;
    Grille grille;
    
    Joueur(String nom) {
        this.nom = nom;
        this.grille = new Grille();
        this.grille.initialiserFlotte();
    }
    
    // Méthodes que les sous-classes doivent implémenter
    abstract void placerNavires(Scanner scanner);
    abstract int[] choisirTir(Scanner scanner, Grille grilleAdverse);
}

// ============================================================================
// CLASSE JOUEUR HUMAIN
// ============================================================================
class JoueurHumain extends Joueur {
    
    JoueurHumain(String nom) {
        super(nom);
    }
    
    @Override
    void placerNavires(Scanner scanner) {
        System.out.println("\n================================");
        System.out.println("  Placement des navires - " + nom);
        System.out.println("================================");
        
        for (Navire navire : grille.navires) {
            boolean placementOK = false;
            
            while (!placementOK) {
                grille.afficher(false, null);
                
                System.out.println("\nPlacer : " + navire.nom + " (taille " + navire.taille + ")");
                System.out.print("Position (ex: A0) : ");
                String position = scanner.nextLine().toUpperCase();
                
                // Vérifier le format
                if (position.length() < 2) {
                    System.out.println("Format invalide !");
                    continue;
                }
                
                int ligne = position.charAt(0) - 'A';
                int colonne;
                try {
                    colonne = Integer.parseInt(position.substring(1));
                } catch (NumberFormatException e) {
                    System.out.println("Format invalide !");
                    continue;
                }
                
                // Si c'est un torpilleur (taille 1), pas besoin d'orientation
                boolean horizontal = true;
                if (navire.taille > 1) {
                    System.out.print("Orientation (H pour horizontal, V pour vertical) : ");
                    String orientation = scanner.nextLine().toUpperCase();
                    horizontal = orientation.startsWith("H");
                }
                
                // Vérifier la validité du placement
                if (grille.placementValide(navire, ligne, colonne, horizontal)) {
                    grille.placerNavire(navire, ligne, colonne, horizontal);
                    placementOK = true;
                    System.out.println("Navire place !");
                } else {
                    System.out.println("Placement invalide ! Verifiez les limites et les collisions.");
                }
            }
        }
        
        System.out.println("\nTous vos navires sont places !\n");
    }
    
    @Override
    int[] choisirTir(Scanner scanner, Grille grilleAdverse) {
        System.out.println("\n================================");
        System.out.println("  Tour de " + nom);
        System.out.println("================================");
        
        System.out.println("\nVotre grille :");
        grille.afficher(false, null);
        
        System.out.println("\nGrille adverse :");
        grilleAdverse.afficher(true, grilleAdverse);
        
        System.out.println("\nActions disponibles :");
        System.out.println("  [T] Tirer sur une case");
        System.out.println("  [R] Voir les regles du jeu");
        System.out.println("  [L] Voir la liste des navires");
        System.out.print("\nVotre choix : ");
        
        String commande = scanner.nextLine().toUpperCase();
        
        // Afficher les règles
        if (commande.equals("R")) {
            Grille.afficherRegles();
            System.out.print("[Appuyez sur Entree pour continuer...]");
            scanner.nextLine();
            return choisirTir(scanner, grilleAdverse);
        }
        
        // Afficher la liste des navires
        if (commande.equals("L")) {
            Grille.afficherListeNavires();
            System.out.print("[Appuyez sur Entree pour continuer...]");
            scanner.nextLine();
            return choisirTir(scanner, grilleAdverse);
        }
        
        // Tirer
        System.out.print("\nCase cible (ex: A0) : ");
        String position = scanner.nextLine().toUpperCase();
        
        if (position.length() < 2) {
            System.out.println("Format invalide !");
            return choisirTir(scanner, grilleAdverse);
        }
        
        int ligne = position.charAt(0) - 'A';
        int colonne;
        try {
            colonne = Integer.parseInt(position.substring(1));
        } catch (NumberFormatException e) {
            System.out.println("Format invalide !");
            return choisirTir(scanner, grilleAdverse);
        }
        
        if (ligne < 0 || ligne >= Grille.TAILLE || colonne < 0 || colonne >= Grille.TAILLE) {
            System.out.println("Case hors limites !");
            return choisirTir(scanner, grilleAdverse);
        }
        
        return new int[]{ligne, colonne};
    }
}

// ============================================================================
// CLASSE JOUEUR IA (Ordinateur)
// ============================================================================
class JoueurIA extends Joueur {
    Random random;
    int niveau;  // 0 = aléatoire, 1 = chasse-ciblage
    List<int[]> ciblesActives;  // Cases à cibler en mode chasse
    
    JoueurIA(String nom, int niveau) {
        super(nom);
        this.random = new Random();
        this.niveau = niveau;
        this.ciblesActives = new ArrayList<>();
    }
    
    @Override
    void placerNavires(Scanner scanner) {
        System.out.println("L'ordinateur place ses navires...");
        
        for (Navire navire : grille.navires) {
            boolean place = false;
            
            while (!place) {
                int ligne = random.nextInt(Grille.TAILLE);
                int colonne = random.nextInt(Grille.TAILLE);
                boolean horizontal = random.nextBoolean();
                
                if (grille.placementValide(navire, ligne, colonne, horizontal)) {
                    grille.placerNavire(navire, ligne, colonne, horizontal);
                    place = true;
                }
            }
        }
        
        System.out.println("Navires places !\n");
    }
    
    @Override
    int[] choisirTir(Scanner scanner, Grille grilleAdverse) {
        // Mode chasse-ciblage : cibler autour d'une touche
        if (niveau == 1 && !ciblesActives.isEmpty()) {
            // Retirer une cible et vérifier qu'elle n'a pas déjà été tirée
            while (!ciblesActives.isEmpty()) {
                int[] cible = ciblesActives.remove(0);
                if (!grilleAdverse.tirs[cible[0]][cible[1]]) {
                    return cible;
                }
            }
        }
        
        // Mode aléatoire
        while (true) {
            int ligne = random.nextInt(Grille.TAILLE);
            int colonne = random.nextInt(Grille.TAILLE);
            
            if (!grilleAdverse.tirs[ligne][colonne]) {
                return new int[]{ligne, colonne};
            }
        }
    }
    
    // Gère le résultat d'un tir pour la stratégie chasse-ciblage
    void gererResultatTir(int ligne, int colonne, String resultat) {
        if (niveau == 1 && resultat.equals("TOUCHE")) {
            // Ajouter les cases adjacentes aux cibles
            ajouterCibleSiValide(ligne - 1, colonne);
            ajouterCibleSiValide(ligne + 1, colonne);
            ajouterCibleSiValide(ligne, colonne - 1);
            ajouterCibleSiValide(ligne, colonne + 1);
        }
        
        // Vider les cibles si le navire est coulé
        if (resultat.startsWith("COULE")) {
            ciblesActives.clear();
        }
    }
    
    // Ajoute une cible si elle est valide
    void ajouterCibleSiValide(int ligne, int colonne) {
        if (ligne >= 0 && ligne < Grille.TAILLE && 
            colonne >= 0 && colonne < Grille.TAILLE) {
            ciblesActives.add(new int[]{ligne, colonne});
        }
    }
}

// ============================================================================
// CLASSE JEU - Gère le déroulement de la partie
// ============================================================================
class Jeu {
    Joueur joueur1;
    Joueur joueur2;
    boolean modeJvJ;
    
    Jeu(boolean modeJvJ) {
        this.modeJvJ = modeJvJ;
    }
    
    void demarrer(Scanner scanner) {
        // Initialisation des joueurs
        joueur1 = new JoueurHumain("Joueur 1");
        
        if (modeJvJ) {
            joueur2 = new JoueurHumain("Joueur 2");
        } else {
            System.out.println("\nNiveau de difficulte :");
            System.out.println("  0. Aleatoire (facile)");
            System.out.println("  1. Chasse-ciblage (difficile)");
            System.out.print("\nVotre choix : ");
            int niveau = BatailleNavale.lireEntier(scanner, 0, 1);
            joueur2 = new JoueurIA("Ordinateur", niveau);
        }
        
        // Phase de placement des navires
        joueur1.placerNavires(scanner);
        joueur2.placerNavires(scanner);
        
        // Boucle principale du jeu
        Joueur joueurActif = joueur1;
        Joueur joueurPassif = joueur2;
        
        while (true) {
            // Le joueur actif choisit sa cible
            int[] tir = joueurActif.choisirTir(scanner, joueurPassif.grille);
            String resultat = joueurPassif.grille.tirer(tir[0], tir[1]);
            
            // Si c'est l'IA, gérer sa stratégie
            if (joueurActif instanceof JoueurIA) {
                ((JoueurIA) joueurActif).gererResultatTir(tir[0], tir[1], resultat);
            }
            
            // Afficher le résultat du tir
            System.out.println("\n>>> " + joueurActif.nom + " tire en " + 
                (char)('A' + tir[0]) + tir[1]);
            
            if (resultat.equals("EAU")) {
                System.out.println("Resultat : A L'EAU !");
            } else if (resultat.equals("TOUCHE")) {
                System.out.println("Resultat : TOUCHE !");
            } else if (resultat.startsWith("COULE:")) {
                String nomNavire = resultat.substring(6);
                System.out.println("Resultat : COULE ! (" + nomNavire + ")");
                System.out.println("\n*** UN NAVIRE A ETE COULE ! ***");
                
                // Pause plus longue pour un coulé (4 secondes)
                try {
                    Thread.sleep(3000);
                } catch (InterruptedException e) {
                    // Ignorer l'interruption
                }
            } else if (resultat.equals("DEJA")) {
                System.out.println("Case deja tiree !");
            }
            
            // Pause pour voir l'action de l'IA (sauf si déjà fait pour coulé)
            if (joueurActif instanceof JoueurIA && !resultat.startsWith("COULE")) {
                try {
                    Thread.sleep(2000);  // Pause de 2 secondes
                } catch (InterruptedException e) {
                    // Ignorer l'interruption
                }
            }
            
            // Vérifier si la partie est terminée
            if (joueurPassif.grille.tousNaviresCoulés()) {
                System.out.println("\n================================");
                System.out.println("       VICTOIRE !");
                System.out.println("  " + joueurActif.nom + " a gagne !");
                System.out.println("================================\n");
                break;
            }
            
            // Changer de joueur si le tir était dans l'eau
            if (resultat.equals("EAU")) {
                Joueur temp = joueurActif;
                joueurActif = joueurPassif;
                joueurPassif = temp;
                
                // Pause entre les tours en mode JvJ
                if (modeJvJ) {
                    System.out.print("\n[Appuyez sur Entree pour passer au joueur suivant...]");
                    scanner.nextLine();
                }
            } else {
                System.out.println(">>> Tire a nouveau !");
            }
        }
    }
}
