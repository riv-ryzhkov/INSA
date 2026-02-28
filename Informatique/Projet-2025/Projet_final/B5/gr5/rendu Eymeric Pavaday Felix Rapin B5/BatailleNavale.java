import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Random;
import java.util.Scanner;
import java.util.HashMap;
import java.util.Map;
import java.util.Queue;
import java.util.LinkedList;
import java.util.Set;
import java.util.HashSet;

public class BatailleNavale {
    private final Scanner scanner;
    private final Random random;
    private Grille joueur1Grille;
    private Grille joueur2Grille;

    private static final String NOM_IA = "Ordinateur (IA Avancée)";

    private enum ModeJeu { PVP, PVC }
    private enum NiveauIA { ALEATOIRE, CIBLAGE } // CIBLAGE = Chasse-ciblage

    private ModeJeu modeActif;
    private NiveauIA niveauActif;

    public BatailleNavale() {
        this.scanner = new Scanner(System.in);
        this.random = new Random();
    }
    
    // I. CLASSE INTERNE : Navire (Inchangée)
    private static class Navire {
        // ... (Contenu identique à la version précédente)
        private final String nom;
        private final int taille;
        private final List<String> coordonnees;
        private final boolean[] estTouche;

        public Navire(String nom, int taille) {
            this.nom = nom;
            this.taille = taille;
            this.coordonnees = new ArrayList<String>(taille);
            this.estTouche = new boolean[taille];
        }

        public String getNom() { return this.nom; }
        public int getTaille() { return this.taille; }
        public List<String> getCoordonnees() { return this.coordonnees; }

        public void ajouterCoordonnee(String coord) {
            if (this.coordonnees.size() < this.taille) {
                this.coordonnees.add(coord);
            }
        }

        public void toucher(String coord) {
            int index = this.coordonnees.indexOf(coord);
            if (index != -1 && !this.estTouche[index]) {
                this.estTouche[index] = true;
                System.out.println("💥 TOUCHÉ !");
            }
        }

        public boolean estCoule() {
            for(boolean touche : this.estTouche) {
                if (!touche) {
                    return false;
                }
            }
            return true;
        }
    }

    // II. CLASSE INTERNE : Grille (Modifications majeures)
    private static class Grille {
        public static final int TAILLE = 10;
        private final char[][] plateau;
        private final List<Navire> flotte;
        private final String nomJoueur;
        private final Scanner scanner;
        private final Random random;
        private final List<String> tirsDisponibles;
        
        // NOUVEAUTÉS STRATÉGIE ET ANALYSE
        private final Map<String, Integer> historiqueTirs; // Coords -> Compte de tirs (pour Heatmap)
        private final NiveauIA niveauDifficulte;
        private List<String> cibleToucheeNonCoulee; // Mode Ciblage (IA)
        private List<String> directionPotentielle;  // Mode Ciblage (IA)

        public Grille(String nomJoueur, Scanner scanner, Random random, NiveauIA niveau) {
            this.nomJoueur = nomJoueur;
            this.scanner = scanner;
            this.random = random;
            this.niveauDifficulte = niveau; // Pour l'IA, sinon CIBLAGE (pour l'aide)
            this.plateau = new char[TAILLE][TAILLE];
            this.tirsDisponibles = new ArrayList<>();
            this.historiqueTirs = new HashMap<>(); 
            this.cibleToucheeNonCoulee = new ArrayList<>();
            this.directionPotentielle = new ArrayList<>();

            for(int i = 0; i < TAILLE; ++i) {
                for(int j = 0; j < TAILLE; ++j) {
                    this.plateau[i][j] = ' ';
                    String coord = i + "," + j;
                    this.tirsDisponibles.add(coord);
                    this.historiqueTirs.put(coord, 0); // Initialisation Heatmap
                }
            }
            // Initialisation de la flotte (inchangée)
            this.flotte = new ArrayList<>();
            // ... (ajout de tous les navires)
            flotte.add(new Navire("Cuirassé", 4));
            flotte.add(new Navire("Croiseur 1", 3));
            flotte.add(new Navire("Croiseur 2", 3));
            flotte.add(new Navire("Destroyer 1", 2));
            flotte.add(new Navire("Destroyer 2", 2));
            flotte.add(new Navire("Destroyer 3", 2));
            flotte.add(new Navire("Torpilleur 1", 1));
            flotte.add(new Navire("Torpilleur 2", 1));
            flotte.add(new Navire("Torpilleur 3", 1));
            flotte.add(new Navire("Torpilleur 4", 1));
        }

        public String getNomJoueur() { return this.nomJoueur; }
        
        public void afficher(boolean masquerNavires) {
            // En-tête avec numéros de colonnes
            System.out.print("   ");
            for (int j = 0; j < TAILLE; j++) { System.out.printf("%3d", j); }
            System.out.println();
            
            // Affichage des lignes
            for (int i = 0; i < TAILLE; i++) {
                System.out.printf("%2d ", i);
                for (int j = 0; j < TAILLE; j++) {
                    char symbole = plateau[i][j];
                    if (masquerNavires && (symbole == 'S' || symbole == ' ' || symbole == '~')) {
                        System.out.print(" . "); // Case vide masquée (avec point)
                    } else if (symbole == ' ') {
                        System.out.print(" . "); // Case vide non jouée (avec point)
                    } else {
                        System.out.printf(" %c ", symbole); // Symbole centré (X, O, S)
                    }
                }
                System.out.println();
            }
        }

        // ... (placerFlotte est déjà implémentée plus bas)

