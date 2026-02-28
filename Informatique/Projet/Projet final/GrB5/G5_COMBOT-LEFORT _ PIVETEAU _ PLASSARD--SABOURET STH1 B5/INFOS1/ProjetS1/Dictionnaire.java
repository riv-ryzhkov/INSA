import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.HashSet;
import java.util.Set;

public class Dictionnaire {
    private Set<String> mots;

    public Dictionnaire() {
        this.mots = new HashSet<>();
        chargerDictionnaire();
    }

    private void chargerDictionnaire() {
        String cheminFichier = "dictionnaire.txt";
        try (BufferedReader lecteur = new BufferedReader(new FileReader(cheminFichier))) {
            String ligne;
            while ((ligne = lecteur.readLine()) != null) {
                mots.add(ligne.trim().toLowerCase());
            }
            System.out.println("Dictionnaire chargé avec " + mots.size() + " mots.");
        } catch (IOException e) {
            System.err.println("Erreur lors du chargement du dictionnaire : " + e.getMessage());
            System.err.println("Chemin du fichier : " + cheminFichier);
        }
    }

    public boolean contientMot(String mot) {
        return mots.contains(mot.toLowerCase());
    }

    public int getNombreMots() {
        return mots.size();
    }

    public Set<String> getMots() {
        return new HashSet<>(mots);
    }
}
