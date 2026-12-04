import java.util.Comparator;

public class InventoryManagementSystem {
    static class Item {
        String name; int id, qty; double price; Item next;
        Item(String n, int i, int q, double p) { name = n; id = i; qty = q; price = p; }
        public String toString() { return "ID: " + id + ", " + name + ", Qty: " + qty + ", Price: " + price; }
    }

    private Item head;

    public void addFirst(String n, int i, int q, double p) { Item x = new Item(n, i, q, p); x.next = head; head = x; }

    public void addLast(String n, int i, int q, double p) {
        Item x = new Item(n, i, q, p);
        if (head == null) { head = x; return; }
        Item t = head; while (t.next != null) t = t.next; t.next = x;
    }

    public void addAt(int pos, String n, int i, int q, double p) { // 1-based
        if (pos <= 1 || head == null) { addFirst(n, i, q, p); return; }
        Item prev = head;
        for (int k = 1; k < pos - 1 && prev.next != null; k++) prev = prev.next;
        Item x = new Item(n, i, q, p); x.next = prev.next; prev.next = x;
    }

    public boolean remove(int id) {
        if (head == null) return false;
        if (head.id == id) { head = head.next; return true; }
        Item p = head;
        while (p.next != null && p.next.id != id) p = p.next;
        if (p.next == null) return false;
        p.next = p.next.next; return true;
    }

    public boolean updateQuantity(int id, int q) {
        Item x = searchById(id);
        if (x == null) return false;
        x.qty = q; return true;
    }

    public Item searchById(int id) { for (Item t = head; t != null; t = t.next) if (t.id == id) return t; return null; }

    public Item searchByName(String n) { for (Item t = head; t != null; t = t.next) if (t.name.equalsIgnoreCase(n)) return t; return null; }

    public double totalValue() { double s = 0; for (Item t = head; t != null; t = t.next) s += t.price * t.qty; return s; }

    // Merge sort on the linked list
    public void sortByName(boolean asc) { head = mergeSort(head, byName(asc)); }
    public void sortByPrice(boolean asc) { head = mergeSort(head, byPrice(asc)); }

    private Comparator<Item> byName(boolean asc) {
        Comparator<Item> c = (a, b) -> a.name.compareToIgnoreCase(b.name); return asc ? c : c.reversed();
    }
    private Comparator<Item> byPrice(boolean asc) {
        Comparator<Item> c = (a, b) -> Double.compare(a.price, b.price); return asc ? c : c.reversed();
    }

    private Item mergeSort(Item h, Comparator<Item> c) {
        if (h == null || h.next == null) return h;
        Item slow = h, fast = h.next;
        while (fast != null && fast.next != null) { slow = slow.next; fast = fast.next.next; }
        Item second = slow.next; slow.next = null;
        return merge(mergeSort(h, c), mergeSort(second, c), c);
    }

    private Item merge(Item a, Item b, Comparator<Item> c) {
        Item dummy = new Item("", 0, 0, 0), t = dummy;
        while (a != null && b != null) {
            if (c.compare(a, b) <= 0) { t.next = a; a = a.next; } else { t.next = b; b = b.next; }
            t = t.next;
        }
        t.next = (a != null) ? a : b;
        return dummy.next;
    }

    public void display() {
        if (head == null) { System.out.println("Inventory empty."); return; }
        for (Item t = head; t != null; t = t.next) System.out.println(t);
    }

    public static void main(String[] args) {
        InventoryManagementSystem inv = new InventoryManagementSystem();
        inv.addLast("Keyboard", 101, 10, 750.0);
        inv.addLast("Mouse", 102, 25, 350.0);
        inv.addFirst("Monitor", 103, 5, 8500.0);
        inv.addAt(2, "Cable", 104, 50, 120.0);
        inv.display();
        inv.updateQuantity(102, 30);
        System.out.println("Search 'Mouse': " + inv.searchByName("mouse"));
        System.out.println("Total value: " + inv.totalValue());
        System.out.println("-- Sorted by name (asc) --"); inv.sortByName(true); inv.display();
        System.out.println("-- Sorted by price (desc) --"); inv.sortByPrice(false); inv.display();
        System.out.println("Remove 101: " + inv.remove(101));
        inv.display();
    }
}
