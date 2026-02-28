/*
 * projetfinal.java
 * 
 * Copyright 2026 bonny <bonny@DESKTOP-KJ7DFOJ>
 * 
 * This program is free software; you can redistribute it and/or modify
 * it under the terms of the GNU General Public License as published by
 * the Free Software Foundation; either version 2 of the License, or
 * (at your option) any later version.
 * 
 * This program is distributed in the hope that it will be useful,
 * but WITHOUT ANY WARRANTY; without even the implied warranty of
 * MERCHANTABILITY or FITNESS FOR A PARTICULAR PURPOSE.  See the
 * GNU General Public License for more details.
 * 
 * You should have received a copy of the GNU General Public License
 * along with this program; if not, write to the Free Software
 * Foundation, Inc., 51 Franklin Street, Fifth Floor, Boston,
 * MA 02110-1301, USA.
 * 
 * 
 */


/*
 * projet
 * 
 * Copyright 2025 Utilisateur <Utilisateur@DESKTOP-DL3QRGF>
 * 
 * This program is free software; you can redistribute it and/or modify
 * it under the terms of the GNU General Public License as published by
 * the Free Software Foundation; either version 2 of the License, or
 * (at your option) any later version.
 * 
 * This program is distributed in the hope that it will be useful,
 * but WITHOUT ANY WARRANTY; without even the implied warranty of
 * MERCHANTABILITY or FITNESS FOR A PARTICULAR PURPOSE.  See the
 * GNU General Public License for more details.
 * 
 * You should have received a copy of the GNU General Public License
 * along with this program; if not, write to the Free Software
 * Foundation, Inc., 51 Franklin Street, Fifth Floor, Boston,
 * MA 02110-1301, USA.
 * 
 * 
 */
import javax.swing.*;
import javax.swing.border.*;
import java.awt.*;
import java.awt.event.*;
import java.util.List;
import java.util.ArrayList;


 // commande dans le terminal si jamais le programme ne se lance pas :java projetfinal
public class projetfinalA8  {
	static String derniereCaseToucheeBot = null;

