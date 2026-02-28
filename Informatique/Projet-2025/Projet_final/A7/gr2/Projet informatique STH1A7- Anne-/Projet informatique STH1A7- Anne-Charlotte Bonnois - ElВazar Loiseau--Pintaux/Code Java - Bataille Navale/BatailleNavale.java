
// Version complète
//  - Placement manuel ou aléatoire
//  - Mode Joueur vs Joueur ou Joueur vs IA
//  - Choix IA aléatoire ou IA chasse avancée


import java.util.*;

public class BatailleNavale {

    static final int TAILLE = 10;
    static final int[] FLOTTE = {4,3,3,2,2,1};

    enum Case { VIDE, BATEAU, TOUCHE, RATE }

    
    // PLATEAU
   
    static class Plateau {
        Case[][] grille = new Case[TAILLE][TAILLE];

        Plateau() {
            for (int r=0; r<TAILLE; r++)
                for (int c=0; c<TAILLE; c++)
                    grille[r][c] = Case.VIDE;
        }

        boolean dansLimites(int r, int c) {
            return r>=0 && r<TAILLE && c>=0 && c<TAILLE;
        }

        boolean peutPlacer(int r, int c, int len, boolean horiz) {
            for (int i=0; i<len; i++) {
                int rr = r + (horiz?0:i);
                int cc = c + (horiz?i:0);
                if (!dansLimites(rr,cc) || grille[rr][cc] != Case.VIDE)
                    return false;
            }
            return true;
        }

        boolean placer(int r, int c, int len, boolean horiz) {
            if (!peutPlacer(r,c,len,horiz)) return false;
            for (int i=0; i<len; i++) {
                int rr = r + (horiz?0:i);
                int cc = c + (horiz?i:0);
                grille[rr][cc] = Case.BATEAU;
            }
            return true;
        }

        void placerAleatoire(int len, Random rand) {
            while (true) {
                boolean horiz = rand.nextBoolean();
                int r = rand.nextInt(TAILLE);
                int c = rand.nextInt(TAILLE);
                if (placer(r,c,len,horiz)) return;
            }
        }

        boolean tirer(int r, int c) {
            if (!dansLimites(r,c)) return false;
            if (grille[r][c] == Case.BATEAU) {
                grille[r][c] = Case.TOUCHE;
                return true;
            }
            if (grille[r][c] == Case.VIDE) {
                grille[r][c] = Case.RATE;
            }
            return false;
        }

        boolean toutCoule() {
            for (int r=0; r<TAILLE; r++)
                for (int c=0; c<TAILLE; c++)
                    if (grille[r][c] == Case.BATEAU) return false;
            return true;
        }

        void afficher(boolean reveler) {
            System.out.println("  1 2 3 4 5 6 7 8 9 10");
            for (int r=0; r<TAILLE; r++) {
                System.out.print((char)('A'+r) + " ");
                for (int c=0; c<TAILLE; c++) {
                    Case cell = grille[r][c];
                    char out = '.';
                    if (cell == Case.RATE) out = 'o';
                    if (cell == Case.TOUCHE) out = 'X';
                    if (reveler && cell == Case.BATEAU) out = 'S';
                    System.out.print(out + " ");
                }
                System.out.println();
            }
        }
    }

   
    // JOUEUR
    
    static abstract class Joueur {
        Plateau propre = new Plateau();     // ses bateaux
        Plateau vue = new Plateau();        // ce qu'il sait de l'adversaire
        String nom;

        Joueur(String n) { nom = n; }

        abstract void placerFlotte(Scanner sc, Random rand);
        abstract int[] choisirTir(Scanner sc);
    }

  
    // JOUEUR HUMAIN
   
    static class JoueurHumain extends Joueur {
        JoueurHumain(String n) { super(n); }

        @Override
        void placerFlotte(Scanner sc, Random rand) {
            System.out.println(nom + ": voulez-vous placer vos bateaux manuellement ? (O/N)");
            boolean manuel = sc.nextLine().trim().equalsIgnoreCase("O");

            for (int len : FLOTTE) {
                if (!manuel) {
                    propre.placerAleatoire(len, rand);
                    continue;
                }

                while (true) {
                    propre.afficher(true);
                    System.out.println("Placer bateau taille " + len + " (ex : A5 H ou A5 V)");
                    String ligne = sc.nextLine().trim().toUpperCase();
                    try {
                        String[] t = ligne.split(" ");
                        int r = t[0].charAt(0) - 'A';
                        int c = Integer.parseInt(t[0].substring(1)) - 1;
                        boolean horiz = t[1].equals("H");
                        if (propre.placer(r,c,len,horiz)) break;
                        System.out.println("Placement impossible.");
                    } catch (Exception e) { System.out.println("Format incorrect."); }
                }
            }
        }

