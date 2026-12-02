import java.util.*;

public class ZeroSumSubarrays {
    static List<int[]> find(int[] a) {
        List<int[]> res = new ArrayList<>();
        Map<Integer, List<Integer>> map = new HashMap<>();
        map.computeIfAbsent(0, k -> new ArrayList<>()).add(-1);
        int sum = 0;
        for (int i = 0; i < a.length; i++) {
            sum += a[i];
            if (map.containsKey(sum))
                for (int start : map.get(sum)) res.add(new int[]{start + 1, i});
            map.computeIfAbsent(sum, k -> new ArrayList<>()).add(i);
        }
        return res;
    }

    public static void main(String[] args) {
        int[] a = {6, 3, -1, -3, 4, -2, 2, 4, 6, -12, -7};
        for (int[] r : find(a)) System.out.println("Subarray from " + r[0] + " to " + r[1]);
    }
}
