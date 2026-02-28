
								//IMPORTATIONS

//_________________________________________________________________________________________________________________________________________________//

import java.awt.*;							// Bibliothèque permettant un affichage propre du jeu
import javax.swing.*;						// Extension d'awt pour l'affichage pour générer Panel, Field, Label
import java.awt.event.ActionEvent;			// Extension d'awt pour permettre à l'utilsateur de jouer avec des zones de textes et des boutons (Evenement)
import java.awt.event.ActionListener;		// Extension d'awt liée à ActionEvent pour réagir à l'événement effectué par l'utilisateur
import java.util.Random;					// Bibliothèque pour la génération aléatoire des nombres
import java.io.IOException;                 //Permet de détecter les erreurs lorsque l’on ajoute un fichier externe au code
import java.nio.file.Files;                 //Permet l’ajout de commande pour travailler avec les fichiers externes (ex: lire ses fichiers, récupérer ses données…)
import java.nio.file.Paths;                 //Permet d’accéder au chemin du fichier du dictionnaire
import java.util.ArrayList;                 //Permet la création de liste
import java.util.Collections;               //Permet de pouvoir utiliser des collections comme celle utilisée pour le mélange des lettres

//_________________________________________________________________________________________________________________________________________________//

								// INITIALISATION DES VARIABLES

public class PROJET {

    public static int[] listeNombre1, listeNombre2; 								// Listes de nombres des joueurs
    public static int cible1, cible2; 												// Cibles des joueurs
    public static JFrame frame1, frame2; 											// Fenêtres pour chaque joueur
    public static JTextArea Area1, Area2; 											// Zones de textes pour donner des informations
    public static JTextField index1Field1, index2Field1, operationField1;			// Champs de saisie pour le joueur 1
    public static JTextField index1Field2, index2Field2, operationField2; 			// Champs de saisie pour le joueur 2
    public static javax.swing.Timer timer, timerJoueur1, timerJoueur2; 			    // Minuterie pour gérer le temps de jeu
    public static JLabel timerLabel1, timerLabel2, resultatLabel1, resultatLabel2;  // Labels pour afficher le temps restant et les résultats
    public static boolean m; 														// Permet de mettre en place l'erreur dans les opérations
    public static int TEMPS_MAX = 60;												// Temps en secondes pour chaque joueur (Partie Lettre)
    public static int tempsRestantJoueur1 = TEMPS_MAX;								// Partie Lettre
    public static int tempsRestantJoueur2 = TEMPS_MAX;								// Partie Lettre
    public static boolean joueur1Valide = false;									// Permet de savoir si le joueur 1 a validé sa réponse
    public static boolean joueur2Valide = false;									// Permet de savoir si le joueur 2 a validé sa réponse
    public static int scoreJoueur1 = 0;												
    public static int scoreJoueur2 = 0;
    public static int scoreTotal1 = 0;																
    public static int scoreTotal2 = 0;												// Initialisation pour les différents scores
    public static int scoreChiffre1 = 0;
    public static int scoreChiffre2 = 0;
   
//_________________________________________________________________________________________________________________________________________________//

								// MAIN --> Lancement du programme

    public static void main(String[] args) {
        afficherEcranAccueil();
        
    }
    
//_________________________________________________________________________________________________________________________________________________//
    
								// ECRAN D'ACCUEIL
								
								  
     public static void afficherEcranAccueil() {
 
        JFrame accueilFrame = new JFrame("Accueil");												// Crée la fenêtre d'accueil (Fenêtre)
        accueilFrame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);								// Ligne par défaut pour pouvoir fermer la fenêtre
        accueilFrame.setExtendedState(JFrame.MAXIMIZED_BOTH);										// Configure la fenêtre pour occuper tout l'écran sans bordures
        accueilFrame.setUndecorated(true);															// Les boutons pour réduire la taille de l'écran ect. disparraissent --> Seul le jeu est affiché, meilleure immersion
		
		JPanel panel = new JPanel();																// Crée un panel (Emplacement)
        panel.setBackground(new Color(102, 0, 153));												// Définie la couleur de l'arrière plan
        panel.setLayout(new BorderLayout());														// Découpe l'écran en 5 zones (North, East, West, South, Center)

        JLabel titreLabel = new JLabel("JEU DES CHIFFRES ET DES LETTRES", SwingConstants.CENTER);   // Crée le titre du jeu et le centre (Zone de texte)
        titreLabel.setFont(new Font("Arial", Font.BOLD, 48));										// Définie les caractéristiques de la police
        titreLabel.setForeground(Color.WHITE);														// Définie la couleur du titre
        panel.add(titreLabel, BorderLayout.CENTER);

