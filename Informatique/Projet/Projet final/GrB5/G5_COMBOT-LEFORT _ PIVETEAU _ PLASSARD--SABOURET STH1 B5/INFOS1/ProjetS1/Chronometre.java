public class Chronometre {
    private long tempsDebut;
    private long tempsFin;
    private boolean enCours;

    public Chronometre() {
        this.enCours = false;
    }

    public void demarrer() {
        this.tempsDebut = System.currentTimeMillis();
        this.enCours = true;
    }

    public void arreter() {
        this.tempsFin = System.currentTimeMillis();
        this.enCours = false;
    }

    public long getTempsEcoule() {
        if (enCours) {
            return System.currentTimeMillis() - tempsDebut;
        } else {
            return tempsFin - tempsDebut;
        }
    }

    public boolean estEnCours() {
        return enCours;
    }

    public void reinitialiser() {
        this.tempsDebut = 0;
        this.tempsFin = 0;
        this.enCours = false;
    }
}
