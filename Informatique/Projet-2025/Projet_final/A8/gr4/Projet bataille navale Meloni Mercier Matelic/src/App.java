import javax.swing.*;

public class App {
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            lancerMenuGraphique();
        });
    }

    private static void lancerMenuGraphique() {
        // 1. Définition des options du menu
        String[] options = {
            "Joueur vs Joueur", 
            "Joueur vs IA (Facile)", 
            "Joueur vs IA (Expert)"
        };

        // 2. Affichage de la fenêtre de choix
        int choix = JOptionPane.showOptionDialog(null, 
                "Choisissez votre mode de jeu :", 
                "Menu Bataille Navale",
                JOptionPane.DEFAULT_OPTION, 
                JOptionPane.QUESTION_MESSAGE, 
                null, 
                options, 
                options[2]); // Le choix par défaut (IA Expert)

        // 3. Configuration de la partie selon le choix
        Joueur j1 = new Humain("Joueur 1");
        Joueur j2;

        switch (choix) {
            case 0: // Joueur vs Joueur
                j2 = new Humain("Joueur 2");
            case 1: // IA Facile
                j2 = new IA(false);
                break;
            case 2: // IA Expert
                j2 = new IA(true);
                break;
            default: // Si on ferme la fenêtre
                System.exit(0);
                return;
        }

        // 4. Lancement du jeu
        new FenetreJeu(j1, j2);
    }
}