        JButton commencerButton = new JButton("Commencer");											// Créer un bouton "commencer" pour démarrer le jeu
        commencerButton.setFont(new Font("Arial", Font.BOLD, 24));									// Définie les caractéristiques de la police
        commencerButton.setBackground(Color.WHITE);													// Définie la couleur du fond du button
        commencerButton.setForeground(new Color(102, 0, 153));										// Définie la couleur de la police du button
        commencerButton.setFocusPainted(false);														// Supprime l'indicateur de focus qui est  inutile et moche ici
        commencerButton.addActionListener(e -> {													//Lorsque le bouton est appuyé alors :
            accueilFrame.dispose(); 																		// Ferme la fenêtre d'accueil
            demarrerJeu(); 																					// Démarre le jeu
        });

        panel.add(commencerButton, BorderLayout.SOUTH);												// Met en place le bouton dans le zone South

       	accueilFrame.add(panel);																	//Permet de rendre visible la fenêtre
        accueilFrame.setVisible(true); 
    }

//_________________________________________________________________________________________________________________________________________________//

								
//__________________________________________________________//// PARTIE CHIFFRE ////_______________________________________________________________//
			
//_________________________________________________________________________________________________________________________________________________//
								
								
								// DEMARRE LE JEU DES CHIFFRES

    public static void demarrerJeu() {
        // Initialise les données du jeu pour les deux joueurs
        initialiserJeu(1);
        initialiserJeu(2);

        // Crée les interfaces pour les deux joueurs
        creerInterface(1);
        creerInterface(2);

        // Démarre le timer pour le jeu
        demarrerTimer(120); // Durée en secondes
    }
    
//_________________________________________________________________________________________________________________________________________________//
    
								//INITIALISATION (GENERATION DES NOMBRES ET DU NOMBRE CIBLES)
    

    public static void initialiserJeu(int joueur) {
        if (joueur == 1) {
            // Génère la liste et la cible pour le joueur 1
            listeNombre1 = liste_finale(nbr_gros_nbr());
            cible1 = generer_nombre_cible();															//Je n'ai pas réussi à tout faire en un bloc car l'affichage se fait en 2 blocs
			m=verification(listeNombre1, cible1);
        } else {
            // Partage les mêmes données pour le joueur 2
            listeNombre2 = listeNombre1;
            cible2 = cible1;
            m=verification(listeNombre1, cible1);
        }
    }