        private boolean validerEtPlacerNavire(Navire navire, int r, int c, String orientation) {
            List<String> casesPotentielles = new ArrayList<>();
            
            // 1. Vérification des limites et des chevauchements
            for (int i = 0; i < navire.getTaille(); i++) {
                int currR = (orientation.equals("V")) ? r + i : r;
                int currC = (orientation.equals("H")) ? c + i : c;
                
                if (currR < 0 || currR >= TAILLE || currC < 0 || currC >= TAILLE || plateau[currR][currC] == 'S') {
                    return false;
                }
                casesPotentielles.add(currR + "," + currC);
            }
            
            // 2. Vérification du non-contact (y compris en diagonale)
            for (String coord : casesPotentielles) {
                String[] parts = coord.split(",");
                int currR = Integer.parseInt(parts[0]);
                int currC = Integer.parseInt(parts[1]);

                for (int dr = -1; dr <= 1; dr++) {
                    for (int dc = -1; dc <= 1; dc++) {
                        int checkR = currR + dr;
                        int checkC = currC + dc;
                        
                        if (checkR >= 0 && checkR < TAILLE && checkC >= 0 && checkC < TAILLE) {
                            String checkCoord = checkR + "," + checkC;
                            if (plateau[checkR][checkC] == 'S' && !casesPotentielles.contains(checkCoord)) {
                                return false; // Contact détecté
                            }
                        }
                    }
                }
            }
            
            // 3. Placement effectif
            for (String coord : casesPotentielles) {
                String[] parts = coord.split(",");
                int currR = Integer.parseInt(parts[0]);
                int currC = Integer.parseInt(parts[1]);
                plateau[currR][currC] = 'S';
                navire.ajouterCoordonnee(coord);
            }
            return true;
        }

        // --- Placement (inchangé par rapport à la dernière version) ---

        public void placerFlotte() {
            if (this.nomJoueur.equals(NOM_IA)) {
                this.placerFlotteAleatoirement();
                System.out.println(NOM_IA + " a placé ses navires (cachés).");
            } else {
                // Logique de placement du joueur humain
                System.out.println("\n" + this.nomJoueur + ", placez vos navires.");
                this.afficher(false);
                Iterator<Navire> it = this.flotte.iterator();

                while(it.hasNext()) {
                    Navire navire = it.next();
                    boolean placeValide = false;

                    while(!placeValide) {
                        int ligneDepart = -1;
                        int colDepart = -1;
                        String orientation = "";

                        // Gestion robuste des entrées (amélioration du code existant)
                        System.out.println("\nPlacement du " + navire.getNom() + " (Taille: " + navire.getTaille() + ")");
                        String inputCoords = "";
                        
                        while(true) {
                            System.out.print("Entrez la coordonnée de départ (Ligne,Colonne) : ");
                            if (!this.scanner.hasNextLine()) break;
                            inputCoords = this.scanner.nextLine().trim();
                            String[] parts = inputCoords.split(",");
                            if (parts.length == 2) {
                                try {
                                    ligneDepart = Integer.parseInt(parts[0].trim());
                                    colDepart = Integer.parseInt(parts[1].trim());
                                    if (ligneDepart >= 0 && ligneDepart < TAILLE && colDepart >= 0 && colDepart < TAILLE) break;
                                } catch (NumberFormatException e) {}
                            }
                            System.out.println("Format ou coordonnées invalides. Réessayez (ex: 5,2).");
                        }
                        
                        while(true) {
                            System.out.print("Orientation (H pour Horizontal, V pour Vertical) : ");
                            if (!this.scanner.hasNextLine()) break;
                            orientation = this.scanner.nextLine().trim().toUpperCase();
                            if (orientation.equals("H") || orientation.equals("V")) break;
                            System.out.println("Orientation invalide. Utilisez H ou V.");
                        }
                        
                        if (ligneDepart == -1 || colDepart == -1 || orientation.isEmpty()) {
                            System.out.println("ERREUR: Entrée incomplète. Réessayez.");
                            continue;
                        }
                        
                        placeValide = this.validerEtPlacerNavire(navire, ligneDepart, colDepart, orientation);
                        if (!placeValide) {
                            System.out.println("ERREUR: Placement invalide (hors-grille, chevauchement ou contact non permis). Réessayez.");
                        } else {
                            System.out.println("Placement réussi. État actuel :");
                            this.afficher(false);
                        }
                    }
                }
            }
        }
        
        public void placerFlotteAleatoirement() {
            for (Navire navire : flotte) {
                boolean placeValide = false;
                while (!placeValide) {
                    int r = random.nextInt(TAILLE);
                    int c = random.nextInt(TAILLE);
                    String orientation = random.nextBoolean() ? "H" : "V";
                    placeValide = validerEtPlacerNavire(navire, r, c, orientation);
                }
            }
        }
        // ... (validerEtPlacerNavire inchangé)

        public boolean recevoirTir(int ligne, int col) {
            // Validation des coordonnées
            if (ligne < 0 || ligne >= TAILLE || col < 0 || col >= TAILLE) {
                System.out.println("Erreur: Coordonnées invalides (" + ligne + "," + col + ")");
                return false;
            }
            
            String coord = ligne + "," + col;
            this.tirsDisponibles.remove(coord); 
            
            // Mise à jour de l'historique de l'ADVERSAIRE (pour la Heatmap de l'ADVERSAIRE)
            if (this.historiqueTirs.containsKey(coord)) {
                 this.historiqueTirs.put(coord, this.historiqueTirs.get(coord) + 1);
            }
            
            if (this.plateau[ligne][col] != 'X' && this.plateau[ligne][col] != 'O') {
                if (this.plateau[ligne][col] != 'S') {
                    this.plateau[ligne][col] = 'O';
                    System.out.println("💦 À L'EAU !");
                    return false;
                } else {
                    this.plateau[ligne][col] = 'X';
                    
                    Navire navireTouche = null;
                    for (Navire navire : this.flotte) {
                        if (navire.getCoordonnees().contains(coord)) {
                            navireTouche = navire;
                            navire.toucher(coord);
                            break;
                        }
                    }

                    boolean estCoule = (navireTouche != null && navireTouche.estCoule());
                    if (estCoule) {
                        System.out.println("🚢 COULÉ ! Le " + navireTouche.getNom() + " a été détruit !");
                    }
                    
                    // Gestion de la transition d'état pour l'IA
                    if (this.nomJoueur.equals(NOM_IA)) {
                        if (!estCoule) {
                            this.cibleToucheeNonCoulee.add(coord);
                        } else {
                            // Supprimer toutes les coordonnées du navire coulé du mode ciblage
                            this.cibleToucheeNonCoulee.removeAll(navireTouche.getCoordonnees());
                            // Si toutes les cibles sont coulées, revenir au mode Chasse (aléatoire)
                            if (this.cibleToucheeNonCoulee.isEmpty()) {
                                this.directionPotentielle.clear();
                            }
                        }
                    }
                    return true;
                }
            } else {
                System.out.println("Erreur: Tentative de tir sur une case déjà jouée (ce cas est géré en amont par l'IA et le joueur)");
                return false;
            }
        }
        
        // --- LOGIQUE DE TIR DE L'IA (CHASSE-CIBLAGE) ---
        