    //flotteJoueur dans les paramètres
    private static void parametrerJoueur(int numJoueur, List<String> casesJoueur, List<List<String>> flotteJoueur, Runnable onFinish) {

        JFrame param = new JFrame("param");
        param.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        param.setSize(1000, 800);
        param.setLocationRelativeTo(null);
        param.setLayout(null);

        // Titre
        JLabel titreb = new JLabel("Choix du placement de la flotte joueur " + numJoueur, SwingConstants.CENTER);
        titreb.setFont(titreb.getFont().deriveFont(Font.BOLD, 24f));
        titreb.setBounds(50, 10, 620, 30);
        param.add(titreb);

        // Damier
        JPanel damier = new JPanel();
        damier.setLayout(new GridLayout(10, 10));
        damier.setBounds(50, 70, 500, 500);
        damier.setBorder(BorderFactory.createLineBorder(Color.BLACK));

        JButton[][] cases = new JButton[10][10];
        for (int i = 0; i < 10; i++) {
            for (int j = 0; j < 10; j++) {
                JButton b = new JButton();
                if (numJoueur == 1) b.setBackground(new Color(255, 100, 100));
                else b.setBackground(new Color(100, 150, 255));
                b.setEnabled(false);
                cases[i][j] = b;
                damier.add(b);
            }
        }
        param.add(damier);

        // Coordonnées affichées
        JLabel explication = new JLabel("Coordonnées au format X/Y (ex : 1/1 = coin haut gauche, 10/10 = bas droite)");
        explication.setBounds(50, 580, 600, 20);
        param.add(explication);

        for (int j = 0; j < 10; j++) {
            JLabel xLabel = new JLabel(String.valueOf(j + 1), SwingConstants.CENTER);
            xLabel.setBounds(70 + j * 50, 50, 50, 20);
            param.add(xLabel);
        }

        for (int i = 0; i < 10; i++) {
            JLabel yLabel = new JLabel(String.valueOf(i + 1), SwingConstants.CENTER);
            yLabel.setBounds(30, 70 + i * 50, 20, 50);
            param.add(yLabel);
        }

        // Titre droite
        JLabel titrec = new JLabel("Paramétrisation - Joueur " + numJoueur, SwingConstants.CENTER);
        titrec.setFont(titrec.getFont().deriveFont(Font.BOLD, 20f));
        titrec.setBounds(600, 40, 350, 40);
        param.add(titrec);

        // Types de bateaux
        String[] typesbateaux = {"Torpilleur (1 case)", "Destroyer (2 cases)", "Croiseur (3 cases)", "Cuirassé (4 cases)"};
        JComboBox<String> typeBox1 = new JComboBox<>(typesbateaux);
        typeBox1.setBounds(630, 100, 250, 30);
        param.add(typeBox1);

        
        int[] bateauxPlaces = {0, 0, 0, 0};
        int[] nbMax = {4, 3, 2, 1};
        String[] noms = {"Torpilleur", "Destroyer", "Croiseur", "Cuirassé"};

        JLabel infoBateaux = new JLabel();
        infoBateaux.setBounds(830, 140, 250, 100);
        infoBateaux.setFont(new Font("Arial", Font.PLAIN, 14));
        param.add(infoBateaux);

        Runnable updateInfo = () -> {
            String txt = "<html>";
            for (int i = 0; i < 4; i++) {
                txt += noms[i] + " : " + bateauxPlaces[i] + " / " + nbMax[i] + "<br>";
            }
            txt += "</html>";
            infoBateaux.setText(txt);
        };

        updateInfo.run();
      
        // Zones texte pour cases
        JLabel lCases = new JLabel("Cases du bateau :");
        lCases.setBounds(600, 150, 200, 30);
        param.add(lCases);

        JTextField[] caseFields = new JTextField[5];
        for (int k = 0; k < 5; k++) {
            JLabel lab = new JLabel("Case " + (k + 1) + " :");
            lab.setBounds(600, 190 + k * 40, 80, 30);
            param.add(lab);

            JTextField tf = new JTextField();
            tf.setBounds(680, 190 + k * 40, 80, 30);
            param.add(tf);

            caseFields[k] = tf;
        }

        JButton valider = new JButton("Valider placement");
        valider.setBounds(660, 190 + 5 * 40, 200, 40);
        param.add(valider);

        JLabel message = new JLabel("");
        message.setBounds(600, 190 + 5 * 40 + 50, 400, 40);
        message.setForeground(Color.BLUE);
        param.add(message);

        JButton terminer = new JButton("OK - Terminer");
        terminer.setBounds(660, 520, 200, 60);
        param.add(terminer);

        param.setVisible(true);

        // LISTENER VALIDER
        valider.addActionListener(f -> {
            String type = (String) typeBox1.getSelectedItem();
            int index = typeBox1.getSelectedIndex();

            int longueurAttendue = index + 1;  
            if (index == 3) longueurAttendue = 4;

            if (bateauxPlaces[index] >= nbMax[index]) {
                message.setText(" Tous les bateaux de type " + type + " sont déjà placés !");
                return;
            }

            List<String> nouvellesCases = new ArrayList<>();

            for (int k = 0; k < longueurAttendue; k++) {

                String cBrut = caseFields[k].getText().trim();

                if (cBrut.isEmpty()) {
                    message.setText(" Remplis les " + longueurAttendue + " premières cases !");
                    return;
                }

                //  X/Y séparation 
                String[] parts = cBrut.split("/");
                if (parts.length != 2) {
                    message.setText(" Case invalide : " + cBrut + " (format X/Y attendu)");
                    return;
                }

                int x, y;
                try {
                    x = Integer.parseInt(parts[0]);
                    y = Integer.parseInt(parts[1]);
                } catch (NumberFormatException ex) {
                    message.setText(" Coordonnées non numériques : " + cBrut);
                    return;
                }

                if (x < 1 || x > 10 || y < 1 || y > 10) {
                    message.setText(" Coordonnées hors grille : " + cBrut + " (valeurs 1 à 10)");
                    return;
                }

                String c = x + "/" + y; // Case au bon format 

                if (nouvellesCases.contains(c)) {
                    message.setText(" Case dupliquée : " + c);
                    return;
                }

                if (casesJoueur.contains(c)) {
                    message.setText(" Case déjà occupée : " + c);
                    return;
                }

                nouvellesCases.add(c);
            }


            //on ajoute ce bateau à la flotte du joueur
            casesJoueur.addAll(nouvellesCases);
            flotteJoueur.add(new ArrayList<>(nouvellesCases));
            

            Color couleurBateau = (numJoueur == 1) ? new Color(200, 50, 50) : new Color(50, 90, 220);

            for (String c : nouvellesCases) {
                int x, y;
                String[] parts = c.split("/");
                int xx = Integer.parseInt(parts[0]);
                int yy = Integer.parseInt(parts[1]);

                int ligne = yy - 1;
                int col = xx - 1;

                if (ligne >= 0 && ligne < 10 && col >= 0 && col < 10) {
                    cases[ligne][col].setBackground(couleurBateau);
                }
            }

            bateauxPlaces[index]++;
            updateInfo.run();

            message.setText(" " + type + " placé.");

            for (int k = 0; k < 5; k++) caseFields[k].setText("");
        });

        // LISTENER TERMINER
        terminer.addActionListener(g -> {
            boolean tousPlaces = true;
            for (int i = 0; i < 4; i++) {
                if (bateauxPlaces[i] < nbMax[i]) tousPlaces = false;
            }

            if (!tousPlaces) {
                message.setText(" Il reste des bateaux à placer !");
                return;
            }

            param.dispose();
            onFinish.run();
        });
    }
private static void Placerordi(int numJoueur, List<String> casesJoueur, List<List<String>> flotteJoueur, Runnable onFinish) {
	

	
	int nbt = 4;
	int a, b;
	while (nbt != 0){
		a = (int)(Math.random() * 10) + 1;
		b = (int)(Math.random() * 10) + 1;
		if (!casesJoueur.contains(a + "/" + b)) {
			casesJoueur.add(a + "/" + b);
			flotteJoueur.add( new ArrayList<>(List.of(a + "/" + b)) );
			nbt = nbt - 1 ; 
			
    }
}
    
    for(int j = 2; j<5; j++){//j  la taille du bateau 
	int nbd = 5 - j; // nombre de bateaux à placer
	
    int ori = 0; // orientation des bateaux 
    boolean vf = true;
	while (nbd != 0){
		ori = (int)(Math.random() * 2) + 1;
		a = (int)(Math.random() * 10) + 1;
		b = (int)(Math.random() * 10) + 1;
		System.out.println("Tentative  taille " + j +
                   " | départ  (" + a + "," + b + ")" +
                   " | orientation  " + (ori == 1 ? "verticale" : "horizontale"));

		int t = b;	
		int y = a;	
			if (ori == 1){
				
				for (int k = 0; k<j; k ++ ){
					
					if (!casesJoueur.contains(a + "/" + b)&& b<=10){// la liste ne contient pas la case
						vf = true;
						b = b+1;
						}
					else {
						vf = false;
						break; // on sort de la boucle si on trouve une case qui va pas
						

						}
					
					}
				if (vf == true){
					List<String> temp = new ArrayList<>();
					nbd = nbd - 1 ; 
					for (int n = 0; n<j; n++){
						casesJoueur.add(a + "/" + t);
						temp.add(a + "/" + t);
						t = t + 1;
						}
						System.out.println("   -> Bateau placé (taille " + j + ") : " + temp);
System.out.println("   Total cases occupées : " + casesJoueur.size() +
                   " | Nombre de bateaux dans flotte : " + flotteJoueur.size());

						flotteJoueur.add(temp);
					
					}					
				}
			else{
				for (int k = 0; k<j; k ++ ){
					
					if (!casesJoueur.contains(a + "/" + b)&&a<=10){
						vf = true;
						a = a+1;
						}
					else {
						vf = false;
						break; // on sort de la boucle si on trouve une case qui va pas
						

						}
					
					}
				if (vf == true){
					List<String> temp = new ArrayList<>();
					nbd = nbd - 1 ; 
					for (int n = 0; n<j; n++){
						casesJoueur.add(y + "/" + b);
						temp.add(y + "/" + b);
						y = y+1;
						}
						System.out.println("   -> Bateau placé (taille " + j + ") : " + temp);
System.out.println("   Total cases occupées : " + casesJoueur.size() +
                   " | Nombre de bateaux dans flotte : " + flotteJoueur.size());

						flotteJoueur.add(temp);
					
					}
				
				
				
				}
    


		
		}
			}	  
			
System.out.println("Flotte finale du bot : " + flotteJoueur);

					onFinish.run();


}

    public static void main (String[] args) {
		System.out.println("MAIN LANCE");

        //première fenêtre explication des règles 
        JFrame regles = new JFrame("Bataille Navale");
        regles.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);// ligne obligatoire pour une fenêtre de ce type 
        regles.setSize(1000, 600);
        regles.setLocationRelativeTo(null);
        regles.setLayout(null);


        JLabel title = new JLabel("Bienvenue dans la bataille navale : explication des règles :");//juste pour mettre au centre de la fenetre pas besoin de galérer avec un set location 
        title.setFont(title.getFont().deriveFont(Font.BOLD, 24f));//police et taille
        title.setBounds(90, 80, 820, 30);  // x, y, largeur, hauteur

