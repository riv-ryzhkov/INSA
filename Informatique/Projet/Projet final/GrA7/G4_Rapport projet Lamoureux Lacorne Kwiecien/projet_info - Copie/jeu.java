import java.awt.*;
import java.awt.event.*;
import java.io.*;
import java.util.*;
import java.util.List;
import javax.sound.sampled.*;
import javax.swing.*;


public class jeu {
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            new MenuPrincipal(); // Lancement du menu principal
        });
    }
}

class MenuPrincipal extends JFrame {
    private final JLabel titleLabel;

    @SuppressWarnings("unused")
    public MenuPrincipal() {
        setTitle("Menu Principal - Des chiffres et des lettres");
        setSize(1000, 600);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        JLabel backgroundLabel = new JLabel(); // arrière plan de le fenêtre principale
        ImageIcon gifIcon = new ImageIcon("C:\\projet_info\\FD10.gif");
        backgroundLabel.setIcon(new ImageIcon(gifIcon.getImage().getScaledInstance(1000, 600, Image.SCALE_DEFAULT)));
        backgroundLabel.setLayout(null);
        add(backgroundLabel);

        JLayeredPane layeredPane = new JLayeredPane();
        layeredPane.setBounds(0, 0, 1000, 600);
        backgroundLabel.add(layeredPane);

        JLabel parcheminLabel = new JLabel();
        ImageIcon parcheminIcon = new ImageIcon("C:\\projet_info\\parchemin.png");
        parcheminLabel.setIcon(new ImageIcon(parcheminIcon.getImage().getScaledInstance(700, 200, Image.SCALE_SMOOTH)));
        parcheminLabel.setBounds(150, 20, 700, 200);
        layeredPane.add(parcheminLabel, JLayeredPane.DEFAULT_LAYER);

        titleLabel = new JLabel("Des chiffres et des lettres", SwingConstants.CENTER); // Titre du Jeu
        titleLabel.setFont(new Font("Elephant", Font.BOLD, 36));
        titleLabel.setForeground(Color.BLACK);
        titleLabel.setBounds(150, 45, 700, 150);
        layeredPane.add(titleLabel, JLayeredPane.PALETTE_LAYER);

        JPanel buttonPanel = new JPanel(new GridLayout(3, 1, 20, 20));
        buttonPanel.setOpaque(false);
        buttonPanel.setBounds(350, 300, 300, 200);
        layeredPane.add(buttonPanel, JLayeredPane.DEFAULT_LAYER);

        JButton playButton = createRoundedButton("Jouer", new Color(0, 153, 0));
        JButton quitButton = createRoundedButton("Quitter", new Color(204, 0, 0));
        buttonPanel.add(playButton);
        buttonPanel.add(quitButton);

        playButton.addActionListener(e -> {
            // Ouvrir la fenêtre pour choisir le jeu
            new ChoixJeu();
        });

        quitButton.addActionListener(e -> System.exit(0));

        playBackgroundMusic("C:\\projet_info\\Res.wav"); // Lecture de la musique de fond

        setLocationRelativeTo(null);
        setVisible(true);
    }

    private JButton createRoundedButton(String text, Color baseColor) { // design des boutons 
        JButton button = new JButton(text) {
            @Override
            protected void paintComponent(Graphics g) {
                if (!isOpaque()) {
                    Graphics2D g2 = (Graphics2D) g.create();
                    g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                    g2.setColor(getBackground());
                    g2.fillRoundRect(0, 0, getWidth(), getHeight(), 30, 30);
                    g2.dispose();
                }
                super.paintComponent(g);
            }

            @Override
            protected void paintBorder(Graphics g) {
                Graphics2D g2 = (Graphics2D) g.create();
                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                g2.setColor(Color.WHITE);
                g2.drawRoundRect(0, 0, getWidth() - 1, getHeight() - 1, 30, 30);
                g2.dispose();
            }
        };
        button.setOpaque(false);
        button.setFocusPainted(false);
        button.setContentAreaFilled(false);
        button.setForeground(Color.WHITE);
        button.setFont(new Font("Arial", Font.BOLD, 18));
        button.setBackground(baseColor);

        button.addMouseListener(new java.awt.event.MouseAdapter() {
            @Override
            public void mouseEntered(MouseEvent evt) {
                button.setBackground(baseColor.brighter());
            }

            @Override
            public void mouseExited(MouseEvent evt) {
                button.setBackground(baseColor);
            }
        });

        return button;
    }

