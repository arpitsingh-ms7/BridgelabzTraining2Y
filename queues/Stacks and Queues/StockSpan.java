import java.util.*;

public class StockSpan {
    static int[] span(int[] price) {
        int n = price.length;
        int[] res = new int[n];
        Deque<Integer> st = new ArrayDeque<>(); // indices, prices decreasing
        for (int i = 0; i < n; i++) {
            while (!st.isEmpty() && price[st.peek()] <= price[i]) st.pop();
            res[i] = st.isEmpty() ? i + 1 : i - st.peek();
            st.push(i);
        }
        return res;
    }

    public static void main(String[] args) {
        int[] p = {100, 80, 60, 70, 60, 75, 85};
        System.out.println(Arrays.toString(span(p))); // [1, 1, 1, 2, 1, 4, 6]
    }
}