        regles.add(title, BorderLayout.CENTER);
        //rajout de deux bouton pour choisir le mode   
        JButton pvp = new JButton("Joueur contre joueur");
        pvp.setBounds(150, 200, 300, 50); // x, y, largeur, hauteur
        regles.add(pvp);

        JButton pvo = new JButton("Joueur contre ordinateur (niveau 1)");
        pvo.setBounds(550, 200, 300, 50); // x, y, largeur, hauteur
        regles.add(pvo);

        JButton pvo2 = new JButton("Joueur contre ordinateur (niveau 2)");
        pvo2.setBounds(550, 280, 300, 50); // x, y, largeur, hauteur
        regles.add(pvo2);


        regles.setVisible(true);

        pvp.addActionListener(new ActionListener() { // on detecte si le bouton est bien cliqué
            @Override
            public void actionPerformed(ActionEvent e) {
                System.out.println("Bouton Joueur vs Joueur cliqué !");// vérif dans la console 
                // on ferme la grosse fenetre
                regles.dispose();
                //On créer les listes qui faut pour la suite
                List<String> CasesJ1 = new ArrayList<>();
                List<String> CasesJ2 = new ArrayList<>();
                List<String> BateaumortJ1 = new ArrayList<>();
                List<String> BateaumortJ2 = new ArrayList<>();
                int nb1=10;
                int nb2= 10;

                //  flottes par joueur
                List<List<String>> flotteJ1 = new ArrayList<>();
                List<List<String>> flotteJ2 = new ArrayList<>();

                parametrerJoueur(1, CasesJ1, flotteJ1, () -> {
                    parametrerJoueur(2, CasesJ2, flotteJ2, () -> {
                        System.out.println("Les deux joueurs ont fini !");
                        lancerJeu(CasesJ1, CasesJ2, flotteJ1, flotteJ2);
                    });
                });

            } // fin du pvp a mettre en bas 
        });//fin pvp aussi 

 pvo.addActionListener(new ActionListener() {
	 @Override
	 public void actionPerformed(ActionEvent e) {
                
                // on ferme la grosse fenetre
                regles.dispose();
                //On créer les listes qui faut pour la suite
                List<String> CasesJ1 = new ArrayList<>();
                List<String> BateaumortJ1 = new ArrayList<>();            
                int nb1=10;
                List<String> CasesJ2 = new ArrayList<>();
                List<String> BateaumortJ2 = new ArrayList<>();
				int nb2= 10;
                //  flottes par joueur
                List<List<String>> flotteJ1 = new ArrayList<>();
				List<List<String>> flotteJ2 = new ArrayList<>();
				int nvo = 1;				
                parametrerJoueur(1, CasesJ1, flotteJ1, () -> {
					Placerordi(1, CasesJ2, flotteJ2, () ->{
						lancerJeuPvo(CasesJ1, CasesJ2, flotteJ1, flotteJ2);

						
						});
					});
				
}

    });

