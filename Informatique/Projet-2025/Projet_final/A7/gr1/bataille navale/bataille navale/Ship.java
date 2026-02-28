public class Ship {

    private int size;   // taille du navire
    private int hits;   // coups reçus

    // initialisation

    public void init(int size) {
        this.size = size;
        this.hits = 0;
    }

    public int getSize() {
        return size;
    }

    // dégats

    public void hit() {
        hits++;
    }

    public boolean isSunk() {
        return hits >= size;
    }
}



