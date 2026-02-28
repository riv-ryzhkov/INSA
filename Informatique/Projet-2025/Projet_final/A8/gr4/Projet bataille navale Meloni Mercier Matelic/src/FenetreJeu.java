import javax.swing.*;
import java.awt.*;

public class FenetreJeu extends JFrame {
    // ÉTATS DU JEU
    private enum EtatJeu { PLACEMENT_J1, PLACEMENT_J2, COMBAT }
    private EtatJeu etatActuel;

    // DONNÉES
    private Joueur joueur1;
    private Joueur joueur2;
    private Joueur joueurCourant;     // Qui joue/place actuellement ?
    private Joueur adversaireCourant; // Qui est la cible ?

    // VARIABLES DE PLACEMENT
    private int navireIndex = 0;      // Quel navire est-on en train de placer ? (0 à 9)
    private boolean horizontal = true; // Orientation actuelle

    // INTERFACE
    private JButton[][] boutonsTir = new JButton[10][10]; // Grille de gauche (Tirs/Placement)
    private JPanel panelMaGrille = new JPanel(new GridLayout(10, 10)); // Grille de droite (Ma flotte)
    private JLabel infoLabel = new JLabel("Bienvenue !");
    private JLabel labelTitreGauche = new JLabel();
    private JLabel labelTitreDroite = new JLabel();
    
    // Bouton spécial pour la phase de placement
    private JButton boutonPivoter = new JButton("Pivoter : Horizontal");

    public FenetreJeu(Joueur j1, Joueur j2) {
        this.joueur1 = j1;
        this.joueur2 = j2;

        setTitle("Bataille Navale");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(1100, 650);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout());