//_________________________________________________________________________________________________________________________________________________//

   
								// CREER L'INTERFACE DE JEU
   
   
    public static void creerInterface(int joueur) {
       
        // Crée la fenêtre pour un joueur
        JFrame frame = new JFrame("Jeu des Chiffres - Joueur " + joueur);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        // Récupère les dimensions de l'écran
        GraphicsEnvironment environnementGraphique = GraphicsEnvironment.getLocalGraphicsEnvironment();
        Rectangle limiteEcran = environnementGraphique.getMaximumWindowBounds();
        int largeurEcran = limiteEcran.width;
        int hauteurEcran = limiteEcran.height;

        // Configure la taille et la position de la fenêtre
        frame.setSize(largeurEcran / 2, hauteurEcran);														// Découpe l'écran en 2 en largeur
        frame.setUndecorated(true);																			// Les boutons pour réduire la taille de l'écran ect. disparraissent --> Seul le jeu est affiché, meilleure immersion
        if (joueur == 1) {
            frame.setLocation(0, 0);																		// Positionne la fenêtre pour le joueur 1
        } else {
            frame.setLocation(largeurEcran / 2, 0);															// Positionne la fenêtre pour le joueur 2
        }

        // Couleurs pour l'interface
        Color backgroundColor = new Color(102, 0, 153);
        Color inputBackgroundColor = Color.LIGHT_GRAY;

        // Panneau principal avec mise en page BorderLayout (Découpage en 5 zones)
        JPanel panel = new JPanel(new BorderLayout());
        panel.setBackground(backgroundColor);

        // Créer un sous-panneau pour les deux labels (Titre et Timer)
		JPanel topPanel = new JPanel();
		topPanel.setLayout(new BoxLayout(topPanel, BoxLayout.Y_AXIS)); 										// Alignement vertical
		topPanel.setBackground(Color.GRAY);

		// Titre du jeu des chiffres
		JLabel titreChiffreLabel = new JLabel("JEU DES CHIFFRES", SwingConstants.CENTER); 					// Créer le titre et le centre
		titreChiffreLabel.setFont(new Font("Arial", Font.BOLD, 36));
		titreChiffreLabel.setForeground(Color.BLACK);
		titreChiffreLabel.setAlignmentX(Component.CENTER_ALIGNMENT); 										// Alignement centré dans le sous-panneau
		topPanel.add(titreChiffreLabel);																	// Ajoute le sous Label au sous panel

		// Timer
		JLabel timerLabel = new JLabel("Temps restant : 120 secondes", SwingConstants.CENTER);
		timerLabel.setFont(new Font("Arial", Font.BOLD, 20));
		timerLabel.setForeground(Color.BLACK);
		timerLabel.setAlignmentX(Component.CENTER_ALIGNMENT); 												// Alignement centré dans le sous-panel
		topPanel.add(timerLabel);																			// Ajoute le sous Label au sous panel 

		// Ajouter le sous panel à la position NORTH du panel principal
		panel.add(topPanel, BorderLayout.NORTH);

        // Zone de sortie pour les informations (Liste des nombre et nombre cible)
        JTextArea outputArea = new JTextArea();																// Créer une zone de texte
        outputArea.setFont(new Font("Arial", Font.BOLD, 15));
        outputArea.setEditable(false);																		// Le texte ne peut pas être édité
        outputArea.setBackground(backgroundColor);
        outputArea.setForeground(Color.BLACK);
        JScrollPane scroll = new JScrollPane(outputArea);												    // Permet de mettre en place une barre de scroll (Lorsqu'il y a trop d'étapes par exemple)
        scroll.getViewport().setBackground(backgroundColor);
        panel.add(scroll, BorderLayout.CENTER);															

        // Panneau pour les entrées utilisateur
        JPanel inputPanel = new JPanel(new GridLayout(5, 2));												// Création du panel pour les zones de saisies
        inputPanel.setBackground(inputBackgroundColor);

		// Zones de saisie pour : index1, index2 et operation 
        JTextField index1Field = new JTextField();															
        JTextField index2Field = new JTextField();
        JTextField operationField = new JTextField();

        // Ajoute les zones de textes suivies des zones de saisies au panel
        inputPanel.add(createLabel("Indice 1 :", inputBackgroundColor));
        inputPanel.add(index1Field);
        inputPanel.add(createLabel("Indice 2 :", inputBackgroundColor));
        inputPanel.add(index2Field);
        inputPanel.add(createLabel("Opération (+, -, *, /) :", inputBackgroundColor));
        inputPanel.add(operationField);
        JLabel resultatLabel = new JLabel("", SwingConstants.CENTER);
        resultatLabel.setFont(new Font("Arial", Font.BOLD, 16));
        resultatLabel.setForeground(Color.BLACK);

        // Bouton pour valider une opération
        JButton validerButton = new JButton("Valider");
        validerButton.setBackground(Color.WHITE);
        validerButton.setForeground(Color.BLACK);
        validerButton.addActionListener(e -> {
            // Valide l'opération entrée par l'utilisateur
            validerOperation(joueur, index1Field, index2Field, operationField, outputArea, resultatLabel);
            index1Field.setText("");
            index2Field.setText("");
            operationField.setText("");
        });
        
       
        inputPanel.add(validerButton);																			// Ajoute le bouton au panel
		inputPanel.add(resultatLabel);																			// Ajoute l'affichage du résultat au panel
		panel.add(inputPanel, BorderLayout.SOUTH); 																// Panel placé dans la zone South
		frame.add(panel);																						// Ajoute le panel principale à la fenêtre
        afficherEtatInitial(joueur, outputArea);
		frame.setVisible(true);						
		
		// Definition d'une variable globale car mêmes valeurs
        if (joueur == 1) {
            timerLabel1 = timerLabel;
            frame1 = frame;
        } else {
            timerLabel2 = timerLabel;
            frame2 = frame;
         }														 
    }

    public static JLabel createLabel(String text, Color backgroundColor) {
        // Crée un label avec un texte et une couleur de fond donnée qui permet de définir directement les caractéristiques des labels utilisés pour l'écriture des informations qui sont tous identiques
        JLabel label = new JLabel(text);
        label.setForeground(Color.BLACK);
        label.setOpaque(true);
        label.setBackground(backgroundColor);
        return label;
    }

    
//_________________________________________________________________________________________________________________________________________________//
    
								//AFFICHAGE DE LA LISTE DE BASE
    
    public static void afficherEtatInitial(int joueur, JTextArea outputArea) {
        // Affiche les nombres initiaux et la cible pour un joueur donné
        int[] listeNombre = joueur == 1 ? listeNombre1 : listeNombre2;
        int cible = joueur == 1 ? cible1 : cible2;

        outputArea.append("Voici la liste de nombres :\n");
        for (int i = 0; i < listeNombre.length; i++) {
            outputArea.append((i + 1) + ": " + listeNombre[i] + "\n");
        }
        outputArea.append("Votre objectif est d'atteindre le nombre cible : " + cible + "\n");
        if(m==true){outputArea.append("Votre nombre cible est parfaitement atteignable !");}
		else{if(m==false){outputArea.append("Votre nombre cible n'est pas atteignable, essayez donc de vous en rapprocher !");}}
    }

