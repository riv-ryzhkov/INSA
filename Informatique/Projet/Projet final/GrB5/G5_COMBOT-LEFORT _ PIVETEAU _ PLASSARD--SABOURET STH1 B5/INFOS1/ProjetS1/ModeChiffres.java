import java.util.Random;

public class ModeChiffres {
    private int nombreCible;
    private int[] nombresDisponibles;
    private Random random;

    public ModeChiffres() {
        this.nombresDisponibles = new int[6];
        this.random = new Random();
    }

    public void genererNombres() {
        // Générer le nombre cible entre 101 et 999
        this.nombreCible = random.nextInt(899) + 101;

        // Générer les 6 nombres disponibles
        int[] grandsNombres = {25, 50, 75, 100};
        for (int i = 0; i < 6; i++) {
            if (i < 2) {
                // 2 grands nombres parmi 25, 50, 75, 100
                this.nombresDisponibles[i] = grandsNombres[random.nextInt(4)];
            } else {
                // 4 petits nombres entre 1 et 10
                this.nombresDisponibles[i] = random.nextInt(10) + 1;
            }
        }
    }

    public int[] getNombresDisponibles() {
        return this.nombresDisponibles;
    }

    public int calculerPoints(int resultatJoueur) {
        int ecart = Math.abs(nombreCible - resultatJoueur);
        return Math.max(0, 10 - ecart);
    }

    public boolean verifierCalcul(String calcul, int resultat) {
        String[] elements = calcul.split(" ");
        if (elements.length != 3) {
            return false;
        }

        try {
            int nombre1 = Integer.parseInt(elements[0]);
            int nombre2 = Integer.parseInt(elements[2]);
            String operateur = elements[1];

            // Vérifier si les nombres sont disponibles
            if (!contientNombre(nombre1) || !contientNombre(nombre2)) {
                return false;
            }

            // Vérifier si l'opération est valide
            switch (operateur) {
                case "+": return (nombre1 + nombre2) == resultat;
                case "-": return (nombre1 - nombre2) == resultat;
                case "*": return (nombre1 * nombre2) == resultat;
                case "/": 
                    if (nombre2 == 0) return false;
                    return (nombre1 / nombre2) == resultat;
                default: return false;
            }
        } catch (NumberFormatException e) {
            return false;
        }
    }

    private boolean contientNombre(int nombre) {
        for (int i = 0; i < nombresDisponibles.length; i++) {
            if (nombresDisponibles[i] == nombre) {
                return true;
            }
        }
        return false;
    }

    public int getNombreCible() {
        return this.nombreCible;
    }

    public String getNombresDisponiblesString() {
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < 6; i++) {
            sb.append(this.nombresDisponibles[i]);
            if (i < 5) sb.append(", ");
        }
        return sb.toString();
    }
}