        /**
         * L'IA tire de manière stratégique ou aléatoire selon son niveau de difficulté.
         */
        public boolean tirerStrategiquement(Grille cible) {
            
            int ligne = -1, col = -1;
            
            if (this.niveauDifficulte == NiveauIA.ALEATOIRE || cibleToucheeNonCoulee.isEmpty()) {
                // Mode Chasse : Tir purement aléatoire (même pour IA Ciblage si pas de cible)
                if (cible.tirsDisponibles.isEmpty()) return false;
                
                String coordStr = cible.tirsDisponibles.get(random.nextInt(cible.tirsDisponibles.size()));
                String[] parts = coordStr.split(",");
                ligne = Integer.parseInt(parts[0]);
                col = Integer.parseInt(parts[1]);
                
            } else if (this.niveauDifficulte == NiveauIA.CIBLAGE && !cibleToucheeNonCoulee.isEmpty()) {
                // Mode Ciblage : Poursuivre EXCLUSIVEMENT la cible touchée jusqu'à la couler
                
                String coupChoisi = choisirCoupCiblage(cible);
                if (coupChoisi == null) {
                    // Tous les coups autour de la cible ont été essayés, continuer en aléatoire
                    // jusqu'à ce qu'on touche à nouveau pour relancer le ciblage
                    if (cible.tirsDisponibles.isEmpty()) return false;
                    
                    // En dernier recours : tirer aléatoire autour de la première cible
                    String premierTouche = cibleToucheeNonCoulee.get(0);
                    String[] parts = premierTouche.split(",");
                    int r0 = Integer.parseInt(parts[0]);
                    int c0 = Integer.parseInt(parts[1]);
                    
                    // Essayer tous les coups non joués autour (même en diagonale)
                    List<String> coupsSurPlace = new ArrayList<>();
                    for (int dr = -1; dr <= 1; dr++) {
                        for (int dc = -1; dc <= 1; dc++) {
                            if (dr == 0 && dc == 0) continue;
                            int r = r0 + dr;
                            int c = c0 + dc;
                            String coord = r + "," + c;
                            if (r >= 0 && r < Grille.TAILLE && c >= 0 && c < Grille.TAILLE && 
                                cible.tirsDisponibles.contains(coord)) {
                                coupsSurPlace.add(coord);
                            }
                        }
                    }
                    
                    if (!coupsSurPlace.isEmpty()) {
                        coupChoisi = coupsSurPlace.get(random.nextInt(coupsSurPlace.size()));
                    } else {
                        // Si vraiment aucun coup possible, tirer aléatoire complet
                        String coordStr = cible.tirsDisponibles.get(random.nextInt(cible.tirsDisponibles.size()));
                        coupChoisi = coordStr;
                    }
                }
                
                String[] parts = coupChoisi.split(",");
                ligne = Integer.parseInt(parts[0]);
                col = Integer.parseInt(parts[1]);
            }
            
            System.out.println(this.nomJoueur + " tire sur " + ligne + "," + col + "...");
            boolean resultat = cible.recevoirTir(ligne, col);
            
            // Si l'IA touche et qu'elle est en mode CIBLAGE, mémoriser la case pour le prochain ciblage
            if (resultat && this.niveauDifficulte == NiveauIA.CIBLAGE && this.nomJoueur.equals(NOM_IA)) {
                String coord = ligne + "," + col;
                if (!this.cibleToucheeNonCoulee.contains(coord)) {
                    this.cibleToucheeNonCoulee.add(coord);
                    // Réinitialiser les directions potentielles pour explorer autour du nouveau toucher
                    this.directionPotentielle.clear();
                }
            }
            
            return resultat;
        }
        
        /**
         * Choisit le prochain coup en mode Ciblage (IA avancée).
         * Stratégie : poursuite EXCLUSIVE autour de la première case touchée jusqu'à la couler complètement.
         * L'IA ne touche qu'UNE seule cible à la fois.
         */
        private String choisirCoupCiblage(Grille cible) {
            if (cibleToucheeNonCoulee.isEmpty()) {
                return null;
            }
            
            // Récupérer la première case touchée non coulée (UNE SEULE CIBLE)
            String premierTouche = cibleToucheeNonCoulee.get(0); 
            String[] parts = premierTouche.split(",");
            int r0 = Integer.parseInt(parts[0]);
            int c0 = Integer.parseInt(parts[1]);
            
            // Cas 1 : Plusieurs cases alignées (direction établie)
            if (cibleToucheeNonCoulee.size() > 1) {
                // Déterminer la direction basée sur les deux premiers coups
                String deuxiemeTouche = cibleToucheeNonCoulee.get(1);
                String[] parts2 = deuxiemeTouche.split(",");
                int r1 = Integer.parseInt(parts2[0]);
                int c1 = Integer.parseInt(parts2[1]);
                
                // Direction établie
                int dr = (r1 > r0) ? 1 : (r1 < r0) ? -1 : 0;
                int dc = (c1 > c0) ? 1 : (c1 < c0) ? -1 : 0;
                
                // Tenter d'étendre à partir du dernier coup touché
                String dernierTouche = cibleToucheeNonCoulee.get(cibleToucheeNonCoulee.size() - 1);
                String[] partsLast = dernierTouche.split(",");
                int rLast = Integer.parseInt(partsLast[0]);
                int cLast = Integer.parseInt(partsLast[1]);
                
                // Essayer d'étendre dans la direction établie
                int rNext = rLast + dr;
                int cNext = cLast + dc;
                
                if (rNext >= 0 && rNext < TAILLE && cNext >= 0 && cNext < TAILLE && 
                    cible.plateau[rNext][cNext] != 'O' && cible.plateau[rNext][cNext] != 'X') {
                    return rNext + "," + cNext; // Continuer dans la même direction
                }
                
                // Si impossible d'étendre à la fin, essayer l'autre extrémité (avant le premier)
                int rOpposite = r0 - dr;
                int cOpposite = c0 - dc;
                
                if (rOpposite >= 0 && rOpposite < TAILLE && cOpposite >= 0 && cOpposite < TAILLE && 
                    cible.plateau[rOpposite][cOpposite] != 'O' && cible.plateau[rOpposite][cOpposite] != 'X') {
                    return rOpposite + "," + cOpposite; // Essayer l'autre extrémité
                }
                
                // Si tout a échoué, continue à cibler autour du premier coup
                directionPotentielle.clear();
                int[] drArray = {-1, 1, 0, 0};
                int[] dcArray = {0, 0, -1, 1};
                for (int i = 0; i < 4; i++) {
                    int r = r0 + drArray[i];
                    int c = c0 + dcArray[i];
                    String coord = r + "," + c;
                    if (r >= 0 && r < TAILLE && c >= 0 && c < TAILLE && 
                        cible.plateau[r][c] != 'O' && cible.plateau[r][c] != 'X') {
                        directionPotentielle.add(coord);
                    }
                }
                
                if (!directionPotentielle.isEmpty()) {
                    return directionPotentielle.remove(0);
                }
                return null;
            }
            
            // Cas 2 : Un seul coup touché, explorer les 4 voisins orthogonaux SYSTÉMATIQUEMENT
            if (directionPotentielle.isEmpty()) {
                // Haut, Bas, Gauche, Droite (ordre systématique)
                int[] drArray = {-1, 1, 0, 0};
                int[] dcArray = {0, 0, -1, 1};

                for (int i = 0; i < 4; i++) {
                    int r = r0 + drArray[i];
                    int c = c0 + dcArray[i];
                    String coord = r + "," + c;

                    if (r >= 0 && r < TAILLE && c >= 0 && c < TAILLE && 
                        cible.plateau[r][c] != 'O' && cible.plateau[r][c] != 'X') {
                        directionPotentielle.add(coord);
                    }
                }
            }
            
            // Prendre le prochain voisin à tester (dans l'ordre)
            if (!directionPotentielle.isEmpty()) {
                return directionPotentielle.remove(0);
            }
            
            // Si aucune direction n'est disponible, on a besoin d'attendre ou de continuer ailleurs
            // Mais en mode Ciblage strict, on reste focalisé sur cette cible
            return null;
        }

