package tm;

/**
 * Represents a transition for usage in the <code>TMSimulator</code>
 *
 * @see tm/TMSimulator
 * @author Piper Worsham
 * @author Bradlee Borgholthaus
 */
public class Transition {
    int next, write;
    char move;


    /**
     *
     * Represents a transition for usage in the <code>TMSimulator</code>
     * @param next value to read from tape
     * @param write value to write to tape
     * @param move direction to move on tape
     */
    public Transition(int next, int write, char move) {
        this.next = next;
        this.write = write;
        this.move = move;
    }
}