//_________________________________________________________________________________________________________________________________________________//

								//VALIDATION DES OPERATIONS 
   
    public static void validerOperation(int joueur, JTextField index1Field, JTextField index2Field, JTextField operationField, JTextArea outputArea, JLabel resultatLabel) {
        try {																																									// Permet de gérer des exceptions comme la division par zéro par exemple
            // Récupère les indices et l'opération de l'utilisateur
            int index1 = Integer.parseInt(index1Field.getText()) - 1;																											// Nous n'utilisons pas la fontion lire car nous voulons connaitre ce qu'il a été saisie dans une zone de texte en particulier, et nous n'avons pas su comment faire avec la fonction Lire
            int index2 = Integer.parseInt(index2Field.getText()) - 1;																											// Integer.parseInt nous permet de transformer la chaine de caractère saisie par l'utilisateur en entier, comme le ferait de base la fonction Lire.i
            String operation = operationField.getText();											

            int[] listeNombre = joueur == 1 ? listeNombre1 : listeNombre2;

            // Vérifie la validité des indices
            if (index1 < 0 || index2 < 0 || index1 >= listeNombre.length || index2 >= listeNombre.length || index1 == index2) {
                throw new IllegalArgumentException("Indices invalides.");																										// Permet d'arrêter la méthode (lié au try-catch)
            }

            // Effectue l'opération choisie
            int resultat = switch (operation) {
                case "+" -> addition(listeNombre[index1], listeNombre[index2]);
                case "-" -> soustraction(listeNombre[index1], listeNombre[index2]);
                case "*" -> multiplication(listeNombre[index1], listeNombre[index2]);
                case "/" -> division(listeNombre[index1], listeNombre[index2]);
                default -> throw new IllegalArgumentException("Opération invalide.");																							// Si une opération différente est entrée, affiche un erreur
            };

            if (resultat == -999999) {
                throw new IllegalArgumentException("Opération invalide ou impossible.");																						// Si la soustraction est  ou la division impossible, affiche une erreur																																				
            }

            // Modifie la liste après l'opération
            listeNombre = liste_modifie(listeNombre, resultat, index1, index2);


            // Affiche la liste mise à jour
            outputArea.append("Nouvelle liste :\n");
            for (int i = 0; i < listeNombre.length; i++) {
                outputArea.append((i + 1) + ": " + listeNombre[i] + "\n");
            }

            if (joueur == 1) {
                listeNombre1 = listeNombre;
            } else {
                listeNombre2 = listeNombre;
            }
            
            
            if (listeNombre.length == 1) {
                int cible = cible1;																																				// Si c'est le joueur 1 alors on regarde la cible 1, sinon la cible 2
                if (listeNombre[0] == cible) {
                    resultatLabel.setText("Bravo ! Vous avez atteint la cible !");
                } else if (joueur == 1){
					scoreChiffre1=Math.abs(listeNombre[0]-cible);
					resultatLabel.setText("Presque votre écart avec la cible est de " + scoreChiffre1);
				} else if (joueur == 2){
					scoreChiffre2=Math.abs(listeNombre[0]-cible);
					resultatLabel.setText("Presque votre écart avec la cible est de " + scoreChiffre2);
				}
				
			
				return;
            }
            
        } catch (Exception e) {
            outputArea.append("Erreur : " + e.getMessage() + "\n");                                                                                                        		 // Permet d'afficher le message d'erreur lors d'une exception
        }
    }

