public class LibraryManagementSystem {
    static class Book {
        String title, author, genre; int id; boolean available = true; Book next, prev;
        Book(String t, String a, String g, int i) { title = t; author = a; genre = g; id = i; }
        public String toString() {
            return "ID: " + id + " | " + title + " | " + author + " | " + genre + " | " + (available ? "Available" : "Issued");
        }
    }

    private Book head, tail; private int count;

    public void addFirst(String t, String a, String g, int i) {
        Book b = new Book(t, a, g, i);
        if (head == null) head = tail = b; else { b.next = head; head.prev = b; head = b; }
        count++;
    }

    public void addLast(String t, String a, String g, int i) {
        Book b = new Book(t, a, g, i);
        if (tail == null) head = tail = b; else { tail.next = b; b.prev = tail; tail = b; }
        count++;
    }

    public void addAt(int pos, String t, String a, String g, int i) { // 1-based
        if (pos <= 1) { addFirst(t, a, g, i); return; }
        if (pos > count) { addLast(t, a, g, i); return; }
        Book p = head;
        for (int k = 1; k < pos - 1; k++) p = p.next;
        Book b = new Book(t, a, g, i);
        b.next = p.next; b.prev = p; p.next.prev = b; p.next = b; count++;
    }

    public boolean remove(int id) {
        for (Book c = head; c != null; c = c.next) {
            if (c.id == id) {
                if (c.prev == null) head = c.next; else c.prev.next = c.next;
                if (c.next == null) tail = c.prev; else c.next.prev = c.prev;
                c.next = c.prev = null; count--; return true;
            }
        }
        return false;
    }

    public void searchByTitle(String t) {
        boolean f = false;
        for (Book c = head; c != null; c = c.next) if (c.title.equalsIgnoreCase(t)) { System.out.println(c); f = true; }
        if (!f) System.out.println("No book titled " + t);
    }

    public void searchByAuthor(String a) {
        boolean f = false;
        for (Book c = head; c != null; c = c.next) if (c.author.equalsIgnoreCase(a)) { System.out.println(c); f = true; }
        if (!f) System.out.println("No book by " + a);
    }

    public boolean updateAvailability(int id, boolean status) {
        for (Book c = head; c != null; c = c.next) if (c.id == id) { c.available = status; return true; }
        return false;
    }

    public void displayForward() { System.out.println("-- Forward --"); for (Book c = head; c != null; c = c.next) System.out.println(c); }
    public void displayReverse() { System.out.println("-- Reverse --"); for (Book c = tail; c != null; c = c.prev) System.out.println(c); }
    public int totalBooks() { return count; }

    public static void main(String[] args) {
        LibraryManagementSystem lib = new LibraryManagementSystem();
        lib.addLast("Clean Code", "Robert Martin", "Programming", 1);
        lib.addLast("Wings of Fire", "A.P.J. Abdul Kalam", "Biography", 2);
        lib.addFirst("Introduction to Algorithms", "Thomas Cormen", "Computer Science", 3);
        lib.addAt(2, "The Alchemist", "Paulo Coelho", "Fiction", 4);
        lib.displayForward(); lib.displayReverse();
        lib.searchByAuthor("Paulo Coelho"); lib.searchByTitle("Clean Code");
        lib.updateAvailability(2, false);
        System.out.println("Remove 1: " + lib.remove(1));
        lib.displayForward();
        System.out.println("Total books: " + lib.totalBooks());
    }
}
