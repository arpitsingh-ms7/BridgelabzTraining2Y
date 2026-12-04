public class MovieManagementSystem {
    static class Movie {
        String title, director; int year; double rating; Movie next, prev;
        Movie(String t, String d, int y, double r) { title = t; director = d; year = y; rating = r; }
        public String toString() { return title + " | " + director + " | " + year + " | " + rating; }
    }

    private Movie head, tail; private int size;

    public void addFirst(String t, String d, int y, double r) {
        Movie m = new Movie(t, d, y, r);
        if (head == null) head = tail = m;
        else { m.next = head; head.prev = m; head = m; }
        size++;
    }

    public void addLast(String t, String d, int y, double r) {
        Movie m = new Movie(t, d, y, r);
        if (tail == null) head = tail = m;
        else { tail.next = m; m.prev = tail; tail = m; }
        size++;
    }

    public void addAt(int pos, String t, String d, int y, double r) { // 1-based
        if (pos <= 1) { addFirst(t, d, y, r); return; }
        if (pos > size) { addLast(t, d, y, r); return; }
        Movie p = head;
        for (int i = 1; i < pos - 1; i++) p = p.next;
        Movie m = new Movie(t, d, y, r);
        m.next = p.next; m.prev = p; p.next.prev = m; p.next = m;
        size++;
    }

    public boolean remove(String title) {
        for (Movie c = head; c != null; c = c.next) {
            if (c.title.equalsIgnoreCase(title)) {
                if (c.prev == null) head = c.next; else c.prev.next = c.next;
                if (c.next == null) tail = c.prev; else c.next.prev = c.prev;
                c.next = c.prev = null; size--;
                return true;
            }
        }
        return false;
    }

    public void searchByDirector(String d) {
        boolean f = false;
        for (Movie c = head; c != null; c = c.next)
            if (c.director.equalsIgnoreCase(d)) { System.out.println(c); f = true; }
        if (!f) System.out.println("No movie by director " + d);
    }

    public void searchByRating(double r) {
        boolean f = false;
        for (Movie c = head; c != null; c = c.next)
            if (c.rating == r) { System.out.println(c); f = true; }
        if (!f) System.out.println("No movie with rating " + r);
    }

    public boolean updateRating(String title, double r) {
        for (Movie c = head; c != null; c = c.next)
            if (c.title.equalsIgnoreCase(title)) { c.rating = r; return true; }
        return false;
    }

    public void displayForward() {
        System.out.println("-- Forward --");
        for (Movie c = head; c != null; c = c.next) System.out.println(c);
    }

    public void displayReverse() {
        System.out.println("-- Reverse --");
        for (Movie c = tail; c != null; c = c.prev) System.out.println(c);
    }

    public static void main(String[] args) {
        MovieManagementSystem s = new MovieManagementSystem();
        s.addLast("Inception", "Christopher Nolan", 2010, 8.8);
        s.addFirst("3 Idiots", "Rajkumar Hirani", 2009, 8.4);
        s.addAt(2, "Interstellar", "Christopher Nolan", 2014, 8.7);
        s.addLast("PK", "Rajkumar Hirani", 2014, 8.1);
        s.displayForward(); s.displayReverse();
        System.out.println("-- Director: Christopher Nolan --"); s.searchByDirector("Christopher Nolan");
        System.out.println("-- Rating 8.1 --"); s.searchByRating(8.1);
        s.updateRating("PK", 8.2);
        System.out.println("Remove Inception: " + s.remove("Inception"));
        s.displayForward(); s.displayReverse();
    }
}