//_________________________________________________________________________________________________________________________________________________//
   
								//TIMER
   
   public static void demarrerTimer(int duree) {
    ActionListener countdown = new ActionListener() {
        int tempsRestant = duree;

        @Override
        public void actionPerformed(ActionEvent evt) {
            // Diminue le temps restant
            tempsRestant = tempsRestant - 1;
            timerLabel1.setText("Temps restant : " + tempsRestant + " secondes");
            timerLabel2.setText("Temps restant : " + tempsRestant + " secondes");

            if (tempsRestant <= 0) {
                // Arrête le timer
                timer.stop();

                // Affiche un message et ferme les fenêtres
                
                JOptionPane.showMessageDialog(null, "Le temps est écoulé !"); 
               
                if (listeNombre1.length != 1) {
					scoreChiffre1=99999;}
				if (listeNombre2.length != 1) {
					scoreChiffre2=99999;}
					
                if (scoreChiffre1<scoreChiffre2) {
					scoreTotal1=scoreTotal1+1;
				} else if (scoreChiffre2<scoreChiffre1) {
					scoreTotal2=scoreTotal2+1;
				} else {
					scoreTotal1=scoreTotal1;
					scoreTotal2=scoreTotal2;
				}
				JOptionPane.showMessageDialog(null, "Fin de la partie !\nScore Joueur 1 : " + scoreTotal1 + "\nScore Joueur 2 : " + scoreTotal2, "Résultats", JOptionPane.INFORMATION_MESSAGE);
                frame1.dispose();
                frame2.dispose();

                LETTRE();																																												// Lance la fonction lettre
            }
        }
    };
    timer = new javax.swing.Timer(1000, countdown); 																																					// Actualise le timer toutes les 1000 ms (1 seconde)
    timer.start();
}

//_________________________________________________________________________________________________________________________________________________//

								//OPERATIONS ELEMENTAIRES

    public static int addition(int a, int b) {
        return a + b;
    }

    public static int soustraction(int a, int b) {
        int r = a - b;
        return r < 0 ? -999999 : r; 																					// Retourne une erreur si le résultat est négatif
    }

    public static int multiplication(int a, int b) {
        return a * b;
    }

    public static int division(int a, int b) {
        if (b != 0 && a % b == 0) {
            return a / b;
        }
        return -999999; 																								// Retourne une erreur si la division n'est pas exacte
    }

    public static int[] liste_modifie(int[] liste_normale, int nouveau_nombre, int index1, int index2) {
        int[] nouvelleListe = new int[liste_normale.length - 1];
        int k = 0;
        for (int i = 0; i < liste_normale.length; i++) {
            if (i != index1 && i != index2) {
                nouvelleListe[k++] = liste_normale[i];
            }
        }
        nouvelleListe[k] = nouveau_nombre;
        return nouvelleListe;
    }

    public static boolean nbr_gros_nbr() {
        return Math.random() < 0.7;																						 // Retourne true 70 % du temps
    }
 
 //_________________________________________________________________________________________________________________________________________________//
 
								// GENERATION ALEATOIRE DES NOMBRES
 
  //Générateur de nombre entre 1 et 10	
	public static int nbr_aleatoire_10() {
		
		int nbr = (int) (Math.random()*10)+1;
		
		return nbr; 
	}
	
	//Générateur de nombre entre 1 et 4	
	public static int nbr_aleatoire_4() {
		
		int nbr = (int) (Math.random()*4)+1;
		
		return nbr; 
	}
	
	//Générateur de nombre entre 25 et 100
	public static int nbr_aleatoire_25_100(){
		
		int[][] matrice = { {1, 25},{2, 50},{3, 75},{4, 100} };
		int nbr = nbr_aleatoire_4();
		
		for (int i = 0; i < matrice.length; i++) {
        if (matrice[i][0] == nbr) {
            return matrice[i][1];
			}
		}
		return -1;
	}

	public static int generer_nombre_cible() {
		
		return (int)(Math.random()*(999-101+1))+101;
	}

//_________________________________________________________________________________________________________________________________________________//

								// GENERATION DE LA LISTE DE NOMBRES

	public static int[] liste_finale(boolean a){
		int []liste_finale = new int[6];
		if (a==true){
			for (int i=0;i<5;i++){
				liste_finale[i] = nbr_aleatoire_10();
			}
			liste_finale[5] = nbr_aleatoire_25_100();
		}
		else{
			for (int j=0;j<4;j++){
				liste_finale[j] = nbr_aleatoire_10();
			}
			for (int k=4;k<6;k++){
			liste_finale[k] = nbr_aleatoire_25_100();
			}	
		}

		return liste_finale;
	}

