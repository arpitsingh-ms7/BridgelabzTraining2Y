import java.util.Stack;

public class SortStackRecursion {
    static void sort(Stack<Integer> s) {
        if (s.isEmpty()) return;
        int top = s.pop();
        sort(s);
        insertSorted(s, top);
    }

    static void insertSorted(Stack<Integer> s, int x) {
        if (s.isEmpty() || s.peek() <= x) { s.push(x); return; }
        int t = s.pop();
        insertSorted(s, x);
        s.push(t);
    }

    public static void main(String[] args) {
        Stack<Integer> s = new Stack<>();
        for (int x : new int[]{30, -5, 18, 14, -3}) s.push(x);
        sort(s);
        System.out.println(s); // [-5, -3, 14, 18, 30] (top is largest)
    }
}
