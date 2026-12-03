import java.util.HashMap;
import java.util.Map;

class Solution {
    public int findMaxLength(int[] nums) {
        // Maps running balance -> earliest index where this balance occurred
        Map<Integer, Integer> firstSeen = new HashMap<>();
        // Base case: balance 0 is reached before index 0
        firstSeen.put(0, -1);

        int balance = 0;
        int maxLength = 0;

        for (int i = 0; i < nums.length; i++) {
            // Treat 0 as -1 and 1 as +1
            balance += (nums[i] == 1) ? 1 : -1;

            if (firstSeen.containsKey(balance)) {
                int length = i - firstSeen.get(balance);
                if (length > maxLength) {
                    maxLength = length;
                }
            } else {
                // Keep only the earliest index to maximize subarray length
                firstSeen.put(balance, i);
            }
        }

        return maxLength;
    }
}