 pvo2.addActionListener(new ActionListener() {
	 @Override
	 public void actionPerformed(ActionEvent e) {

                // on ferme la grosse fenetre
                regles.dispose();
                //On créer les listes qui faut pour la suite
                	// Mémoire simple du bot (dernière case touchée par le bot)
				
                List<String> CasesJ1 = new ArrayList<>();
                List<String> BateaumortJ1 = new ArrayList<>();
                int nb1=10;
                List<String> CasesJ2 = new ArrayList<>();
                List<String> BateaumortJ2 = new ArrayList<>();
				int nb2= 10;
                //   flottes par joueur
                List<List<String>> flotteJ1 = new ArrayList<>();
				List<List<String>> flotteJ2 = new ArrayList<>();
				int nvo = 2;
                parametrerJoueur(1, CasesJ1, flotteJ1, () -> {
					Placerordi(1, CasesJ2, flotteJ2, () ->{
						lancerJeuPvo2(CasesJ1, CasesJ2, flotteJ1, flotteJ2);

						});
					});

	 }
 });

}


    //  flottes passées en paramètres
    private static void lancerJeu(List<String> casesJ1, List<String> casesJ2,
                                  List<List<String>> flotteJ1, List<List<String>> flotteJ2) {
        // Fenêtre de jeu
        JFrame jeu = new JFrame("Bataille navale - Jeu");
        jeu.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        jeu.setSize(1100, 700);
        jeu.setLocationRelativeTo(null);
        jeu.setLayout(null);

        //DAMIER GAUCHE 
        JPanel panelJ1 = new JPanel();
        panelJ1.setLayout(new GridLayout(10, 10));
        panelJ1.setBounds(50, 80, 400, 400);
        panelJ1.setBorder(BorderFactory.createLineBorder(Color.BLACK));

        JButton[][] boutonsCibleJ1 = new JButton[10][10];
        for (int i = 0; i < 10; i++) {
            for (int j = 0; j < 10; j++) {
                JButton b = new JButton();
                b.setBackground(new Color(255, 150, 150)); // rouge clair J1
                b.setEnabled(false); // on ne clique pas directement dessus
                boutonsCibleJ1[i][j] = b;
                panelJ1.add(b);
            }
        }
        jeu.add(panelJ1);

        JLabel labelJ1 = new JLabel("Océan du Joueur 1", SwingConstants.CENTER);
        labelJ1.setBounds(50, 40, 400, 30);
        jeu.add(labelJ1);

        //DAMIER DROITE 
        JPanel panelJ2 = new JPanel();
        panelJ2.setLayout(new GridLayout(10, 10));
        panelJ2.setBounds(650, 80, 400, 400);
        panelJ2.setBorder(BorderFactory.createLineBorder(Color.BLACK));

        JButton[][] boutonsCibleJ2 = new JButton[10][10];
        for (int i = 0; i < 10; i++) {
            for (int j = 0; j < 10; j++) {
                JButton b = new JButton();
                b.setBackground(new Color(150, 180, 255)); // bleu clair 
                b.setEnabled(false);
                boutonsCibleJ2[i][j] = b;
                panelJ2.add(b);
            }
        }
        jeu.add(panelJ2);

        JLabel labelJ2 = new JLabel("Océan du Joueur 2", SwingConstants.CENTER);
        labelJ2.setBounds(650, 40, 400, 30);
        jeu.add(labelJ2);

        // CONTROLES 
        JLabel tourLabel = new JLabel("Tour du Joueur 1", SwingConstants.CENTER);
        tourLabel.setFont(tourLabel.getFont().deriveFont(Font.BOLD, 18f));
        tourLabel.setBounds(400, 10, 300, 30);
        jeu.add(tourLabel);

        JLabel saisieLabel = new JLabel("Case à tirer (X/Y) :");
        saisieLabel.setBounds(430, 520, 150, 30);
        jeu.add(saisieLabel);

        JTextField tirField = new JTextField();
        tirField.setBounds(580, 520, 80, 30);
        jeu.add(tirField);

        JButton feuButton = new JButton("FEU !");
        feuButton.setBounds(480, 570, 200, 40);
        jeu.add(feuButton);
        
        JLabel aideLabel = new JLabel("Aide : (clique sur Aide)", SwingConstants.CENTER);
		aideLabel.setBounds(120, 590, 500, 30);
		aideLabel.setForeground(Color.DARK_GRAY);
		jeu.add(aideLabel);

		JButton boutonAide = new JButton("Aide");
		boutonAide.setBounds(120, 530, 200, 30);
		jeu.add(boutonAide);


        JLabel message = new JLabel("", SwingConstants.CENTER);
        message.setBounds(300, 620, 500, 30);
        message.setForeground(Color.BLUE);
        jeu.add(message);

        jeu.setVisible(true);

        //ETAT DU JEU
        int[] joueurActif = {1}; // 1 ou 2

        List<String> tirsJ1 = new ArrayList<>();     // tirs effectués par J1
        List<String> tirsJ2 = new ArrayList<>();     // tirs effectués par J2

        List<String> touchesSurJ2 = new ArrayList<>(); // cases de J2 touchées par J1
        List<String> touchesSurJ1 = new ArrayList<>(); // cases de J1 touchées par J2

        // Listes des bateaux coulés 
        List<List<String>> bateauxCoulésJ1 = new ArrayList<>();
        List<List<String>> bateauxCoulésJ2 = new ArrayList<>();

        int[] bateauxRestantsJ1 = { flotteJ1.size() };
        int[] bateauxRestantsJ2 = { flotteJ2.size() };

        JLabel labelNbJ1 = new JLabel("Bateaux restants J1 : " + bateauxRestantsJ1[0], SwingConstants.CENTER);
        labelNbJ1.setBounds(50, 490, 400, 30);
        jeu.add(labelNbJ1);

        JLabel labelNbJ2 = new JLabel("Bateaux restants J2 : " + bateauxRestantsJ2[0], SwingConstants.CENTER);
        labelNbJ2.setBounds(650, 490, 400, 30);
        jeu.add(labelNbJ2);
        boutonAide.addActionListener(ev -> {


   

    boolean grosbateau = true; // à modifier pour vérifier dans la double liste 

    int[][] grilleTirs = new int[10][10];

    if (joueurActif[0] == 1) {

        for (String c : tirsJ1) { //on récupère la liste des cases tirées et touchées pour suggérer tir
            String[] p = c.split("/");
            int x = Integer.parseInt(p[0]) - 1;
            int y = Integer.parseInt(p[1]) - 1;
            grilleTirs[y][x] = 1;
        }

        for (String c : touchesSurJ2) {
            String[] p = c.split("/");
            int x = Integer.parseInt(p[0]) - 1;
            int y = Integer.parseInt(p[1]) - 1;
            grilleTirs[y][x] = 2;
        }

        int[] coup = suggererTir(grilleTirs, grosbateau);
        aideLabel.setText("Aide J1 : tire en " + (coup[1] + 1) + "/" + (coup[0] + 1));

    } else {

        for (String c : tirsJ2) {
            String[] p = c.split("/");
            int x = Integer.parseInt(p[0]) - 1;
            int y = Integer.parseInt(p[1]) - 1;
            grilleTirs[y][x] = 1;
        }

        for (String c : touchesSurJ1) {
            String[] p = c.split("/");
            int x = Integer.parseInt(p[0]) - 1;
            int y = Integer.parseInt(p[1]) - 1;
            grilleTirs[y][x] = 2;
        }

        int[] coup = suggererTir(grilleTirs, grosbateau);
        aideLabel.setText("Aide J2 : tire en " + (coup[1] + 1) + "/" + (coup[0] + 1));
    }
});

        // LOGIQUE DU BOUTON FEU
        feuButton.addActionListener(e -> {
            String cBrut = tirField.getText().trim();

            if (cBrut.isEmpty()) {
                message.setText("Entre une case au format X/Y, par ex 3/7");
                return;
            }

            // format X/Y
            String[] parts = cBrut.split("/");
            if (parts.length != 2) {
                message.setText("Format invalide. Exemple : 4/10");
                return;
            }

            int x, y;
            try {
                x = Integer.parseInt(parts[0]);
                y = Integer.parseInt(parts[1]);
            } catch (NumberFormatException ex) {
                message.setText("Coordonnées non numériques.");
                return;
            }

            if (x < 1 || x > 10 || y < 1 || y > 10) {
                message.setText("Les coordonnées doivent être entre 1 et 10.");
                return;
            }

            String caseNorm = x + "/" + y;

            // Sélection des listes selon le joueur actif
            List<String> tirsActuel;
            List<String> casesAdverses;
            List<String> touchesAdverses;
            JButton[][] grilleAdverse;

            //flottes et compteurs adverses
            List<List<String>> flotteAdverse;
            List<List<String>> bateauxCoulésAdverses;
            int[] bateauxRestantsAdverses;
            JLabel labelBateauxAdverses;
            //

            if (joueurActif[0] == 1) {
                tirsActuel = tirsJ1;
                casesAdverses = casesJ2;
                touchesAdverses = touchesSurJ2;
                grilleAdverse = boutonsCibleJ2; // J1 tire sur l'océan du Joueur 2 (à droite)

                flotteAdverse = flotteJ2;
                bateauxCoulésAdverses = bateauxCoulésJ2;
                bateauxRestantsAdverses = bateauxRestantsJ2;
                labelBateauxAdverses = labelNbJ2;
            } else {
                tirsActuel = tirsJ2;
                casesAdverses = casesJ1;
                touchesAdverses = touchesSurJ1;
                grilleAdverse = boutonsCibleJ1; // J2 tire sur l'océan du Joueur 1 (à gauche)

                flotteAdverse = flotteJ1;
                bateauxCoulésAdverses = bateauxCoulésJ1;
                bateauxRestantsAdverses = bateauxRestantsJ1;
                labelBateauxAdverses = labelNbJ1;
            }

            // Case déjà visée ?
            if (tirsActuel.contains(caseNorm)) {
                message.setText("Tu as déjà tiré sur " + caseNorm + " !");
                return;
            }

            tirsActuel.add(caseNorm);

            // Coordonnées indices grille
            int ligne = y - 1;
            int col = x - 1;

            boolean touche = casesAdverses.contains(caseNorm);

            if (touche) {
                touchesAdverses.add(caseNorm);
                grilleAdverse[ligne][col].setBackground(Color.ORANGE);
                message.setText("Touché en " + caseNorm + " !");

                // Vérifier si un bateau est coulé
                for (List<String> bateau : flotteAdverse) {
                    if (bateauxCoulésAdverses.contains(bateau)) continue; // déjà coulé

                    boolean coule = true;
                    for (String caseBateau : bateau) {
                        if (!touchesAdverses.contains(caseBateau)) {
                            coule = false;
                            break;//sortir de la boucle 
                        }
                    }

                    if (coule) {
                        bateauxCoulésAdverses.add(bateau);
                        bateauxRestantsAdverses[0]--;
                        String nomAdv = (joueurActif[0] == 1) ? "J2" : "J1";
                        labelBateauxAdverses.setText("Bateaux restants " + nomAdv + " : " + bateauxRestantsAdverses[0]);
                        message.setText("Touché-coulé en " + caseNorm + " !");
                    }
                }

                //  Vérifier la victoire (plus de bateaux adverses)
                if (bateauxRestantsAdverses[0] == 0) {
    String gagnant = "Joueur " + joueurActif[0];
    jeu.dispose();
    afficherResultats(gagnant, true, tirsJ1, tirsJ2);
    return;
}


            } else {
                // style différent pour les ratés selon la grille
                if (joueurActif[0] == 1) {
                    grilleAdverse[ligne][col].setBackground(new Color(20, 40, 120)); // foncé sur le bleu
                } else {
                    grilleAdverse[ligne][col].setBackground(new Color(120, 40, 40)); // foncé sur le rouge
                }
                message.setText("À l'eau en " + caseNorm + "...");
            }

            // on change de joueur seulement si raté
            if (!touche) {
                joueurActif[0] = (joueurActif[0] == 1) ? 2 : 1;
            }

            tourLabel.setText("Tour du Joueur " + joueurActif[0]);
            tirField.setText("");
        
    });
}
  
    public static void lancerJeuPvo(List<String> casesJ1, List<String> casesJ2,
                                 List<List<String>> flotteJ1, List<List<String>> flotteJ2) {

    // Fenêtre de jeu
    JFrame jeu = new JFrame("Bataille navale - Jeu");
    jeu.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
    jeu.setSize(1100, 700);
    jeu.setLocationRelativeTo(null);
    jeu.setLayout(null);

    //DAMIER GAUCHE tirs sur Joueur 1
    JPanel panelJ1 = new JPanel();
    panelJ1.setLayout(new GridLayout(10, 10));
    panelJ1.setBounds(50, 80, 400, 400);
    panelJ1.setBorder(BorderFactory.createLineBorder(Color.BLACK));

    JButton[][] boutonsCibleJ1 = new JButton[10][10];
    for (int i = 0; i < 10; i++) {
        for (int j = 0; j < 10; j++) {
            JButton b = new JButton();
            b.setBackground(new Color(255, 150, 150)); 
            b.setEnabled(false);
            boutonsCibleJ1[i][j] = b;
            panelJ1.add(b);
        }
    }
    jeu.add(panelJ1);

    JLabel labelJ1 = new JLabel("Océan du Joueur 1", SwingConstants.CENTER);
    labelJ1.setBounds(50, 40, 400, 30);
    jeu.add(labelJ1);

    //DAMIER DROITE tirs sur Joueur 2 
    JPanel panelJ2 = new JPanel();
    panelJ2.setLayout(new GridLayout(10, 10));
    panelJ2.setBounds(650, 80, 400, 400);
    panelJ2.setBorder(BorderFactory.createLineBorder(Color.BLACK));

    JButton[][] boutonsCibleJ2 = new JButton[10][10];
    for (int i = 0; i < 10; i++) {
        for (int j = 0; j < 10; j++) {
            JButton b = new JButton();
            b.setBackground(new Color(150, 180, 255)); 
            b.setEnabled(false);
            boutonsCibleJ2[i][j] = b;
            panelJ2.add(b);
        }
    }
    jeu.add(panelJ2);

    JLabel labelJ2 = new JLabel("Océan de l'Ordinateur", SwingConstants.CENTER);
    labelJ2.setBounds(650, 40, 400, 30);
    jeu.add(labelJ2);

   
    JLabel tourLabel = new JLabel("À toi de jouer !", SwingConstants.CENTER);
    tourLabel.setFont(tourLabel.getFont().deriveFont(Font.BOLD, 18f));
    tourLabel.setBounds(400, 10, 300, 30);
    jeu.add(tourLabel);

    JLabel saisieLabel = new JLabel("Case à tirer (X/Y) :");
    saisieLabel.setBounds(430, 520, 150, 30);
    jeu.add(saisieLabel);

    JTextField tirField = new JTextField();
    tirField.setBounds(580, 520, 80, 30);
    jeu.add(tirField);

    JButton feuButton = new JButton("FEU !");
    feuButton.setBounds(480, 570, 200, 40);
    jeu.add(feuButton);
    JLabel aideLabel = new JLabel("Aide : (clique sur Aide)", SwingConstants.CENTER);
	aideLabel.setBounds(300, 590, 500, 30);
	aideLabel.setForeground(Color.DARK_GRAY);
	jeu.add(aideLabel);

	JButton boutonAide = new JButton("Aide");
	boutonAide.setBounds(480, 530, 200, 30);
	jeu.add(boutonAide);


    JLabel message = new JLabel("", SwingConstants.CENTER);
    message.setBounds(300, 620, 500, 30);
    message.setForeground(Color.BLUE);
    jeu.add(message);

    jeu.setVisible(true);

    //ÉTAT DU JEU
    List<String> tirsJ1 = new ArrayList<>();
    List<String> tirsJ2 = new ArrayList<>();

    List<String> touchesSurJ2 = new ArrayList<>();
    List<String> touchesSurJ1 = new ArrayList<>();

    List<List<String>> bateauxCoulésJ1 = new ArrayList<>();
    List<List<String>> bateauxCoulésJ2 = new ArrayList<>();

    int[] bateauxRestantsJ1 = { flotteJ1.size() };
    int[] bateauxRestantsJ2 = { flotteJ2.size() };

    JLabel labelNbJ1 = new JLabel("Bateaux restants J1 : " + bateauxRestantsJ1[0], SwingConstants.CENTER);
    labelNbJ1.setBounds(50, 490, 400, 30);
    jeu.add(labelNbJ1);

    JLabel labelNbJ2 = new JLabel("Bateaux restants Ordi : " + bateauxRestantsJ2[0], SwingConstants.CENTER);
    labelNbJ2.setBounds(650, 490, 400, 30);
    jeu.add(labelNbJ2);
	boutonAide.addActionListener(ev -> {

    boolean grosbateau = true;

    int[][] grilleTirs = new int[10][10];

    // tirs déjà faits par le joueur 
    for (String c : tirsJ1) {
        String[] p = c.split("/");
        int x = Integer.parseInt(p[0]) - 1;
        int y = Integer.parseInt(p[1]) - 1;
        grilleTirs[y][x] = 1;
    }

    // tirs touchés sur l'ordi
    for (String c : touchesSurJ2) {
        String[] p = c.split("/");
        int x = Integer.parseInt(p[0]) - 1;
        int y = Integer.parseInt(p[1]) - 1;
        grilleTirs[y][x] = 2;
    }

    // appel méthode
    int[] coup = suggererTir(grilleTirs, grosbateau);

    // affichage au format X/Y 
    int xConseil = coup[1] + 1;
    int yConseil = coup[0] + 1;
    aideLabel.setText("Aide : tire en " + xConseil + "/" + yConseil);
});



    feuButton.addActionListener(e -> {

        //TIR DU JOUEUR
        String cBrut = tirField.getText().trim();

        if (cBrut.isEmpty()) {
            message.setText("Entre une case au format X/Y, par ex 3/7");
            return;
        }

        String[] parts = cBrut.split("/");
        if (parts.length != 2) {
            message.setText("Format invalide. Exemple : 4/10");
            return;
        }

        int x, y;
        try {
            x = Integer.parseInt(parts[0]);
            y = Integer.parseInt(parts[1]);
        } catch (NumberFormatException ex) {
            message.setText("Coordonnées non numériques.");
            return;
        }

        if (x < 1 || x > 10 || y < 1 || y > 10) {
            message.setText("Coordonnées entre 1 et 10 !");
            return;
        }

        String caseNorm = x + "/" + y;

        if (tirsJ1.contains(caseNorm)) {
            message.setText("Tu as déjà tiré sur " + caseNorm + " !");
            return;
        }

        tirsJ1.add(caseNorm);
        int ligne = y - 1;
        int col = x - 1;

        boolean toucheJoueur = casesJ2.contains(caseNorm);

        if (toucheJoueur) {
            touchesSurJ2.add(caseNorm);
            boutonsCibleJ2[ligne][col].setBackground(Color.ORANGE);
            message.setText("Touché en " + caseNorm + " !");

            // Vérification coulé
            for (List<String> bateau : flotteJ2) {
                if (bateauxCoulésJ2.contains(bateau)) continue;

                boolean coule = true;
                for (String caseBateau : bateau) {
                    if (!touchesSurJ2.contains(caseBateau)) {
                        coule = false;
                        break;
                    }
                }

                if (coule) {
                    bateauxCoulésJ2.add(bateau);
                    bateauxRestantsJ2[0]--;
                    labelNbJ2.setText("Bateaux restants Ordi : " + bateauxRestantsJ2[0]);
                    message.setText("Touché-coulé !");
                }
            }

            if (bateauxRestantsJ2[0] == 0) {
    jeu.dispose();
    afficherResultats("Joueur", false, tirsJ1, tirsJ2);
    return;
}


            tirField.setText("");
            return;  // rejoue si touché
        }

        // À l'eau
        boutonsCibleJ2[ligne][col].setBackground(new Color(20, 40, 120));
        message.setText("À l'eau... À l'ordinateur !");

        //tir ordi avec un délai pour pas que ce soit instantané
        new javax.swing.Timer(800, ev -> {

            int xb, yb;
            String caseBot;

            do {
                xb = (int)(Math.random() * 10) + 1;
                yb = (int)(Math.random() * 10) + 1;
                caseBot = xb + "/" + yb;
            } while (tirsJ2.contains(caseBot));

            tirsJ2.add(caseBot);

            int ligneB = yb - 1;
            int colB = xb - 1;

            boolean toucheBot = casesJ1.contains(caseBot);

            if (toucheBot) {
                touchesSurJ1.add(caseBot);
                boutonsCibleJ1[ligneB][colB].setBackground(Color.ORANGE);
                message.setText("L'ordinateur tire en " + caseBot + " : touché !");

                for (List<String> bateau : flotteJ1) {
                    if (bateauxCoulésJ1.contains(bateau)) continue;

                    boolean coule = true;
                    for (String caseBateau : bateau) {
                        if (!touchesSurJ1.contains(caseBateau)) {
                            coule = false;
                            break;
                        }
                    }

                    if (coule) {
                        bateauxCoulésJ1.add(bateau);
                        bateauxRestantsJ1[0]--;
                        labelNbJ1.setText("Bateaux restants J1 : " + bateauxRestantsJ1[0]);
                        message.setText("L'ordi a coulé un de tes bateaux !");
                    }
                }

if (bateauxRestantsJ1[0] == 0) {
    ((javax.swing.Timer) ev.getSource()).stop();
    jeu.dispose();
    afficherResultats("Ordinateur", false, tirsJ1, tirsJ2);
    return;
}


            } else {
                boutonsCibleJ1[ligneB][colB].setBackground(new Color(120, 40, 40));
                message.setText("L'ordinateur tire en " + caseBot + " : à l'eau !");
            }

            tirField.setText("");
            ((javax.swing.Timer) ev.getSource()).stop();
        }).start();
    });
}
public static int choisirNiveauBot() {
     
        JFrame choix = new JFrame("choix du niveau");
        choix.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);// ligne obligatoire pour une fenêtre de ce type 
        choix.setSize(1000, 600);
        choix.setLocationRelativeTo(null);
        choix.setLayout(null);


        JLabel titlee = new JLabel("Bienvenue dans la bataille navale : explication des règles :");//juste pour mettre au centre de la fenetre pas besoin de galérer avec un set location 
        titlee.setFont(titlee.getFont().deriveFont(Font.BOLD, 24f));//police et taille
        titlee.setBounds(90, 80, 820, 30);  // x, y, largeur, hauteur

        choix.add(titlee, BorderLayout.CENTER);
        //rajout de deux bouton pour choisir le mode   
        JButton lv1 = new JButton("Niveau 1");
        lv1.setBounds(150, 200, 300, 50); // x, y, largeur, hauteur
        choix.add(lv1);

        JButton lv2 = new JButton("Niveau 2");
        lv2.setBounds(550, 200, 300, 50); // x, y, largeur, hauteur
        choix.add(lv2);
		final int[] temp = {0};


        choix.setVisible(true);
        lv1.addActionListener(new ActionListener() {
	 @Override
	 public void actionPerformed(ActionEvent e) {
		 choix.dispose();
	 temp[0] = 1;

	 }
	 
 });
 
  lv2.addActionListener(new ActionListener() {
	 @Override
	 public void actionPerformed(ActionEvent e) {
		 choix.dispose();
	 temp[0] = 2;

	 	 }
	 
 });
 
 return temp[0];

        
	}
	


	public static void lancerJeuPvo2(List<String> casesJ1, List<String> casesJ2,
                                 List<List<String>> flotteJ1, List<List<String>> flotteJ2) {

    // Fenêtre identique à lancerJeuPvo
    JFrame jeu = new JFrame("Bataille navale - Jeu (PVO niveau 2)");
    jeu.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
    jeu.setSize(1100, 700);
    jeu.setLocationRelativeTo(null);
    jeu.setLayout(null);

    //DAMIER GAUCHE 
    JPanel panelJ1 = new JPanel(new GridLayout(10, 10));
    panelJ1.setBounds(50, 80, 400, 400);
    JButton[][] boutonsCibleJ1 = new JButton[10][10];

    for (int i = 0; i < 10; i++) {
        for (int j = 0; j < 10; j++) {
            JButton b = new JButton();
            b.setBackground(new Color(255, 150, 150));
            b.setEnabled(false);
            boutonsCibleJ1[i][j] = b;
            panelJ1.add(b);
        }
    }
    jeu.add(panelJ1);
    //Graduations damier gauche
for (int j = 0; j < 10; j++) {
    JLabel labelHaut = new JLabel(String.valueOf(j + 1), SwingConstants.CENTER);
    labelHaut.setBounds(50 + j * 40, 55, 40, 20);
    jeu.add(labelHaut);
}

for (int i = 0; i < 10; i++) {
    JLabel labelGauche = new JLabel(String.valueOf(i + 1), SwingConstants.CENTER);
    labelGauche.setBounds(20, 80 + i * 40, 25, 40);
    jeu.add(labelGauche);
}


    // DAMIER DROITE 
    JPanel panelJ2 = new JPanel(new GridLayout(10, 10));
    panelJ2.setBounds(650, 80, 400, 400);
    JButton[][] boutonsCibleJ2 = new JButton[10][10];

    for (int i = 0; i < 10; i++) {
        for (int j = 0; j < 10; j++) {
            JButton b = new JButton();
            b.setBackground(new Color(150, 180, 255));
            b.setEnabled(false);
            boutonsCibleJ2[i][j] = b;
            panelJ2.add(b);
        }
    }
    jeu.add(panelJ2);
    //Graduations damier droit
for (int j = 0; j < 10; j++) {
    JLabel labelHaut = new JLabel(String.valueOf(j + 1), SwingConstants.CENTER);
    labelHaut.setBounds(650 + j * 40, 55, 40, 20);
    jeu.add(labelHaut);
}

for (int i = 0; i < 10; i++) {
    JLabel labelGauche = new JLabel(String.valueOf(i + 1), SwingConstants.CENTER);
    labelGauche.setBounds(620, 80 + i * 40, 25, 40);
    jeu.add(labelGauche);
}


    //CONTROLES
    JTextField tirField = new JTextField();
    tirField.setBounds(580, 520, 80, 30);
    jeu.add(tirField);

    JButton feuButton = new JButton("FEU !");
    feuButton.setBounds(480, 570, 200, 40);
    jeu.add(feuButton);

    JLabel message = new JLabel("", SwingConstants.CENTER);
    message.setBounds(300, 620, 500, 30);
    jeu.add(message);
    
    JLabel aideLabel = new JLabel("Aide : (clique sur Aide)", SwingConstants.CENTER);

aideLabel.setBounds(180, 540, 500, 25);
aideLabel.setForeground(Color.DARK_GRAY);
jeu.add(aideLabel);

JButton boutonAide = new JButton("Aide");
boutonAide.setBounds(260, 570, 200, 40);
jeu.add(boutonAide);

    



    //ÉTAT DU JEU
    List<String> tirsJ1 = new ArrayList<>();
    List<String> tirsBot = new ArrayList<>();
    List<String> touchesBot = new ArrayList<>();
    //BOUTON AIDE
boutonAide.addActionListener(ev -> {
	System.out.println("clic aide");

    boolean grosbateau = true;

    int[][] grilleTirs = new int[10][10];

    // tirs déjà faits par le joueur 
    for (String c : tirsJ1) {
        String[] p = c.split("/");
        int x = Integer.parseInt(p[0]) - 1;
        int y = Integer.parseInt(p[1]) - 1;
        grilleTirs[y][x] = 1;
    }

    // cases touchées par le joueur SUR le bot 
for (String c : tirsJ1) {
    if (casesJ2.contains(c)) {
        String[] p = c.split("/");
        int x = Integer.parseInt(p[0]) - 1;
        int y = Integer.parseInt(p[1]) - 1;
        grilleTirs[y][x] = 2;
    }
}

    int[] coup = suggererTir(grilleTirs, grosbateau);

    int xConseil = coup[1] + 1;
    int yConseil = coup[0] + 1;

    aideLabel.setText("Aide : tire en " + xConseil + "/" + yConseil);
});

    //BOUTON FEU
    feuButton.addActionListener(e -> {

      
           //TIR DU JOUEUR
     

        String cBrut = tirField.getText().trim();
        if (!cBrut.matches("\\d+/\\d+")) {
            message.setText("Format invalide (ex: 3/7)");
            return;
        }

        if (tirsJ1.contains(cBrut)) {
            message.setText("Déjà tiré !");
            return;
        }

        tirsJ1.add(cBrut);
        int x = Integer.parseInt(cBrut.split("/")[0]);
        int y = Integer.parseInt(cBrut.split("/")[1]);

        int li = y - 1;
        int co = x - 1;

        if (casesJ2.contains(cBrut)) {
    boutonsCibleJ2[li][co].setBackground(Color.ORANGE);
    message.setText("Touché !");
    tirField.setText("");

    //VICTOIRE JOUEUR ?
    int nbTouchesJoueur = 0;
    for (String c : tirsJ1) {
        if (casesJ2.contains(c)) nbTouchesJoueur++;
    }
    if (nbTouchesJoueur == casesJ2.size()) {
        jeu.dispose();
        afficherResultats("Joueur", false, tirsJ1, tirsBot);
        return;
    }

    return; // le joueur rejoue
}

        
        else {
            boutonsCibleJ2[li][co].setBackground(new Color(20, 40, 120));
        }

      
           //TIR DU BOT (NIVEAU 2)
       
boolean botContinue = true;
while (botContinue) {

        String caseBot = null;
        int xb = 0, yb = 0;

        if (derniereCaseToucheeBot != null) {

            String[] p = derniereCaseToucheeBot.split("/");
            int x0 = Integer.parseInt(p[0]);
            int y0 = Integer.parseInt(p[1]);

            for (int essais = 0; essais < 200; essais++) {
                int dx = (int)(Math.random() * 3) - 1;
                int dy = (int)(Math.random() * 3) - 1;

                if (dx == 0 && dy == 0) continue;

                xb = x0 + dx;
                yb = y0 + dy;

                if (xb < 1 || xb > 10 || yb < 1 || yb > 10) continue;

                String candidate = xb + "/" + yb;
                if (tirsBot.contains(candidate)) continue;

                caseBot = candidate;
                break;
            }
        }

        if (caseBot == null) {
            do {
                xb = (int)(Math.random() * 10) + 1;
                yb = (int)(Math.random() * 10) + 1;
                caseBot = xb + "/" + yb;
            } while (tirsBot.contains(caseBot));
        }

        tirsBot.add(caseBot);

        int liB = yb - 1;
        int coB = xb - 1;

        if (casesJ1.contains(caseBot)) { // partie tir du bot 
            boutonsCibleJ1[liB][coB].setBackground(Color.ORANGE);// touché 
            message.setText("L'ordinateur touche en " + caseBot);
            derniereCaseToucheeBot = caseBot;
            touchesBot.add(caseBot);
            botContinue = true;   // il rejoue

        } 
        
        else {
            boutonsCibleJ1[liB][coB].setBackground(new Color(120, 40, 40)); //raté
            message.setText("L'ordinateur tire en " + caseBot + " : à l'eau");
            botContinue = false;  // stop

        }
        }
	if (touchesBot.size() == casesJ1.size()) {
    jeu.dispose();
    afficherResultats("Ordinateur", false, tirsJ1, tirsBot);
    return;
}

        tirField.setText("");
    });
    jeu.setVisible(true);
	jeu.revalidate();
	jeu.repaint();
}
public static int[] suggererTir(int[][] tirs, boolean grosbateau) {

    // est-ce qu'il y a un touché non coulé 
    for (int i = 0; i < 10; i++) {
        for (int j = 0; j < 10; j++) {
            if (tirs[i][j] == 2) {

                // on regarde les 4 cases autour
                // droite
                if (j + 1 < 10 && tirs[i][j + 1] == 0)
                    return new int[]{i, j + 1};

                // gauche
                if (j - 1 >= 0 && tirs[i][j - 1] == 0)
                    return new int[]{i, j - 1};

                // bas
                if (i + 1 < 10 && tirs[i + 1][j] == 0)
                    return new int[]{i + 1, j};

                // haut
                if (i - 1 >= 0 && tirs[i - 1][j] == 0)
                    return new int[]{i - 1, j};
            }
        }
    }

    // aucun touché en cours

    // Gros bateaux encore présents 
    if (grosbateau) {
        for (int i = 0; i < 10; i++) {
            for (int j = 0; j < 10; j++) {
                if ((i + j) % 2 == 0 && tirs[i][j] == 0) {
                    return new int[]{i, j};
                }
            }
        }
    }

    //  Sinon (plus que petits bateaux) 
    for (int i = 0; i < 10; i++) {
        for (int j = 0; j < 10; j++) {
            if (tirs[i][j] == 0) {
                return new int[]{i, j};
            }
        }
    }

    // sécurité 
    return new int[]{0, 0};
    
}
//RESULTATS 

