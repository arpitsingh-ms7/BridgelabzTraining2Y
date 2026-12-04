public class TicketReservationSystem {
    static class Ticket {
        int id, seat; String customer, movie, time; Ticket next;
        Ticket(int i, String c, String m, int s, String t) { id = i; customer = c; movie = m; seat = s; time = t; }
        public String toString() { return "Ticket " + id + " | " + customer + " | " + movie + " | Seat " + seat + " | " + time; }
    }

    private Ticket head, tail; private int count;

    public void addTicket(int id, String customer, String movie, int seat, String time) { // at end
        Ticket t = new Ticket(id, customer, movie, seat, time);
        if (head == null) { head = tail = t; t.next = t; }
        else { tail.next = t; t.next = head; tail = t; }
        count++;
    }

    public boolean remove(int id) {
        if (head == null) return false;
        Ticket prev = tail, cur = head;
        for (int i = 0; i < count; i++) {
            if (cur.id == id) {
                if (count == 1) head = tail = null;
                else { prev.next = cur.next; if (cur == head) head = cur.next; if (cur == tail) tail = prev; }
                count--; return true;
            }
            prev = cur; cur = cur.next;
        }
        return false;
    }

    public void display() {
        if (head == null) { System.out.println("No tickets booked."); return; }
        Ticket t = head;
        do { System.out.println(t); t = t.next; } while (t != head);
    }

    public void searchByCustomer(String name) { search(name, true); }
    public void searchByMovie(String name) { search(name, false); }

    private void search(String key, boolean byCustomer) {
        if (head == null) { System.out.println("No tickets booked."); return; }
        boolean f = false; Ticket t = head;
        do {
            String v = byCustomer ? t.customer : t.movie;
            if (v.equalsIgnoreCase(key)) { System.out.println(t); f = true; }
            t = t.next;
        } while (t != head);
        if (!f) System.out.println("No match for " + key);
    }

    public int totalTickets() { return count; }

    public static void main(String[] args) {
        TicketReservationSystem s = new TicketReservationSystem();
        s.addTicket(1001, "Arpit", "Interstellar", 12, "2026-12-05 18:30");
        s.addTicket(1002, "Riya", "Inception", 7, "2026-12-05 21:00");
        s.addTicket(1003, "Karan", "Interstellar", 13, "2026-12-06 18:30");
        s.display();
        System.out.println("-- Movie: Interstellar --"); s.searchByMovie("Interstellar");
        System.out.println("-- Customer: Riya --"); s.searchByCustomer("Riya");
        System.out.println("Remove 1001: " + s.remove(1001));
        s.display();
        System.out.println("Total tickets: " + s.totalTickets());
    }
}