    private void playBackgroundMusic(String filePath) { // musique de fond
        try {
            File audioFile = new File(filePath);
            AudioInputStream audioStream = AudioSystem.getAudioInputStream(audioFile);
            Clip clip = AudioSystem.getClip();
            clip.open(audioStream);
            clip.loop(Clip.LOOP_CONTINUOUSLY);
            clip.start();
        } catch (UnsupportedAudioFileException | IOException | LineUnavailableException e) {
            System.err.println("Erreur lors de la lecture de la musique : " + e.getMessage());
        }
    }
}

class ChoixJeu extends JFrame { // choix de la partie du jeu par laquelle les deux joueurs veulent commencer
    public ChoixJeu() {
        setTitle("Choisir un jeu");
        setSize(600, 400);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout());

        // Panneau supérieur avec titre
        JPanel titlePanel = new JPanel();
        titlePanel.setBackground(new Color(0, 102, 204));
        JLabel titleLabel = new JLabel("Choisissez le jeu pour chaque joueur", SwingConstants.CENTER);
        titleLabel.setFont(new Font("Arial", Font.BOLD, 20));
        titleLabel.setForeground(Color.WHITE);
        titlePanel.add(titleLabel);
        add(titlePanel, BorderLayout.NORTH);

        // Panneau central avec les options de choix pour les joueurs
        JPanel centralPanel = new JPanel();
        centralPanel.setLayout(new GridLayout(2, 2, 20, 20));
        centralPanel.setBackground(new Color(240, 240, 240));

        JLabel joueur1Label = new JLabel("Choix de jeu pour Joueur 1 : ", SwingConstants.CENTER);
        joueur1Label.setFont(new Font("Arial", Font.BOLD, 16));
        String[] jeux = {"Chiffres", "Lettres"};
        JComboBox<String> choixJoueur1 = new JComboBox<>(jeux);
        choixJoueur1.setFont(new Font("Arial", Font.PLAIN, 14));
        choixJoueur1.setPreferredSize(new Dimension(150, 30));

        JLabel joueur2Label = new JLabel("Choix de jeu pour Joueur 2 : ", SwingConstants.CENTER);
        joueur2Label.setFont(new Font("Arial", Font.BOLD, 16));
        JComboBox<String> choixJoueur2 = new JComboBox<>(jeux);
        choixJoueur2.setFont(new Font("Arial", Font.PLAIN, 14));
        choixJoueur2.setPreferredSize(new Dimension(150, 30));

        centralPanel.add(joueur1Label);
        centralPanel.add(choixJoueur1);
        centralPanel.add(joueur2Label);
        centralPanel.add(choixJoueur2);

        add(centralPanel, BorderLayout.CENTER);

        // Panneau inférieur avec bouton pour démarrer
        JPanel southPanel = new JPanel();
        southPanel.setBackground(new Color(0, 102, 204));
        JButton startButton = new JButton("Commencer");
        startButton.setFont(new Font("Arial", Font.BOLD, 18));
        startButton.setBackground(new Color(0, 153, 0));
        startButton.setForeground(Color.WHITE);
        startButton.setPreferredSize(new Dimension(200, 40));
        southPanel.add(startButton);
        add(southPanel, BorderLayout.SOUTH);

        startButton.addActionListener(e -> {
            String jeu1 = (String) choixJoueur1.getSelectedItem();
            String jeu2 = (String) choixJoueur2.getSelectedItem();
            new FenetreJeu("Joueur 1", jeu1); // Démarrer le jeu du joueur 1
            new FenetreJeu("Joueur 2", jeu2); // Démarrer le jeu du joueur 2
            dispose(); // Fermer la fenêtre de choix
        });