public static int[] compterZones(List<String> tirs) {
    int[] z = new int[4]; // 0 HG, 1 HD, 2 BG, 3 BD

    for (String c : tirs) {
        String[] p = c.split("/");
        int x = Integer.parseInt(p[0]);
        int y = Integer.parseInt(p[1]);

        if (x <= 5 && y <= 5) z[0]++;
        else if (x >= 6 && y <= 5) z[1]++;
        else if (x <= 5 && y >= 6) z[2]++;
        else z[3]++;
    }
    return z;
}

public static String conseilHeatMap(List<String> tirs, boolean adversaire) {
    if (tirs.size() == 0) return "Pas assez de tirs.\n";

    int[] z = compterZones(tirs);
    int total = tirs.size();

    int max = 0;
    for (int i = 1; i < 4; i++) if (z[i] > z[max]) max = i;

    String zone =
        (max == 0) ? "le coin supérieur gauche" :
        (max == 1) ? "le coin supérieur droit" :
        (max == 2) ? "le coin inférieur gauche" :
                     "le coin inférieur droit";

    int pourcent = (z[max] * 100) / total;

    if (adversaire) {
        return "Ton adversaire tire beaucoup dans " + zone + " (" + pourcent + "%).\n"
             + "=> Évite de placer tes bateaux dans cette zone.\n";
    } else {
        return "Tu tires beaucoup dans " + zone + " (" + pourcent + "%).\n"
             + "=> Essaie de varier davantage tes tirs.\n";
    }
}

