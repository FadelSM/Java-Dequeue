import java.util.*;

public class test {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        Deque<Integer> deque = new ArrayDeque<>();
        int n = in.nextInt();
        int m = in.nextInt();

        int[] arr = new int[n];
        for (int i = 0; i < n; i++) {
            arr[i] = in.nextInt();
        }

        Map<Integer, Integer> freq = new HashMap<>();
        int maxUnique = 0;

        // Initialize the first window
        for (int i = 0; i < m; i++) {
            int val = arr[i];
            if (freq.containsKey(val)) {
                freq.put(val, freq.get(val) + 1);
            } else {
                freq.put(val, 1);
            }
        }
        maxUnique = freq.size();

        // Slide the window
        for (int i = m; i < n; i++) {
            // Remove the element leaving the window
            int left = arr[i - m];
            int countLeft = freq.get(left) - 1;
            if (countLeft == 0) {
                freq.remove(left);
            } else {
                freq.put(left, countLeft);
            }

            // Add the new element entering the window
            int right = arr[i];
            if (freq.containsKey(right)) {
                freq.put(right, freq.get(right) + 1);
            } else {
                freq.put(right, 1);
            }

            // Update max unique count
            if (freq.size() > maxUnique) {
                maxUnique = freq.size();
            }
        }

        System.out.println(maxUnique);
        in.close();
    }
}
