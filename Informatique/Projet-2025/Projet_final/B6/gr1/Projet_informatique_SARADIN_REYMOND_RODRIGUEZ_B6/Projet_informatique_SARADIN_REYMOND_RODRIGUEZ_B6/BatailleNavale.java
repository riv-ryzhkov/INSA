public class BatailleNavale {

    public static void main(String[] args) {

        System.out.println("=== Bataille Navale (version console - Partie 1) ===");
        
        // Règles du jeu
        System.out.println("\nRègles du jeux :\n");
        System.out.println("Plateau 10x10 par joueur,\nFlotte : 1x4 (cuirassé), 2x3 (croiseurs), 3x2 (destroyers), 4x1 (torpilleurs),\nPlacement horizontal/vertical, sans contact,");
        System.out.println("Tour à tour, un joueur tire sur une case adverse ; touché ⇒ rejoue, à l'eau ⇒ main à l'adversaire\nUn navire est coulé quand toutes ses cases sont touchées\nVictoire : tous les navires adverses détruits.\n");         
        
        // Début 
        System.out.println("Choisissez le mode :");
        System.out.println("1 - Joueur vs Joueur (local)");
        System.out.println("2 - Joueur vs Ordinateur (IA aléatoire)");
        int mode = Affichage.lireEntierDansIntervalle("Votre choix (1 ou 2) : ", 1, 2);

        // --- Ajout de la variable de difficulté ---
        int difficulteIA = 1; 

        // Données joueurs
        String nom1 = Affichage.lireChaineNonVide("Nom du joueur 1 : ");
        String nom2;
        boolean mode_IA = false;
        
        if (mode == 1) {
            nom2 = Affichage.lireChaineNonVide("Nom du joueur 2 : ");
            while (nom2.equalsIgnoreCase(nom1)) {
                 System.out.println("\nVeuilliez choisir un nom different de l'autre joueur.");
                 nom2 = Affichage.lireChaineNonVide("Nom du joueur 2 : ");
            }  
        } else {
            nom2 = "Ordinateur";
            mode_IA = true;
            System.out.println("\nChoisissez le niveau de l'IA :");
            System.out.println("1 - Facile (Tir aléatoire)");
            System.out.println("2 - Moyen (Intelligente 1 fois sur 2)");
            System.out.println("3 - Difficile (Chasse-Ciblage active)");
            difficulteIA = Affichage.lireEntierDansIntervalle("Votre choix (1-3) : ", 1, 3);
        }

        // Plateaux (On appelle le fichier Plateau)
        int[][] etatPlateau1 = Plateau.creerGrilleEtatVide();
        int[][] idNavire1 = Plateau.creerGrilleNavires(); 
        int[] navireTouche1 = new int[Plateau.NB_NAVIRES]; 

        int[][] etatPlateau2 = Plateau.creerGrilleEtatVide();
        int[][] idNavire2 = Plateau.creerGrilleNavires();
        int[] shipHits2 = new int[Plateau.NB_NAVIRES];

        // Placement des navires pour chaque joueur
        System.out.println("\n--- Placement des navires pour " + nom1 + " ---");
        String choix1 = Affichage.lireChoixDeuxOptions("Voulez-vous placer vos navires manuellement (M) ou automatiquement (A) ? ", "M", "A");

        if (choix1.equals("M")) {
            // CHANGEMENT ICI : On appelle Affichage.Placement...
            Affichage.PlacementNaviresManuel(etatPlateau1, idNavire1, nom1, false);
        } else {
            Plateau.PlacementNaviresAleatoire(idNavire1);
            System.out.println(nom1 + " a placé ses navires automatiquement.");
        }
        
        System.out.println("\n--- Placement des navires pour " + nom2 + " ---");
        if (mode_IA) {
            Plateau.PlacementNaviresAleatoire(idNavire2);
            System.out.println("L'ordinateur a placé ses navires aléatoirement.");
        } else {
            String choix2 = Affichage.lireChoixDeuxOptions("Voulez-vous placer vos navires manuellement (M) ou automatiquement (A) ? ", "M", "A");
            if (choix2.equals("M")) {
                Affichage.PlacementNaviresManuel(etatPlateau2, idNavire2, nom2, false);
            } else {
                Plateau.PlacementNaviresAleatoire(idNavire2);
                System.out.println(nom2 + " a placé ses navires automatiquement.");
            }
        }

        // Boucle de jeu
        boolean player1Turn = true; // commence joueur 1
        while (true) {
            if (player1Turn) {
                System.out.println("\n--- Tour de " + nom1 + " ---");
                Affichage.afficherDeuxGrilles(etatPlateau1, idNavire1, navireTouche1, etatPlateau2, idNavire2, shipHits2, true); 
                
                // CHANGEMENT ICI : On appelle IA pour la heatmap
                double[][] heatmap = IA.creerHeatmap(etatPlateau2, idNavire2, shipHits2);
                Affichage.afficherHeatmap(heatmap, etatPlateau2);
                
                // CHANGEMENT ICI : On appelle Affichage pour le mouvement
                boolean again = Affichage.playerMove(nom1, etatPlateau2, idNavire2, shipHits2);
                
                if (Plateau.PartieTerminee(shipHits2)) {
                    System.out.println("\n*** " + nom1 + " a gagné ! Tous les navires adverses sont coulés. ***");
                    break;
                }
                Affichage.attendreEntree();
                player1Turn = again; 
            } else {
                System.out.println("\n--- Tour de " + nom2 + " ---");
                if (mode_IA) {
                    // CHANGEMENT ICI : On appelle IA pour jouer
                    boolean again = IA.computerMove(nom2, etatPlateau1, idNavire1, navireTouche1, difficulteIA);
                    
                    if (Plateau.PartieTerminee(navireTouche1)) {
                        System.out.println("\n*** " + nom2 + " a gagné ! ***");
                        break;
                    }
                    player1Turn = !again; 
                    Affichage.attendreEntree();
                } else {
                    Affichage.afficherDeuxGrilles(etatPlateau2, idNavire2, shipHits2, etatPlateau1, idNavire1, navireTouche1, true);
                    double[][] heatmap = IA.creerHeatmap(etatPlateau1, idNavire1, navireTouche1);
                    Affichage.afficherHeatmap(heatmap, etatPlateau1);
                    boolean again = Affichage.playerMove(nom2, etatPlateau1, idNavire1, navireTouche1);
                    if (Plateau.PartieTerminee(navireTouche1)) {
                        System.out.println("\n*** " + nom2 + " a gagné ! ***");
                        break;
                    }
                    Affichage.attendreEntree();
                    player1Turn = !again;
                }
            }
        }
        System.out.println("\nFin de la partie. Merci d'avoir joué !");
    }
}