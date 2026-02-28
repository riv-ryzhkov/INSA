import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.util.*;

// ------------------- CLASSE PRINCIPALE -------------------
public class Main {
    public static void main(String[] args) {
        JFrame choixFrame = new JFrame("Bataille Navale - Choix du mode");
        choixFrame.setSize(300, 200);
        choixFrame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        choixFrame.setLayout(new GridLayout(3,1));

        JButton btnPvP = new JButton("Joueur vs Joueur");
        JButton btnPvIA = new JButton("Joueur vs IA");
        JButton btnQuitter = new JButton("Quitter");

        choixFrame.add(btnPvP);
        choixFrame.add(btnPvIA);
        choixFrame.add(btnQuitter);

        btnPvP.addActionListener(e -> { new PartieGUI(false); choixFrame.dispose(); });
        btnPvIA.addActionListener(e -> { new PartieGUI(true); choixFrame.dispose(); });
        btnQuitter.addActionListener(e -> System.exit(0));

        choixFrame.setVisible(true);
    }
}

// ------------------- CLASSES DE BASE -------------------
class Coord {
    int x, y;
    Coord(int x,int y){this.x=x;this.y=y;}
}

enum CellState { VIDE, BATEAU, TOUCHE, A_LEAU }

class Bateau {
    String nom;
    int taille;
    ArrayList<Coord> positions;
    int touche;

    Bateau(String nom,int taille){
        this.nom=nom;
        this.taille=taille;
        positions=new ArrayList<>();
        touche=0;
    }

    boolean estCoule(){ return touche>=taille;}
}

class Plateau {
    CellState[][] grille;
    ArrayList<Bateau> flotte;

    Plateau(){
        grille=new CellState[10][10];
        flotte=new ArrayList<>();
        for(int i=0;i<10;i++)
            for(int j=0;j<10;j++)
                grille[i][j]=CellState.VIDE;
    }

    boolean placerBateau(Bateau bateau, Coord start, boolean horizontal){
        int x=start.x, y=start.y;

        if(horizontal){
            if(x+bateau.taille>10) return false;
            for(int i=0;i<bateau.taille;i++)
                if(grille[y][x+i]!=CellState.VIDE) return false;

            for(int i=0;i<bateau.taille;i++){
                grille[y][x+i]=CellState.BATEAU;
                bateau.positions.add(new Coord(x+i,y));
            }
        } else {
            if(y+bateau.taille>10) return false;
            for(int i=0;i<bateau.taille;i++)
                if(grille[y+i][x]!=CellState.VIDE) return false;

            for(int i=0;i<bateau.taille;i++){
                grille[y+i][x]=CellState.BATEAU;
                bateau.positions.add(new Coord(x,y+i));
            }
        }

        flotte.add(bateau);
        return true;
    }

    boolean tirer(Coord c){
        if(grille[c.y][c.x]==CellState.BATEAU){
            grille[c.y][c.x]=CellState.TOUCHE;

            for(Bateau b:flotte)
                for(Coord p:b.positions)
                    if(p.x==c.x && p.y==c.y) b.touche++;

            return true;
        }

        if(grille[c.y][c.x]==CellState.VIDE){
            grille[c.y][c.x]=CellState.A_LEAU;
            return false;
        }

        return false;
    }

    boolean tousCoules(){
        for(Bateau b:flotte)
            if(!b.estCoule()) return false;
        return true;
    }
}


// ------------------- JOUEURS -------------------
abstract class Joueur {
    String nom;
    Plateau plateau;

    ArrayList<Coord> tirsEffectues = new ArrayList<>();
    int[][] heatmap = new int[10][10];

    Joueur(String nom){
        this.nom=nom;
        plateau=new Plateau();
    }

    abstract Coord jouer();
}

class JoueurHumain extends Joueur{
    Coord dernierTir;
    JoueurHumain(String nom){super(nom);}
    Coord jouer(){return dernierTir;}
}

class IA extends Joueur{
    Random rand=new Random();
    IA(String nom){super(nom);}
    Coord jouer(){
        int x,y;
        do{
            x=rand.nextInt(10);
            y=rand.nextInt(10);
        }while(plateau.grille[y][x]==CellState.TOUCHE ||
               plateau.grille[y][x]==CellState.A_LEAU);

        return new Coord(x,y);
    }
}


// ------------------- INTERFACE GRAPHIQUE -------------------
class PartieGUI {
    JFrame frame;
    JButton[][] btnJoueur1, btnJoueur2;
    Joueur joueur1,joueur2;
    boolean modeIA;
    boolean tourJoueur1=true;
    JLabel infoLabel;
    Random rand=new Random();