//_________________________________________________________________________________________________________________________________________________//

								//VERIFICATION SI LA VALEUR CIBLE PEUT ETRE ATTEINTE

	public static boolean verification(int[]liste,int c){
		//Si il reste un chiffre dire vrai ou faux
		if(liste.length == 1){
			return liste[0]==c;}
			
		//Si il reste plus d'un chiffre
		else{
			
			//Si le premier chiffre est la cible dire vrai
			if (liste[0]==c){return true;}
			
			//Si il reste plus d'un chiffre et que le premier n'est pas la cible
			for (int i=0;i<liste.length;i++){
				for (int j=i+1;j<liste.length;j++){
					//prendre les 2 premiers nombres de la liste
					int a = liste[i];
					int b = liste[j];
					
					//ra: resultat addition, rs: resultat soustraction, identique pour rm et rd
					//Faire opération,créer une liste avec les nouveaux éléments et repasser dans la boucle
					
					//Addition
					int ra = addition(a,b);
					int[] nvl_liste1 =liste_modifie(liste,ra,i,j);
					if (verification(nvl_liste1,c)) return true;
					
					//Soustraction
					int rs = soustraction(a,b);
					if (rs>=0){
						int[] nvl_liste2 =liste_modifie(liste,rs,i,j);
						if (verification(nvl_liste2,c)) return true;}
					
					//Multiplication
					int rm = multiplication(a,b);
					int[] nvl_liste3 =liste_modifie(liste,rm,i,j);
					if (verification(nvl_liste3,c)) return true;
					
					//Division
					if (b!=0){
						int rd = division(a,b);
						if (rd>=0){
							int[] nvl_liste4 =liste_modifie(liste,rd,i,j);
							if (verification(nvl_liste4,c)) return true;}}
				}
			}
		}
		//En cas de problème dire faux
		return false;
	}

//_________________________________________________________________________________________________________________________________________________//

								
//__________________________________________________________//// PARTIE CHIFFRE ////_______________________________________________________________//
			
//_________________________________________________________________________________________________________________________________________________//

								//DEMARRE LE JEU DES LETTRES
    
    
    public static void LETTRE() {
        ecranChoixNombreDeVoyelles();
    }
    
//_________________________________________________________________________________________________________________________________________________//

									// OUVRIR LES FENETRES DE JEU

    public static void ouvrirFenetresDeJeu(int nombreVoyelles) {
        ArrayList<String> lettres = genererLettres(nombreVoyelles);
        creerFenetreJeu("Joueur 1", lettres, true);
        creerFenetreJeu("Joueur 2", lettres, false);																							// Permer de différencier le joueur 1 du joueur 2 pour le score notamment avec EstJoueur1
    }

//_________________________________________________________________________________________________________________________________________________//

								// AFFICHAGE DE L'ECRAN POUR CHOISIR LE NOMBRE DE VOYELLES


    public static void ecranChoixNombreDeVoyelles() {
        JFrame frame = new JFrame("Choix du nombre de voyelles");																				// Création de la fenêtre pour demander le nombre de voyelles auc joueurs
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);																					// Permet de fermer la fenêtre
        frame.setExtendedState(JFrame.MAXIMIZED_BOTH);																							// Prend tout l'écran
        frame.setUndecorated(true);

        JPanel panel = new JPanel();																											// Panel principal
        panel.setBackground(new Color(102, 0, 153));													
        panel.setLayout(new BorderLayout());

        JLabel label = new JLabel("Choisissez le nombre de voyelles !", SwingConstants.CENTER);													// Label pour demander le nombre de voyelles à l'utilisateur
        label.setFont(new Font("Arial", Font.BOLD, 48));												
        label.setForeground(Color.WHITE);
        panel.add(label, BorderLayout.NORTH);
		
        JPanel centerPanel = new JPanel(new GridBagLayout());																					// Panel centré au milieu de l'écran pour y mettre le Field qui va accueillir la saisie de l'utilisateur (GridBagLyaout est une fonction comme BorderLayout mais qui permet ici de déouper la zone en plusieurs cellules et non pas en 5 zones
        centerPanel.setBackground(Color.GRAY);																									// On a découvert cette option après BorderLayout et elle permet de choisir avec plus de précision l'endroit où l'on mettre le bouton ou une zone de texte par exemple
        GridBagConstraints EMPLACEMENT = new GridBagConstraints();
        EMPLACEMENT.insets = new Insets(10, 10, 10, 10);																						// insets permet de définir la marge autour de la zone

        JTextField textField = new JTextField(10);																								// Création de la zone de saisie
        textField.setFont(new Font("Arial", Font.PLAIN, 24));
        textField.setHorizontalAlignment(JTextField.CENTER);
        EMPLACEMENT.gridy = 0;																													// Emplacement à la ligne 0
        centerPanel.add(textField, EMPLACEMENT);																								// Ajoute le Field au panel centré

        JButton button = new JButton("Valider");																								// Création du button pour valider la saisie 
        button.setFont(new Font("Arial", Font.BOLD, 24));												
        button.setBackground(Color.WHITE);
        button.setForeground(new Color(102, 0, 153));
        button.setFocusPainted(false);																											// Permet de supprimer la fonction de focus comme précedemment
        button.addActionListener(e -> {																											// Lorsque le button est sélectionné alors ...
            String input = textField.getText();
            int nombreVoyelles;
            try {																																// Try-Catch pour gérer une erreur de saisie, si le nombre est supérieur à 10 par exemple 
                nombreVoyelles = Integer.parseInt(input);																						// Récupère la valeur saisie (Encore une fois nous n'avons pas su faire avec la fonction Lire)
                if (nombreVoyelles < 0 || nombreVoyelles > 10) {
                    JOptionPane.showMessageDialog(frame, "Le nombre doit être entre 0 et 10.", "Erreur", JOptionPane.ERROR_MESSAGE);			// Permet d'afficher un message d'erreur
                    return;
                }
                frame.dispose();																												// Ferme la fenêtre
                ouvrirFenetresDeJeu(nombreVoyelles);																							// Débute le jeu en ouvrant les fenêtres de jeu
            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(frame, "Veuillez entrer un nombre valide.", "Erreur", JOptionPane.ERROR_MESSAGE);
            }
        });
        EMPLACEMENT.gridy = 1;																													// Positionne le button à la ligne 1, en dessous de la zone de saisie qui est à la ligne 0																						// 
        centerPanel.add(button, EMPLACEMENT);

        panel.add(centerPanel, BorderLayout.CENTER);
        frame.add(panel);
        frame.setVisible(true);																													// Rend la page visible																												
    }

