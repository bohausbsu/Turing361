package tm;

public class Transition {
    int next, write;
    char move;

    public Transition(int next, int write, char move) {
        this.next = next;
        this.write = write;
        this.move = move;
    }
}