import java.util.*;

public class CircularTour {
    // Queue simulation: drop pumps from the front while surplus goes negative.
    static int startPoint(int[] petrol, int[] dist) {
        int n = petrol.length;
        Queue<Integer> q = new LinkedList<>();
        int surplus = 0, count = 0, next = 0, tried = 0;
        while (tried < 2 * n) {
            while (surplus < 0 && q.size() > 1) {
                int s = q.poll();
                surplus -= petrol[s] - dist[s];
                count--;
            }
            if (surplus < 0) { q.clear(); surplus = 0; count = 0; }
            q.offer(next);
            surplus += petrol[next] - dist[next];
            count++;
            next = (next + 1) % n;
            tried++;
            if (count == n && surplus >= 0) return q.peek();
        }
        return -1;
    }

    public static void main(String[] args) {
        int[] petrol = {4, 6, 7, 4};
        int[] dist   = {6, 5, 3, 5};
        System.out.println("Start at pump: " + startPoint(petrol, dist)); // 1
    }
}