//_________________________________________________________________________________________________________________________________________________//

								// CREATION DE L'INTERFACE DE JEU
								
								
								

    public static void creerFenetreJeu(String titre, ArrayList<String> lettres, boolean EstJoueur1) {
        
        
        // Mise en page semblable à ce qui a été fait auparavant, voir explication au dessus
        
        JFrame frame = new JFrame(titre);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(Toolkit.getDefaultToolkit().getScreenSize().width / 2, Toolkit.getDefaultToolkit().getScreenSize().height);
        frame.setUndecorated(true);

        JPanel panel = new JPanel();
        panel.setBackground(new Color(102, 0, 153));
        panel.setLayout(new BorderLayout());

        JLabel label = new JLabel("Les lettres sont : " + String.join(" ", lettres), SwingConstants.CENTER);
        label.setFont(new Font("Arial", Font.BOLD, 36));
        label.setForeground(Color.WHITE);
        panel.add(label, BorderLayout.NORTH);

        JPanel centerPanel = new JPanel(new GridBagLayout());
        centerPanel.setBackground(Color.GRAY);

        GridBagConstraints contraintes = new GridBagConstraints();
        contraintes.insets = new Insets(10, 10, 10, 10);

        
        JLabel timerLabel = new JLabel("Temps restant : " + TEMPS_MAX, SwingConstants.CENTER);													
        timerLabel.setFont(new Font("Arial", Font.BOLD, 24));
        timerLabel.setForeground(Color.WHITE);
        contraintes.gridy = -1;																												    // Au-dessus du champ de texte
        centerPanel.add(timerLabel, contraintes);

        JTextField textField = new JTextField(20);
        textField.setFont(new Font("Arial", Font.PLAIN, 24));
        textField.setHorizontalAlignment(JTextField.CENTER);
        contraintes.gridy = 0;
        centerPanel.add(textField, contraintes);

        JButton button = new JButton("Valider");
        button.setFont(new Font("Arial", Font.BOLD, 24));
        button.setBackground(Color.WHITE);
        button.setForeground(new Color(102, 0, 153));
        button.setFocusPainted(false);
        button.addActionListener(e -> {
            String mot = textField.getText().toUpperCase();
            if (validerMot(mot, lettres)) {
                int score = mot.length();
                if (EstJoueur1) {																												// Reprend l'initialisation dans OUVRIR LES FENETRES DE JEU
                    scoreJoueur1 = score;
                    joueur1Valide = true;
                } else {
                    scoreJoueur2 = score;
                    joueur2Valide = true;
                }
                JOptionPane.showMessageDialog(frame, "Mot valide : " + mot + "\nScore : " + score, "Validation", JOptionPane.INFORMATION_MESSAGE);
                textField.setEnabled(false);
                button.setEnabled(false);
                verifierFinJeu();
            } else {
                JOptionPane.showMessageDialog(frame, "Mot invalide : " + mot, "Erreur", JOptionPane.ERROR_MESSAGE);
            }
        });
        contraintes.gridy = 1;
        centerPanel.add(button, contraintes);

        panel.add(centerPanel, BorderLayout.CENTER);
        frame.add(panel);

      
        Dimension screenSize = Toolkit.getDefaultToolkit().getScreenSize();																		//Permet de récupérer les dimensions de l'écran pour postionner les fenêtres
       
       
        if ("Joueur 1".equals(titre)) {																										
            frame.setLocation(0, 0);

            // Timer du joueur 1
            timerJoueur1 = new javax.swing.Timer(1000, e -> {
                if (tempsRestantJoueur1 > 0 && !joueur1Valide) {
                    tempsRestantJoueur1--;																										// Pareil que tempsRestantJoueur1 = tempsRestantJoueur1 - 1 
                    timerLabel.setText("Temps restant : " + tempsRestantJoueur1);
                } else {
                    if (tempsRestantJoueur1 == 0) {
                        scoreJoueur1 = 0; 																										// Si le temps est écoulé sans réponse, score = 0
                        joueur1Valide= true;
                        verifierFinJeu();
                    }
                    timerJoueur1.stop(); 																										// Arrêter le timer
                }
            });
            timerJoueur1.start();

        } else {
            frame.setLocation(screenSize.width / 2, 0);

            // Timer du joueur 2
            timerJoueur2 = new javax.swing.Timer(1000, e -> {
                if (tempsRestantJoueur2 > 0 && !joueur2Valide) {
                    tempsRestantJoueur2--;
                    timerLabel.setText("Temps restant : " + tempsRestantJoueur2);
                } else {
                    if (tempsRestantJoueur2 == 0) {
                        scoreJoueur2 = 0; 																										// Si le temps est écoulé sans réponse, score = 0
                        joueur2Valide=true;
                        verifierFinJeu();
                    }
                    timerJoueur2.stop(); 																										// Arrêter le timer
                }
            });
            timerJoueur2.start();
        }

        frame.setVisible(true);																													// Rend la fenêtre visible
    }

