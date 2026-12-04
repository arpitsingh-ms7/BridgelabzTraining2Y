public class SocialMediaFriendConnections {
    static class FriendNode { int id; FriendNode next; FriendNode(int i) { id = i; } }

    static class User {
        int id, age, friendCount; String name; FriendNode friends; User next;
        User(int i, String n, int a) { id = i; name = n; age = a; }
        boolean hasFriend(int fid) { for (FriendNode f = friends; f != null; f = f.next) if (f.id == fid) return true; return false; }
        void addFriendId(int fid) { FriendNode f = new FriendNode(fid); f.next = friends; friends = f; friendCount++; }
        boolean removeFriendId(int fid) {
            if (friends == null) return false;
            if (friends.id == fid) { friends = friends.next; friendCount--; return true; }
            FriendNode p = friends;
            while (p.next != null && p.next.id != fid) p = p.next;
            if (p.next == null) return false;
            p.next = p.next.next; friendCount--; return true;
        }
    }

    private User head;

    public void addUser(int id, String name, int age) {
        User u = new User(id, name, age);
        if (head == null) { head = u; return; }
        User t = head; while (t.next != null) t = t.next; t.next = u;
    }

    public User searchById(int id) { for (User t = head; t != null; t = t.next) if (t.id == id) return t; return null; }
    public User searchByName(String n) { for (User t = head; t != null; t = t.next) if (t.name.equalsIgnoreCase(n)) return t; return null; }

    public boolean addFriendConnection(int a, int b) {
        User x = searchById(a), y = searchById(b);
        if (x == null || y == null || a == b || x.hasFriend(b)) return false;
        x.addFriendId(b); y.addFriendId(a); return true;
    }

    public boolean removeFriendConnection(int a, int b) {
        User x = searchById(a), y = searchById(b);
        if (x == null || y == null) return false;
        boolean r1 = x.removeFriendId(b), r2 = y.removeFriendId(a);
        return r1 && r2;
    }

    public void mutualFriends(int a, int b) {
        User x = searchById(a), y = searchById(b);
        if (x == null || y == null) { System.out.println("User not found."); return; }
        boolean f = false;
        System.out.print("Mutual friends of " + x.name + " & " + y.name + ": ");
        for (FriendNode n = x.friends; n != null; n = n.next)
            if (y.hasFriend(n.id)) { System.out.print(searchById(n.id).name + " "); f = true; }
        System.out.println(f ? "" : "none");
    }

    public void displayFriends(int id) {
        User u = searchById(id);
        if (u == null) { System.out.println("User not found."); return; }
        System.out.print(u.name + "'s friends: ");
        if (u.friends == null) System.out.print("none");
        for (FriendNode n = u.friends; n != null; n = n.next) System.out.print(searchById(n.id).name + " ");
        System.out.println();
    }

    public void countFriends() {
        for (User t = head; t != null; t = t.next) System.out.println(t.name + " (ID " + t.id + ") has " + t.friendCount + " friend(s)");
    }

    public static void main(String[] args) {
        SocialMediaFriendConnections s = new SocialMediaFriendConnections();
        s.addUser(1, "Arpit", 19); s.addUser(2, "Riya", 20); s.addUser(3, "Karan", 19);
        s.addUser(4, "Neha", 21); s.addUser(5, "Aman", 22);
        s.addFriendConnection(1, 2); s.addFriendConnection(1, 3); s.addFriendConnection(4, 2);
        s.addFriendConnection(4, 3); s.addFriendConnection(5, 1);
        s.displayFriends(1);
        s.mutualFriends(1, 4);
        s.countFriends();
        System.out.println("Remove 1-3: " + s.removeFriendConnection(1, 3));
        s.mutualFriends(1, 4);
        User u = s.searchByName("neha");
        System.out.println("Search 'neha': ID " + u.id + ", age " + u.age);
    }
}