        // --- FONCTIONS D'AIDE ET D'ANALYSE ---

        /**
         * Affiche la Heatmap des tirs adverses (coups joués).
         */
        public void afficherHeatmap() {
            System.out.println("\n--- Heatmap des Tirs Adversaires ---");
            System.out.print("   ");
            for (int j = 0; j < TAILLE; j++) { System.out.printf("%2d ", j); }
            System.out.println();

            for (int i = 0; i < TAILLE; i++) {
                System.out.printf("%2d ", i);
                for (int j = 0; j < TAILLE; j++) {
                    if (this.plateau[i][j] == 'X') {
                        System.out.print(" X "); // Touché
                    } else if (this.plateau[i][j] == 'O') {
                        System.out.print(" O "); // Manqué
                    } else {
                        System.out.print(" . "); // Non tiré
                    }
                }
                System.out.println();
            }
            System.out.println("(X=touché, O=manqué, .=non tiré)");
        }

        /**
         * Suggère le meilleur coup en appliquant la même logique que l'IA chasse-ciblage.
         * Priorité 1 : Chercher autour des navires déjà touchés (X)
         * Priorité 2 : Probabilité basée sur les tailles de navires restants
         */
        public String suggererCoup() {
            // PRIORITÉ 1 : Chercher s'il y a des X (navires touchés) non coulés
            List<String> casesTouchees = new ArrayList<>();
            for (int i = 0; i < TAILLE; i++) {
                for (int j = 0; j < TAILLE; j++) {
                    if (this.plateau[i][j] == 'X') {
                        casesTouchees.add(i + "," + j);
                    }
                }
            }
            
            // Si des navires sont touchés, suggérer autour d'eux (comme l'IA)
            if (!casesTouchees.isEmpty()) {
                // Chercher les groupes de X adjacents (navires en cours de destruction)
                List<List<String>> groupesAdjacents = new ArrayList<>();
                Set<String> traites = new HashSet<>();
                int[] drArray = {-1, 1, 0, 0};
                int[] dcArray = {0, 0, -1, 1};
                
                for (String coord : casesTouchees) {
                    if (traites.contains(coord)) continue;
                    
                    // BFS pour trouver tous les X adjacents
                    List<String> groupe = new ArrayList<>();
                    Queue<String> queue = new LinkedList<>();
                    queue.add(coord);
                    traites.add(coord);
                    
                    while (!queue.isEmpty()) {
                        String current = queue.poll();
                        groupe.add(current);
                        String[] parts = current.split(",");
                        int r = Integer.parseInt(parts[0]);
                        int c = Integer.parseInt(parts[1]);
                        
                        for (int i = 0; i < 4; i++) {
                            int nr = r + drArray[i];
                            int nc = c + dcArray[i];
                            if (nr >= 0 && nr < TAILLE && nc >= 0 && nc < TAILLE && 
                                this.plateau[nr][nc] == 'X' && !traites.contains(nr + "," + nc)) {
                                traites.add(nr + "," + nc);
                                queue.add(nr + "," + nc);
                            }
                        }
                    }
                    
                    if (groupe.size() > 1) {
                        groupesAdjacents.add(groupe);
                    }
                }
                
                // Filtrer les groupes coulés : vérifier directement si un navire est coulé
                List<List<String>> groupesFiltres = new ArrayList<>();
                for (List<String> groupe : groupesAdjacents) {
                    // Vérifier si ce groupe appartient à un navire coulé
                    boolean appartientANavireCoule = false;
                    
                    for (Navire navire : this.flotte) {
                        // Si le navire est coulé
                        if (navire.estCoule()) {
                            // Vérifier si au moins une case du groupe appartient à ce navire coulé
                            List<String> coordsNavire = navire.getCoordonnees();
                            for (String caseGroupe : groupe) {
                                if (coordsNavire.contains(caseGroupe)) {
                                    appartientANavireCoule = true;
                                    break;
                                }
                            }
                            if (appartientANavireCoule) break;
                        }
                    }
                    
                    // Ne garder que les groupes qui n'appartiennent pas à un navire coulé
                    if (!appartientANavireCoule) {
                        groupesFiltres.add(groupe);
                    }
                }
                
                // CAS 1 : S'il y a des navires en cours de destruction (après filtrage)
                if (!groupesFiltres.isEmpty()) {
                    List<String> groupe = groupesFiltres.get(0);
                    String premierX = groupe.get(0);
                    String[] parts1 = premierX.split(",");
                    int r1 = Integer.parseInt(parts1[0]);
                    int c1 = Integer.parseInt(parts1[1]);
                    
                    String deuxiemeX = groupe.get(1);
                    String[] parts2 = deuxiemeX.split(",");
                    int r2 = Integer.parseInt(parts2[0]);
                    int c2 = Integer.parseInt(parts2[1]);
                    
                    // Déterminer la direction
                    int dr = (r2 > r1) ? 1 : (r2 < r1) ? -1 : 0;
                    int dc = (c2 > c1) ? 1 : (c2 < c1) ? -1 : 0;
                    
                    // Trouver les extrémités du groupe
                    int rMax = r1, cMax = c1;
                    int rMin = r1, cMin = c1;
                    for (String coord : groupe) {
                        String[] p = coord.split(",");
                        int r = Integer.parseInt(p[0]);
                        int c = Integer.parseInt(p[1]);
                        if ((dr != 0 && r > rMax) || (dc != 0 && c > cMax)) {
                            rMax = r;
                            cMax = c;
                        }
                        if ((dr != 0 && r < rMin) || (dc != 0 && c < cMin)) {
                            rMin = r;
                            cMin = c;
                        }
                    }
                    
                    // Compter les espaces libres disponibles
                    int espacesAvant = 0, espacesApres = 0;
                    
                    int rBefore = rMin - dr;
                    int cBefore = cMin - dc;
                    while (rBefore >= 0 && rBefore < TAILLE && cBefore >= 0 && cBefore < TAILLE && 
                           this.plateau[rBefore][cBefore] != 'O' && this.plateau[rBefore][cBefore] != 'X') {
                        espacesAvant++;
                        rBefore -= dr;
                        cBefore -= dc;
                    }
                    
                    int rAfter = rMax + dr;
                    int cAfter = cMax + dc;
                    while (rAfter >= 0 && rAfter < TAILLE && cAfter >= 0 && cAfter < TAILLE && 
                           this.plateau[rAfter][cAfter] != 'O' && this.plateau[rAfter][cAfter] != 'X') {
                        espacesApres++;
                        rAfter += dr;
                        cAfter += dc;
                    }
                    
                    // Vérifier si le navire peut être complété
                    int nbTouches = groupe.size();
                    int espacesTotaux = nbTouches + espacesAvant + espacesApres;
                    
                    // Tailles des navires disponibles
                    int[] taillesNavires = {4, 3, 3, 2, 2, 2, 1, 1, 1, 1};
                    boolean peutContinuer = false;
                    
                    for (int taille : taillesNavires) {
                        if (nbTouches <= taille && espacesTotaux >= taille) {
                            peutContinuer = true;
                            break;
                        }
                    }
                    
                    // Si on peut continuer, proposer un coup
                    if (peutContinuer) {
                        // Essayer à la fin du groupe d'abord
                        int rNext = rMax + dr;
                        int cNext = cMax + dc;
                        
                        if (rNext >= 0 && rNext < TAILLE && cNext >= 0 && cNext < TAILLE && 
                            this.plateau[rNext][cNext] != 'O' && this.plateau[rNext][cNext] != 'X') {
                            String direction = (dr == -1) ? "Haut" : (dr == 1) ? "Bas" : (dc == -1) ? "Gauche" : "Droite";
                            System.out.println("\n✓ Navire aligné en cours de destruction ! Suggestion : Continuer " + direction);
                            afficherCarteProbaliteAvecCiblage(rNext, cNext);
                            return "Suggestion : " + rNext + "," + cNext + " (continuation du navire)";
                        }
                        
                        // Sinon essayer l'autre extrémité
                        int rOpposite = rMin - dr;
                        int cOpposite = cMin - dc;
                        
                        if (rOpposite >= 0 && rOpposite < TAILLE && cOpposite >= 0 && cOpposite < TAILLE && 
                            this.plateau[rOpposite][cOpposite] != 'O' && this.plateau[rOpposite][cOpposite] != 'X') {
                            String direction = (dr == -1) ? "Bas" : (dr == 1) ? "Haut" : (dc == -1) ? "Droite" : "Gauche";
                            System.out.println("\n✓ Navire aligné en cours de destruction ! Suggestion : Continuer " + direction + " (autre extrémité)");
                            afficherCarteProbaliteAvecCiblage(rOpposite, cOpposite);
                            return "Suggestion : " + rOpposite + "," + cOpposite + " (autre extrémité du navire)";
                        }
                    }
                }
                
                // CAS 2 : Chercher un X isolé (seul, pas en groupe) qui n'appartient pas à un navire coulé
                // Vérifier aussi les X isolés
                int r0 = -1, c0 = -1;
                
                for (String coord : casesTouchees) {
                    // Vérifier si ce X est isolé (pas dans les groupes de 2+)
                    boolean estDansUnGroupe = false;
                    for (List<String> groupe : groupesFiltres) {
                        if (groupe.contains(coord)) {
                            estDansUnGroupe = true;
                            break;
                        }
                    }
                    
                    if (!estDansUnGroupe) {
                        // Ce X est isolé, vérifier s'il n'appartient pas à un navire coulé
                        boolean appartientANavireCoule = false;
                        for (Navire navire : this.flotte) {
                            if (navire.estCoule() && navire.getCoordonnees().contains(coord)) {
                                appartientANavireCoule = true;
                                break;
                            }
                        }
                        
                        // Si ce X n'appartient pas à un navire coulé, on peut l'explorer
                        if (!appartientANavireCoule) {
                            String[] parts = coord.split(",");
                            r0 = Integer.parseInt(parts[0]);
                            c0 = Integer.parseInt(parts[1]);
                            break;
                        }
                    }
                }
                
                // Si on a trouvé un X isolé valide (pas coulé)
                if (r0 != -1 && c0 != -1) {
                    String[] directions = {"Haut", "Bas", "Gauche", "Droite"};
                    
                    for (int i = 0; i < 4; i++) {
                        int r = r0 + drArray[i];
                        int c = c0 + dcArray[i];
                        
                        if (r >= 0 && r < TAILLE && c >= 0 && c < TAILLE && 
                            this.plateau[r][c] != 'O' && this.plateau[r][c] != 'X') {
                            System.out.println("\n✓ Navire détecté ! Suggestion : Tirer " + directions[i] + " de la case touchée");
                            afficherCarteProbaliteAvecCiblage(r, c);
                            return "Suggestion : " + r + "," + c + " (pour trouver le navire)";
                        }
                    }
                    
                    // Si tous les voisins directs sont joués, essayer l'extension
                    for (int i = 0; i < 4; i++) {
                        int dr = drArray[i];
                        int dc = dcArray[i];
                        
                        for (int k = 2; k < TAILLE; k++) {
                            int r = r0 + dr * k;
                            int c = c0 + dc * k;
                            
                            if (r >= 0 && r < TAILLE && c >= 0 && c < TAILLE && 
                                this.plateau[r][c] != 'O' && this.plateau[r][c] != 'X') {
                                System.out.println("\n✓ Navire en ligne possible ! Extension possible vers " + directions[i]);
                                afficherCarteProbaliteAvecCiblage(r, c);
                                return "Suggestion : " + r + "," + c + " (extension possible)";
                            }
                        }
                    }
                }
                
                // CAS 3 : Si aucun groupe valide et aucun X isolé valide, passer au mode probabilité
                // Utiliser groupesFiltres au lieu de groupesAdjacents
                if (groupesFiltres.isEmpty()) {
                    // Tous les navires sont coulés, sauter le CAS 2 et aller à la probabilité
                } else {
                    // Il y a au moins un navire en cours de destruction
                    // Explorer 4 directions autour du premier groupe
                    List<String> groupe = groupesFiltres.get(0);
                    String premierX = groupe.get(0);
                    String[] parts = premierX.split(",");
                    r0 = Integer.parseInt(parts[0]);
                    c0 = Integer.parseInt(parts[1]);
                    
                    String[] directions = {"Haut", "Bas", "Gauche", "Droite"};
                    
                    for (int i = 0; i < 4; i++) {
                        int r = r0 + drArray[i];
                        int c = c0 + dcArray[i];
                        
                        if (r >= 0 && r < TAILLE && c >= 0 && c < TAILLE && 
                            this.plateau[r][c] != 'O' && this.plateau[r][c] != 'X') {
                            System.out.println("\n✓ Navire détecté ! Suggestion : Tirer " + directions[i] + " de la case touchée");
                            afficherCarteProbaliteAvecCiblage(r, c);
                            return "Suggestion : " + r + "," + c + " (pour trouver le navire)";
                        }
                    }
                    
                    // Si tous les voisins directs sont joués, essayer l'extension
                    for (int i = 0; i < 4; i++) {
                        int dr = drArray[i];
                        int dc = dcArray[i];
                        
                        for (int k = 2; k < TAILLE; k++) {
                            int r = r0 + dr * k;
                            int c = c0 + dc * k;
                            
                            if (r >= 0 && r < TAILLE && c >= 0 && c < TAILLE && 
                                this.plateau[r][c] != 'O' && this.plateau[r][c] != 'X') {
                                System.out.println("\n✓ Navire en ligne possible ! Extension possible vers " + directions[i]);
                                afficherCarteProbaliteAvecCiblage(r, c);
                                return "Suggestion : " + r + "," + c + " (extension possible)";
                            }
                        }
                    }
                }
            }
            
            // PRIORITÉ 2 : Si aucun navire touché, utiliser la probabilité
            System.out.println("\n✓ Mode de chasse : calcul de probabilité");
            int[][] probabilite = new int[TAILLE][TAILLE];
            
            // Marquer les cases impossibles : autour des navires coulés et perpendiculaires aux alignements
            boolean[][] casesImpossibles = new boolean[TAILLE][TAILLE];
            
            // 1. Exclure les cases autour des navires coulés
            for (Navire navire : this.flotte) {
                if (navire.estCoule()) {
                    for (String coord : navire.getCoordonnees()) {
                        String[] parts = coord.split(",");
                        int i = Integer.parseInt(parts[0]);
                        int j = Integer.parseInt(parts[1]);
                        // Marquer toutes les cases autour (y compris diagonales)
                        for (int di = -1; di <= 1; di++) {
                            for (int dj = -1; dj <= 1; dj++) {
                                int ni = i + di;
                                int nj = j + dj;
                                if (ni >= 0 && ni < TAILLE && nj >= 0 && nj < TAILLE) {
                                    casesImpossibles[ni][nj] = true;
                                }
                            }
                        }
                    }
                }
            }
            
            // 2. Détecter les alignements de 2+ touches et exclure les directions perpendiculaires
            Set<String> casesAlignementCoulee = new HashSet<>();
            for (int i = 0; i < TAILLE; i++) {
                for (int j = 0; j < TAILLE; j++) {
                    if (this.plateau[i][j] == 'X') {
                        // Chercher si ce X fait partie d'un groupe coulé
                        boolean faitPartieNavireCoule = false;
                        for (Navire navire : this.flotte) {
                            if (navire.estCoule() && navire.getCoordonnees().contains(i + "," + j)) {
                                faitPartieNavireCoule = true;
                                break;
                            }
                        }
                        
                        if (!faitPartieNavireCoule) {
                            // Chercher les X adjacents dans les 4 directions orthogonales
                            boolean hasHorizontalAlign = false;
                            boolean hasVerticalAlign = false;
                            
                            // Vérifier alignement horizontal
                            if ((j > 0 && this.plateau[i][j-1] == 'X') || 
                                (j < TAILLE-1 && this.plateau[i][j+1] == 'X')) {
                                hasHorizontalAlign = true;
                            }
                            
                            // Vérifier alignement vertical
                            if ((i > 0 && this.plateau[i-1][j] == 'X') || 
                                (i < TAILLE-1 && this.plateau[i+1][j] == 'X')) {
                                hasVerticalAlign = true;
                            }
                            
                            // Si alignement horizontal détecté, exclure les cases au-dessus et en-dessous
                            if (hasHorizontalAlign && !hasVerticalAlign) {
                                if (i > 0) casesAlignementCoulee.add((i-1) + "," + j);
                                if (i < TAILLE-1) casesAlignementCoulee.add((i+1) + "," + j);
                            }
                            
                            // Si alignement vertical détecté, exclure les cases à gauche et à droite
                            if (hasVerticalAlign && !hasHorizontalAlign) {
                                if (j > 0) casesAlignementCoulee.add(i + "," + (j-1));
                                if (j < TAILLE-1) casesAlignementCoulee.add(i + "," + (j+1));
                            }
                        }
                    }
                }
            }
            
            for (int r = 0; r < TAILLE; r++) {
                for (int c = 0; c < TAILLE; c++) {
                    String coord = r + "," + c;
                    if (this.plateau[r][c] == 'X' || this.plateau[r][c] == 'O' || 
                        casesImpossibles[r][c] || casesAlignementCoulee.contains(coord)) {
                        continue;
                    }
                    
                    int[] taillesNavires = {4, 3, 3, 2, 2, 2, 1, 1, 1, 1};
                    
                    for (int taille : taillesNavires) {
                        // Placement horizontal
                        if (c + taille <= TAILLE) {
                            boolean peutPlacer = true;
                            for (int k = 0; k < taille; k++) {
                                String checkCoord = r + "," + (c + k);
                                if (this.plateau[r][c + k] == 'O' || casesImpossibles[r][c + k] || 
                                    casesAlignementCoulee.contains(checkCoord)) {
                                    peutPlacer = false;
                                    break;
                                }
                            }
                            if (peutPlacer) {
                                for (int k = 0; k < taille; k++) {
                                    probabilite[r][c + k]++;
                                }
                            }
                        }
                        
                        // Placement vertical
                        if (r + taille <= TAILLE) {
                            boolean peutPlacer = true;
                            for (int k = 0; k < taille; k++) {
                                String checkCoord = (r + k) + "," + c;
                                if (this.plateau[r + k][c] == 'O' || casesImpossibles[r + k][c] || 
                                    casesAlignementCoulee.contains(checkCoord)) {
                                    peutPlacer = false;
                                    break;
                                }
                            }
                            if (peutPlacer) {
                                for (int k = 0; k < taille; k++) {
                                    probabilite[r + k][c]++;
                                }
                            }
                        }
                    }
                }
            }

            afficherCarteProbalite(probabilite);

            int maxProb = 0;
            String meilleurCoup = "5,5";
            
            for (int r = 0; r < TAILLE; r++) {
                for (int c = 0; c < TAILLE; c++) {
                    if (this.plateau[r][c] != 'X' && this.plateau[r][c] != 'O') {
                        if (probabilite[r][c] > maxProb) {
                            maxProb = probabilite[r][c];
                            meilleurCoup = r + "," + c;
                        }
                    }
                }
            }
            
            return "Suggestion : " + meilleurCoup;
        }
        