        @Override
        int[] choisirTir(Scanner sc) {
            while (true) {
                System.out.print(nom + ", case à tirer (ex : B7) : ");
                String s = sc.nextLine().trim().toUpperCase();

                try {
                    int r = s.charAt(0) - 'A';
                    int c = Integer.parseInt(s.substring(1)) - 1;
                    if (r>=0 && r<TAILLE && c>=0 && c<TAILLE)
                        if (vue.grille[r][c] == Case.VIDE)
                            return new int[]{r,c};
                    System.out.println("Case invalide ou déjà testée.");
                } catch (Exception e) {
                    System.out.println("Entrée invalide.");
                }
            }
        }
    }

  
    // IA (0 = aléatoire, 1 = chasse avancée)
    
    static class IA extends Joueur {
        Random rand;
        int difficulte;
        Deque<int[]> cibles = new ArrayDeque<>();
        int lastHitR=-1, lastHitC=-1, prevHitR=-1, prevHitC=-1;

        IA(String n, Random r, int diff) {
            super(n);
            rand=r; difficulte=diff;
        }

        @Override
        void placerFlotte(Scanner sc, Random rand) {
            for (int len : FLOTTE) propre.placerAleatoire(len, rand);
            System.out.println(nom + " a placé sa flotte.");
        }

        @Override
        int[] choisirTir(Scanner sc) {
            if (difficulte==1 && !cibles.isEmpty()) {
                int[] t = cibles.pollFirst();
                if (vue.grille[t[0]][t[1]] == Case.VIDE) return t;
                return choisirTir(sc);
            }

            while (true) {
                int r = rand.nextInt(TAILLE);
                int c = rand.nextInt(TAILLE);
                if (vue.grille[r][c] == Case.VIDE) return new int[]{r,c};
            }
        }

        void miseAJourIA(int r, int c, boolean touche) {
            if (difficulte == 0) return;

            if (touche) {
                prevHitR = lastHitR; prevHitC = lastHitC;
                lastHitR = r; lastHitC = c;

                if (prevHitR != -1) {
                    int dr = Integer.signum(lastHitR - prevHitR);
                    int dc = Integer.signum(lastHitC - prevHitC);

                    int nr = lastHitR + dr, nc = lastHitC + dc;
                    if (dansLimites(nr,nc) && vue.grille[nr][nc] == Case.VIDE)
                        cibles.addFirst(new int[]{nr,nc});

                    int rr = prevHitR - dr, rc = prevHitC - dc;
                    if (dansLimites(rr,rc) && vue.grille[rr][rc] == Case.VIDE)
                        cibles.addFirst(new int[]{rr,rc});

                    return;
                }

                int[][] d = {{1,0},{-1,0},{0,1},{0,-1}};
                for (int[] dir : d) {
                    int nr=r+dir[0], nc=c+dir[1];
                    if (dansLimites(nr,nc) && vue.grille[nr][nc]==Case.VIDE)
                        cibles.addLast(new int[]{nr,nc});
                }
            }
        }

        boolean dansLimites(int r, int c) {
            return r>=0 && r<TAILLE && c>=0 && c<TAILLE;
        }
    }

    
    // JEU PRINCIPAL
  
    static class Jeu {
        Scanner sc = new Scanner(System.in);
        Random rand = new Random();

        void lancer() {
            System.out.println("=== Bataille Navale (simple) ===");
            System.out.println("1) Joueur vs Joueur");
            System.out.println("2) Joueur vs IA");
            int mode = lireInt(1,2);

            Joueur j1 = new JoueurHumain("Joueur 1");
            Joueur j2;

            if (mode == 1) {
                j2 = new JoueurHumain("Joueur 2");
            } else {
                System.out.println("Choisir type d'IA :");
                System.out.println("1) IA aléatoire");
                System.out.println("2) IA chasse avancée");
                int diff = lireInt(1,2);
                j2 = new IA("Ordinateur", rand, diff-1);
            }

            j1.placerFlotte(sc, rand);
            j2.placerFlotte(sc, rand);

            Joueur courant = j1, adversaire = j2;

            while (true) {
                System.out.println("\n--- Tour de " + courant.nom + " ---");
                courant.vue.afficher(false);

                boolean rejouer;
                do {
                    int[] tir = courant.choisirTir(sc);
                    int r=tir[0], c=tir[1];

                    boolean touche = adversaire.propre.tirer(r,c);
                    courant.vue.grille[r][c] = touche ? Case.TOUCHE : Case.RATE;

                    if (courant instanceof IA)
                        ((IA) courant).miseAJourIA(r,c,touche);

                    System.out.println((touche?"TOUCHÉ !":"Raté."));

                    if (adversaire.propre.toutCoule()) {
                        System.out.println("\n"+courant.nom + " a gagné !");
                        adversaire.propre.afficher(true);
                        return;
                    }

                    rejouer = touche;  // règle TOUCHÉ = rejouer
                    if (rejouer) System.out.println("→ Vous rejouez car vous avez touché !");

                } while (rejouer);

                Joueur tmp=courant; courant=adversaire; adversaire=tmp;
            }
        }

        int lireInt(int min, int max) {
            while (true) {
                try {
                    System.out.print("> ");
                    int v = Integer.parseInt(sc.nextLine());
                    if (v>=min && v<=max) return v;
                } catch (Exception e) {}
                System.out.println("Entrée invalide.");
            }
        }
    }

    public static void main(String[] args) {
        new Jeu().lancer();
    }
}