        // --- Construction de l'interface ---
        JPanel panelCentral = new JPanel(new GridLayout(1, 2, 20, 0));
        panelCentral.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));

        // ZONE GAUCHE (Interactive)
        JPanel pGauche = new JPanel(new BorderLayout());
        JPanel headerGauche = new JPanel(new FlowLayout());
        headerGauche.add(labelTitreGauche);
        
        // Configuration du bouton pivoter
        boutonPivoter.addActionListener(e -> basculerOrientation());
        boutonPivoter.setBackground(Color.ORANGE);
        headerGauche.add(boutonPivoter); 
        
        pGauche.add(headerGauche, BorderLayout.NORTH);
        
        JPanel gridTir = new JPanel(new GridLayout(10, 10));
        initialiserGrilleInteractive(gridTir);
        pGauche.add(gridTir, BorderLayout.CENTER);

        // ZONE DROITE (Visuelle)
        JPanel pDroite = new JPanel(new BorderLayout());
        labelTitreDroite.setHorizontalAlignment(SwingConstants.CENTER);
        pDroite.add(labelTitreDroite, BorderLayout.NORTH);
        pDroite.add(panelMaGrille, BorderLayout.CENTER);

        panelCentral.add(pGauche);
        panelCentral.add(pDroite);

        add(infoLabel, BorderLayout.NORTH);
        add(panelCentral, BorderLayout.CENTER);

        // --- DÉMARRAGE ---
        // On commence par placer les navires du Joueur 1
        commencerPlacement(joueur1);
        
        setVisible(true);
    }

    // =========================================================
    // LOGIQUE DE PLACEMENT
    // =========================================================

    private void commencerPlacement(Joueur j) {
        joueurCourant = j;
        
        if (j == joueur1) etatActuel = EtatJeu.PLACEMENT_J1;
        else etatActuel = EtatJeu.PLACEMENT_J2;

        // Si c'est une IA, elle place tout seule et on passe à la suite
        if (joueurCourant instanceof IA) {
            joueurCourant.placerNavires();
            finPlacementJoueur();
        } else {
            // Si c'est un humain, on prépare l'interface
            navireIndex = 0;
            boutonPivoter.setVisible(true);
            boutonPivoter.setEnabled(true);
            mettreAJourVuePlacement();
            JOptionPane.showMessageDialog(this, j.getNom() + ", à vous de placer vos navires !");
        }
    }

    private void clicCasePlacement(int x, int y) {
        // MODIFICATION : Accès direct à .flotte
        Navire n = joueurCourant.flotte.get(navireIndex);

        if (joueurCourant.getGrille().peutPlacer(x, y, n.getTaille(), horizontal)) {
            joueurCourant.getGrille().placer(n, x, y, horizontal);
            navireIndex++; // On passe au navire suivant

            // MODIFICATION : Accès direct à .flotte.size()
            if (navireIndex >= joueurCourant.flotte.size()) {
                finPlacementJoueur(); // Tous les navires sont placés
            } else {
                mettreAJourVuePlacement(); // On affiche le navire suivant à placer
            }
        } else {
            Toolkit.getDefaultToolkit().beep();
            infoLabel.setText("Placement impossible ici ! (Chevauchement ou hors limites)");
        }
    }

    private void finPlacementJoueur() {
        if (etatActuel == EtatJeu.PLACEMENT_J1) {
            // J1 a fini, on passe à J2
            commencerPlacement(joueur2);
        } else {
            // Tout le monde a fini, on lance le combat !
            lancerCombat();
        }
    }

    private void basculerOrientation() {
        horizontal = !horizontal;
        boutonPivoter.setText("Pivoter : " + (horizontal ? "Horizontal" : "Vertical"));
    }

    private void mettreAJourVuePlacement() {
        // MODIFICATION : Accès direct à .flotte
        Navire n = joueurCourant.flotte.get(navireIndex);
        
        labelTitreGauche.setText("PLACEMENT : Cliquez pour placer");
        labelTitreDroite.setText("Votre Grille (" + joueurCourant.getNom() + ")");
        infoLabel.setText("Placez : " + n.getNom() + " (" + n.getTaille() + " cases)");

        // À gauche : On affiche la grille du joueur pour qu'il clique dessus
        rafraichirGrilleInteractiveEnModePlacement();

        // À droite : On affiche la même chose pour confirmer visuellement
        rafraichirPanelMaGrille(joueurCourant);
    }

    // =========================================================
    // LOGIQUE DE COMBAT
    // =========================================================

    private void lancerCombat() {
        etatActuel = EtatJeu.COMBAT;
        boutonPivoter.setVisible(false); // On cache le bouton pivoter
        
        joueurCourant = joueur1;
        adversaireCourant = joueur2;
        
        // Masquer l'écran pour transition si JvJ
        passerAuJoueurSuivant(true); 
    }

    private void clicCaseCombat(int x, int y) {
        Coordonnee cible = new Coordonnee(x, y);
        String res = adversaireCourant.recevoirTir(cible);
        joueurCourant.analyserResultat(cible, res);

        // Mise à jour visuelle du bouton cliqué
        JButton btn = boutonsTir[x][y];
        if (res.contains("Touché") || res.contains("Coulé")) {
            btn.setBackground(Color.RED);
            btn.setText("X");
            btn.setEnabled(false);
            
            if (adversaireCourant.aPerdu()) {
                JOptionPane.showMessageDialog(this, "VICTOIRE ! " + joueurCourant.getNom() + " a gagné !");
                System.exit(0);
            }
            JOptionPane.showMessageDialog(this, "BOUM ! " + res + "\nVous rejouez !");
        } else {
            btn.setBackground(Color.WHITE);
            btn.setText("O");
            btn.setEnabled(false);
            JOptionPane.showMessageDialog(this, "Raté... Fin du tour.");
            passerAuJoueurSuivant(false);
        }
    }

    private void passerAuJoueurSuivant(boolean premierTour) {
        if (!premierTour) {
            // Échange des rôles
            Joueur temp = joueurCourant;
            joueurCourant = adversaireCourant;
            adversaireCourant = temp;
        }

        if (joueurCourant instanceof IA) {
            mettreAJourVueCombat();
            // Délai pour l'IA
            Timer timer = new Timer(1000, e -> tourIA());
            timer.setRepeats(false);
            timer.start();
        } else {
            // Transition Humain
            if (!premierTour && adversaireCourant instanceof Humain) {
                // Seulement si JvJ, on cache l'écran
                 JOptionPane.showConfirmDialog(this, 
                     "Tour de " + joueurCourant.getNom() + ".\nCliquez quand vous êtes prêt !", 
                     "Changement", JOptionPane.DEFAULT_OPTION);
            }
            mettreAJourVueCombat();
        }
    }

    private void tourIA() {
        IA ia = (IA) joueurCourant;
        boolean rejouer = true;
        while (rejouer && !adversaireCourant.aPerdu()) {
            Coordonnee cible = ia.choisirCible();
            String res = adversaireCourant.recevoirTir(cible);
            ia.analyserResultat(cible, res);
            
            if (res.contains("Touché") || res.contains("Coulé")) {
                rejouer = true;
                if (adversaireCourant.aPerdu()) {
                    mettreAJourVueCombat();
                    JOptionPane.showMessageDialog(this, "L'ordinateur a gagné !");
                    System.exit(0);
                }
            } else {
                rejouer = false;
            }
        }
        passerAuJoueurSuivant(false);
    }

    // =========================================================
    // AFFICHAGE ET OUTILS
    // =========================================================

    private void mettreAJourVueCombat() {
        labelTitreGauche.setText("Cibles (Grille de " + adversaireCourant.getNom() + ")");
        labelTitreDroite.setText("Ma Flotte (" + joueurCourant.getNom() + ")");
        infoLabel.setText("Au combat ! Tour de " + joueurCourant.getNom());

        // 1. Grille de Droite (Mes navires)
        rafraichirPanelMaGrille(joueurCourant);

        // 2. Grille de Gauche (Tirs)
        Grille gAdv = adversaireCourant.getGrille();
        for (int i = 0; i < 10; i++) {
            for (int j = 0; j < 10; j++) {
                JButton btn = boutonsTir[i][j];
                btn.setText("");
                btn.setEnabled(true);

                if (gAdv.estTouche(i, j)) {
                    btn.setBackground(Color.RED);
                    btn.setText("X");
                    btn.setEnabled(false);
                } else if (gAdv.estALeau(i, j)) {
                    btn.setBackground(Color.WHITE);
                    btn.setText("O");
                    btn.setEnabled(false);
                } else {
                    btn.setBackground(new Color(173, 216, 230));
                }
            }
        }
    }

    private void rafraichirGrilleInteractiveEnModePlacement() {
        // En mode placement, la grille interactive (gauche) montre NOS bateaux
        Grille g = joueurCourant.getGrille();
        for (int i = 0; i < 10; i++) {
            for (int j = 0; j < 10; j++) {
                JButton btn = boutonsTir[i][j];
                btn.setText("");
                btn.setEnabled(true);
                
                if (g.aUnNavire(i, j)) {
                    btn.setBackground(Color.GRAY); // Navire déjà placé
                    // On peut désactiver pour éviter de cliquer dessus si on veut
                    // mais ici on laisse actif, si le joueur clique ça dira "occupé"
                } else {
                    btn.setBackground(new Color(173, 216, 230)); // Eau libre
                }
            }
        }
    }

    private void rafraichirPanelMaGrille(Joueur joueurCible) {
        panelMaGrille.removeAll();
        Grille g = joueurCible.getGrille();
        for (int i = 0; i < 10; i++) {
            for (int j = 0; j < 10; j++) {
                JLabel lbl = new JLabel();
                lbl.setOpaque(true);
                lbl.setBorder(BorderFactory.createLineBorder(Color.GRAY));
                
                if (g.estTouche(i, j)) lbl.setBackground(Color.RED);
                else if (g.estALeau(i, j)) lbl.setBackground(Color.WHITE);
                else if (g.aUnNavire(i, j)) lbl.setBackground(Color.GRAY);
                else lbl.setBackground(new Color(173, 216, 230));
                
                panelMaGrille.add(lbl);
            }
        }
        panelMaGrille.revalidate();
        panelMaGrille.repaint();
    }

    private void initialiserGrilleInteractive(JPanel panel) {
        for (int i = 0; i < 10; i++) {
            for (int j = 0; j < 10; j++) {
                JButton btn = new JButton();
                final int x = i;
                final int y = j;
                
                // Le clic fait quelque chose de différent selon l'état du jeu !
                btn.addActionListener(e -> {
                    if (etatActuel == EtatJeu.COMBAT) {
                        clicCaseCombat(x, y);
                    } else {
                        clicCasePlacement(x, y);
                    }
                });
                
                boutonsTir[i][j] = btn;
                panel.add(btn);
            }
        }
    }
}