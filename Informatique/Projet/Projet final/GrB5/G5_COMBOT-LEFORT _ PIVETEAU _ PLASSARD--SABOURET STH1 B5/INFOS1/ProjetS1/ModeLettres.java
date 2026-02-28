import java.util.ArrayList;

public class ModeLettres {
    private char[] lettresDisponibles;
    private Dictionnaire dictionnaire;

    public ModeLettres() {
        this.lettresDisponibles = new char[10];
        this.dictionnaire = new Dictionnaire();
    }

    public void genererLettres() {
        String voyelles = "AEIOUY";
        String consonnes = "BCDFGHJKLMNPQRSTVWXZ";
        int nbVoyelles = 0;
        
        for (int i = 0; i < 10; i++) {
            if (nbVoyelles < 2 || (nbVoyelles < 5 && Math.random() < 0.5)) {
                lettresDisponibles[i] = voyelles.charAt((int)(Math.random() * voyelles.length()));
                nbVoyelles++;
            } else {
                lettresDisponibles[i] = consonnes.charAt((int)(Math.random() * consonnes.length()));
            }
        }
    }

    public boolean verifierMot(String mot) {
        if (mot.length() < 3 || mot.length() > 10) {
            return false;
        }

        char[] lettresRestantes = lettresDisponibles.clone();
        
        for (char c : mot.toUpperCase().toCharArray()) {
            boolean lettreValide = false;
            for (int i = 0; i < lettresRestantes.length; i++) {
                if (lettresRestantes[i] == c) {
                    lettresRestantes[i] = ' ';
                    lettreValide = true;
                    break;
                }
            }
            if (!lettreValide) {
                return false;
            }
        }

        return dictionnaire.contientMot(mot);
    }

    public String trouverMotLePlusLong() {
        String motLePlusLong = "";
        for (String mot : dictionnaire.getMots()) {
            if (verifierMot(mot) && mot.length() > motLePlusLong.length()) {
                motLePlusLong = mot;
            }
        }
        return motLePlusLong;
    }

    public String getLettresDisponiblesString() {
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < lettresDisponibles.length; i++) {
            sb.append(lettresDisponibles[i]);
            if (i < lettresDisponibles.length - 1) {
                sb.append(", ");
            }
        }
        return sb.toString();
    }
}