        /**
         * Affiche une carte de probabilité avec mise en évidence d'une case ciblée.
         */
        private void afficherCarteProbaliteAvecCiblage(int rCible, int cCible) {
            System.out.println("\n--- Zone de Ciblage ---");
            System.out.print("   ");
            for (int j = 0; j < TAILLE; j++) { System.out.printf("%3d", j); }
            System.out.println();
            
            for (int i = 0; i < TAILLE; i++) {
                System.out.printf("%2d ", i);
                for (int j = 0; j < TAILLE; j++) {
                    if (i == rCible && j == cCible) {
                        System.out.printf(" ★ "); // Cible suggérée
                    } else if (this.plateau[i][j] == 'X') {
                        System.out.printf(" X ");
                    } else if (this.plateau[i][j] == 'O') {
                        System.out.printf(" O ");
                    } else {
                        System.out.printf(" . ");
                    }
                }
                System.out.println();
            }
            System.out.println("(★ = coup suggéré, X = touché, O = manqué)");
        }

        /**
         * Affiche une carte visuelle des probabilités de placement des navires.
         */
        private void afficherCarteProbalite(int[][] probabilite) {
            System.out.println("\n--- Carte de Probabilité des Navires ---");
            System.out.print("   ");
            for (int j = 0; j < TAILLE; j++) { System.out.printf("%3d", j); }
            System.out.println();
            
            int maxProb = 0;
            for (int i = 0; i < TAILLE; i++) {
                for (int j = 0; j < TAILLE; j++) {
                    if (probabilite[i][j] > maxProb) {
                        maxProb = probabilite[i][j];
                    }
                }
            }

            for (int i = 0; i < TAILLE; i++) {
                System.out.printf("%2d ", i);
                for (int j = 0; j < TAILLE; j++) {
                    int prob = probabilite[i][j];
                    char symbole;
                    
                    if (this.plateau[i][j] == 'X') {
                        symbole = 'X'; // Déjà touché
                    } else if (this.plateau[i][j] == 'O') {
                        symbole = 'O'; // Déjà manqué
                    } else if (prob == 0) {
                        symbole = '.'; // Aucune probabilité
                    } else if (prob >= maxProb * 0.8) {
                        symbole = '█'; // Très probable
                    } else if (prob >= maxProb * 0.6) {
                        symbole = '▓'; // Probable
                    } else if (prob >= maxProb * 0.4) {
                        symbole = '▒'; // Moyennement probable
                    } else {
                        symbole = '░'; // Peu probable
                    }
                    
                    System.out.printf(" %c ", symbole);
                }
                System.out.println();
            }
            System.out.println("(█=très probable, ▓=probable, ▒=moyen, ░=peu probable, .=aucune)");
        }

