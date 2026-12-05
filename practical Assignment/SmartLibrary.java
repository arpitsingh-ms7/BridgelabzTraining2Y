public class SmartLibrary {

    public static BookNode removeDuplicates(BookNode head) {
        BookNode curr = head;
        while (curr != null && curr.next != null) {
            if (curr.data.bookId == curr.next.data.bookId) {
                curr.next = curr.next.next;
            } else {
                curr = curr.next;
            }
        }
        return head;
    }

    public static int searchByTitleRecursive(BookNode head, String query) {
        if (head == null) {
            return 0;
        }
        int count = 0;
        if (head.data.title.toLowerCase().contains(query.toLowerCase())) {
            System.out.println("Found: " + head.data);
            count = 1;
        }
        return count + searchByTitleRecursive(head.next, query);
    }

    private static void printCatalog(BookNode head) {
        System.out.println("Unique Catalog:");
        for (BookNode c = head; c != null; c = c.next) {
            System.out.print(c.data + " -> ");
        }
        System.out.println("null");
    }

    public static void main(String[] args) {
        Book b101 = new Book(101, "Data Structures", "Mark", 400.0);
        Book b101dup = new Book(101, "Data Structures", "Mark", 400.0);
        Book b102 = new Book(102, "Java Basics", "James", 300.0);
        Book b103 = new Book(103, "Python Guide", "Guido", 600.0);
        Book b104 = new Book(104, "Database Systems", "Raghu", 500.0);
        Book b105 = new Book(105, "Computer Networks", "Andrew", 700.0);

        BookNode head = new BookNode(b101);
        head.next = new BookNode(b101dup);
        head.next.next = new BookNode(b102);
        head.next.next.next = new BookNode(b103);
        head.next.next.next.next = new BookNode(b104);
        head.next.next.next.next.next = new BookNode(b105);

        System.out.println("=== Task 1: Remove Duplicates (SLL) ===");
        head = removeDuplicates(head);
        printCatalog(head);

        System.out.println("\n=== Task 2: Recursive Search ===");
        System.out.println("Recursive Search Results for 'data':");
        int total = searchByTitleRecursive(head, "data");
        System.out.println("Total Matches Found: " + total);

        System.out.println("\n=== Task 3: Browsing History (DLL) ===");
        ReadingHistory history = new ReadingHistory();
        history.addHistory(b101);
        history.addHistory(b102);
        history.addHistory(b104);
        history.removeHistory(102);
        history.displayForward();
        history.displayBackward();

        System.out.println("\n=== Task 4: Return Drop-Box (Stack) ===");
        ReturnStack dropBox = new ReturnStack();
        dropBox.returnBook(b101);
        dropBox.returnBook(b103);
        dropBox.returnBook(b105);
        System.out.println("Top of Drop-Box: " + dropBox.peekTopReturn());
        System.out.println("Processed Return: " + dropBox.processReturn());
        System.out.println("Next Top of Drop-Box: " + dropBox.peekTopReturn());

        System.out.println("\n=== Task 5: Reservation Waitlist (Queue) ===");
        ReservationQueue waitlist = new ReservationQueue();
        waitlist.joinWaitlist("Aarav");
        waitlist.joinWaitlist("Priya");
        waitlist.joinWaitlist("Rohan");
        System.out.println("Allocated book to: " + waitlist.allocateBook());
        waitlist.displayWaitlist();
    }
}

class Book {
    int bookId;
    String title;
    String author;
    double price;

    public Book(int bookId, String title, String author, double price) {
        this.bookId = bookId;
        this.title = title;
        this.author = author;
        this.price = price;
    }

    @Override
    public String toString() {
        return "[" + bookId + "] " + title + " (Rs. " + price + ")";
    }
}

class BookNode {
    Book data;
    BookNode next;

    public BookNode(Book data) {
        this.data = data;
        this.next = null;
    }
}

class HistoryNode {
    Book data;
    HistoryNode prev;
    HistoryNode next;

    public HistoryNode(Book data) {
        this.data = data;
        this.prev = null;
        this.next = null;
    }
}

class ReadingHistory {
    private HistoryNode head;
    private HistoryNode tail;

    public void addHistory(Book book) {
        HistoryNode node = new HistoryNode(book);
        if (head == null) {
            head = tail = node;
        } else {
            tail.next = node;
            node.prev = tail;
            tail = node;
        }
    }

    public boolean removeHistory(int bookId) {
        HistoryNode curr = head;
        while (curr != null && curr.data.bookId != bookId) {
            curr = curr.next;
        }
        if (curr == null) {
            return false;
        }

        if (curr.prev == null) {
            head = curr.next;
        } else {
            curr.prev.next = curr.next;
        }

        if (curr.next == null) {
            tail = curr.prev;
        } else {
            curr.next.prev = curr.prev;
        }
        return true;
    }

    public void displayForward() {
        System.out.print("History (Forward): ");
        if (head == null) {
            System.out.println("(empty)");
            return;
        }
        for (HistoryNode c = head; c != null; c = c.next) {
            System.out.print(label(c.data));
            if (c.next != null) System.out.print(" <-> ");
        }
        System.out.println();
    }

    public void displayBackward() {
        System.out.print("History (Backward): ");
        if (tail == null) {
            System.out.println("(empty)");
            return;
        }
        for (HistoryNode c = tail; c != null; c = c.prev) {
            System.out.print(label(c.data));
            if (c.prev != null) System.out.print(" <-> ");
        }
        System.out.println();
    }

    private String label(Book b) {
        return "[" + b.bookId + "] " + b.title;
    }
}

class ReturnStack {
    private static class Node {
        Book data;
        Node next;
        Node(Book data) { this.data = data; }
    }

    private Node top;

    public void returnBook(Book book) {
        Node node = new Node(book);
        node.next = top;
        top = node;
    }

    public Book processReturn() {
        if (top == null) {
            System.out.println("Drop-box is empty");
            return null;
        }
        Book b = top.data;
        top = top.next;
        return b;
    }

    public Book peekTopReturn() {
        return (top == null) ? null : top.data;
    }
}

class ReservationQueue {
    private static class Node {
        String name;
        Node next;
        Node(String name) { this.name = name; }
    }

    private Node front;
    private Node rear;

    public void joinWaitlist(String studentName) {
        Node node = new Node(studentName);
        if (rear == null) {
            front = rear = node;
        } else {
            rear.next = node;
            rear = node;
        }
    }

    public String allocateBook() {
        if (front == null) {
            return null;
        }
        String name = front.name;
        front = front.next;
        if (front == null) {
            rear = null;
        }
        return name;
    }

    public void displayWaitlist() {
        System.out.print("Current Waitlist: ");
        if (front == null) {
            System.out.println("(empty)");
            return;
        }
        for (Node c = front; c != null; c = c.next) {
            System.out.print(c.name);
            if (c.next != null) System.out.print(" -> ");
        }
        System.out.println();
    }
}
