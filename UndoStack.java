import java.util.Stack;

public class UndoStack {

    private Stack<String> history = new Stack<>();

    public void push(String action) {
        history.push(action);
    }

    public String undo() {
        if (history.isEmpty()) {
            System.out.println("Nothing to undo.");
            return null;
        }
        String last = history.pop();
        System.out.println("Undo: " + last);
        return last;
    }

    public boolean isEmpty() { return history.isEmpty(); }

    public void display() {
        if (history.isEmpty()) { System.out.println("History is empty."); return; }
        Stack<String> temp = (Stack<String>) history.clone();
        int i = 1;
        while (!temp.isEmpty())
            System.out.println("  " + i++ + ". " + temp.pop());
    }
}