        public boolean tousLesNaviresSontCoules() {
            // ... (Inchangée)
            for (Navire navire : this.flotte) {
                if (!navire.estCoule()) {
                    return false;
                }
            }
            return true;
        }
    }

    // III. CLASSE PRINCIPALE : BatailleNavale 

    private NiveauIA selectionnerNiveauIA() {
        System.out.println("\nSélectionnez le niveau de difficulté de l'IA :");
        System.out.println("1. Aléatoire (Tir simple)");
        System.out.println("2. Ciblage (Stratégie Chasse-Ciblage)");
        System.out.print("Entrez votre choix (1 ou 2) : ");

        while (true) {
            if (!scanner.hasNextLine()) return NiveauIA.ALEATOIRE;
            String choix = scanner.nextLine().trim();
            switch (choix) {
                case "1":
                    return NiveauIA.ALEATOIRE;
                case "2":
                    return NiveauIA.CIBLAGE;
                default:
                    System.out.print("Choix invalide. Entrez 1 ou 2 : ");
            }
        }
    }
    
    private ModeJeu selectionnerModeJeu() {
        System.out.println("=========================================");
        System.out.println("⚔️ Bataille Navale ⚔️");
        System.out.println("=========================================");
        System.out.println("Sélectionnez le mode de jeu :");
        System.out.println("1. Joueur vs. Joueur (JvJ)");
        System.out.println("2. Joueur vs. Ordinateur (JvO)");
        System.out.print("Entrez votre choix (1 ou 2) : ");

        while (true) {
            if (!scanner.hasNextLine()) return ModeJeu.PVP;
            String choix = scanner.nextLine().trim();
            switch (choix) {
                case "1":
                    niveauActif = NiveauIA.ALEATOIRE; // Niveau par défaut pour JvJ (non utilisé)
                    return ModeJeu.PVP;
                case "2":
                    niveauActif = selectionnerNiveauIA(); // Sélection du niveau
                    return ModeJeu.PVC;
                default:
                    System.out.print("Choix invalide. Entrez 1 ou 2 : ");
            }
        }
    }

