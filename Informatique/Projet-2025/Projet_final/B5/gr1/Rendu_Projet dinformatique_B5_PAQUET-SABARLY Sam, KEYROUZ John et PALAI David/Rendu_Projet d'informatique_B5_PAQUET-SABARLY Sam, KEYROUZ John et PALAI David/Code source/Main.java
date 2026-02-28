public class Main {

    // Configuration des navires (Noms et Tailles)
    static String[] nomsNavires = {"Cuirassé", "Croiseur", "Croiseur", "Destroyer", "Destroyer", "Destroyer", "Torpilleur", "Torpilleur", "Torpilleur", "Torpilleur"};
    static int[] taillesNavires = {4, 3, 3, 2, 2, 2, 1, 1, 1, 1};

    public static void main(String[] args) {
        System.out.println("--- BATAILLE NAVALE 2025 ---");

        // 1. Configuration de la partie
        System.out.println("Choisissez le mode :\n1. Joueur vs Joueur (Local)\n2. Joueur vs Ordinateur (Amiral Nelson)");
        int mode = Lire.entierCompris(1, 2);

        int niveauIA = 1;
        if (mode == 2) {
            System.out.println("Niveau de l'IA :");
            System.out.println("1. Facile (Tirs aléatoires)");
            System.out.println("2. Moyen  (Stratégie du Damier)");
            System.out.println("3. Difficile (Chasseur de navires)");
            niveauIA = Lire.entierCompris(1, 3);
        }

        // Création des plateaux de jeu vides
        Plateau plateauJ1 = new Plateau();
        Plateau plateauJ2 = new Plateau();

        //intialisation de l'IA avec son nom amiral Nelson ---
        IA ia = new IA("Amiral Nelson", niveauIA);

        // Heatmap : pour visualiser où l'IA a tiré
        int[][] heatmap = new int[10][10];

        // 2. Placement
        System.out.println("\n--- PLACEMENT JOUEUR 1 ---");
        placerFlotte(plateauJ1, true);// true = placement manuel

        if (mode == 1) {
            transitionEcran();// Cache l'écran pour le J2
            System.out.println("\n--- PLACEMENT JOUEUR 2 ---");
            placerFlotte(plateauJ2, true);
        } else {
            System.out.println("\nL'Amiral Nelson place sa flotte...");
            placerFlotte(plateauJ2, false);// false = placement automatique aléatoire
        }

        // 3. Jeu
        boolean partieFinie = false;
        boolean tourJ1 = true;// C'est au Joueur 1 de commencer

        while (!partieFinie) {
            Plateau attaquant = tourJ1 ? plateauJ1 : plateauJ2;// Définition de qui attaque et qui défend ce tour-ci
            Plateau defenseur = tourJ1 ? plateauJ2 : plateauJ1;
            String nomAttaquant = tourJ1 ? "JOUEUR 1" : (mode == 1 ? "JOUEUR 2" : "ORDINATEUR");

            boolean rejouer = true;// Permet de rejouer si on touche !

            while (rejouer && !partieFinie) {
                // --- CAS A : C'EST À L'IA DE JOUER ---
                if (!tourJ1 && mode == 2) {
                    // --- TOUR ORDI ---
                    System.out.println("\n>>> TOUR AMIRAL");
                    // L'IA calcule son coup
                    int[] t = ia.jouerTour(defenseur);

                    heatmap[t[1]][t[0]]++;// Mise à jour stats

                    // Récupération du résultat complet (ex: "COULE Torpilleur")
                    String resIA = ia.getDernierResultat();

                    // Affichage spécial si coulé
                    if (resIA.startsWith("COULE")) {
                        // On extrait le nom après "COULE "
                        String nomBateau = resIA.substring(6);
                        System.out.println(Couleur.ROUGE + Couleur.GRAS + "☠️  L'AMIRAL NELSON A COULÉ VOTRE " + nomBateau.toUpperCase() + " ! ☠️" + Couleur.RESET);
                    }

                    // Affichage standard du tir
                    char res = defenseur.getCase(t[0], t[1]);
                    String msg = (res == 'X') ? "TOUCHÉ" : "MANQUÉ";
                    System.out.println("L'IA tire en " + (t[1]+1) + "," + (t[0]+1) + " : " + msg);

                    // Si l'IA rate ('O'), elle arrête de jouer. Sinon (Touché 'X'), elle rejoue.
                    if (res == 'O') rejouer = false;

                    afficherHeatmap(heatmap, defenseur);// Montre la carte des tirs

                } else {
                    // --- TOUR HUMAIN ---
                    System.out.println("\n--------------------------------");
                    System.out.println("C'est à " + nomAttaquant + " de jouer !");
                    System.out.println("Plateau adverse :");
                    defenseur.afficherCache();// Affiche la grille masquée (sans les bateaux ennemis)

                    System.out.println("Voulez-vous une suggestion ? (Tapez 99)");

                    System.out.println("Entrez Ligne (1-10) ou 99 pour aide :");
                    int lig_saisie = Lire.entierCompris(1, 99);

                    // --- SYSTEME D'AIDE INTELLIGENT (CHEAT CODE 99) ---
                    if (lig_saisie == 99) {
                        int[] sugg = defenseur.suggererMeilleurCoup();// Demande à l'algo de proba
                        System.out.println("💡 Conseil : Tirez en Ligne " + (sugg[1] + 1) + ", Colonne " + (sugg[0] + 1));

                        // Redemande la ligne après le conseil
                        System.out.println("Entrez Ligne (1-10) :");
                        lig_saisie = Lire.entierCompris(1, 10);
                    }

                    // Conversion coordonnées Humain (1-10) vers Java (0-9)
                    System.out.println("Entrez Colonne (1-10) :");
                    int col_saisie = Lire.entierCompris(1, 10);

                    int lig = lig_saisie - 1;
                    int col = col_saisie - 1;

                    // Tir effectif
                    String resultat = defenseur.recevoirTir(col, lig);
                    System.out.println(">>> RÉSULTAT : " + resultat);

                    // --- GESTION DES RÉSULTATS ---
                    if (resultat.equals("HORS_CADRE")) {
                        System.out.println(Couleur.ROUGE + "⚠️ Coordonnées invalides ! Vous avez tiré en dehors du plateau." + Couleur.RESET);
                    }
                    else if (resultat.equals("MANQUE") || resultat.equals("DEJA_JOUE")) {
                        rejouer = false;// On passe la main
                        if (resultat.equals("MANQUE")) {
                            System.out.println(Couleur.ROUGE + "💦 MANQUÉ !" + Couleur.RESET);
                            // --- AMIRAL NELSON SE MOQUE ---
                            if (mode == 2) System.out.println(getRepliqueAmiral("MANQUE"));
                        }
                        else System.out.println(Couleur.JAUNE + "⚠️ DÉJÀ JOUÉ..." + Couleur.RESET);
                    }
                    else {
                        // Là on est sûr que c'est TOUCHÉ ou COULÉ
                        if (resultat.startsWith("COULE")) {
                            System.out.println(Couleur.VERT + Couleur.GRAS + "\uD83D\uDCA5 BOUM ! " + resultat.substring(6) + " COULÉ ! \uD83D\uDCA5" + Couleur.RESET);
                            // --- NELSON PLEURE SON BATEAU ---
                            if (mode == 2) System.out.println(getRepliqueAmiral("COULE"));
                        } else {
                            System.out.println(Couleur.VERT + Couleur.GRAS + "🔥 TOUCHÉ ! VOUS REJOUEZ ! " + Couleur.RESET);
                            // --- NELSON RÂLE QU'IL EST TOUCHÉ ---
                            if (mode == 2) System.out.println(getRepliqueAmiral("TOUCHE"));
                        }
                    }
                }

                // Vérification de Victoire
                if (defenseur.estDefaite()) {
                    System.out.println("\n" + Couleur.GRAS + Couleur.JAUNE + "🏆 VICTOIRE DE " + nomAttaquant + " ! 🏆" + Couleur.RESET);
                    partieFinie = true;
                    rejouer = false;

                    if (mode == 2) {
                        afficherHeatmap(heatmap, defenseur);// On montre le résumé à la fin
                    }
                }
            }
            // Changement de joueur si la partie n'est pas finie
            if (!partieFinie) {
                if (mode == 1) transitionEcran();// Pause pour éviter la triche en local
                tourJ1 = !tourJ1;// Pause pour éviter la triche en local
            }
        }
    }

    // --- OUTILS ---
    // Boucle sur tous les navires définis au début
    public static void placerFlotte(Plateau p, boolean manuel) {
        for (int i = 0; i < nomsNavires.length; i++) {
            // Création de l'objet Navire actuel
            Navire n = new Navire(nomsNavires[i], taillesNavires[i]);

            if (!manuel) {
                // MODE AUTOMATIQUE (Ordinateur)
                p.placerNavireAleatoirement(n);
            } else {
                // MODE MANUEL (Humain) : On affiche le plateau pour aider le joueur à visualiser.
                p.afficher();
                boolean place = false;
                // Boucle de validation : tant que le joueur donne une position invalide (hors cadre ou sur un autre bateau)
                while (!place) {
                    System.out.println("Placement du " + n.getNom() + " (" + n.getTaille() + " cases)");

                    // 1. Demande de la Ligne
                    System.out.println("Ligne (1-10) :");
                    int lig = Lire.entierCompris(1, 10) - 1;

                    // 2. Demande de la Colonne
                    System.out.println("Colonne (1-10) :");
                    int col = Lire.entierCompris(1, 10) - 1;

                    // 3. Demande de l'Orientation
                    boolean horizontal = true;
                    // On ne demande l'orientation que si le bateau fait plus d'1 case (sinon ça sert à rien)
                    if (n.getTaille() > 1) {
                        System.out.println("Orientation (1. Horizontal, 2. Vertical) :");
                        int ori = Lire.entierCompris(1, 2);
                        horizontal = (ori == 1);
                    } else System.out.println("(Orientation ignorée : Taille 1)");

                    // Tentative de placement sur le plateau
                    place = p.placerNavire(n, col, lig, horizontal);
                    // Si la méthode renvoie false, c'est qu'il y a collision ou hors-limite
                    if (!place) System.out.println("❌ Erreur : Impossible de placer ici (Collision ou Hors cadre).");
                }
            }
        }
        // Message de confirmation à la fin du placement manuel
        if (manuel) {
            System.out.println("\n--- PLACEMENT TERMINÉ ! VOICI VOTRE FLOTTE ---");
            p.afficher();
            System.out.println("----------------------------------------------\n");
        }
    }
    // --- FONCTION DE TRANSITION (Anti-Triche pour le multi local) ---
    public static void transitionEcran() {
        System.out.println("Appuyez sur Entrée pour passer au joueur suivant...");
        Lire.S();// Attend que l'utilisateur appuie sur Entrée
        for(int i=0; i<50; i++) System.out.println();
        // Astuce : On affiche 50 lignes vides pour "effacer" l'écran afin que le joueur 2 ne voie pas les bateaux du joueur 1.
    }

    // --- AFFICHAGE DE LA "HEATMAP" (Historique des tirs) --- Cette méthode sert à afficher le plateau à la fin de la partie pour voir où l'IA a tiré
    public static void afficherHeatmap(int[][] heatmap, Plateau defenseur) {
        System.out.println("\n--- HISTORIQUE TIRS IA (Heatmap) ---");

        // Affichage de la légende des symboles
        System.out.print(Couleur.GRAS + Couleur.ROUGE + "! " + Couleur.RESET + ": Touché    ");
        System.out.print(Couleur.CYAN + "# " + Couleur.RESET + ": Manqué    ");
        System.out.println(Couleur.JAUNE + "· " + Couleur.RESET + ": Inconnu");
        System.out.println("------------------------------------");

        System.out.println("   1 2 3 4 5 6 7 8 9 10");

        // Double boucle pour parcourir toute la grille
        for (int i = 0; i < heatmap.length; i++) {
            // Affichage des numéros de ligne
            if (i+1 < 10) System.out.print(" " + (i+1) + " ");
            else System.out.print((i+1) + " ");

            for (int j = 0; j < heatmap[i].length; j++) {
                char etat = defenseur.getCase(j, i);
                // On affiche un symbole différent selon l'état de la case
                if (etat == 'X') System.out.print(Couleur.GRAS + Couleur.ROUGE + "! " + Couleur.RESET);// Touché
                else if (etat == 'O') System.out.print(Couleur.CYAN + "# " + Couleur.RESET);// Manqué
                else System.out.print(Couleur.JAUNE + "· " + Couleur.RESET);// Rien
            }
            System.out.println();// Retour à la ligne
        }
        System.out.println("------------------------------------");
    }

    // --- LE VOCABULAIRE DE L'AMIRAL ---

    // Quand tu rates ta cible (l'IA se moque)
    private static String[] phrasesRate = {
            "Mille sabords ! Dans l'eau...",
            "Vos boulets sont-ils fantômes ?",
            "Canonnier, nettoyez vos lunettes !",
            "Ce n'est qu'une vague...",
            "Le vent a dévié votre tir !"
    };

    // Quand tu touches l'IA
    private static String[] phrasesToucheSubi = {
            "Sacrebleu ! On est touchés !",
            "Branle-bas de combat ! La coque est percée !",
            "Bien joué, moussaillon...",
            "C'était de la chance !",
            "Aie ! Droit dans la soute !"
    };

    // Quand tu coules un bateau de l'IA
    private static String[] phrasesCouleSubi = {
            "Mon navire ! Vous le paierez !",
            "L'Angleterre attend que chaque homme fasse son devoir... mais ce navire est perdu.",
            "Adieu, brave équipage...",
            "Vous avez coulé ma fierté !",
            "Je n'ai pas dit mon dernier mot !"
    };

    // Méthode qui choisit une phrase au hasard selon la situation
    private static String getRepliqueAmiral(String typeEvenement) {
        String[] choix;

        // On sélectionne la bonne liste de phrases selon l'événement
        switch (typeEvenement) {
            case "MANQUE": choix = phrasesRate; break;
            case "TOUCHE": choix = phrasesToucheSubi; break;
            case "COULE":  choix = phrasesCouleSubi; break;
            default: return "Hmpf...";
        }

        // Tirage aléatoire d'un index dans le tableau
        int index = (int) (Math.random() * choix.length);

        // Retourne la phrase formatée avec de la couleur Jaune pour qu'elle ressorte bien
        return "Amiral Nelson : \"" + Couleur.JAUNE + choix[index] + Couleur.RESET + "\"";
    }
}