        setLocationRelativeTo(null);
        setVisible(true);
    }
}






 class FenetreJeu extends JFrame {
    private final JLabel labelManche;
    private final JLabel labelChiffres;
    private final JTextArea historiqueArea;
    private final JButton validerButton;
    private final JButton suivantButton;
    private int manche = 1;
    private static final int TOTAL_MANCHES = 3;
    private int[] chiffres;
    private int cible;
    private String jeuChoisi;
    private char[] lettres;
    private List<String> dictionnaire;
    private FenetreScores fenetreScoresJoueur1;  // Fenêtre de score du joueur 1
    private FenetreScores fenetreScoresJoueur2;  // Fenêtre de score du joueur 2
    private int scoreTotalJoueur1 = 0; // Score global du joueur 1
    private int scoreTotalJoueur2 = 0; // Score global du joueur 2

    private static String joueur1 = null; // Stockage du prénom du joueur 1
    private static String joueur2 = null; // Stockage du prénom du joueur 2
    private ActionListener validerChiffresListener;
    private ActionListener validerLettresListener;
    private JTextField saisieField;
    
   



    @SuppressWarnings("unused")
    public FenetreJeu(String joueur, String jeuChoisi) {

        if (joueur1 == null) {
            joueur1 = JOptionPane.showInputDialog(this, "Entrez le prénom du joueur 1 :");
        }
        if (joueur2 == null) {
            joueur2 = JOptionPane.showInputDialog(this, "Entrez le prénom du joueur 2 :");
        }
    
        // Initialiser les fenêtres de score pour chaque joueur une seule fois
        if (fenetreScoresJoueur1 == null && joueur.equals("Joueur 1")) {
            fenetreScoresJoueur1 = new FenetreScores(joueur1);  // Créer la fenêtre de score pour le Joueur 1
        }
        if (fenetreScoresJoueur2 == null && joueur.equals("Joueur 2")) {
            fenetreScoresJoueur2 = new FenetreScores(joueur2);  // Créer la fenêtre de score pour le Joueur 2
        }
        
        


        this.jeuChoisi = jeuChoisi;
        setTitle(joueur + " - Jeu des " + jeuChoisi);
        setSize(500, 600);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLayout(new BorderLayout());

        

        JPanel topPanel = new JPanel(new GridLayout(3, 1));
        labelManche = new JLabel("Manche : " + manche + "/" + TOTAL_MANCHES, SwingConstants.CENTER);
        labelManche.setFont(new Font("Arial", Font.BOLD, 20));
        topPanel.add(labelManche);

        labelChiffres = new JLabel("Chiffres : ", SwingConstants.CENTER);
        labelChiffres.setFont(new Font("Arial", Font.BOLD, 20));
        topPanel.add(labelChiffres);

        add(topPanel, BorderLayout.NORTH);

        JPanel centerPanel = new JPanel(new BorderLayout());
        historiqueArea = new JTextArea(15, 40);
        historiqueArea.setEditable(false);
        JScrollPane scrollPane = new JScrollPane(historiqueArea);
        centerPanel.add(scrollPane, BorderLayout.CENTER);
        add(centerPanel, BorderLayout.CENTER);

        JPanel southPanel = new JPanel(new FlowLayout());
        saisieField = new JTextField(20);
        validerButton = new JButton("Valider");
        suivantButton = new JButton("Suivant");
        suivantButton.setEnabled(false);
        JButton abandonnerButton = new JButton("Solution");

        southPanel.add(saisieField);
        southPanel.add(validerButton);
        southPanel.add(abandonnerButton);
        southPanel.add(suivantButton);
        add(southPanel, BorderLayout.SOUTH);
        
        validerChiffresListener = e -> { // deux fonctionx pour le bouton "valider" suivant le jeu
            String expression = saisieField.getText();
            if (!estExpressionValide(expression)) {
                historiqueArea.append("Erreur : Expression invalide ou triche.\n");
                return;
            }
            try {
                double resultat = EvaluateurExpression.evaluer(expression);
                String message = (resultat == cible) ? "Solution correcte ! Résultat : " + resultat
                                                     : "Solution incorrecte. Résultat : " + resultat;
                historiqueArea.append(message + "\n");
    
                // Si le résultat est correct, ajouter 5 points au joueur actuel
                if (resultat == cible) {
                    if (manche % 2 == 1) {  // Si c'est le tour du joueur 1
                    scoreTotalJoueur1 = scoreTotalJoueur1 + 5;
                    fenetreScoresJoueur1.updateScore(scoreTotalJoueur1);
                } else {  // Si c'est le tour du joueur 2
                    scoreTotalJoueur2 = scoreTotalJoueur2 + 5;
                    fenetreScoresJoueur2.updateScore(scoreTotalJoueur2);
                }
                }
                suivantButton.setEnabled(true);  // Réactive le bouton "Suivant" après validation
            } catch (Exception ex) {
                historiqueArea.append("Erreur lors de l'évaluation : " + ex.getMessage() + "\n");
            }
        };
    
        validerLettresListener = e -> {
            String mot = saisieField.getText().toUpperCase();
            if (verifierMot(mot)) {
                int points = mot.length(); // Nombre de lettres du mot = nombre de points
                historiqueArea.append("Mot valide ! Vous gagnez " + points + " points.\n");
    
                // Ajouter les points au joueur actuel
                if (manche % 2 == 1) {  // Si c'est un tour du joueur 1
                scoreTotalJoueur1 += points;
                fenetreScoresJoueur1.updateScore(scoreTotalJoueur1);  // Mettre à jour la fenêtre du joueur 1
            } else {  // Si c'est un tour du joueur 2
                scoreTotalJoueur2 += points;
                fenetreScoresJoueur2.updateScore(scoreTotalJoueur2);  // Mettre à jour la fenêtre du joueur 2
            }
    
                suivantButton.setEnabled(true);  // Réactive le bouton "Suivant" après validation
            } else {
                historiqueArea.append("Mot invalide ou impossible à former.\n");
            }
        };
    
    

        abandonnerButton.addActionListener(e -> afficherSolution());
        suivantButton.addActionListener(e -> passerALaProchaineManche());

        

        if (jeuChoisi.equals("Chiffres")) {
            tirageChiffres();
            validerButton.addActionListener(validerChiffresListener);
        } else {
            tirageLettres();
            validerButton.addActionListener(validerLettresListener);
        }

        updateAffichage();
        setLocationRelativeTo(null);
        setVisible(true);

    chargerDictionnaire("C:\\projet_info\\dictionnaire.txt"); //importation du dictionnaire

    }

    private void chargerDictionnaire(String cheminFichier) {
        dictionnaire = new ArrayList<>();
        try (BufferedReader br = new BufferedReader(new FileReader(cheminFichier))) {
            String line;
            while ((line = br.readLine()) != null) {
                dictionnaire.add(line.toUpperCase());
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    private void tirageLettres() {
        Random rand = new Random();
        String voyelles = "AEIOU";
        String consonnes = "BCDFGHJKLMNPQRSTVWXYZ";
        List<Character> lettresTirees = new ArrayList<>();

        for (int i = 0; i < 10; i++) {
            if (rand.nextDouble() <= 0.45) {
                lettresTirees.add(voyelles.charAt(rand.nextInt(voyelles.length())));
            } else {
                lettresTirees.add(consonnes.charAt(rand.nextInt(consonnes.length())));
            }
        }

        lettres = new char[lettresTirees.size()];
        for (int i = 0; i < lettresTirees.size(); i++) {
            lettres[i] = lettresTirees.get(i);
        }
    }

    private boolean verifierMot(String mot) {
        mot = mot.toUpperCase();
        if (!dictionnaire.contains(mot)) {
            return false;
        }

        Map<Character, Integer> lettresDisponibles = new HashMap<>();
        for (char lettre : lettres) {
            lettresDisponibles.put(lettre, lettresDisponibles.getOrDefault(lettre, 0) + 1);
        }

        for (char c : mot.toCharArray()) {
            if (!lettresDisponibles.containsKey(c) || lettresDisponibles.get(c) <= 0) {
                return false;
            }
            lettresDisponibles.put(c, lettresDisponibles.get(c) - 1);
        }

        return true;
    }

    private String trouverMotLePlusLong() {
        String meilleurMot = "";
        for (String mot : dictionnaire) {
            if (verifierMot(mot) && mot.length() > meilleurMot.length()) {
                meilleurMot = mot;
            }
        }
        return meilleurMot;
    }





   
   

    private void updateAffichage() {
        if (jeuChoisi.equals("Chiffres")) {
            labelChiffres.setText("Chiffres : " + Arrays.toString(chiffres) + " | Cible : " + cible);
        } else {
            labelChiffres.setText("Lettres : " + Arrays.toString(lettres));
        }
    }
   

    private void afficherSolution() {
        if (jeuChoisi.equals("Chiffres")) {
            List<String> solutionAuto = new ArrayList<>();
            if (trouverCombinaison(chiffres, cible, solutionAuto)) {
                historiqueArea.append("Voici une solution automatique pour atteindre " + cible + " :\n");
                for (String etape : solutionAuto) {
                    historiqueArea.append(etape + "\n");
                }
            } else {
                historiqueArea.append("Aucune solution trouvée pour atteindre " + cible + ".\n");
            }
        } else {
            String meilleurMot = trouverMotLePlusLong();
            historiqueArea.append("Le mot le plus long possible est : " + meilleurMot + "\n");
        }

        suivantButton.setEnabled(true);
    }

    private boolean basculeEffectuee = false;  // Variable de contrôle pour le basculement

   
    private void passerALaProchaineManche() {
        if (manche < TOTAL_MANCHES) {
            manche++;
            labelManche.setText("Manche : " + manche + "/" + TOTAL_MANCHES);
            historiqueArea.append("\n--- Nouvelle manche ---\n");

            // Basculement entre les jeux
            if (jeuChoisi.equals("Chiffres")) {
                tirageChiffres();
            } else {
                tirageLettres();
            }

            updateAffichage();
            suivantButton.setEnabled(false);

        } else {
            if (!basculeEffectuee) {
                // Changement de jeu
                if (jeuChoisi.equals("Chiffres")) {
                    JOptionPane.showMessageDialog(this, "Vous avez terminé la partie Chiffres. Passons au jeu des Lettres !");
                    jeuChoisi = "Lettres";
                    manche = 1;
                    tirageLettres();
                    updateAffichage();
                    labelManche.setText("Manche : " + manche + "/" + TOTAL_MANCHES);

                    // **Désactiver le bouton Valider des Chiffres et activer celui des Lettres**
                    validerButton.setEnabled(false); // Désactive celui des Chiffres
                    validerButton.removeActionListener(validerChiffresListener); // Enlever l'action listener du bouton des Chiffres
                    validerButton.addActionListener(validerLettresListener); // Ajouter celui des Lettres
                    validerButton.setEnabled(true); // Réactive le bouton des Lettres

                } else {
                    JOptionPane.showMessageDialog(this, "Vous avez terminé la partie Lettres. Passons au jeu des Chiffres !");
                    jeuChoisi = "Chiffres";
                    manche = 1;
                    tirageChiffres();
                    updateAffichage();
                    labelManche.setText("Manche : " + manche + "/" + TOTAL_MANCHES);

                    // **Désactiver le bouton Valider des Lettres et activer celui des Chiffres**
                    validerButton.setEnabled(false); // Désactive celui des Lettres
                    validerButton.removeActionListener(validerLettresListener); // Enlever l'action listener du bouton des Lettres
                    validerButton.addActionListener(validerChiffresListener); // Ajouter celui des Chiffres
                    validerButton.setEnabled(true); // Réactive le bouton des Chiffres
                }

                basculeEffectuee = true;
            }
        }

        if (manche > TOTAL_MANCHES && basculeEffectuee) {
            fenetreScoresJoueur1.updateScore(scoreTotalJoueur1);
            fenetreScoresJoueur2.updateScore(scoreTotalJoueur2);

            JOptionPane.showMessageDialog(this, "Félicitations ! Vous avez terminé toutes les manches des deux jeux !\n" +
                    "Scores finaux :\n" +
                    "Joueur 1 : " + scoreTotalJoueur1 + "\n" +
                    "Joueur 2 : " + scoreTotalJoueur2);
            dispose();
        }
    }


   
    private void tirageChiffres() {
        Random rand = new Random();
        Set<Integer> tirage = new HashSet<>();
        int[] valeursPossibles = {1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 25, 50, 75, 100};
    
        // Génération de 6 chiffres différents
        while (tirage.size() < 6) {
            tirage.add(valeursPossibles[rand.nextInt(valeursPossibles.length)]);
        }
    
        chiffres = tirage.stream().mapToInt(Integer::intValue).toArray();
        cible = rand.nextInt(900) + 100;  // Tirage de la cible entre 100 et 999
    }
     

    private int operations(int a, int b, String op) {
        switch (op) {
            case "+" -> {
                return a + b;
            }
            case "-" -> {
                return a - b;
            }
            case "*" -> {
                return a * b;
            }
            case "/" -> {
                if (b != 0 && a % b == 0) {
                    return a / b;
                }
                return Integer.MIN_VALUE;
            }
            default -> throw new IllegalArgumentException("Opération invalide");
        }
    }

    private boolean estExpressionValide(String expression) {
        // Convertir les chiffres proposés en une chaîne
        String chiffresProposes = String.join("", Arrays.stream(chiffres)
                                                        .mapToObj(String::valueOf)
                                                        .toArray(String[]::new));
    
        // Créer une map pour compter l'occurrence de chaque chiffre proposé
        Map<Character, Integer> compteurChiffresProposes = new HashMap<>();
        for (char c : chiffresProposes.toCharArray()) {
            compteurChiffresProposes.put(c, 1);  // Chaque chiffre proposé ne doit apparaître qu'une seule fois
        }
    
        // Vérifier si l'expression contient uniquement les chiffres proposés et chaque chiffre une seule fois
        Map<Character, Integer> compteurChiffresUtilises = new HashMap<>();
        for (char c : expression.toCharArray()) {
            // Ignore les caractères autres que les chiffres (comme les opérateurs et les espaces)
            if (Character.isDigit(c)) {
                if (!compteurChiffresProposes.containsKey(c)) {
                    return false;  // Le chiffre n'est pas proposé
                }
    
                // Compter l'utilisation des chiffres dans l'expression
                compteurChiffresUtilises.put(c, compteurChiffresUtilises.getOrDefault(c, 0) + 1);
                if (compteurChiffresUtilises.get(c) > 1) {
                    return false;  // Le chiffre a été utilisé plus d'une fois
                }
            }
        }
    
        // Vérifier que tous les chiffres utilisés sont valides et respectent la règle de n'être utilisés qu'une seule fois
        for (char c : compteurChiffresUtilises.keySet()) {
            if (!compteurChiffresProposes.containsKey(c)) {
                return false;
            }
        }
    
        return true;
    }


    class EvaluateurExpression {
        private static final Map<Character, Integer> priorite = new HashMap<>();
        static {
            priorite.put('+', 1);
            priorite.put('-', 1);
            priorite.put('*', 2);
            priorite.put('/', 2); 
        }
    
        public static double evaluer(String expression) {
            List<String> jetons = tokeniser(expression);
            Noeud racine = construireArbreSyntaxique(jetons);
            return evaluerNoeud(racine);
        }
    
        private static List<String> tokeniser(String expression) {
            List<String> jetons = new ArrayList<>();
            StringBuilder nombre = new StringBuilder();
            for (char c : expression.toCharArray()) {
                if (Character.isDigit(c) || c == '.') {
                    nombre.append(c);
                } else {
                    if (nombre.length() > 0) {
                        jetons.add(nombre.toString());
                        nombre.setLength(0);
                    }
                    jetons.add(Character.toString(c));
                }
            }
            if (nombre.length() > 0) {
                jetons.add(nombre.toString());
            }
            return jetons;
        }
    
        private static Noeud construireArbreSyntaxique(List<String> jetons) {
            Stack<Noeud> pileOperandes = new Stack<>();
            Stack<String> pileOperateurs = new Stack<>();
            for (String jeton : jetons) {
                if (estOperateur(jeton)) {
                    // Applique les opérateurs en respectant leur priorité
                    while (!pileOperateurs.isEmpty() && 
                           !pileOperateurs.peek().equals("(") && 
                           priorite.get(pileOperateurs.peek().charAt(0)) >= priorite.get(jeton.charAt(0))) {
                        String operateur = pileOperateurs.pop();
                        Noeud droite = pileOperandes.pop();
                        Noeud gauche = pileOperandes.pop();
                        pileOperandes.push(new Noeud(operateur, gauche, droite));
                    }
                    pileOperateurs.push(jeton);
                } else if (jeton.equals("(")) {
                    // Parenthèse ouvrante, on pousse sur la pile des opérateurs
                    pileOperateurs.push(jeton);
                } else if (jeton.equals(")")) {
                    // Parenthèse fermante, on résout l'expression jusqu'à la parenthèse ouvrante
                    while (!pileOperateurs.peek().equals("(")) {
                        String operateur = pileOperateurs.pop();
                        Noeud droite = pileOperandes.pop();
                        Noeud gauche = pileOperandes.pop();
                        pileOperandes.push(new Noeud(operateur, gauche, droite));
                    }
                    pileOperateurs.pop(); // On retire la parenthèse ouvrante de la pile
                } else {
                    // C'est un nombre
                    pileOperandes.push(new Noeud(jeton));
                }
            }
        
            // Applique les opérateurs restants
            while (!pileOperateurs.isEmpty()) {
                String operateur = pileOperateurs.pop();
                Noeud droite = pileOperandes.pop();
                Noeud gauche = pileOperandes.pop();
                pileOperandes.push(new Noeud(operateur, gauche, droite));
            }
        
            return pileOperandes.pop();
        }
    
        private static boolean estOperateur(String jeton) {
            return priorite.containsKey(jeton.charAt(0));
        }
    
        private static double evaluerNoeud(Noeud noeud) {
            if (noeud.estFeuille()) {
                return Double.parseDouble(noeud.valeur);
            } else {
                double gauche = evaluerNoeud(noeud.gauche);
                double droite = evaluerNoeud(noeud.droite);
                char operateur = noeud.valeur.charAt(0);
        
                switch (operateur) {
                    case '+' -> {
                        return gauche + droite;
                    }
                    case '-' -> {
                        return gauche - droite;
                    }
                    case '*' -> {
                        return gauche * droite;
                    }
                    case '/' -> {
                        if (droite == 0) {
                            throw new ArithmeticException("Division par zéro");
                        }
                        return gauche / droite;
                    }
                    default -> throw new IllegalArgumentException("Opérateur inconnu : " + operateur);
                }
            }
        }
    
        static class Noeud {
            String valeur;
            Noeud gauche;
            Noeud droite;
    
            public Noeud(String valeur) {
                this.valeur = valeur;
            }
    
            public Noeud(String valeur, Noeud gauche, Noeud droite) {
                this.valeur = valeur;
                this.gauche = gauche;
                this.droite = droite;
            }
    
            public boolean estFeuille() {
                return gauche == null && droite == null;
            }
        }
    }
    
    private int[] enleverElement(int[] chiffres, int i, int j) {
        ArrayList<Integer> list = new ArrayList<>();
        for (int k = 0; k < chiffres.length; k++) {
            if (k != i && k != j) {
                list.add(chiffres[k]);
            }
        }
        return list.stream().mapToInt(Integer::intValue).toArray();
    }

    private int[] ajouterElement(int[] chiffres, int value) {
        int[] result = Arrays.copyOf(chiffres, chiffres.length + 1);
        result[chiffres.length] = value;
        return result;
    }

    private boolean trouverCombinaison(int[] chiffres, int cible, List<String> solution) {
        if (chiffres.length == 1 && chiffres[0] == cible) {
            return true;
        }
        for (int i = 0; i < chiffres.length; i++) {
            for (int j = 0; j < chiffres.length; j++) {
                if (i != j) {
                    int[] chiffresRestants = enleverElement(chiffres, i, j);
                    String[] operations = {"+", "-", "*", "/"};
                    for (String op : operations) {
                        int result = operations(chiffres[i], chiffres[j], op);
                        if (result != Integer.MIN_VALUE) {
                            solution.add(chiffres[i] + " " + op + " " + chiffres[j] + " = " + result);
                            int[] chiffresRestantsUpdated = ajouterElement(chiffresRestants, result);
                            if (trouverCombinaison(chiffresRestantsUpdated, cible, solution)) {
                                return true;
                            }
                            solution.remove(solution.size() - 1);
                        }
                    }
                }
            }
        }
        return false;
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new FenetreJeu("Joueur 1", "Chiffres"));
    }
}

class FenetreScores extends JFrame {
    private JLabel labelScore;

    public FenetreScores(String joueur) {
        setTitle(joueur + " - Score");
        setSize(300, 200);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLayout(new GridLayout(1, 1));

        labelScore = new JLabel(joueur + " : 0", SwingConstants.CENTER);
        labelScore.setFont(new Font("Arial", Font.BOLD, 20));
        add(labelScore);

        setLocationRelativeTo(null);
        setVisible(true);
    }

    public void updateScore(int score) {
        // Mise à jour du texte du score
        labelScore.setText(labelScore.getText().split(":")[0] + " : " + score);
        
        // Re-validation et re-dessinage du composant pour que le changement soit pris en compte
        revalidate();
        repaint();
    }
}
