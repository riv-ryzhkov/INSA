/*		Bataille navale
-Maël Maillet
-Gentrit Migellica
-Alexandre Mouret
-*/


public class Main {

    public static int getrow () { // Récupère la coordonée pour la ligne
		System.out.print("Sur quelle ligne (entre 1 et 10) : ");
		int row = Lire.i() - 1;
		System.out.println();
		while (row < 0 || row > 9 ) {
			System.out.print("La valeur entré n'est pas bonne, réessayer : ");
			row = Lire.i() - 1;
			System.out.println();
		}
		return row;
	}
	
	public static int getcol () { // Récupère la coordonée pour la colonne
		System.out.print("Sur quelle colonne (entre A et J)(Majuscule!) : ");
		int col = (int)(Lire.c()) - 65;
		System.out.println();
		while (col < 0 || col > 9 ) {
			System.out.print("La valeur entré n'est pas bonne, réessayer : ");
			col = (int)(Lire.c()) - 65;
			System.out.println();
		}
		return col;
	}

// ordinateur
    public static int getrowA () { // Récupère la coordonée pour la ligne aléatoirement		
		int row = (int)(Math.random() * 10);
		System.out.println();
		while (row < 0 || row > 9 ) {			
			row =(int)(Math.random() * 10);		
		}
		return row;
	}
	
	public static int getcolA () { // Récupère la coordonée pour la colonne aléatoirement		
		int col = (int)(Math.random() * 10);	
		System.out.println();
		while (col < 0 || col > 9 ) {			
			col = (int)(Math.random() * 10);			
		}
		return col;
	}











