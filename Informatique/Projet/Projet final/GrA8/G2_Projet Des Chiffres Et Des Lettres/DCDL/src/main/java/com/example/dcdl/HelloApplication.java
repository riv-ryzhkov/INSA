package com.example.dcdl;

//cette classe crée continuellement de nouvelles scenes alors qu'elle pourrait réutiliser les scenes identiques antérieurs
//CEPENDANT, cette derniere est une fausse bonne idée (qui a été testée) étant donné que l'appel des fonctions est cyclique, i.e une fonction appele une autre ...qui appele une autre qui rappele cette première
//ce qui fait qu'on se retrouve avec des fonctions avec autant de parametres que celle de la ligne suivante
//public static void affiche_resultat(Stage stage, int Width, int Height, boolean joueur1, HBox lettres_dispo, Text timer, VBox cadre_lettres, Scene next_scene,Scene prev_scene){...}
//Ce qui est TRES pénible à manipuler et a comprendre pour le lecteur
//on évite donc ce problème en créant de nouvelles scenes à chaque fois, de plus cette manière de faire n'a aucun inconvénant pour la mémoire vive, car les scenes inutilisées n'ont (presque) aucun espace mémoire réservé d'après la documentation JavaFX
//�

import java.awt.*;
import java.io.*;
import java.nio.charset.StandardCharsets;
import javafx.animation.Animation;
import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.geometry.Pos;
import javafx.scene.Node;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.TextField;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;
import javafx.scene.layout.HBox;
import javafx.scene.text.Text;
import java.util.Arrays;
import java.util.Random;
import javafx.animation.KeyFrame;
import javafx.animation.Timeline;
import javafx.util.Duration;


public class HelloApplication extends Application {
    static String lettres ="";  //lettres utilisables
    public static boolean mancheLettres;    //manche lettres/chiffres -> true/false
    static int etape=0; //compteur d'étapes de calculs pour l'interface de calcule du mode Chiffres
    static int scj1;    //score du joueur 1 qui est renouvelé à chaque manche
    static int scj2;    //score du joueur 2__________________________________
    public static final int temps=60;   //constante déterminant le temps dont un joueur dispose pour composer son mot/son calcule
    private static int lenDco =0;   //variable stockant la taille du dictionnaire
    private static boolean cibleAtgbl;  //booléen indiquant si la cible est atteignable (mode Chiffres)
    private static int ptsj1= 0;    //points totaux du joueur 1
    private static int ptsj2=0;     //...
    private static int temps_restant;   //variable qui sera décrémentée au fur et à mesure de la phase de calcule/ecriture
    private static int manche_lettre=0; //variable contenant le nombre de manches lettres effectuées
    private static int manche_chiffre=0;
    private static String opnfinalej1="";   //String contenant le suivi des opérations effectuées par le joueur 1 pour une manche
    private static String opnfinalej2="";
    private static int tour=0;      //variable indiquant le nombre de tours effectués
    private static int cible=100;   //nombre cible à atteindre
    private static Timeline timeline;   //un objet de la classe timeline qui permet d'instaurer un compte à  rebours
    private static String nom_joueur; //nom du joueur 1
    private static String nom_joueur2;
    private static String solutionOptiNombres; //les opérationns effectuées pour attendre le nombre cible avec la solution optimale
    private static String dico; //String stockant le dictionnaire sous la forme : "mot1[mot2[mot3[mot4...["
    private static TextField nom;          //nom/nom2--> zones de texte recuperant le nom des joueurs sur la premiere scene
    private static TextField nom2;
    private static StringBuilder motj1= new StringBuilder("");          //variable stockant le mot composé par le joueur 1 (la variable change de nombreuses fois, voir creeBouton(...)
    private static StringBuilder motj2= new StringBuilder("");          //meme chose pour le joueur 2
    private static Text dmdNom1;          //texte pour demander le nom du joueur 1 sur la premiere scene
    private static Text dmdNom2;          //texte______________________du joueur 2
    static int[] nombres = new int[6];  //tableau contenant les nombres disponibles à une manche donnée
    static boolean dernierEltEstOpn=true;   //vrai si le dernier bouton clické est un opérand, faux sinon (dans la pluspart des cas)
    static String[] opns = new String[5];   //suivi des opérands utilisés à chaque étape (chaque element contient au moins "+")
    static Button[][] Lignesnbs_utilises = new Button[5][2];    //tableau des nombres utilisés à chaque étape du calcul
    static int[] rsltLigne = new int[5];    //résultat de chaque étape du calcul (de chaque ligne)
    static String[] suivisOp = new String[5];   //Opérations éfféctuées à chause étape/ligne
    static int indDernierNb=0;     //indice du dernier nombre utilisé pour chaque étape/ligne