    public void demarrerJeu() {
        modeActif = selectionnerModeJeu();
        
        String nomJ1 = "Joueur 1";
        String nomJ2;
        
        if (modeActif == ModeJeu.PVP) {
            nomJ2 = "Joueur 2";
        } else {
            nomJ2 = NOM_IA;
        }

        // Initialisation des Grilles avec le niveau de difficulté
        this.joueur1Grille = new Grille(nomJ1, scanner, random, niveauActif); // Joueur 1 toujours au niveau de l'IA s'il y a une IA
        this.joueur2Grille = new Grille(nomJ2, scanner, random, niveauActif); // Niveau effectif pour l'IA
        
        // --- PHASE DE PLACEMENT (inchangée) ---
        
        // ... (placement et pause)

        this.joueur1Grille.placerFlotte();
        
        System.out.println("\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n"); 
        if (modeActif == ModeJeu.PVP) {
            System.out.println("Appuyez sur Entrée pour que " + this.joueur2Grille.getNomJoueur() + " place ses navires...");
            if (this.scanner.hasNextLine()) this.scanner.nextLine();
        } else {
            System.out.println(NOM_IA + " place ses navires...");
        }
        
        this.joueur2Grille.placerFlotte();
        
        System.out.println("\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n");
        System.out.println("--- PHASE DE COMBAT COMMENCE ! ---");

        Grille joueurActif = this.joueur1Grille;
        Grille adversaire = this.joueur2Grille;

        while(!this.joueur1Grille.tousLesNaviresSontCoules() && !this.joueur2Grille.tousLesNaviresSontCoules()) {
            boolean aRejoue;
            do {
                System.out.println("\n-----------------------------------------");
                System.out.println("▶️ C'est au tour de : " + joueurActif.getNomJoueur());
                
                // Affichage et aide à la décision pour le joueur humain
                if (!joueurActif.getNomJoueur().equals(NOM_IA)) {
                    System.out.println("\n--- Votre Plateau (" + joueurActif.getNomJoueur() + ") ---");
                    joueurActif.afficher(false);
                    
                    System.out.println("\n--- Plateau Adverse (" + adversaire.getNomJoueur() + ") ---");
                    adversaire.afficher(true);
                    
                    // Demander au joueur s'il veut voir la suggestion
                    System.out.print("\nVoulez-vous voir la suggestion de coups ? (O/N) : ");
                    String reponse = scanner.nextLine().trim().toUpperCase();
                    if (reponse.equals("O") || reponse.equals("OUI")) {
                        // Fonctionnalités d'aide
                        joueurActif.afficherHeatmap(); // Heatmap des tirs que l'ADVERSAIRE a joué sur MON plateau
                        System.out.println(adversaire.suggererCoup()); // Suggestion de coup
                    }
                }

                if (joueurActif.getNomJoueur().equals(NOM_IA)) {
                    // L'IA tire de manière stratégique
                    try { Thread.sleep(1000); } catch (InterruptedException e) {} 
                    aRejoue = joueurActif.tirerStrategiquement(adversaire);
                } else {
                    // Le joueur humain tire (avec gestion robuste)
                    int ligne = -1;
                    int col = -1;
                    boolean coordsValides = false;

                    while(!coordsValides) {
                        System.out.print("Entrez les coordonnées de tir (Ligne,Colonne) : ");
                        try {
                            if (!this.scanner.hasNextLine()) break;
                            String input = this.scanner.nextLine().trim();
                            String[] parts = input.split(",");
                            if (parts.length == 2) {
                                ligne = Integer.parseInt(parts[0].trim());
                                col = Integer.parseInt(parts[1].trim());
                                if (ligne >= 0 && ligne < Grille.TAILLE && col >= 0 && col < Grille.TAILLE) {
                                    coordsValides = true;
                                } else {
                                    System.out.println("Coordonnées hors-limites (0-9).");
                                }
                            } else {
                                System.out.println("Format invalide. Utilisez Ligne,Colonne (ex: 5,2).");
                            }
                        } catch (NumberFormatException e) {
                            System.out.println("Entrée non numérique. Veuillez entrer des nombres.");
                        }
                    }
                    aRejoue = adversaire.recevoirTir(ligne, col);
                }
            } while(!adversaire.tousLesNaviresSontCoules() && aRejoue);

            if (!adversaire.tousLesNaviresSontCoules()) {
                // Changement de tour
                Grille temp = joueurActif;
                joueurActif = adversaire;
                adversaire = temp;
                
                System.out.println("\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n");
                
                if (!joueurActif.getNomJoueur().equals(NOM_IA)) {
                    System.out.println("Tour terminé. Appuyez sur Entrée pour que " + joueurActif.getNomJoueur() + " joue...");
                    if (this.scanner.hasNextLine()) this.scanner.nextLine();
                } else {
                    System.out.println("Tour terminé. L'ordinateur va jouer...");
                }
            }
        }

        // --- FIN DE PARTIE ---
        System.out.println("\n\n🎉 FIN DE PARTIE ! 🎉");
        if (this.joueur1Grille.tousLesNaviresSontCoules()) {
            System.out.println("Le vainqueur est : " + this.joueur2Grille.getNomJoueur() + " ! Bravo !");
        } else {
            System.out.println("Le vainqueur est : " + this.joueur1Grille.getNomJoueur() + " ! Bravo !");
        }

        System.out.println("\n--- Grilles Finales ---");
        System.out.println("Grille de " + this.joueur1Grille.getNomJoueur() + " :");
        this.joueur1Grille.afficher(false);
        System.out.println("Grille de " + this.joueur2Grille.getNomJoueur() + " :");
        this.joueur2Grille.afficher(false);
    }

    public static void main(String[] args) {
         BatailleNavale jeu = new BatailleNavale();
        jeu.demarrerJeu();
    }
}



