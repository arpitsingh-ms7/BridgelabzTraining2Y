public class UndoRedoTextEditor {
    static class State { String text; State prev, next; State(String t) { text = t; } }

    private static final int LIMIT = 10; // max states kept in history
    private State head, current; private int size;

    public UndoRedoTextEditor() { head = current = new State(""); size = 1; }

    // Add a new state after the current one (clears any redo history)
    public void type(String added) {
        current.next = null;
        size = 0;
        for (State s = head; s != null; s = s.next) size++;
        State n = new State(current.text + added);
        n.prev = current; current.next = n; current = n; size++;
        if (size > LIMIT) { head = head.next; head.prev = null; size--; }
    }

    public void undo() {
        if (current.prev == null) { System.out.println("Nothing to undo."); return; }
        current = current.prev;
    }

    public void redo() {
        if (current.next == null) { System.out.println("Nothing to redo."); return; }
        current = current.next;
    }

    public void display() { System.out.println("Current text: \"" + current.text + "\""); }

    public static void main(String[] args) {
        UndoRedoTextEditor e = new UndoRedoTextEditor();
        e.type("Hello"); e.type(" World"); e.type("!");
        e.display();
        e.undo(); e.display();
        e.undo(); e.display();
        e.redo(); e.display();
        e.type(" Java"); e.display();   // redo history cleared
        e.redo();                        // nothing to redo
        for (int i = 1; i <= 12; i++) e.type("." );
        for (int i = 0; i < 15; i++) e.undo();   // history limited to last 10 states
        e.display();
    }
}
