import java.util.HashMap;
import java.util.Map;
public class LongestSubarraySumK {
    static int longestSubarray(int[] arr, int K) {
        Map<Integer, Integer> map = new HashMap<>();
        int sum = 0, maxLen = 0;

        for (int i = 0; i < arr.length; i++) {
            sum += arr[i];

            if (sum == K) maxLen = i + 1;

            if (!map.containsKey(sum)) map.put(sum, i);

            if (map.containsKey(sum - K)) {
                maxLen = Math.max(maxLen, i - map.get(sum - K));
            }
        }

        return maxLen;
    }

    public static void main(String[] args) {
        int[] arr = {1, 2, 3, 1, 1, 1, 1};
        int K =9;
        System.out.println("Longest subarray length: " + longestSubarray(arr, K)); // Output: 3
    }
}