//_________________________________________________________________________________________________________________________________________________//

								// MISE EN PLACE DES SCORES 

    public static void verifierFinJeu() {
        if (joueur1Valide && joueur2Valide) {
            if (scoreJoueur1 < scoreJoueur2) {
                scoreTotal2 = scoreTotal2 + 1;
            } else if (scoreJoueur1 > scoreJoueur2) {
                scoreTotal1 = scoreTotal1 + 1;
            } else {
                scoreTotal1 = scoreTotal1;
                scoreTotal2 = scoreTotal2;
            }
            joueur1Valide = false;
            joueur2Valide = false;
            resetTimers();
            JOptionPane.showMessageDialog(null, "Fin de la partie !\nScore Joueur 1 : " + scoreTotal1 + "\nScore Joueur 2 : " + scoreTotal2, "Résultats", JOptionPane.INFORMATION_MESSAGE);
            demarrerJeu();
            
        }
    }

//_________________________________________________________________________________________________________________________________________________//

								// RESET DU TIMER

    public static void resetTimers() {
        tempsRestantJoueur1 = TEMPS_MAX;
        tempsRestantJoueur2 = TEMPS_MAX;
        if (timerJoueur1 != null) timerJoueur1.stop();
        if (timerJoueur2 != null) timerJoueur2.stop();
    }
    
//_________________________________________________________________________________________________________________________________________________//

								// GENERATION ALEATOIRE DES LETTRES

    public static ArrayList<String> genererLettres(int nombreVoyelles) {
        String[] voyelles = {"A", "E", "I", "O", "U", "Y"};
        String[] consonnes = {"B", "C", "D", "F", "G", "H", "J", "K", "L", "M", "N", "P", "Q", "R", "S", "T", "V", "W", "X", "Z"};
        ArrayList<String> lettres = new ArrayList<>();

        for (int i = 0; i < nombreVoyelles; i++) {
            lettres.add(voyelles[(int) (Math.random() * voyelles.length)]);
        }
        for (int i = 0; i < 10 - nombreVoyelles; i++) {
            lettres.add(consonnes[(int) (Math.random() * consonnes.length)]);
        }

        Collections.shuffle(lettres);
        return lettres;
    }
    
    
//_________________________________________________________________________________________________________________________________________________//

								// VERIFICATION DE LA VALIDITE DU MOT

    public static boolean validerMot(String mot, ArrayList<String> lettres) {
        // Charger le dictionnaire
        java.util.List<String> dictionnaire;
        try {
            dictionnaire = Files.readAllLines(Paths.get("Dico.txt"));
        } catch (IOException e) {
            JOptionPane.showMessageDialog(null, "Erreur : Impossible de charger le dictionnaire.", "Erreur", JOptionPane.ERROR_MESSAGE);
            return false;
        }

        // Vérifier que le mot peut être formé
        ArrayList<String> copieLettres = new ArrayList<>(lettres);
        for (char c : mot.toCharArray()) {
            String lettre = String.valueOf(c);
            if (!copieLettres.remove(lettre)) {
                return false;
            }
        }

        // Vérifier si le mot existe dans le dictionnaire
        return dictionnaire.contains(mot);
    }
}

