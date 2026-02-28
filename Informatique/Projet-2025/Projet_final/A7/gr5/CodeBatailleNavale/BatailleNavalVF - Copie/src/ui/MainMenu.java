package ui;

import ai.RandomStrategy;
import player.AIPlayer;
import player.HumanPlayer;
import player.Player;
import javax.swing.*;
// Composants Swing (JFrame, JLabel, JButton, etc.)
import java.awt.*;
// Classes pour la mise en page et l’affichage

public class MainMenu extends JFrame {
// Fenêtre du menu principal du jeu

    public MainMenu() {

        setTitle("Bataille Navale");
        // Titre de la fenêtre

        setSize(400, 300);
        // Dimensions de la fenêtre

        setDefaultCloseOperation(EXIT_ON_CLOSE);
        // Ferme l’application quand on ferme la fenêtre

        setLayout(new BorderLayout());
        // Organisation principale de la fenêtre

        JLabel title = new JLabel("Bataille Navale", SwingConstants.CENTER);
        // Titre affiché en haut du menu

        title.setFont(new Font("Arial", Font.BOLD, 24));
        // Style du titre

        add(title, BorderLayout.NORTH);
        // Ajoute le titre en haut de la fenêtre

        // Choix du mode
        JRadioButton pvp = new JRadioButton("Joueur vs Joueur");

        JRadioButton pve = new JRadioButton("Joueur vs Ordinateur", true);


        ButtonGroup modeGroup = new ButtonGroup();
        // Groupe pour rendre les boutons exclusifs

        modeGroup.add(pvp);
        modeGroup.add(pve);
        // Ajoute les deux boutons au groupe

        // Choix difficulté IA
        JComboBox<String> difficulty = new JComboBox<>(
                new String[]{"Facile", "Difficile"}
        );
        // Liste déroulante pour choisir la difficulté de l’IA

        difficulty.setEnabled(true);
        // Activée par défaut (mode IA)

        pvp.addActionListener(e -> difficulty.setEnabled(false));
        // Désactive le choix de difficulté en mode joueur vs joueur

        pve.addActionListener(e -> difficulty.setEnabled(true));
        // Active le choix de difficulté en mode joueur vs IA

        JPanel center = new JPanel(new GridLayout(5, 1));
        // Panneau central organisé verticalement

        center.add(pvp);
        center.add(pve);
        center.add(new JLabel("Difficulté IA :"));
        center.add(difficulty);
        // Ajoute les éléments au panneau central

        add(center, BorderLayout.CENTER);
        // Ajoute le panneau central à la fenêtre

        JButton start = new JButton("Jouer");
        // Bouton pour lancer la partie

        add(start, BorderLayout.SOUTH);
        // Place le bouton en bas de la fenêtre

        start.addActionListener(e -> {
            // Action déclenchée quand on clique sur "Jouer"

            String name1 = JOptionPane.showInputDialog("Nom du joueur 1 :");
            // Demande le nom du joueur 1

            if (name1 == null || name1.isBlank()) name1 = "Joueur 1";
            // Nom par défaut si rien n’est saisi

            Player p1 = new HumanPlayer(name1);
            // Création du joueur humain 1

            Player p2;

            if (pvp.isSelected()) {
                // Mode joueur contre joueur

                String name2 = JOptionPane.showInputDialog("Nom du joueur 2 :");
                // Demande le nom du joueur 2

                if (name2 == null || name2.isBlank()) name2 = "Joueur 2";
                // Nom par défaut

                p2 = new HumanPlayer(name2);
                // Création du joueur humain 2

            } else {

                p2 = new AIPlayer("Ordinateur", new RandomStrategy());
                // Création de l’IA avec une stratégie simple
            }

            new ShipPlacementWindow(p1, p2);
            // Lance la fenêtre de placement des navires
        });

        setVisible(true);
        // Affiche le menu principal
    }
}
