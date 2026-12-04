import java.util.ArrayDeque;
import java.util.Deque;

// the Invoker: runs commands and keeps the history for undo
public class OrderEditor {
    private final Deque<Command> history = new ArrayDeque<>();   // used as a stack

    public void execute(Command c) {
        c.execute();
        history.push(c);   // save it so we can undo later
        System.out.println("  + " + c.describe());
    }

    public void undo() {
        if (history.isEmpty()) {
            System.out.println("  nothing to undo");
            return;
        }
        Command c = history.pop();   // last command first
        c.undo();
        System.out.println("  - undo: " + c.describe());
    }
}
