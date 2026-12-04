public class StudentRecordManagement {
    static class Student {
        int roll; String name; int age; String grade; Student next;
        Student(int r, String n, int a, String g) { roll = r; name = n; age = a; grade = g; }
        public String toString() { return "Roll: " + roll + ", Name: " + name + ", Age: " + age + ", Grade: " + grade; }
    }

    private Student head;

    public void addFirst(int r, String n, int a, String g) {
        Student s = new Student(r, n, a, g);
        s.next = head; head = s;
    }

    public void addLast(int r, String n, int a, String g) {
        Student s = new Student(r, n, a, g);
        if (head == null) { head = s; return; }
        Student t = head;
        while (t.next != null) t = t.next;
        t.next = s;
    }

    // position is 1-based
    public void addAt(int pos, int r, String n, int a, String g) {
        if (pos <= 1 || head == null) { addFirst(r, n, a, g); return; }
        Student prev = head;
        for (int i = 1; i < pos - 1 && prev.next != null; i++) prev = prev.next;
        Student s = new Student(r, n, a, g);
        s.next = prev.next; prev.next = s;
    }

    public boolean delete(int roll) {
        if (head == null) return false;
        if (head.roll == roll) { Student d = head; head = head.next; d.next = null; return true; }
        Student p = head;
        while (p.next != null && p.next.roll != roll) p = p.next;
        if (p.next == null) return false;
        Student d = p.next; p.next = d.next; d.next = null;
        return true;
    }

    public Student search(int roll) {
        for (Student t = head; t != null; t = t.next) if (t.roll == roll) return t;
        return null;
    }

    public boolean updateGrade(int roll, String grade) {
        Student s = search(roll);
        if (s == null) return false;
        s.grade = grade; return true;
    }

    public void display() {
        if (head == null) { System.out.println("No records."); return; }
        for (Student t = head; t != null; t = t.next) System.out.println(t);
    }

    public static void main(String[] args) {
        StudentRecordManagement l = new StudentRecordManagement();
        l.addLast(2, "Riya", 19, "A");
        l.addFirst(1, "Arpit", 19, "A+");
        l.addLast(4, "Karan", 20, "B");
        l.addAt(3, 3, "Neha", 19, "B+");
        l.display();
        System.out.println("Search 3: " + l.search(3));
        l.updateGrade(4, "A");
        System.out.println("Delete 2: " + l.delete(2));
        System.out.println("Delete 99: " + l.delete(99));
        l.display();
    }
}