    //getter du score propre à la manche
    public static int get_score_manche(boolean j1){
        return j1?scj1:scj2;
    }
    //getter de la cible pour une manche Chiffres donnée
    public static int getCible(){
        return cible;
    }
    //getter de ptsj1/2
    public static int get_score(boolean joueur1){
        return (joueur1)?ptsj1:ptsj2;
    }
    //setter de nom_joueur
    public static void setNomJoueur1(String nom) {
        nom_joueur = nom;
    }
    //setter de nom_joueur2
    public static void setNomJoueur2(String nom) {
        nom_joueur2 = nom;
    }
    //getter de nom_joueur
    public static String getNomJoueur1() {
        return nom_joueur;
    }
    //getter de nom_joueur2
    public static String getNomJoueur2() {
        return nom_joueur2;
    }
    //getter de manche
    public static int getManche(){
        return manche_lettre+manche_chiffre;
    }
    //enleve les nombres aux indices ind et ind2 d'une liste de taille len
    public static int[] enleveInd(int[] tab, int ind,int ind2, int len){
        int[] temp = new int[len];
        int i;
        int j=0;
        for (i=0;i<len;i++){
            if (i != ind && i != ind2){
                temp[j]=tab[i];
                j++;
            }
        }
        return temp;
    }
    //méthode (récursive) qui renvoie si une solution optimale existe pour le mode chiffres et rempli en parallèle le suivi des opérations effectuées
    public static boolean optiChiffres(int[] nombres,int rslt,String suiviRslt,int len){
        int[] tempNombres = Arrays.copyOf(nombres, len + 1);    //à chaque appel (récursif) de la focnion, on crée une copie de la liste des nombres pour éviter de la modifier
        if (rslt!=0) tempNombres[len]=rslt;     //on rajoute le résultat de la derniere opération à cette copie (sauf si c'est 0)
        len+=1;     //on incrémente la taille en conséquence
        //lignes de test
        /*for (l=0;l<len;l++){
            System.out.print("|"+tempNombres[l]+"|");
        }*/
        boolean trouve=false;
        if (rslt==cible) {  //condition d'arret : si la cible est atteinte...
            System.out.println(suiviRslt+" = " + cible);    //ligne de test
            solutionOptiNombres =suiviRslt+" = " + cible;   //on affecte le suivi des opérations à la variable golbale prévue à cet effet
            return true;    //on retourne true
        }
        int i;
        int j;
        //on va, pour chaque element du tableau, le composer avec chaque autre élément du tableau avec chacune des 4 opérations, rajouter le résultat au tableau, puis effectuer de nouveau la meme op avec le nouveau tableau...
        for (i=0;i<len;i++){
            for (j=0;j<len;j++) {
                if (j!=i && !trouve) {
                    //System.out.println(i);
                    int nb1=tempNombres[i];
                    int nb2=tempNombres[j];
                    trouve = optiChiffres(enleveInd(tempNombres,i,j,len),nb1+nb2,suiviRslt + nb1+" + "+nb2 + " → ",len-2) ||
                            ((nb1!=0 && nb2!=0)?optiChiffres(enleveInd(tempNombres,i,j,len),nb1*nb2,suiviRslt + nb1+" × "+nb2+ " → ",len-2):false) ||
                            optiChiffres(enleveInd(tempNombres,i,j,len),nb1-nb2,suiviRslt + nb1+" - "+nb2 + " → ",len-2) ||
                            ((nb2 != 0) ? optiChiffres(enleveInd(tempNombres,i,j,len),nb1/nb2,suiviRslt + nb1+" ÷ "+nb2 + " → ",len-2):false);
                    if (trouve) return true;
                }
            }
        }
        return trouve;
    }
    //trouve l'indice du prochain mot du texte a partir d'un n-ieme caractere de texte en utilisant l'indice du prochain caractère "["
    public static int trouve_posPmot(int n,String texte){
        char c=texte.charAt(n);
        int i=0;
        while (c != '[') { //tant que le caractère courrant n'est pas le séparateur '[', on passe au caractère suivant...
            i++;
            c=texte.charAt(n+i);
        }
        //System.out.println(n+1+i);
        return n+i+1;
    }
    //détermine si un mot est composable avec les lettres données
    public static boolean motComposable(String lettres,String mot){
        int t=mot.length();
        StringBuilder tempLtr = new StringBuilder(lettres); //on stocke les lettres dans un stringbuilder pour pouvoir les manipuler plus facilement
        int i=0;
        boolean dsLesLettres=true;  //détermine si la lettre courrante du mot est dans le stringbuiler tempLtr
        while (i<t && dsLesLettres){    //tant que la taille n'est pas atteinte et que le caractère courrant du mot est dans les lettres
            int j=0;
            int tailleTemp=tempLtr.length();    //la taille de la liste des lettres
            char lettreCrt = mot.charAt(i);     //la lettre courrante est le i-eme caractère du mot
            while (j<tailleTemp && tempLtr.charAt(j)!=lettreCrt){   //tant que la lettre courrante n'a aps été trouvé dans les lettres et que la taille de la liste des lettres n'est pas atteinte
                j++;    //on passe au caractère suivant des lettres
            }
            dsLesLettres=j!=tailleTemp; // si la taille à été atteinte par l'indice, c'est que le caractère courrant n'est pas dans les lettres
            if (dsLesLettres) enlevelettre(j,tempLtr);  //si le caractère était disponible, on le retire du stringbuilder...
            i++;    //... et on passe au caractère suivant
        }
        return i==t && dsLesLettres;    //si la taille à été atteinte et que le dernier char de mot est dans les lettres, c'est que le mot est composable, sinon, return false
    }
    //renvoie le String composé par le mot entre les indices deb et fin du dictionnaire
    public static String mot(int deb, int fin){
        String mot="";
        int ecrt=fin-deb;
        int i;
        for (i=0;i<ecrt;i++){
            mot+=dico.charAt(deb+i);
        }
        return mot;
    }
    //renvoie la solution optimale pour le mode Lettres avec les lettres disponibles
    public static String optiLettre(String lettres){
        String mlrMot = "rien"; //valeur retournée s'il n'y à pas de solution optimale
        String lettresMin = lettres.toLowerCase();  //on passe les lettres en minuscule
        int taille = mlrMot.length();
        int i = 0;
        //System.out.println(lettresMin);   teste
        while (i<lenDco) {  //tant que le dernier caractère du dictionnaire n'est pas atteint
            int DernierIndMot = trouve_posPmot(i,dico)-1;   //on définit le dernier indice du mot courrant comme le premier indice du mot suivant -1
            if (motComposable(lettresMin,mot(i,DernierIndMot)) && DernierIndMot-i>taille){  //si le mot courant est composable avec les lettres et qu'il est plus long que le mot le plus long trouvé jusqu'à maintenant                System.out.println(mlrMot);
                mlrMot = mot(i,DernierIndMot);  //Alors on actualise le mot le plus long
                taille = mlrMot.length();       //et sa taille
            }
            i=trouve_posPmot(i,dico);   //on passe au mot suivant du dictionnaire
        }
        return mlrMot;  //unbe fois que tout le dictionnaire a été parcouru, on retourne le plus long mot composable
    }
    //compare un motif avec le mot constitué par les caracteres n à p du dico (true/false)
    public static boolean memeMotif(String motif,int n, int p,String dico,int t){
        String temp="";
        int i = 0 ;
        int debut=n;
        //lignes de testes
        /*System.out.println("t :"+t+", p-1-n :"+(p-1-n)+" ");
        System.out.println("motif.charAt("+i+") : "+motif.charAt(i)+", dico.charAt("+debut+") : "+dico.charAt(debut));
        System.out.println("motif.charAt("+i+1+") : "+motif.charAt(i+1)+", dico.charAt("+debut+1+") : "+dico.charAt(debut+1));
        if (p-1-n>3) {
            System.out.println("motif.charAt(" + i + 2 + ") : " + motif.charAt(i + 2) + ", dico.charAt(" + debut + 2 + ") : " + dico.charAt(debut + 2));
            System.out.println("motif.charAt(" + i + 3 + ") : " + motif.charAt(i + 3) + ", dico.charAt(" + debut + 3 + ") : " + dico.charAt(debut + 3));
        }*/
        if (t != p-1-n){
            return false;
        }
        /*if (dico.charAt(debut+1)=='œ'){
            if (motif.charAt(i+1)=='o' && motif.charAt(i+2)=='e') {
                debut++;
                i += 2;
            }
            else return false;
        }
        else {
        }*/
        //System.out.println("motif.charAt(i) : "+motif.charAt(i)+", dico.charAt(n+i) : "+dico.charAt(n+i));
        //tant que le i-eme caractère du mot et le "debut"-eme caractère du dico sont les memes, on passe au caractère suivant
        while (i!=t && motif.charAt(i)==dico.charAt(debut)) {
            /*System.out.println("motif.charAt("+i+2+") : "+motif.charAt(i+2)+", dico.charAt("+debut+2+") : "+dico.charAt(debut+2));
            System.out.println("motif.charAt("+i+3+") : "+motif.charAt(i+3)+", dico.charAt("+debut+3+") : "+dico.charAt(debut+3));*/
            i++;
            debut++;
        }
        //System.out.println(temp);
        return i==t;
    }
    //renvoie si le motif est dans le dictnionnaire dico (true/false)
    public static boolean estDansLeDictionnaire(String dico, String motif,int taille){
        System.out.println("|"+motif+"|");
        int depasse_lettre=0;
        int i = 0 ;
        int t = motif.length();
        int posPmot=trouve_posPmot(i,dico);//posPmot=6; //la recherche commence tout le temps par le premier mot du dictionnaire, on indique donc que le prochain mot est a l'indice 6 pour ameliorer la complexité

        while (i<(taille-7) && !(memeMotif(motif,i,posPmot,dico,t))){
            //System.out.println("Premiere lettre Pmot : " + dico.charAt(i));
            //on aurai pu essayer de supprimer la scene courrante vu qu'elle ne sera plus jamais utilisée mais d'après la documentation JavaFX, les scenes inactives ne consomment quasiment pas de RAM
            /*if (motif.charAt(0)==dico.charAt(posPmot)){
                depasse_lettre=1;
            }
            else{
                if (depasse_lettre==1 && dico.charAt(i)!='ï' && dico.charAt(i)!='i'){
                    return false;
                }
            }*/
            //fonctionnalité améliorant grandement la complexité dans le meilleur des cas, mais ne marche pas car le dictionnaire n'est pas rangé parfaitement dans l'ordre alphabetique
            i=posPmot;
            posPmot=trouve_posPmot(i,dico);//+=1;

            /*if (dico.charAt(i)=='a')
            System.out.println(dico.charAt(i)+" ______________________________________________________________");*/
        }
        return memeMotif(motif,i,posPmot,dico,t);
    }
    //retourne un String contenant les mots du dictionnaire en parametre espacés d'un '[' et envoie la taille de ce String (pour eviter d'avoir a recalculer sa taille (qui est tres grande) par la suite
    public static String lisdico(String dico){
        String tempdc="";
        try (BufferedReader reader = new BufferedReader(
                new InputStreamReader(new FileInputStream(dico), StandardCharsets.ISO_8859_1))) {
            String ligne;
            while ((ligne = reader.readLine()) != null) {
                lenDco += ligne.length() + 1; // Compte les caractères et ajoute un pour le saut de ligne
                tempdc += ligne.toLowerCase() + "["; // Ajoute la ligne et un délimiteur '['
            }
        }
        catch (IOException e) {
            System.out.println(e.getMessage());
        }
        //System.out.println(tempdc);
        return tempdc;
    }
    //lance une scene affichant le score du joueur qui vient de jouer
    public static void affiche_resultat(Stage stage, int Width, int Height, boolean joueur1, Text timer) throws IOException {
        FXMLLoader fxmlLoader = new FXMLLoader(HelloApplication.class.getResource("resultat.fxml"));    //instantie un objet de la classe FXMLLoader qui sert à lancer (load) une scène relative à un fichier .fxml
        VBox resultat = fxmlLoader.load();      //on crée le cadre principal (une VBox) une "boite" dans laquelle les éléments sont rangés de haut en bas
        Scene scene = new Scene(resultat, Width, Height);   //On crée la scene a l'aide du cadre principal qu'on vient de créer
        stage.setScene(scene);
        Button reset = new Button("reset");
        reset.setStyle("-fx-background-color: red");
        resultat.getChildren().add(reset);
        reset.setOnAction(evt->reset(stage));
        afficheMancheSvt(stage,joueur1,timer,resultat,scene);
    }
    //Crée 2 scenes, une première sur laquelle on révèle les points des joueurs puis la seconde affichera le nom du vainqueur une fois que les 2 scores seront révélés
    public static void montreRecap(Stage stage) throws IOException {
        FXMLLoader fxmlLoader = new FXMLLoader(HelloApplication.class.getResource("recap.fxml"));
        VBox boxRecap = fxmlLoader.load();
        Scene sceneRecap = new Scene(boxRecap, stage.getWidth(), stage.getHeight());

        FXMLLoader fxmlLoader2 = new FXMLLoader(HelloApplication.class.getResource("Vainqueur.fxml"));
        VBox boxVainq = fxmlLoader2.load();
        Scene sceneVainq = new Scene(boxVainq, stage.getWidth(), stage.getHeight());

        stage.setScene(sceneRecap);
        Timeline attenteClick = new Timeline(); //timeline qui, chaque centième de seconde véréfie si les 2 scores ont été révélés
        attenteClick.getKeyFrames().add(new KeyFrame(Duration.seconds(0.01),e->{
                    if (RecapController.getAffvainq()) {
                        stage.setScene(sceneVainq);
                        attenteClick.stop();
                    }
                })
        );
        attenteClick.setCycleCount(Animation.INDEFINITE);
        attenteClick.play();
    }
    //procédure qui gère l'affichage des résultats après chaque manche
    public static void afficheMancheSvt(Stage stage, boolean joueur1, Text timer, VBox cadre, Scene scene){
        Timeline timeline = new Timeline(   //Timeline coordonnée avec celle du module Resultat
                new KeyFrame(Duration.seconds(0.001))
        );
        timeline.setCycleCount(Resultat.getCooldown());     //récupère la variable cooldown pour se coordonner avec le compte à rebours du module Resultat
        timeline.setOnFinished(evt -> {
            //System.out.println(manche_lettre+manche_chiffre);     teste
                if (tour % 2 == 1 && !mancheLettres) {  //si le tour est impair (les 2 joueurs n'ont pas joué) et que c'est une manche Chiffres
                    //On crée un bouton calculer qui emmene le joueur qui n'a pas joué sur la scene ou il va à son tour faire son calcule
                    Button calculer = new Button("CALCULER!");  //initialise le bouton et lui affecte un bouton avec le texte "CALCULER!" comme étiquette
                    calculer.setOnAction(event -> {
                        //réinitialisation des variables qui sont propres à chaque manche
                        dernierEltEstOpn = true;
                        opns = new String[5];
                        Lignesnbs_utilises = new Button[5][2];
                        rsltLigne = new int[5];
                        suivisOp = new String[5];
                        indDernierNb = 0;
                        etape = 0;
                        try {
                            calculeJ(stage, !joueur1);  //le bouton lance la procédure calculeJ
                            //on aurai pu essayer de supprimer la scene courrante vu qu'elle ne sera plus jamais utilisée mais d'après la documentation JavaFX, les scenes inactives ne consomment quasiment pas de RAM
                        } catch (IOException e) {
                            throw new RuntimeException(e);
                        }
                    });

                    Text texte = new Text("Au tour de " + ((joueur1) ? nom_joueur2 : nom_joueur));  //crée un texte qui précise quel joueur joue le prochain tour
                    cadre.getChildren().add(texte); //ajout de ce texte au cadre principale de la scène
                    cadre.getChildren().add(calculer);  //ajout du bouton qui lance calculeJ
                } else {
                    if (tour % 2 == 1) {        //sinon si le tour est impair (donc c'est une manche Lettres
                        //affichage similaire à celui au dessus, mais pour le mode Lettres
                        Button composer = new Button("COMPOSER!");
                        composer.setOnAction(event -> {
                            RandButton.switch_joueur(!joueur1);
                            Resultat.switch_joueur(!joueur1);
                            try {
                                compose(stage, !joueur1, timer);
                                //on aurai pu essayer de supprimer la scene courrante vu qu'elle ne sera plus jamais utilisée mais d'après la documentation JavaFX, les scenes inactives ne consomment quasiment pas de RAM
                            } catch (IOException e) {
                                throw new RuntimeException(e);
                            }
                        }); //Bascule vers la scene1

                        Text texte = new Text("Au tour de " + ((joueur1) ? nom_joueur2 : nom_joueur));
                        cadre.getChildren().add(texte);
                        cadre.getChildren().add(composer);
                    }
                    else {  //sinon si c'est une manche Chiffres, le tour est donc pair (donc la manche est terminée)
                        if (!mancheLettres) {
                            //textes contenant les calculs des joueurs et la solution optimale
                            Text les_chiffres = new Text();
                            Text solutionOpt = new Text();
                            solutionOpt.setText(cibleAtgbl?"La solution était : "+ solutionOptiNombres :"Il n'y avait pas de solution");
                            if (scj1==0 && scj2==0) les_chiffres.setText("personne n'a marqué de points");
                            else les_chiffres.setText(((scj1 > scj2) ? nom_joueur : nom_joueur2) + " a marqué le plus de points avec : " + ((scj1 > scj2) ? opnfinalej1: opnfinalej2));
                            les_chiffres.setStyle("-fx-font-size: 15px; -fx-font-weight: bold;");
                            //ajout de ces textes au cadre principal
                            cadre.getChildren().add(les_chiffres);
                            cadre.getChildren().add(solutionOpt);
                            //si 10 manches ont été jouées au total, un bouton qui mène a la scène récapitulative de la partie apparait
                            if (manche_lettre+manche_chiffre==10){
                                Button resultats = new Button("VOIR LES RESULTATS");
                                resultats.setOnAction(event -> {
                                    try {
                                        montreRecap(stage);
                                    } catch (IOException e) {
                                        throw new RuntimeException(e);
                                    }
                                });
                                cadre.getChildren().add(resultats);
                            }
                            //sinon c'est le bouton "MANCHE SUIVANTE" qu'on ajoute au cadre...
                            else {
                                dernierEltEstOpn = true;
                                opns = new String[5];
                                Lignesnbs_utilises = new Button[5][2];
                                rsltLigne = new int[5];
                                suivisOp = new String[5];
                                indDernierNb = 0;
                                etape = 0;
                                scj1 = 0;
                                opnfinalej1 = "";
                                scj2 = 0;
                                opnfinalej2 = "";
                                try {
                                    chx_mode(stage, scene, cadre, "MANCHE SUIVANTE", joueur1);
                                } catch (IOException e) {
                                    throw new RuntimeException(e);
                                }
                            }
                        } else {    //sinon le cas restant est celui ou c'est une manche lettres et ou la manche est finir
                            //on monte donc une scène similaire à celle au dessus mais pour les lettres
                            solutionOptiNombres = optiLettre(lettres);
                            Text opti = new Text("la solution était : "+ solutionOptiNombres);
                            Text les_mots = new Text(nom_joueur + ((motj1.length() == 0) ? " n'avais rien trouvé :( " : (" avait trouvé " + String.valueOf(motj1).toUpperCase())) + "        "
                                    + nom_joueur2 + ((motj2.length() == 0) ? " n'avais rien trouvé :( " : (" avait trouvé " + String.valueOf(motj2).toUpperCase())));
                            les_mots.setStyle("-fx-font-size: 15px; -fx-font-weight: bold;");
                            cadre.getChildren().add(les_mots);
                            cadre.getChildren().add(opti);
                            //encore une fois si 10 manches ont été jouées...
                            if (manche_lettre+manche_chiffre==10){
                                Button resultats = new Button("VOIR LES RESULTATS");
                                resultats.setOnAction(event -> {
                                    try {
                                        montreRecap(stage);
                                    } catch (IOException e) {
                                        throw new RuntimeException(e);
                                    }
                                });
                                cadre.getChildren().add(resultats);
                            }
                            else {
                                motj1 = new StringBuilder("");
                                motj2 = new StringBuilder("");
                                RandButton.reset_liste();
                                RandButton.reseti();
                                try {
                                    chx_mode(stage, scene, cadre, "MANCHE SUIVANTE", joueur1);
                                } catch (IOException e) {
                                    throw new RuntimeException(e);
                                }
                            }

                        }
                    }
                }
        });
        timeline.play();
    }
    //crée et monte une scène sur laquelle on choisit le mode qui veut être joué
    public static void chx_mode(Stage stage,Scene sceneDuBouton,VBox cadreDuBouton, String nomDuBouton,boolean joueur1) throws IOException {
        FXMLLoader fxmlLoader2 = new FXMLLoader(HelloApplication.class.getResource("ecranChoix.fxml"));
        VBox chx_du_mode = fxmlLoader2.load();
        Scene sceneChoix = new Scene(chx_du_mode, sceneDuBouton.getWidth(), sceneDuBouton.getHeight());

        Button toChoixMode = new Button(nomDuBouton);
        toChoixMode.setOnAction(event -> {
            setNomJoueur1(nom.getText());
            setNomJoueur2(nom2.getText());
            stage.setScene(sceneChoix);});
        cadreDuBouton.getChildren().add(toChoixMode);

        if (manche_lettre<5){
            Button lettres = new Button("Le mode Lettres");
            lettres.setOnAction(event -> {
                manche_lettre++;
                try {
                    lettrewin(stage, (int) sceneDuBouton.getWidth(), (int) sceneDuBouton.getHeight(), joueur1);
                } catch (IOException e) {
                    e.printStackTrace();
                }
            }); // Bascule vers la scène 2
            chx_du_mode.getChildren().add(lettres);
        }

        if (manche_chiffre<5){
            Button chiffres = new Button("Le mode Chiffres");
            chiffres.setOnAction(event -> {
                manche_chiffre++;
                try {
                    chiffreswin(stage, (int) sceneDuBouton.getWidth(), (int) sceneDuBouton.getHeight(), joueur1);
                } catch (IOException e) {
                    e.printStackTrace();
                }
            });             //Bascule vers la scène 2
            chx_du_mode.getChildren().add(chiffres);
        }
        Button reset = new Button("reset");
        reset.setStyle("-fx-background-color: red");
        chx_du_mode.getChildren().add(reset);
        reset.setOnAction(evt->reset(stage));
    }
    //procédure qui lance un compte a rebour de n secondes pour le mode Lettres
    public static void compte_a_rebours_Lettres(Stage stage, int n, Text conteneur, boolean joueur1, int Width, int Height, VBox box){
        temps_restant = n;      //initialiser le temps restant à n
        timeline = new Timeline(
                new KeyFrame(Duration.seconds(1),       //chaque secondes faire...
                        evt -> {
                            temps_restant--;        //décrémenter temps_restant
                            conteneur.setText(""+temps_restant); //changement de l'affichage
                            //qd le compte a rebours atteind 0 on stoppe le timer
                            if (temps_restant == 0) {       //a la fin du compte à rebours
                                timeline.stop();
                                //System.out.println("|"+motj1+"|");
                                //System.out.println(""+estDansLeDictionnaire(dico,"peu",lenDco));
                                if (((joueur1)?motj1:motj2).length()!=0) {  //si la taille du mot n'est pas nulle
                                    if (estDansLeDictionnaire(dico, String.valueOf((joueur1) ? motj1 : motj2).toLowerCase(), lenDco)) { //si le mot est dans le dictionnaire
                                        if (joueur1) {  //si le joueur est le joueur1
                                            scj1 = motj1.length();
                                            ptsj1+=scj1;
                                            //System.out.println(ptsj1);
                                            //on ajoute les points correspondants au joueur1
                                        }
                                        else {
                                            scj2 = motj2.length();
                                            ptsj2 += scj2;
                                            //System.out.println(ptsj2);
                                        }
                                    }
                                }
                                else{
                                    if (joueur1)
                                        motj1=new StringBuilder("");
                                    else
                                        motj2=new StringBuilder("");
                                }
                                System.out.println("j1 : "+ptsj1+" j2 : "+ptsj2);
                                try {
                                    affiche_resultat(stage,Width,Height,joueur1,conteneur);
                                } catch (IOException e) {
                                    throw new RuntimeException(e);
                                }

                                //stage.setScene((joueur1)?prec2:prec1);
                            }
                        }
                )
        );
        Button stop =new Button("finir");
        stop.setOnAction(event->{
            temps_restant=1;
        });
        box.getChildren().add(stop);
        timeline.setCycleCount(Timeline.INDEFINITE);
        timeline.play(); // Démarrer le timer
    }
    //méthode qui lance la fenetre de composition du joueur1/2
    public static void compose(Stage stage, boolean joueur1,Text timer) throws IOException {
        lettres ="";
        tour++;
        //System.out.println(""+joueur1);
        FXMLLoader fxmlLoader3 = new FXMLLoader(HelloApplication.class.getResource("composeJ1.fxml"));
        VBox compositionJ = fxmlLoader3.load();
        Scene scene = new Scene(compositionJ, (int) stage.getWidth(), (int) stage.getHeight());

        //On crée maintenant de cadre Horizontaux cette fois ci
        HBox lettres_dispo = new HBox(20);  //le premier cadre horizontal lettres_dispo contiendra les boutons correspondants aux lettres utilisables
        HBox cadre_motj = new HBox(0);     //le deuxieme contiendra les boutons des lettres utilisées
        //le paramètre dans HBox correspond à l'espacement entre chaque élément du cadre

        HBox espace_tiret = new HBox(20);  //le troisieme cadre horizontal contiendra les boutons espace et tiret

        //on ajoute maintenant les cadres verticaux au cadre principale de la scene
        compositionJ.getChildren().add(cadre_motj);
        compositionJ.getChildren().add(lettres_dispo);
        compositionJ.getChildren().add(espace_tiret);
        //on les centre
        lettres_dispo.setAlignment(Pos.CENTER);
        cadre_motj.setAlignment(Pos.CENTER);
        espace_tiret.setAlignment(Pos.CENTER);
        for (int i = 0; i < 10; i++) {
            Button button = new Button();
            creeBouton_lettres(lettres_dispo,cadre_motj,button,0,(joueur1)?motj1:motj2);
            /*Button button2 = new Button();
            creeBouton(lettres_dispo2,cadre_motj2,button2,0,motj2);*/
        }

        Button barre_espace = new Button("               _                ");
        Button touche_tiret = new Button("  -  ");
        barre_espace.setOnAction(evt->{
            if (joueur1)
                motj1.append(" ");
            else
                motj2.append(" ");
            Button espace = new Button("  ");
            cadre_motj.getChildren().add(espace);
            espace.setOnAction(ev->{
                cadre_motj.getChildren().remove(espace);
                enlevelettre(trouvepos(" ",(joueur1)?motj1:motj2),(joueur1)?motj1:motj2);
            });

        });
        touche_tiret.setOnAction(evt->{
            if (joueur1)
                motj1.append("-");
            else
                motj2.append("-");
            Button tiret = new Button("-");
            cadre_motj.getChildren().add(tiret);
            tiret.setOnAction(ev-> {
                cadre_motj.getChildren().remove(tiret);
                enlevelettre(trouvepos("-",(joueur1)?motj1:motj2),(joueur1)?motj1:motj2);
            });

        });
        Button touche_apostph = new Button(" ' ");
        touche_apostph.setOnAction(evt->{
            if (joueur1)
                motj1.append("'");
            else
                motj2.append("'");
            Button apostph = new Button("'");
            cadre_motj.getChildren().add(apostph);
            apostph.setOnAction(ev->{
                cadre_motj.getChildren().remove(apostph);
                enlevelettre(trouvepos("'",(joueur1)?motj1:motj2),(joueur1)?motj1:motj2);
            });

        });
        espace_tiret.getChildren().add(barre_espace);
        espace_tiret.getChildren().add(touche_tiret);
        espace_tiret.getChildren().add(touche_apostph);

        stage.setScene(scene);     //on bascule sur la scene3, la scene de composition du joueur1. par exemple cette commande n'aurait pas été possible si scene 3 n'avait pas été initialisées avant
        //RandButton.addi();        //utile dans une version antérieure du projet
        int i=0;                    //on initialise un compteur qui nous permettra par la suite de pointer la lettre de lettresj1 à mettre en étiquette sur le i-eme bouton
        //Ici on donne les lettres tirées au sort comme étiquettes pour les 10 boutons initialisés ligne 577, on ne pouvait pas le faire avant car la liste des lettres était vide/incomplète
        String liste_lettres=RandButton.get_liste();
        for (Node node : lettres_dispo.getChildren()) {    //on effectue un parcours par element des elements contenus dans le cadre contenant les lettres utilisables
            if (node instanceof Button) {   //on vérifie alors que l'element est un bouton (sinon la suite donnerai une erreur)
                ((Button) node).setText(""+liste_lettres.charAt(i));   //enfin on définit l'étiquette du bouton currant par la i-eme lettre de la liste des lettres lettresj1
            }
            lettres += liste_lettres.charAt(i);
            i+=4;   //la variable liste de RandButton est enfait de format suivant :"a   r   f   k   l..." les lettres se situent donc tous les quatres indices (séparées de 3 espaces) d'où i+=4
        }
        System.out.println("la solution opti est : "+optiLettre(lettres));
        compte_a_rebours_Lettres(stage,temps,timer,joueur1, (int) scene.getWidth(), (int) scene.getHeight(),compositionJ);
        compositionJ.getChildren().add(timer);
        Button reset = new Button("reset");
        reset.setStyle("-fx-background-color: red");
        compositionJ.getChildren().add(reset);
        reset.setOnAction(evt->reset(stage));
    }
    //methode qui trouve la position de la lettre en paramètre dans le mot en paramètre et la renvoie
    public static int trouvepos(String lettre, StringBuilder mot){
        int i=0;    //simple compteur et invariant de boucle
        while (i!=mot.length() && mot.charAt(i)!=lettre.charAt(0)){      //tant que le mot n'a pas été parcouru en entier et que l'élément current n'est pas la lettre recherchée...
            i++;                    //...la boucle continue et i est incrémenté
        }
        if (i==mot.length()){
            //System.out.println("le caractere n'est pas dans le mot");           //cet affichage a permis de tester la fonction
            return 0;              //une valeur est qd meme retournée pour eviter de provoquer une erreur, on prend 0 par defaut
        }
        return i;                  //dans le cas ou lettre est dans mot (TOUJOURS) on renvoie sa position
    }
    //méthode qui permet de réutiliser le dernier bouton nombre crée en appuyant simplement sur un bouton opérand
    public static void utiliseAuto(HBox cadreNbs){
            indDernierNb++;
            int indDrnBtnBleu=cadreNbs.getChildren().size() - 1;
            //System.out.println(indDernierBouton=nbs_dispo.getChildren().size() - 1);
            while (indDrnBtnBleu!=-1 && !cadreNbs.getChildren().get(indDrnBtnBleu).getStyle().contains("fx-background-color: blue")){
                indDrnBtnBleu--;
                //System.out.println(indDrnBtnBleu);
            }
            Button dnBtnBleu = (Button) cadreNbs.getChildren().get(indDrnBtnBleu);
            cadreNbs.getChildren().remove(indDrnBtnBleu);
            dernierEltEstOpn = false;
            Lignesnbs_utilises[etape][0] = dnBtnBleu;
            int nombre = Integer.valueOf(dnBtnBleu.getText());
            System.out.println(nombre);
            System.out.println(rsltLigne[etape]);
            rsltLigne[etape]=nombre;
            System.out.println(rsltLigne[etape]);
            if (suivisOp[etape]==null) suivisOp[etape]=" "+nombre+" ";
            else suivisOp[etape]+=" "+nombre+" ";

    }
    //procédure qui réinitialise toutes les données pour recommencer la partie
    public static void reset(Stage stage){
        lettres ="";
        etape=0;
        scj1=0;
        scj2=0;
        lenDco =0;
        ptsj1= 0;
        ptsj2=0;
        manche_lettre=4;
        manche_chiffre=4;
        opnfinalej1="";
        opnfinalej2="";
        tour=0;
        nom_joueur="";
        nom_joueur2="";
        motj1= new StringBuilder("");          //variable stockant le mot composé par le joueur 1 (la variable change de nombreuses fois, voir creeBouton(...)
        motj2= new StringBuilder("");          //meme chose pour le joueur 2
        nombres = new int[6];
        dernierEltEstOpn=true;
        opns = new String[5];
        Lignesnbs_utilises = new Button[5][2];
        rsltLigne = new int[5];
        suivisOp = new String[5];
        indDernierNb=0;
        RandButton.reseti();
        RandButton.reset_liste();
        RandButton.switch_joueur(true);
        RepartitionChiffres.resetNbNbs();
        RepartitionChiffres.switch_joueur(true);
        ControllerCalculeJ.switch_joueur(true);
        Resultat.switch_joueur(true);
        try {
            commencer(stage,(int) stage.getWidth(), (int) stage.getHeight());
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }
    //procédure qui enlève la lettre lettre du mot mot à la position pos
    public static void enlevelettre(int pos, StringBuilder mot){
        int i;          //initialisation de i pour la boucle for
        StringBuilder temp = new StringBuilder("");      //initialisation d'une variable temporaire qui va stocker tous les caractères de mot SAUF le i-eme
        int tailleMot=mot.length();
        for (i=0;i<tailleMot;i++){           //pour chaque caractère du mot...
            temp.append((i==pos)?"":mot.charAt(i));           //...l'ajouter à temp SAUF si c'est l'élément à enlever
        }
        mot.setLength(0);               //réinitialiser mot (le vider)
        mot.append(temp);               //mettre temp dans mot
    }
    //méthode réccursive qui permet de faire basculer le "boutons lettres" bouton du "cadre" cadre_motj1/2( = conteneur2) au cadre lettres_dispo/2( = conteneur) et inversement lorsque le bouton en question est clické
    //la méthode modifie égallement le paramètre mot qui désigne motj1/motj2 selon l'appel de la métode
    //i est un simple compteur qui va notament servir a savoir dans quel conteneur se trouve initialement le bouton... voir détails dans la méthode
    //i ne peut pas etre définit localement dans la fonction car il ne faut pas qu'il soit réinitialisé à chaque appel de la fonction récursive
    //notez que la variable lettresj1/2 n'est pas modifié dans cette procédure car la disponibilité des lettres va être entièrement déterminée par les étiquettes des boutons existants...
    public static void creeBouton_lettres(HBox conteneur, HBox conteneur2, Button button, int i, StringBuilder mot){
        //le bouton se situe dans le conteneur qd i=0 mod 2 (i est pair) et dans le conteneur2 sinon (i impair)
        if (i%2==0) {       //si le compteur i est pair...
            conteneur.getChildren().add(button);        //ajouter le bouton a conteneur
        }
        else{
            conteneur2.getChildren().add(button);       //____________________conteneur2
        }

        button.setOnAction(event ->{                    //lorsque le bouton est clické...
            String lt=button.getText();                 //on stoque "l'étiquette" du bouton dans une variable car celle-ci vas etre réutilisée plusieurs fois
            if (i%2==0) {                               //a nouveau, si i est pair...
                conteneur.getChildren().remove(button);     //on supprime le bouton du conteneur
                mot.append(lt);                             //on ajoute au mot en composition la lettre du bouton qui vient d'etre clické (et supprimé)
            }
            else{
                boolean trouve=false;
                int k=0;
                int sise = conteneur2.getChildren().size();
                while(k<sise && !trouve){
                    if (conteneur2.getChildren().get(k) == button) {
                        trouve=true;
                    }
                    k++;
                }
                conteneur2.getChildren().remove(button);    //on supprime______________conteneur2
                enlevelettre(k-1,mot);                   //enleve la lettre qui vient d'etre clické du mot composé
            }
            System.out.println(mot);
            System.out.println(String.valueOf(mot));
//les trois lignes suivantes sont la trace de tests qui ont été effectués

            //Text texte2 = new Text(""+mot);
            //conteneur.getChildren().remove(texte2);
            //conteneur.getChildren().add(texte2);

            Button buttonl = new Button(lt);                //on crée un nouveau bouton et on relance la fonction avec le nouveau bouton en parametre
            creeBouton_lettres(conteneur,conteneur2,buttonl,i+1,mot);   //on incrémente egalement i (pour indiquer que le bouton se trouve maintenant dans l'autre conteneur)
        });

    }
    //procédure définissant l'interface sur laquelle on choisit la répartition des lettres
    public static void lettrewin(Stage stage, int Width, int Height,boolean joueur1) throws IOException {
        RandButton.switch_joueur(joueur1);
        Text timer = new Text();
        mancheLettres=true;
        //les lignes suivantes consistent en la création d'une des interface du stage qui va correspondre à la page sur laquelle le Joueur 1 choisit ses lettres
        //on définit un "FXMLLoader", element qui permet de lier l'interface au fichier .fxml correspondant, ici le fichier s'appel "lettrewindow1
        FXMLLoader fxmlLoader1 = new FXMLLoader(HelloApplication.class.getResource("lettrewindow1.fxml"));   //le fichier .fxml est un peu comme une liste des choses à afficher
        VBox cadre_chx_lettres = fxmlLoader1.load();    //on définit un "cadre" vertical "fnt_chx_lettresj1" qu'on lie justement au fichier .fxml par le biai de la variable ci-dessus
        Scene scene_chx_lettres = new Scene(cadre_chx_lettres, Width, Height); // enfin on crée la scene (qui se traduit comme une page) en y imbriquant le cadre definit ci-dessus et en lui donnant la taille Width/Height

        //On initialise les 10 boutons qui auront le nom des lettres utilisables voir on le fait pour les 2 pages
        //On peut enfin créer le bouton composer qui envoie le joueur1 sur la fenetre ou il va composer son mot a partir des les lettres qu'il a "choisi"
        Button composer = new Button("COMPOSER!");
        //Il aurai été plus logique de définir le bouton composer avant les pages vers lesquelles il emmene cependant les lignes suivantes n'ont de sens que si les pages ont déjà été crées
        composer.setOnAction(event ->{          //lorsque l'on appuie sur composer
            //on affecte maintenant a lettresj1 les lettres tirées au sort extraite du module RandButton.java avec son getter
            if (RandButton.geti()==10){     //ici on fait en sorte que le bouton composer ne marche que si les 10 lettres ont été tirées au sort grace au compteur i, lui aussi extrait de RandButton avec son getter
                try {
                    compose(stage,joueur1,timer);
                } catch (IOException e) {
                    throw new RuntimeException(e);
                }
            }
        });
        //maintenant que le bouton est définit, on peut l'ajouter à la page
        cadre_chx_lettres.getChildren().add(composer);

        Button reset = new Button("reset");
        reset.setStyle("-fx-background-color: red");
        cadre_chx_lettres.getChildren().add(reset);
        reset.setOnAction(evt->reset(stage));
        //configuration de l'application (le stage)
        stage.setTitle("Des Lettres");  //on lui donne un nom
        stage.setScene(scene_chx_lettres); //on commence avec la scène 1
        stage.show();   //lance le stage
    }
    //rempli le tableau nombre avec nbPtNb petits nombres et 6-nbPtNb grands nombres
    public static void tirage_chiffres(int nbPtNb){
        Random random = new Random();
        int i,temp_nbPt;
        int[] gdNbs= new int[4];
        for (i=1;i<5;i++) {
            gdNbs[i-1] = i*25;
        }
        temp_nbPt = nbPtNb;
        for (i=0;i<6;i++){
            nombres[i]=((temp_nbPt > 0)?random.nextInt(10)+1:gdNbs[random.nextInt(4)]);
            temp_nbPt--;
        }
        int k;
        int[] tempNb = new int[100];
        for (k=0;k<6;k++) {
            tempNb[k] = nombres[k];
            System.out.println(nombres[k]);
        }
        cibleAtgbl=optiChiffres(tempNb,0,"",6);
    }
    //Crée un bouton chiffre qui quand il est clické, rajoute son étiquette au résultat de l'étape courrante en fonction du dernier opérand clické
    public static void creeBouton_chiffres(HBox[] etapesClc,int nombre,boolean joueur1, HBox nbsDispo,Text[] affcalculs,String clr){
        Button btn_nbr = new Button(""+nombre);
        btn_nbr.setStyle("-fx-background-color: "+clr);
        btn_nbr.setOnAction(evt->{
            if(dernierEltEstOpn && etape<5){    //si un opérand vient d'être clické et que l'étape est inférieur à 5
                dernierEltEstOpn = false;       //alors le dernier bouton clické n'est plus un opérand
                nbsDispo.getChildren().remove(btn_nbr);     //supprimer le bouton
                int nb_dOperations = opns[etape].length();  //le nombre d'opérations est la taille de la liste des opérations de la ligne (un String)
                char oprn = opns[etape].charAt(nb_dOperations - 1); //le dernier opérand utilisé...
                Lignesnbs_utilises[etape][indDernierNb] = btn_nbr;  //on ajoute le bouton supprimé à la liste des boutons utilisés qui servira a réstaurer le bouton si le bouton annuler est clické
                indDernierNb++; //on incrémente l'indice du dernier nombre

                //on change le résultat en fonction du nombre utilisé et de l'opérand
                if (oprn == '+') rsltLigne[etape] += nombre;
                if (oprn == '*') rsltLigne[etape] *= nombre;
                if (oprn == '-') rsltLigne[etape] -= nombre;
                if (oprn == '/') rsltLigne[etape] /= nombre;

                //System.out.println(suivisOp[etape]);
                //On change le string qui sera affiché puis on met à jour l'affichage
                if (suivisOp[etape]==null) suivisOp[etape]=" "+nombre+" ";
                else suivisOp[etape]+=" "+nombre+" ";
                affcalculs[etape].setText(suivisOp[etape]);
                //si la ligne est complète (l'opération est complète)
                if (indDernierNb==2 && etape<5) {
                    //on ajoute un bouton avec la valeur du nombre crée en étiquette
                    creeBouton_chiffres(etapesClc,rsltLigne[etape],joueur1,nbsDispo,affcalculs,"blue");
                    affcalculs[etape].setText(suivisOp[etape]+" = "+rsltLigne[etape]);  //on l'ajoute au cadre
                    //on passe à la ligne/etape/opération suivante, or chaque opération commence par "0 +..." même si ce n'est pas affiché donc on met a jour els variables en conséquence...
                    dernierEltEstOpn = true;
                    //System.out.println(opns[etape]);
                    etape++;
                    indDernierNb=0; //on réinitialise l'ind du dernier nombre

                }
            }
        });
        nbsDispo.getChildren().add(btn_nbr);
    }
    //compte à rebours qui affiche fait basculer la scene sur la scene des résultats lorsque le compte à rebours est fini (pour le mode Chiffres)
    public static void compte_a_rebours_chiffres(Stage stage,int n,Text conteneur,boolean joueur1,int Width,int Height, VBox box) {
        temps_restant = n;      //initialiser le temps restant à n
        timeline = new Timeline(
                new KeyFrame(Duration.seconds(1),       //chaque secondes faire...
                        evt -> {
                            temps_restant--;        //décrémenter temps_restant
                            conteneur.setText("" + temps_restant); //changement de l'affichage
                            //qd le compte a rebours atteind 0 on stoppe le timer
                            if (temps_restant == 0) {
                                timeline.stop();
                                int i;
                                int scoreLigne=0;
                                if (joueur1) {
                                    scj1=score_chiffre(rsltLigne[etape==0?0:(indDernierNb==0?etape-1:etape)],cible);
                                    int indMeilleurScore=etape-1;
                                    for (i=0;i<etape;i++) {
                                        scoreLigne=score_chiffre(rsltLigne[i],cible);
                                        if (scoreLigne>=scj1){
                                            scj1=scoreLigne;
                                            indMeilleurScore=i;
                                        }
                                    }
                                    for (i=0;i<=indMeilleurScore;i++){
                                        if (i != indMeilleurScore) opnfinalej1 += suivisOp[i] + " = " + rsltLigne[i] + " → ";
                                        else opnfinalej1 += suivisOp[i];
                                    }
                                    ptsj1 += scj1;
                                    System.out.println(opnfinalej1);
                                }
                                else {
                                    scj2=score_chiffre(rsltLigne[etape==0?0:(indDernierNb==0?etape-1:etape)],cible);
                                    int indMeilleurScore=etape-1;

                                    for (i=0;i<etape;i++) {
                                        scoreLigne=score_chiffre(rsltLigne[i],cible);
                                        if (scoreLigne>=scj2){
                                            scj2=scoreLigne;
                                            indMeilleurScore=i;
                                        }
                                    }
                                    for (i=0;i<=indMeilleurScore;i++){
                                        if (i != indMeilleurScore) opnfinalej2 += suivisOp[i] + " = " + rsltLigne[i] + " → ";
                                        else opnfinalej2 += suivisOp[i];
                                    }
                                    ptsj2 += scj2;
                                }
                                System.out.println(opnfinalej1);
                                System.out.println("j1 : " + ptsj1 + " j2 : " + ptsj2);
                                try {
                                    affiche_resultat(stage, Width, Height, joueur1, conteneur);
                                } catch (IOException e) {
                                    throw new RuntimeException(e);
                                }

                                //stage.setScene((joueur1)?prec2:prec1);
                            }
                        }
                )
        );
        Button stop =new Button("finir");
        stop.setOnAction(event->{
            temps_restant=1;
        });
        box.getChildren().add(stop);
        timeline.setCycleCount(Timeline.INDEFINITE);
        timeline.play(); // Démarrer le timer
    }
    //méthode renvoyant le score en fonction de la cible et du nombre
    public static int score_chiffre(int nombre,int cible){
        int ecart = (nombre>cible)?nombre-cible:cible-nombre;
        switch (ecart){
            case 0 :
                return 10;
            case 1 : case 2 :
                return 7;
            case 3 : case 4 : case 5 :
                return 5;
            case 6 : case 7 : case 8 : case 9 : case 10 :
                return 3;
            default :
                return 0;
        }
    }
    //équivalent de la procédure compose mais pour le mode Chiffres
    public static void calculeJ(Stage stage, boolean joueur1) throws IOException {
        ControllerCalculeJ.switch_joueur(joueur1);
        Resultat.switch_joueur(joueur1);
        RepartitionChiffres.switch_joueur(joueur1);
        Text compteurTemps = new Text();
        tour++;
        //System.out.println(""+joueur1);
        FXMLLoader fxmlLoader = new FXMLLoader(HelloApplication.class.getResource("calculeJ.fxml"));
        VBox calculeJ = fxmlLoader.load();
        Scene scene = new Scene(calculeJ, (int) stage.getWidth(), (int) stage.getHeight());

        HBox nbs_dispo = new HBox(20);
        int i;

        HBox[] etapesClc = new  HBox[5];
        Text[] affcalculs = new Text[5];

        for (i=0;i<5;i++) {
            HBox cadre_clc = new HBox(0);
            calculeJ.getChildren().add(cadre_clc);
            cadre_clc.setAlignment(Pos.CENTER);
            etapesClc[i]=cadre_clc;

            Text calcul = new Text();
            cadre_clc.getChildren().add(calcul);
            affcalculs[i]=calcul;

            opns[i]="+";
        }

        HBox cadre_operations = new HBox(20);  //le troisieme cadre horizontal contiendra les boutons espace et tiret

        //on ajoute maintenant les cadres verticaux au cadre principale de la scene
        calculeJ.getChildren().add(nbs_dispo);
        calculeJ.getChildren().add(cadre_operations);
        //on les centre
        nbs_dispo.setAlignment(Pos.CENTER);

        cadre_operations.setAlignment(Pos.CENTER);

        for (i = 0; i < 6; i++) {
            creeBouton_chiffres(etapesClc,nombres[i],joueur1,nbs_dispo,affcalculs,"black");
        }
        Button mult = new Button(" × ");
        mult.setOnAction(evt->{
            if(!dernierEltEstOpn) {
                opns[etape] += "*";
                //System.out.println(opns[etape]);
                dernierEltEstOpn = true;
                suivisOp[etape] = suivisOp[etape] + "× ";
                affcalculs[etape].setText(suivisOp[etape]);
            }
            else{
                if (indDernierNb==0 && etape>0) {
                    utiliseAuto(nbs_dispo);
                    opns[etape] += "*";
                    dernierEltEstOpn = true;
                    suivisOp[etape] = suivisOp[etape] + "× ";
                    affcalculs[etape].setText(suivisOp[etape]);

                }
            }
        });
        Button moins = new Button(" - ");
        moins.setOnAction(evt->{
            if(!dernierEltEstOpn){
                opns[etape] += "-";
                //System.out.println(opns[etape]);
                dernierEltEstOpn = true;
                suivisOp[etape]= suivisOp[etape] + "- ";
                affcalculs[etape].setText(suivisOp[etape]);
            }
            else{
                if (indDernierNb==0 && etape>0) {
                    utiliseAuto(nbs_dispo);
                    opns[etape] += "-";
                    dernierEltEstOpn = true;
                    suivisOp[etape] = suivisOp[etape] + "- ";
                    affcalculs[etape].setText(suivisOp[etape]);
                }
            }
        });
        Button quot = new Button(" ÷ ");
        quot.setOnAction(evt->{
            if(!dernierEltEstOpn) {
                opns[etape] += "/";
                //System.out.println(opns[etape]);
                dernierEltEstOpn = true;
                suivisOp[etape]= suivisOp[etape] + "÷ ";
                affcalculs[etape].setText(suivisOp[etape]);
            }
            else{
                if (indDernierNb==0 && etape>0) {
                    utiliseAuto(nbs_dispo);
                    opns[etape] += "/";
                    dernierEltEstOpn = true;
                    suivisOp[etape] = suivisOp[etape] + "÷ ";
                    affcalculs[etape].setText(suivisOp[etape]);
                }
            }
        });
        Button plus = new Button(" + ");
        plus.setOnAction(evt->{
            if(!dernierEltEstOpn) {
                opns[etape] += "+";
                //System.out.println(opns[etape]);
                dernierEltEstOpn = true;
                suivisOp[etape]=suivisOp[etape] + "+ ";
                affcalculs[etape].setText(suivisOp[etape]);
            }
            else{
                if (indDernierNb==0 && etape>0) {
                    utiliseAuto(nbs_dispo);
                    opns[etape] += "+";
                    dernierEltEstOpn = true;
                    suivisOp[etape] = suivisOp[etape] + "+ ";
                    affcalculs[etape].setText(suivisOp[etape]);
                }
            }
        });
        Button cancel = new Button("  Annuler  "); //↺↩↶
        cancel.setOnAction(evt->{
            int j;
            int indDernierBouton;
            if (indDernierNb==1){
                rsltLigne[etape]=0;
                indDernierNb=0;
                suivisOp[etape]="";
                opns[etape] += "+";
                dernierEltEstOpn = true;
                nbs_dispo.getChildren().add(Lignesnbs_utilises[etape][0]);
                Lignesnbs_utilises[etape]=new Button[2];
                affcalculs[etape].setText(suivisOp[etape]);
            }
            else{
                if (etape>0) {
                    etape--;

                    indDernierBouton=nbs_dispo.getChildren().size() - 1;
                    //System.out.println(indDernierBouton=nbs_dispo.getChildren().size() - 1);
                    while (indDernierBouton!=-1 && !nbs_dispo.getChildren().get(indDernierBouton).getStyle().contains("fx-background-color: blue")){
                        indDernierBouton--;
                        System.out.println(indDernierBouton);
                    }
                    nbs_dispo.getChildren().remove(indDernierBouton); //remove peut aussi s'utiliser avec l'indice de l'entité à supprimer
                    rsltLigne[etape] = 0;
                    indDernierNb = 0;
                    suivisOp[etape] = "";
                    opns[etape] += "+";
                    dernierEltEstOpn = true;
                    for (j=0;j<2;j++){
                        nbs_dispo.getChildren().add(Lignesnbs_utilises[etape][j]);
                    }
                    Lignesnbs_utilises[etape] = new Button[2];
                    affcalculs[etape].setText(suivisOp[etape]);
                }
            }
        });

        compte_a_rebours_chiffres(stage,temps,compteurTemps,joueur1, (int) stage.getWidth(), (int) stage.getHeight(),calculeJ);
        cadre_operations.getChildren().add(mult);
        cadre_operations.getChildren().add(moins);
        cadre_operations.getChildren().add(plus);
        cadre_operations.getChildren().add(quot);
        cadre_operations.getChildren().add(cancel);
        //cadre_operations.getChildren().add(cancel);
        calculeJ.getChildren().add(compteurTemps);
        Button reset = new Button("reset");
        reset.setStyle("-fx-background-color: red");
        calculeJ.getChildren().add(reset);
        reset.setOnAction(evt->reset(stage));
        stage.setScene(scene);
    }
    //crée la scène sur laquelle on choisit la répartition des chiffres
    public static void chiffreswin(Stage stage, int Width, int Height,boolean joueur1) throws IOException {
        ControllerCalculeJ.switch_joueur(joueur1);
        Resultat.switch_joueur(joueur1);
        RepartitionChiffres.switch_joueur(joueur1);
        Random random = new Random();
        Text timer = new Text();
        mancheLettres=false;
        cible = random.nextInt(899)+101;
        FXMLLoader fxmlLoader1 = new FXMLLoader(HelloApplication.class.getResource("chiffreswindow.fxml"));
        VBox cadre_chx_chiffres = fxmlLoader1.load();
        Scene scene_chx_chiffres = new Scene(cadre_chx_chiffres, Width, Height); // Taille par défaut (modifiable)

        Button calculer = new Button("CALCULER!");
        calculer.setOnAction(event ->{          //lorsque l'on appuie sur calculer
            tirage_chiffres(RepartitionChiffres.get_nbPt());
            int i;
            for (i=0;i<6;i++){
                //System.out.println(nombres[i]);
            }

            try {
                calculeJ(stage,joueur1);
            } catch (IOException e) {
                throw new RuntimeException(e);
            }

        });

        cadre_chx_chiffres.getChildren().add(calculer);
        // Configurer le stage
        stage.setTitle("Des Chiffres");
        stage.setScene(scene_chx_chiffres); // Commence avec la scène 1
        stage.show();

    }
    //définit une interface sur laquelle on entre le nom des joueurs et appuie sur commencer pour lancer le jeu
    public static void commencer(Stage stage, int Width, int Height) throws IOException {
        dico=lisdico("../DCDL/src/main/resources/com/example/dcdl/dico.txt");
        System.out.println(estDansLeDictionnaire(dico,"immeubles",lenDco));
        FXMLLoader fxmlLoader1 = new FXMLLoader(HelloApplication.class.getResource("Welcome.fxml"));
        VBox root1 = fxmlLoader1.load();
        Scene scene1 = new Scene(root1, Width, Height);

        dmdNom1 = new Text("Entrez le nom du joueur 1");
        root1.getChildren().add(dmdNom1);

        nom = new TextField();
        root1.getChildren().add(nom);

        dmdNom2 = new Text("Entrez le nom du joueur 2");
        root1.getChildren().add(dmdNom2);

        nom2 = new TextField();
        root1.getChildren().add(nom2);

        chx_mode(stage,scene1,root1,"Commencer",true);



        stage.setTitle("Des Chiffres Et Des Lettres");
        stage.setScene(scene1); // Commence avec la scène 1
        stage.show();
    }

    @Override
    public void start(Stage stage) throws IOException {
        int Height,Width;
        Dimension dimension = Toolkit.getDefaultToolkit().getScreenSize();
        Width = (int)(dimension.getWidth()/2);
        Height = (int)(dimension.getHeight()*0.47);
        commencer(stage,Width,Height);
    }
    public static void main(String[] args) {
        launch();
    }
}