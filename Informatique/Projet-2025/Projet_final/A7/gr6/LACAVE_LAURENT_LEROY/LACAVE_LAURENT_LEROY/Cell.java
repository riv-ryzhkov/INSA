// Cell.java
// Représente une case du plateau et son état

public class Cell {
    // État affichable pour l'adversaire : UNKNOWN (non testé), HIT, MISS
    public enum State { UNKNOWN, HIT, MISS }

    private boolean hasShip; // vrai si un navire occupe la case
    private State state;     // état courant (pour tirs reçus)

    public Cell() {
        this.hasShip = false;
        this.state = State.UNKNOWN;
    }

    public boolean hasShip() { return hasShip; }
    public void placeShip() { this.hasShip = true; }
    public State getState() { return state; }
    public void setState(State s) { this.state = s; }
}