    PartieGUI(boolean modeIA){
        this.modeIA=modeIA;
        joueur1=new JoueurHumain("Joueur 1");
        joueur2=modeIA? new IA("Ordinateur"): new JoueurHumain("Joueur 2");

        frame=new JFrame("Bataille Navale");
        frame.setSize(950,500);
        frame.setLayout(new BorderLayout());

        JPanel panneaux=new JPanel(new GridLayout(1,2,20,0));
        JPanel panneauJ1=new JPanel(new GridLayout(11,11));
        JPanel panneauJ2=new JPanel(new GridLayout(11,11));

        btnJoueur1=new JButton[10][10];
        btnJoueur2=new JButton[10][10];

        // Plateau Joueur 1
        for(int y=-1;y<10;y++){
            for(int x=-1;x<10;x++){
                if(x==-1 && y==-1) panneauJ1.add(new JLabel(""));
                else if(y==-1) panneauJ1.add(new JLabel(""+(x+1), SwingConstants.CENTER));
                else if(x==-1) panneauJ1.add(new JLabel(""+(char)('A'+y), SwingConstants.CENTER));
                else{

                    JButton b=new JButton();
                    b.setBackground(Color.BLUE);
                    btnJoueur1[x][y]=b;

                    if(!modeIA){
                        final int fx=x, fy=y;
                        b.addActionListener(e -> {
                            if(!tourJoueur1)
                                clicJoueur(fx,fy,b);
                        });
                    }

                    panneauJ1.add(b);
                }
            }
        }

        // Plateau Joueur 2
        for(int y=-1;y<10;y++){
            for(int x=-1;x<10;x++){
                if(x==-1 && y==-1) panneauJ2.add(new JLabel(""));
                else if(y==-1) panneauJ2.add(new JLabel(""+(x+1), SwingConstants.CENTER));
                else if(x==-1) panneauJ2.add(new JLabel(""+(char)('A'+y), SwingConstants.CENTER));
                else{

                    JButton b=new JButton();
                    b.setBackground(Color.BLUE);
                    btnJoueur2[x][y]=b;
                    final int fx=x, fy=y;

                    b.addActionListener(e -> {
                        if(tourJoueur1)
                            clicJoueur(fx,fy,b);
                    });

                    panneauJ2.add(b);
                }
            }
        }

        JLabel labelJ1 = new JLabel("Plateau Joueur 1", SwingConstants.CENTER);
        JLabel labelJ2 = new JLabel(modeIA ? "Plateau IA" : "Plateau Joueur 2", SwingConstants.CENTER);

        JPanel p1 = new JPanel(new BorderLayout());
        p1.add(labelJ1, BorderLayout.NORTH);
        p1.add(panneauJ1, BorderLayout.CENTER);

        JPanel p2 = new JPanel(new BorderLayout());
        p2.add(labelJ2, BorderLayout.NORTH);
        p2.add(panneauJ2, BorderLayout.CENTER);

        panneaux.add(p1);
        panneaux.add(p2);

        frame.add(panneaux,BorderLayout.CENTER);
        infoLabel=new JLabel("Tour de Joueur 1", SwingConstants.CENTER);
        frame.add(infoLabel,BorderLayout.SOUTH);

        frame.setVisible(true);

        placementAleatoire(joueur1);
        placementAleatoire(joueur2);
    }


    // ---------------------- ANALYSE INTELLIGENTE ------------------------

    Coord meilleurCoup(Joueur adversaire){

        int bestScore = -1;
        Coord best = null;

        for(int y=0;y<10;y++){
            for(int x=0;x<10;x++){

                if(adversaire.plateau.grille[y][x]==CellState.TOUCHE ||
                   adversaire.plateau.grille[y][x]==CellState.A_LEAU)
                    continue;

                int score = 0;

                if(x>0 && adversaire.plateau.grille[y][x-1]==CellState.TOUCHE) score+=3;
                if(x<9 && adversaire.plateau.grille[y][x+1]==CellState.TOUCHE) score+=3;
                if(y>0 && adversaire.plateau.grille[y-1][x]==CellState.TOUCHE) score+=3;
                if(y<9 && adversaire.plateau.grille[y+1][x]==CellState.TOUCHE) score+=3;

                score += (10 - adversaire.heatmap[y][x]);

                if(score > bestScore){
                    bestScore = score;
                    best = new Coord(x,y);
                }
            }
        }
        return best;
    }

    void afficherHeatmap(Joueur j){

        System.out.println("------ HEATMAP DE " + j.nom + " ------");

        for(int y=0;y<10;y++){
            for(int x=0;x<10;x++){
                System.out.print(j.heatmap[y][x] + " ");
            }
            System.out.println();
        }

        System.out.println("--------------------------------------");
    }

    // --------------------------------------------------------------------

    void clicJoueur(int x,int y,JButton b){

        Joueur actif = tourJoueur1 ? joueur1 : joueur2;
        Joueur adversaire = tourJoueur1 ? joueur2 : joueur1;

        JButton[][] affichage = tourJoueur1 ? btnJoueur2 : btnJoueur1;

        actif.tirsEffectues.add(new Coord(x,y));
        adversaire.heatmap[y][x]++;

        boolean touche = adversaire.plateau.tirer(new Coord(x,y));

        if(touche){

            b.setBackground(Color.RED);
            infoLabel.setText(actif.nom + " a touché ! (rejoue)");

        } else {

            b.setBackground(Color.WHITE);
            tourJoueur1 = !tourJoueur1;
            infoLabel.setText(tourJoueur1 ? "Tour de Joueur 1" : "Tour de Joueur 2");
        }

        afficherHeatmap(adversaire);

        Coord reco = meilleurCoup(adversaire);
        if(reco != null){
            infoLabel.setText(infoLabel.getText() +
                    " | Suggestion : " + (char)('A'+reco.y) + (reco.x+1));
        }

        if(adversaire.plateau.tousCoules()){
            infoLabel.setText(actif.nom + " a gagné !");
        }
    }

    // placement
    void placementAleatoire(Joueur j){
        int[] tailles = {4,3,3,2,2,2,1,1,1,1};
        for(int i=0;i<tailles.length;i++){
            boolean place=false;
            while(!place){
                boolean horizontal = rand.nextBoolean();
                int x=rand.nextInt(10);
                int y=rand.nextInt(10);
                place=j.plateau.placerBateau(new Bateau("Bateau"+i,tailles[i]), new Coord(x,y), horizontal);
            }
        }
    }
}
