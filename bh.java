import java.util.*;

public class bh {
    public static int max(int[] num) {
        Map<Integer, Integer> m = new HashMap<>();
        for (int n : num) {
            m.put(n, m.getOrDefault(n, 0) + 1);
        }

        int max = 0;
        int ans = Integer.MAX_VALUE;

        for (Map.Entry<Integer, Integer> entry : m.entrySet()) {
            int key = entry.getKey();
            int val = entry.getValue();

            if (val > max || (val == max && key < ans)) {
                max = val;
                ans = key;
            }
        }
        return ans;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int[] num = {2, 4, 3, 2, 5, 4};
        System.out.println(max(num));
        sc.close();
    }
}