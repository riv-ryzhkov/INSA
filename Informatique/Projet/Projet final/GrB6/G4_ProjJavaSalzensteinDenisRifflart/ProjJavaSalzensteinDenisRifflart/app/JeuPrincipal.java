package app;

import java.awt.FlowLayout;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import javax.swing.*;
import java.awt.*;
import java.io.*;

public class JeuPrincipal {
	
	public static Joueur j1 = new Joueur();
	public static Joueur j2 = new Joueur();
	
	private static JFrame window_j1;
	private static JFrame window_j2;
	private static JLabel label_num_manche_j1;
    private static JLabel label_num_manche_j2;
    private static JLabel label_score_courant_j1;
    private static JLabel label_score_courant_j2;
    private static JLabel label_nb_a_trouve_j1;
    private static JLabel label_nb_a_trouve_j2;
    private static JLabel label_les6_chiffres_j1;
    private static JLabel label_les6_chiffres_j2;
    private static JTextField textField_chiffres_j1;
    private static JTextField textField_chiffres_j2;
    private static JLabel label_les10_lettres_j1;
    private static JLabel label_les10_lettres_j2;
    private static JTextField textField_lettres_j1;
    private static JTextField textField_lettres_j2;
    private static int currentRound = 0; // Pour suivre la manche actuelle
    private static int timeRemaining = 40; // Temps de 40 secondes pour le timer
    
    
    public static void main(String[] args) {
    	// Définir une nouvelle police par défaut pour toutes les interfaces
        UIManager.put("Label.font", new Font("Arial", Font.PLAIN, 20));
        UIManager.put("Button.font", new Font("Arial", Font.PLAIN, 20));
        UIManager.put("TextField.font", new Font("Arial", Font.PLAIN, 20));
        UIManager.put("Panel.font", new Font("Arial", Font.PLAIN, 20));
        
    	accueil();
    }
    
    
    public static void accueil() {
		// Création de la première fenêtre
        JFrame accueil = new JFrame("Accueil");
        JLabel label_welcome = new JLabel("Bienvenue sur des chiffres et des lettres !");
        
        
        // Demande du prénom
        JPanel buttonPanel = new JPanel();
        JLabel label_prenom1 = new JLabel("Prenom 1 :");
        JLabel label_prenom2 = new JLabel("Prenom 2 :");
        JTextField textField_prenom1 = new JTextField(30);
        JTextField textField_prenom2 = new JTextField(30);
        JButton button_ok_prenom = new JButton("OK");
        buttonPanel.setLayout(new BoxLayout(buttonPanel, BoxLayout.Y_AXIS));
        buttonPanel.add(label_prenom1);
        buttonPanel.add(textField_prenom1);
        buttonPanel.add(Box.createVerticalStrut(10));
        buttonPanel.add(label_prenom2);
        buttonPanel.add(textField_prenom2);
        buttonPanel.add(Box.createVerticalStrut(10));
        buttonPanel.add(button_ok_prenom);

        // Configuration de la fenêtre d'accueil
        accueil.setLayout(new FlowLayout());
        accueil.add(buttonPanel);
        accueil.setSize(800, 400);
        accueil.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        accueil.setVisible(true);
        

        // Ok => on initialise les joueurs ET on on lance le jeu
        button_ok_prenom.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
            	j1.nom = textField_prenom1.getText();
            	j2.nom = textField_prenom2.getText();
            	
            	try {
					j1.getBestScore();
	            	j2.getBestScore();
				} catch (IOException e1) {
					e1.printStackTrace();
				}

            	System.out.println("BS 1 : " + j1.best_score);
            	System.out.println("BS 2 : " + j2.best_score);
            	
            	departJeu();
                accueil.dispose();
            }
        });
	}
    
    
    private static void departJeu() {
    	// Créer la fenêtre une fois
        window_j1 = new JFrame("Joueur 1");
        window_j1.setLayout(new FlowLayout());
        window_j1.setSize(600, 200);
        window_j1.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        window_j1.setVisible(true);
        
        window_j2 = new JFrame("Joueur 2");
        window_j2.setLayout(new FlowLayout());
        window_j2.setSize(600, 200);
        window_j2.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        window_j2.setVisible(true);

        jouerManche();
    }
    
    private static void jouerManche() {
    	// Vérifier si on a atteint le nombre de manches
        if (currentRound >= 10) {
           
            JOptionPane.showMessageDialog(window_j1, "Fin du jeu !");
            window_j1.dispose();
            window_j2.dispose();
             
            afficheResultat();
            
            return;
        }
        
        // Mettre à jour les labels pour la nouvelle manche
        if (label_nb_a_trouve_j1 != null && label_nb_a_trouve_j2 != null) {
        	window_j1.remove(label_num_manche_j1);
        	window_j1.remove(label_score_courant_j1);
        	window_j1.remove(label_nb_a_trouve_j1);
            window_j1.remove(label_les6_chiffres_j1);
            window_j1.remove(textField_chiffres_j1);
            
            window_j2.remove(label_num_manche_j2);
            window_j2.remove(label_score_courant_j2);
            window_j2.remove(label_nb_a_trouve_j2);
            window_j2.remove(label_les6_chiffres_j2);
            window_j2.remove(textField_chiffres_j2);
        }
        
        if (label_les10_lettres_j1 != null && label_les10_lettres_j2 != null) {
            window_j1.remove(label_les10_lettres_j1);
            window_j1.remove(textField_lettres_j1);
            
            window_j2.remove(label_les10_lettres_j2);
            window_j2.remove(textField_lettres_j2);
        }
        
        
        label_num_manche_j1 = new JLabel("Manche n°" + (currentRound + 2)/2 + " : ");
        label_num_manche_j2 = new JLabel("Manche n°" + (currentRound + 2)/2 + " : ");
        
        window_j1.add(label_num_manche_j1);
        window_j2.add(label_num_manche_j2);
        
        label_score_courant_j1 = new JLabel("Score courant : " + j1.score_courant + ". ");
        label_score_courant_j2 = new JLabel("Score courant : " + j2.score_courant + ". ");
        
        window_j1.add(label_score_courant_j1);
        window_j2.add(label_score_courant_j2);
        
   	 	// Chiffres pour la manche actuelle
        Chiffres chiffres = new Chiffres();
       
   		// Lettres pour la manche actuelle
        Lettres lettres = new Lettres();
        
        if (currentRound % 2 == 0) { // MODE CHIFFRES
        	
        	timeRemaining = 40; //temps timer mode chiffres
        	
            label_nb_a_trouve_j1 = new JLabel("Il faut que tu trouves : " + chiffres.nb_a_trouve +  ".");
            label_nb_a_trouve_j2 = new JLabel("Il faut que tu trouves : " + chiffres.nb_a_trouve +  ".");
            StringBuilder sb_1 = new StringBuilder("Les 6 chiffres : ");
            for (int chiffre : chiffres.tab_flashcard) {
                sb_1.append(chiffre).append(" ");
            }
            label_les6_chiffres_j1 = new JLabel(sb_1.toString());
            label_les6_chiffres_j2 = new JLabel(sb_1.toString());

            textField_chiffres_j1 = new JTextField(30);
            textField_chiffres_j2 = new JTextField(30);
            
            window_j1.add(label_nb_a_trouve_j1);
            window_j1.add(label_les6_chiffres_j1);
            window_j1.add(textField_chiffres_j1);
            window_j1.revalidate(); 
            window_j1.repaint(); 
            
            window_j2.add(label_nb_a_trouve_j2);
            window_j2.add(label_les6_chiffres_j2);
            window_j2.add(textField_chiffres_j2);
            window_j2.revalidate(); 	
            window_j2.repaint(); 
        	
        } else {					 // MODE LETTRES
        	
        	timeRemaining = 30; //temps timer mode lettres
        	
            StringBuilder sb_2 = new StringBuilder("Les 10 lettres : ");
            for (char lettre : lettres.tab_flashcard) {
                sb_2.append(lettre).append(" ");
            }
            label_les10_lettres_j1 = new JLabel(sb_2.toString());
            label_les10_lettres_j2 = new JLabel(sb_2.toString());

            textField_lettres_j1 = new JTextField(30);
            textField_lettres_j2 = new JTextField(30);

            window_j1.add(label_les10_lettres_j1);
            window_j1.add(textField_lettres_j1);
            window_j1.revalidate(); 
            window_j1.repaint(); 
            
            window_j2.add(label_les10_lettres_j2);
            window_j2.add(textField_lettres_j2);
            window_j2.revalidate(); 
            window_j2.repaint(); 
        	
        }
        
        // Ajouter un JLabel pour afficher le temps restant(quelque soit le mode selectionné)
        JLabel labelTimer_j1 = new JLabel("Temps restant : " + timeRemaining + " secondes");
        JLabel labelTimer_j2 = new JLabel("Temps restant : " + timeRemaining + " secondes");
        window_j1.add(labelTimer_j1);  
        window_j1.revalidate();
        window_j1.repaint();
        
        window_j2.add(labelTimer_j2);  
        window_j2.revalidate();
        window_j2.repaint();
        

        	// Lancer le timer de 30 secondes
        	Timer timer = new Timer(1000, new ActionListener() {
            int remainingTime = timeRemaining;

            public void actionPerformed(ActionEvent e) {
                remainingTime--;
                labelTimer_j1.setText("Temps restant : " + remainingTime + " secondes");  
                labelTimer_j2.setText("Temps restant : " + remainingTime + " secondes");  
                window_j1.revalidate();  
                window_j1.repaint();
                
                window_j2.revalidate();  
                window_j2.repaint();
                
                if (remainingTime <= 0) {
                    ((Timer) e.getSource()).stop(); // Arrêter le timer
                   
                        
                    window_j1.remove(labelTimer_j1);
                    window_j2.remove(labelTimer_j2);
                    
                    
                    // Fin du timer => mise à jour des résultats
                    if (currentRound % 2 == 0) { // mode chiffres
                    	
                    	int score_j1 = 0;
                    	int score_j2 = 0;
                    	
                    	boolean legal_j1 = chiffres.verifierLegalite(textField_chiffres_j1.getText());
                    	boolean legal_j2 = chiffres.verifierLegalite(textField_chiffres_j2.getText());

                    	int valeur_j1 = textField_chiffres_j1.getText().isEmpty() ? Integer.MAX_VALUE : Chiffres.expressionStrToInt(textField_chiffres_j1.getText());
                    	int valeur_j2 = textField_chiffres_j2.getText().isEmpty() ? Integer.MAX_VALUE : Chiffres.expressionStrToInt(textField_chiffres_j2.getText());

                    	int cible = chiffres.nb_a_trouve;
                    	int ecart_j1 = Math.abs(valeur_j1 - cible);
                    	int ecart_j2 = Math.abs(valeur_j2 - cible);
                    	
                    	if (legal_j1 && legal_j2) {
                    	    // Les deux coups sont légaux
                    	    if (valeur_j1 == cible && valeur_j2 == cible) {
                    	        // Si les deux joueurs trouvent le nombre exact
                    	        score_j1 += 10;
                    	        score_j2 += 10;
                    	    } else if (valeur_j1 == cible) {
                    	        // Si seul le joueur 1 trouve le nombre exact
                    	        score_j1 += 10;
                    	    } else if (valeur_j2 == cible) {
                    	        // Si seul le joueur 2 trouve le nombre exact
                    	        score_j2 += 10;
                    	    } else if (ecart_j1 < 100 && ecart_j2 < 100) {
                    	        // Si les deux joueurs sont proches du nombre cible
                    	        if (ecart_j1 < ecart_j2) {
                    	            score_j1 += 7;
                    	        } else if (ecart_j2 < ecart_j1) {
                    	            score_j2 += 7;
                    	        } else {
                    	        	score_j1 += 7;
                    	        	score_j2 += 7;
                    	        }
                    	    } else if (ecart_j1 < 100) {
                    	        // Si seul le joueur 1 est proche
                    	        score_j1 += 7;
                    	    } else if (ecart_j2 < 100) {
                    	        // Si seul le joueur 2 est proche
                    	        score_j2 += 7;
                    	    }
                    	} else if (legal_j1) {
                    	    // Seul le joueur 1 a un coup légal
                    	    if (valeur_j1 == cible) {
                    	        // Si le joueur 1 trouve le nombre exact
                    	        score_j1 += 10;
                    	    } else if (ecart_j1 < 100) {
                    	        // Si le joueur 1 est proche du nombre cible
                    	        score_j1 += 7;
                    	    }
                    	} else if (legal_j2) {
                    	    // Seul le joueur 2 a un coup légal
                    	    if (valeur_j2 == cible) {
                    	        // Si le joueur 2 trouve le nombre exact
                    	        score_j2 += 10;
                    	    } else if (ecart_j2 < 100) {
                    	        // Si le joueur 2 est proche du nombre cible
                    	        score_j2 += 7;
                    	    }
                    	}



                    	// Mise à jour des scores des joueurs
                    	j1.score_courant += score_j1;
                    	j2.score_courant += score_j2;
                    	
                    	if (valeur_j1 != Integer.MAX_VALUE && valeur_j2 != Integer.MAX_VALUE) {
                    		JOptionPane.showMessageDialog(null, j1.nom + " a trouvé : " + valeur_j1 + ".\n" + j2.nom + " a trouvé : " + valeur_j2 + ".\n" + "Le nombre le plus proche est : " + chiffres.nb_le_plus_proche + ".\n" + "L'expression est : " + chiffres.expression_la_plus_proche + ".\n \n" + "Lancer le jeu suivant ?", "Next", JOptionPane.INFORMATION_MESSAGE);
                    	} else if (valeur_j1 == Integer.MAX_VALUE && valeur_j2 != Integer.MAX_VALUE) {
                    		JOptionPane.showMessageDialog(null, j1.nom + " n'a rien entré.\n" + j2.nom + " a trouvé : " + valeur_j2 + ".\n" + "Le nombre le plus proche est : " + chiffres.nb_le_plus_proche + ".\n" + "L'expression est : " + chiffres.expression_la_plus_proche + ".\n \n" + "Lancer le jeu suivant ?", "Next", JOptionPane.INFORMATION_MESSAGE);
                    	} else if (valeur_j1 != Integer.MAX_VALUE && valeur_j2 == Integer.MAX_VALUE) {
                    		JOptionPane.showMessageDialog(null, j1.nom + " a trouvé : " + valeur_j1 + ".\n" + j2.nom + " n'a rien entré.\n" + "Le nombre le plus proche est : " + chiffres.nb_le_plus_proche + ".\n" + "L'expression est : " + chiffres.expression_la_plus_proche + ".\n \n" + "Lancer le jeu suivant ?", "Next", JOptionPane.INFORMATION_MESSAGE);
                    	} else {
                    		JOptionPane.showMessageDialog(null, j1.nom + " n'a rien entré.\n" + j2.nom + " n'a rien entré.\n" + "Le nombre le plus proche est : " + chiffres.nb_le_plus_proche + ".\n" + "L'expression est : " + chiffres.expression_la_plus_proche + ".\n \n" + "Lancer le jeu suivant ?", "Next", JOptionPane.INFORMATION_MESSAGE);
                    	}
                    	
                    	
                    	
                    } else {
                    	int score_j1 = 0;
                    	int score_j2 = 0;
                    	
                    	String mot_trouve_j1 = textField_lettres_j1.getText();
                    	String mot_trouve_j2 = textField_lettres_j2.getText();
                    	
                    	try {
							if (Lettres.estUnMot(mot_trouve_j1) == true && lettres.tousCaracteresDansFlashcards(mot_trouve_j1) == true) {
								score_j1 = mot_trouve_j1.length(); // longeur de la chaîne
							}
							if (Lettres.estUnMot(mot_trouve_j2) == true && lettres.tousCaracteresDansFlashcards(mot_trouve_j2) == true) {
								score_j2 = mot_trouve_j2.length(); // longeur de la chaîne
							}
							
							if (score_j1 > score_j2) {
								j1.score_courant += score_j1;
							} else if (score_j2 > score_j1) {
								j2.score_courant += score_j2;
							} else {
								j1.score_courant += score_j1;
								j2.score_courant += score_j2;
							}
						} catch (NumberFormatException e1) {
							e1.printStackTrace();
						} catch (IOException e1) {
							e1.printStackTrace();
						}
                    	
                    	JOptionPane.showMessageDialog(null, j1.nom + " a trouvé : " + mot_trouve_j1 + ".\n" + j2.nom + " a trouvé : " + mot_trouve_j2 + ".\n" + "Le mot le plus long était : " + lettres.mot_le_plus_long + ".\n \n" + "Lancer le jeu suivant ?", "Next", JOptionPane.INFORMATION_MESSAGE);
                    }
                    
                    System.out.println("Score courant J1: " + j1.score_courant + ". Score courant J2: " + j2.score_courant + ".");
                    
                    currentRound++; // Passer à la manche suivante
                   
                    jouerManche();
                }
            }
        });
        timer.start(); // Démarrer le timer
    }

    private static void afficheResultat() {
        JFrame endGame = new JFrame("Fin du jeu");
        
        String winner;
        if (j1.score_courant > j2.score_courant) {
        	winner = j1.nom;
        } else if (j2.score_courant > j1.score_courant) {
        	winner = j2.nom;
        } else {
        	winner = "ÉGALITÉ !!!";
        }
        
        JLabel label_winner = new JLabel("Le gagnant est : " + winner);
        
        JLabel label_score_j1;
        
        if (j1.score_courant > j1.best_score) {
        	label_score_j1 = new JLabel("Score de " + j1.nom + " : " + j1.score_courant + ". Ancien record : " + j1.best_score + ". Nouveau record : " + j1.score_courant);
        	try {
				j1.saveNewBestScore();
			} catch (IOException e) {
				e.printStackTrace();
			}
        } else {
        	label_score_j1 = new JLabel("Score de " + j1.nom + " : " + j1.score_courant + ". Ancien record : " + j1.best_score);
        }
        
        JLabel label_score_j2;
        
        if (j2.score_courant > j2.best_score) {
        	label_score_j2 = new JLabel("Score de " + j2.nom + " : " + j2.score_courant + ". Ancien record : " + j2.best_score + ". Nouveau record : " + j2.score_courant);
        	try {
				j2.saveNewBestScore();
			} catch (IOException e) {
				e.printStackTrace();
			}
        } else {
        	label_score_j2 = new JLabel("Score de " + j2.nom + " : " + j2.score_courant + ". Ancien record : " + j2.best_score);
        }
        
        
        JPanel buttonPanel = new JPanel();
        JButton button_quitter = new JButton("Quitter");
        buttonPanel.setLayout(new BoxLayout(buttonPanel, BoxLayout.Y_AXIS));
        buttonPanel.add(label_winner);
        buttonPanel.add(Box.createVerticalStrut(10));
        buttonPanel.add(label_score_j1);
        buttonPanel.add(Box.createVerticalStrut(10));
        buttonPanel.add(label_score_j2);
        buttonPanel.add(Box.createVerticalStrut(10));
        buttonPanel.add(button_quitter);

        // Configuration de la fenêtre de fin
        endGame.setLayout(new FlowLayout());
        endGame.add(buttonPanel);
        endGame.setSize(800, 400);
        endGame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        endGame.setVisible(true);
        

        // Quitter => on ferme le jeu
        button_quitter.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {//meme actionperformed du haut c est obligé 
            	endGame.dispose();
            }
        });
    }	
}