public static void afficherResultats(String gagnant, boolean modePvP,
                                     List<String> tirsJ1, List<String> tirsJ2) {

    JFrame fin = new JFrame("Résultats");
    fin.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
    fin.setSize(900, 650);
    fin.setLocationRelativeTo(null);
    fin.setLayout(null);

    JLabel titre = new JLabel("Résultats de la partie", SwingConstants.CENTER);
    titre.setFont(titre.getFont().deriveFont(Font.BOLD, 24f));
    titre.setBounds(0, 20, 900, 30);
    fin.add(titre);

    JLabel gagn = new JLabel("Gagnant : " + gagnant, SwingConstants.CENTER);
    gagn.setFont(gagn.getFont().deriveFont(Font.BOLD, 18f));
    gagn.setBounds(0, 70, 900, 25);
    fin.add(gagn);

    JTextArea zoneTexte = new JTextArea(); //zone de texte on on affiche le résultat des procédures
    zoneTexte.setEditable(false);
    zoneTexte.setFont(new Font("Monospaced", Font.PLAIN, 14));

    JScrollPane scroll = new JScrollPane(zoneTexte);
    scroll.setBounds(60, 120, 780, 380);
    fin.add(scroll);

    String texte = "";

    if (modePvP) { //on ajoute les résultats à la zone de texte 
        // 2 heatmaps 
        // on remplie la zone de texte  avec les conseils 
        texte += "===== JOUEUR 1 =====\n";
        texte += conseilHeatMap(tirsJ1, false);
        texte += conseilHeatMap(tirsJ2, true);

        texte += "\n===== JOUEUR 2 =====\n";
        texte += conseilHeatMap(tirsJ2, false);
        texte += conseilHeatMap(tirsJ1, true);

    } else {
        // 1 heatmap joueur 
        texte += "===== JOUEUR =====\n";
        texte += conseilHeatMap(tirsJ1, false);

        texte += "\n===== CONSEIL PLACEMENT =====\n";
        texte += conseilHeatMap(tirsJ2, true);
    }

    zoneTexte.setText(texte);

    JButton rejouer = new JButton("Rejouer");
    rejouer.setBounds(240, 530, 160, 45);
    fin.add(rejouer);

    JButton fermer = new JButton("Fermer");
    fermer.setBounds(500, 530, 160, 45);
    fin.add(fermer);

    fermer.addActionListener(e -> fin.dispose());
    rejouer.addActionListener(e -> {
        fin.dispose();
        main(null); // relance menu
    });

    fin.setVisible(true);
}



}






