import java.util.*;

public class PairWithGivenSum {
    static boolean hasPair(int[] a, int target) {
        Set<Integer> seen = new HashSet<>();
        for (int x : a) {
            if (seen.contains(target - x)) return true;
            seen.add(x);
        }
        return false;
    }

    public static void main(String[] args) {
        int[] a = {8, 4, 2, 11, 7};
        System.out.println(hasPair(a, 15)); // true (8+7)
        System.out.println(hasPair(a, 100)); // false
    }
}
