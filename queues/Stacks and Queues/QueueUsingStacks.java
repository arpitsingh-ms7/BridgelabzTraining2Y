import java.util.Stack;

public class QueueUsingStacks {
    private final Stack<Integer> in = new Stack<>();
    private final Stack<Integer> out = new Stack<>();

    public void enqueue(int x) { in.push(x); }

    private void shift() {
        if (out.isEmpty()) while (!in.isEmpty()) out.push(in.pop());
    }

    public int dequeue() {
        shift();
        if (out.isEmpty()) throw new RuntimeException("Queue underflow");
        return out.pop();
    }

    public int peek() {
        shift();
        if (out.isEmpty()) throw new RuntimeException("Queue is empty");
        return out.peek();
    }

    public boolean isEmpty() { return in.isEmpty() && out.isEmpty(); }

    public static void main(String[] args) {
        QueueUsingStacks q = new QueueUsingStacks();
        q.enqueue(1); q.enqueue(2); q.enqueue(3);
        System.out.println(q.dequeue()); // 1
        q.enqueue(4);
        System.out.println(q.dequeue()); // 2
        System.out.println(q.peek());    // 3
    }
}