    public static void main (String[] args) {
		BN1 d1 = new BN1();
        BN1 a1 = new BN1();
        BN1 p1 = new BN1();
        BN1 d2 = new BN1();
        BN1 a2 = new BN1();
        BN1 p2 = new BN1();
        String line = "--------------------------------------------------------------------------------------------------------";
        String saut = "\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n";
        String name1, name2;
        int jouer = 1;
        int turn = 0;
        int fini, tfini, boat, id, x1, x2, y1, y2, prb, attack;

        // Choix du mode de jeu
        int robot;
        System.out.print("Jouer contre un ordinateur (1) ou contre un joueur (2) ? (entrez le numéro de l'option) ");
        robot = Lire.i();
        while (robot!=1 && robot!=2) {
            System.out.println("La valeur entrée n'est pas une option proposée, veuillez réessayer");
            System.out.print("Jouer contre un ordinateur (1) ou contre un joueur (2) ? (entrez le numéro de l'option) ");
            robot = Lire.i();
        }
        System.out.println("Vous avez choisi l'option "+robot);


   // Jeu joueur contre ordinateur
   if (robot==1) {
            //Choix des noms
            System.out.println(line);
            System.out.print("Nom du joueur : ");
            name1 = Lire.S();
             // Déroulement du jeu
            while (jouer == 1) {
                fini = 0;
                d1.flood();
                a1.flood();
                d2.flood();
                a2.flood();
                System.out.println("Lancement du jeu de "+name1+" contre l'ordinateur ");
                System.out.println(line);
                // Placement des bateaux
                System.out.print("C'est à votre tour (Appuyez sur entrée pour lancer le tour)");
                Lire.S();
                System.out.println(line);
                System.out.println("Il faut placer vos bateaux , ils ne peuvent pas se toucher !");                        
                System.out.println(line);
                for (boat=4;boat>0;boat--) {
                    for (id=1;id<6-boat;id++) {
                        System.out.println("Il faut placer le bateau de taille "+boat+" numéro "+id);
                        d1.show();
                        if (boat == 1) {
                            System.out.println("Donnez les coordonées du bateau :");
                            x1 = getcol();
                            y1 = getrow();
                            prb = d1.checkplace(x1, y1, x1, y1, 10+id);
                            while (prb != 0) {
                                System.out.println("Il y a déjà un bateau dans les environs veuillez réessayer :");
                                System.out.println("Donnez les coordonées du bateau :");
                                x1 = getcol();
                                y1 = getrow();
                                prb = d1.checkplace(x1, y1, x1, y1, 10+id);
                            }
                            d1.placeline(x1, y1, x1, y1, 10+id);
                        } else {
                            System.out.println("Donnez les coordonées d'une extrémité :");
                            x1 = getcol();
                            y1 = getrow();
                            System.out.println("Donnez les coordonées de l'autre extrémité :");
                            x2 = getcol();
                            y2 = getrow();
                            prb = d1.checkplace(x1, y1, x2, y2, boat*10+id);
                            while (prb != 0) {
                                if (prb == 1) {
                                    System.out.println("Les extrémités ne sont pas alignées veuillez réessayer :");
                                } else if (prb == 3) {
                                    System.out.println("Le bateau ne ferait pas la bonne taille veuillez réessayer :");
                                } else if (prb == 4) {
                                    System.out.println("Il y a déjà un bateau dans les environs veuillez réessayer :");
                                }
                                System.out.println("Donnez les coordonées d'une extrémité :");
                                x1 = getcol();
                                y1 = getrow();
                                System.out.println("Donnez les coordonées de l'autre extrémité :");
                                x2 = getcol();
                                y2 = getrow();
                                prb = d1.checkplace(x1, y1, x2, y2, boat*10+id);
                            }
                            d1.placeline(x1, y1, x2, y2, boat*10+id);
                        }
                        System.out.println(line);
                    }
                }
                
                //placement aleatoire des bateaux
                 System.out.println(saut);
                System.out.println(line);
                System.out.print("C'est au tour de l'ordinateur (Appuyez sur entrée pour lancer le tour)");
                Lire.S();                            
                System.out.println(line);
                for (boat=4;boat>0;boat--) {
                    for (id=1;id<6-boat;id++) {                        
                        d2.show();
                        if (boat == 1) {
                            x1 = getcolA();
                            y1 = getrowA();
                            prb = d2.checkplace(x1, y1, x1, y1, 10+id);
                            while (prb != 0) {                                
                                x1 = getcolA();
                                y1 = getrowA();
                                prb = d2.checkplace(x1, y1, x1, y1, 10+id);
                            }
                            d2.placeline(x1, y1, x1, y1, 10+id);
                        } else {                            
                            x1 = getcolA();
                            y1 = getrowA();                          
                            x2 = getcolA();
                            y2 = getrowA();
                            prb = d2.checkplace(x1, y1, x2, y2, boat*10+id);
                            while (prb != 0) {                               
                                x1 = getcolA();
                                y1 = getrowA();                               
                                x2 = getcolA();
                                y2 = getrowA();
                                prb = d2.checkplace(x1, y1, x2, y2, boat*10+id);
                            }
                            d2.placeline(x1, y1, x2, y2, boat*10+id);
                        }
                        System.out.println(line);
                    }
                }           


          // Jeu tour à tour 
                while (fini == 0) {
                    tfini = 0;
                    // Attaque
                    if (turn == 0) { // Le Joueur attaque
                        System.out.println(saut);
                        System.out.println(line);
                        System.out.print("C'est à votre tour (Appuyez sur entrée pour lancer le tour)");
                        Lire.S();
                        System.out.println(line);
                        System.out.println("Voici vos bateaux restants :");
                        d1.show();
                        System.out.println(line);
                        while (tfini == 0) {
                            System.out.println("C'est à vous d'attaquer :");
                            a1.show();
                            System.out.println("Où voulez-vous tirez ?");
                            x1 = getcol();
                            y1 = getrow();
                            while (a1.read(x1,y1) != 0) {
                                System.out.println("Vous avez déjà tirez ici veuillez réessayer :");
                                x1 = getcol();
                                y1 = getrow();
                            }
                            attack = d2.attack(x1,y1);
                            a1.write(x1,y1,d2.read(x1,y1));
                            p1.write(x1,y1,p1.read(x1,y1)+1);
                            System.out.println(line);
                            if (attack == 0) {
                                System.out.println("Tire à l'eau");
                                tfini = 1;
                            } else if (attack == 1) {
                                System.out.println("Touché");
                            } else {
                                System.out.println("Touché coulé");                                                                
                            }
                            if (d2.estTermine()) {
                                tfini = 1;
                                a1.show();
                                
                            }
                            System.out.println(line);
                        }
                    } else { // l'ordinateur attaque 
                        System.out.println(saut);
                        System.out.println(line);
                        System.out.print("C'est au tour de l'ordinateur (Appuyez sur entrée pour lancer le tour)");
                        Lire.S();
                        System.out.println(line);
                        while (tfini == 0) {
                            a2.show();
                            x1 = getcolA();
                            y1 = getrowA();
                            while (a2.read(x1,y1) != 0) {
                                x1 = getcolA();
                                y1 = getrowA();
                            }
                            attack = d1.attack(x1,y1);
                            a2.write(x1,y1,d1.read(x1,y1));
                            p2.write(x1,y1,p2.read(x1,y1)+1);
                            System.out.println(line);
                            if (attack == 0) {
                                System.out.println("Tire à l'eau");
                                tfini = 1;
                            } else if (attack == 1) {
                                System.out.println("Touché");
                            } else {
                                System.out.println("Touché coulé");                                                                                                
                            }
                            if (d1.estTermine()) {
                                tfini = 1;
                                a2.show();
                                
                            }
                             System.out.println(line);
                        }
                    }
                    turn = (turn+1)%2;
                        // Test de fin de partie
                        if (d1.estTermine()) {
                        fini = 1;
                        System.out.println("vous n'a plus de bateau, l'ordinateur a donc gagné !");
                        System.out.println(line);
                    } else if (d2.estTermine()) {
                        fini = 1;
                        System.out.println("L'ordinateur n'a plus de bateau, vous avez donc gagné !");
                        System.out.println(line);
                    }
                }
                // Option pour rejouer
                System.out.print("Voulez-vous rejouer ? (Oui 1 ; Non 0) ");
                jouer = Lire.i();
                while (jouer != 0 && jouer != 1) {
                    System.out.print("Ce n'est pas une option veuillez réessayer : ");
                    jouer = Lire.i();
                }
                System.out.println(line);
                System.out.println(saut);
            }
            
}













        // Jeu joueur contre joueur
        if (robot==2) {
            //Choix des noms
            System.out.println(line);
            System.out.print("Nom du joueur 1 : ");
            name1 = Lire.S();
            System.out.println(line);
            System.out.print("Nom du joueur 2 : ");
            name2 = Lire.S();
            while (name1.equals(name2)) {
                System.out.print("Ce nom est déjà pris veuillez en choisir un autre : ");
                name2 = Lire.S();
            }
            System.out.println(line);
        
            // Déroulement du jeu
            while (jouer == 1) {
                fini = 0;
                d1.flood();
                a1.flood();
                d2.flood();
                a2.flood();
                System.out.println("Lancement du jeu de "+name1+" contre "+name2);
                System.out.println(line);
                // Placement des bateaux
                System.out.print("C'est au tour de "+name1+" (Appuyez sur entrée pour lancer le tour)");
                Lire.S();
                System.out.println(line);
                System.out.println("Il faut placer vos bateaux , ils ne peuvent pas se toucher !");
                System.out.println(line);
                System.out.println("Voici la tendance des tirs de "+name2);
                p2.proba();
                System.out.println(line);
                for (boat=4;boat>0;boat--) {
                    for (id=1;id<6-boat;id++) {
                        System.out.println("Il faut placer le bateau de taille "+boat+" numéro "+id);
                        d1.show();
                        if (boat == 1) {
                            System.out.println("Donnez les coordonées du bateau :");
                            x1 = getcol();
                            y1 = getrow();
                            prb = d1.checkplace(x1, y1, x1, y1, 10+id);
                            while (prb != 0) {
                                System.out.println("Il y a déjà un bateau dans les environs veuillez réessayer :");
                                System.out.println("Donnez les coordonées du bateau :");
                                x1 = getcol();
                                y1 = getrow();
                                prb = d1.checkplace(x1, y1, x1, y1, 10+id);
                            }
                            d1.placeline(x1, y1, x1, y1, 10+id);
                        } else {
                            System.out.println("Donnez les coordonées d'une extrémité :");
                            x1 = getcol();
                            y1 = getrow();
                            System.out.println("Donnez les coordonées de l'autre extrémité :");
                            x2 = getcol();
                            y2 = getrow();
                            prb = d1.checkplace(x1, y1, x2, y2, boat*10+id);
                            while (prb != 0) {
                                if (prb == 1) {
                                    System.out.println("Les extrémités ne sont pas alignées veuillez réessayer :");
                                } else if (prb == 3) {
                                    System.out.println("Le bateau ne ferait pas la bonne taille veuillez réessayer :");
                                } else if (prb == 4) {
                                    System.out.println("Il y a déjà un bateau dans les environs veuillez réessayer :");
                                }
                                System.out.println("Donnez les coordonées d'une extrémité :");
                                x1 = getcol();
                                y1 = getrow();
                                System.out.println("Donnez les coordonées de l'autre extrémité :");
                                x2 = getcol();
                                y2 = getrow();
                                prb = d1.checkplace(x1, y1, x2, y2, boat*10+id);
                            }
                            d1.placeline(x1, y1, x2, y2, boat*10+id);
                        }
                        System.out.println(line);
                    }
                }
                System.out.println(saut);
                System.out.println(line);
                System.out.print("C'est au tour de "+name2+" (Appuyez sur entrée pour lancer le tour)");
                Lire.S();
                System.out.println(line);
                System.out.println("Il faut placer vos bateaux , ils ne peuvent pas se toucher !");
                System.out.println(line);
                System.out.println("Voici la tendance des tirs de "+name1);
                p1.proba();
                System.out.println(line);
                for (boat=4;boat>0;boat--) {
                    for (id=1;id<6-boat;id++) {
                        System.out.println("Il faut placer le bateau de taille "+boat+" numéro "+id);
                        d2.show();
                        if (boat == 1) {
                            System.out.println("Donnez les coordonées du bateau :");
                            x1 = getcol();
                            y1 = getrow();
                            prb = d2.checkplace(x1, y1, x1, y1, 10+id);
                            while (prb != 0) {
                                System.out.println("Il y a déjà un bateau dans les environs veuillez réessayer :");
                                System.out.println("Donnez les coordonées du bateau :");
                                x1 = getcol();
                                y1 = getrow();
                                prb = d2.checkplace(x1, y1, x1, y1, 10+id);
                            }
                            d2.placeline(x1, y1, x1, y1, 10+id);
                        } else {
                            System.out.println("Donnez les coordonées d'une extrémité :");
                            x1 = getcol();
                            y1 = getrow();
                            System.out.println("Donnez les coordonées de l'autre extrémité :");
                            x2 = getcol();
                            y2 = getrow();
                            prb = d2.checkplace(x1, y1, x2, y2, boat*10+id);
                            while (prb != 0) {
                                if (prb == 1) {
                                    System.out.println("Les extrémités ne sont pas alignées veuillez réessayer :");
                                } else if (prb == 3) {
                                    System.out.println("Le bateau ne ferait pas la bonne taille veuillez réessayer :");
                                } else if (prb == 4) {
                                    System.out.println("Il y a déjà un bateau dans les environs veuillez réessayer :");
                                }
                                System.out.println("Donnez les coordonées d'une extrémité :");
                                x1 = getcol();
                                y1 = getrow();
                                System.out.println("Donnez les coordonées de l'autre extrémité :");
                                x2 = getcol();
                                y2 = getrow();
                                prb = d2.checkplace(x1, y1, x2, y2, boat*10+id);
                            }
                            d2.placeline(x1, y1, x2, y2, boat*10+id);
                        }
                        System.out.println(line);
                    }
                }

                // Jeu tour à tour
                while (fini == 0) {
                    tfini = 0;
                    // Attaque
                    if (turn == 0) { // Joueur 1 attaque
                        System.out.println(saut);
                        System.out.println(line);
                        System.out.print("C'est au tour de "+name1+" (Appuyez sur entrée pour lancer le tour)");
                        Lire.S();
                        System.out.println(line);
                        System.out.println("Voici vos bateaux restants :");
                        d1.show();
                        System.out.println(line);
                        while (tfini == 0) {
                            System.out.println("C'est à vous d'attaquer :");
                            a1.show();
                            System.out.println("Où voulez-vous tirez ?");
                            x1 = getcol();
                            y1 = getrow();
                            while (a1.read(x1,y1) != 0) {
                                System.out.println("Vous avez déjà tirez ici veuillez réessayer :");
                                x1 = getcol();
                                y1 = getrow();
                            }
                            attack = d2.attack(x1,y1);
                            a1.write(x1,y1,d2.read(x1,y1));
                            p1.write(x1,y1,p1.read(x1,y1)+1);
                            System.out.println(line);
                            if (attack == 0) {
                                System.out.println("Tire à l'eau");
                                tfini = 1;
                            } else if (attack == 1) {
                                System.out.println("Touché");
                            } else {
                                System.out.println("Touché coulé");                                                              
                            }
                            if (d2.estTermine()) {
                                tfini = 1;
                                a1.show();
                                
                            }
                            System.out.println(line);
                        }
                    } else { // Joueur 2 attaque 
                        System.out.println(saut);
                        System.out.println(line);
                        System.out.print("C'est au tour de "+name2+" (Appuyez sur entrée pour lancer le tour)");
                        Lire.S();
                        System.out.println(line);
                        System.out.println("Voici vos bateaux restants :");
                        d2.show();
                        System.out.println(line);
                        while (tfini == 0) {
                            System.out.println("C'est à vous d'attaquer :");
                            a2.show();
                            System.out.println("Où voulez-vous tirez ?");
                            x1 = getcol();
                            y1 = getrow();
                            while (a2.read(x1,y1) != 0) {
                                System.out.println("Vous avez déjà tirez ici veuillez réessayer :");
                                x1 = getcol();
                                y1 = getrow();
                            }
                            attack = d1.attack(x1,y1);
                            a2.write(x1,y1,d1.read(x1,y1));
                            p2.write(x1,y1,p2.read(x1,y1)+1);
                            System.out.println(line);
                            if (attack == 0) {
                                System.out.println("Tire à l'eau");
                                tfini = 1;
                            } else if (attack == 1) {
                                System.out.println("Touché");
                            } else {
                                System.out.println("Touché coulé");                                                                                             
                            }
                            if (d1.estTermine()) {
                                tfini = 1;
                                 a2.show(); 
                                
                            }
                             System.out.println(line);
                        }
                    }
                    turn = (turn+1)%2;
                    // Test de fin de partie
                    if (d1.estTermine()) {
                        fini = 1;
                        System.out.println(name1+" n'a plus de bateau, "+name2+" a donc gagné !");
                        System.out.println(line);
                    } else if (d2.estTermine()) {
                        fini = 1;
                        System.out.println(name2+" n'a plus de bateau, "+name1+" a donc gagné !");
                        System.out.println(line);
                    }
                }
                // Option pour rejouer
                System.out.print("Voulez-vous rejouer ? (Oui 1 ; Non 0) ");
                jouer = Lire.i();
                while (jouer != 0 && jouer != 1) {
                    System.out.print("Ce n'est pas une option veuillez réessayer : ");
                    jouer = Lire.i();
                }
                System.out.println(line);
                System.out.println(saut);
            }
            System.out.println("Merci d'avoir joué à notre jeu");
            System.out.println(line);
	    }
    }
}
