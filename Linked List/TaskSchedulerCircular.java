public class TaskSchedulerCircular {
    static class Task {
        int id; String name; int priority; String due; Task next;
        Task(int i, String n, int p, String d) { id = i; name = n; priority = p; due = d; }
        public String toString() { return "ID: " + id + ", " + name + ", Priority: " + priority + ", Due: " + due; }
    }

    private Task head, tail, current; private int size;

    private void addFirstNode(Task n) { head = tail = current = n; n.next = n; }

    public void addFirst(int i, String nm, int p, String d) {
        Task n = new Task(i, nm, p, d);
        if (head == null) addFirstNode(n);
        else { n.next = head; head = n; tail.next = head; }
        size++;
    }

    public void addLast(int i, String nm, int p, String d) {
        Task n = new Task(i, nm, p, d);
        if (head == null) addFirstNode(n);
        else { tail.next = n; n.next = head; tail = n; }
        size++;
    }

    public void addAt(int pos, int i, String nm, int p, String d) { // 1-based
        if (pos <= 1) { addFirst(i, nm, p, d); return; }
        if (pos > size) { addLast(i, nm, p, d); return; }
        Task prev = head;
        for (int k = 1; k < pos - 1; k++) prev = prev.next;
        Task n = new Task(i, nm, p, d);
        n.next = prev.next; prev.next = n; size++;
    }

    public boolean remove(int id) {
        if (head == null) return false;
        Task prev = tail, cur = head;
        for (int k = 0; k < size; k++) { // stop after one full cycle
            if (cur.id == id) {
                if (size == 1) head = tail = current = null;
                else {
                    prev.next = cur.next;
                    if (cur == head) head = cur.next;
                    if (cur == tail) tail = prev;
                    if (cur == current) current = cur.next;
                }
                size--; return true;
            }
            prev = cur; cur = cur.next;
        }
        return false;
    }

    public void viewCurrent() {
        System.out.println(current == null ? "No tasks." : "Current task -> " + current);
    }

    public void moveNext() { if (current != null) current = current.next; }

    public void display() {
        if (head == null) { System.out.println("No tasks."); return; }
        Task t = head;
        do { System.out.println(t); t = t.next; } while (t != head);
    }

    public void searchByPriority(int p) {
        if (head == null) return;
        boolean f = false; Task t = head;
        do { if (t.priority == p) { System.out.println(t); f = true; } t = t.next; } while (t != head);
        if (!f) System.out.println("No task with priority " + p);
    }

    public static void main(String[] args) {
        TaskSchedulerCircular s = new TaskSchedulerCircular();
        s.addLast(1, "Write report", 2, "2026-12-10");
        s.addLast(2, "Submit assignment", 1, "2026-12-08");
        s.addFirst(3, "Revise DSA", 1, "2026-12-07");
        s.addAt(2, 4, "Gym", 3, "2026-12-06");
        s.display();
        s.viewCurrent(); s.moveNext(); s.viewCurrent(); s.moveNext(); s.moveNext(); s.moveNext(); s.viewCurrent();
        System.out.println("-- Priority 1 --"); s.searchByPriority(1);
        System.out.println("Remove 3: " + s.remove(3));
        s.display();
    }
}
