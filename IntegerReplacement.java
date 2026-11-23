class Solution {
    public int integerReplacement(int n) {
        long num = n; // Use long to prevent overflow when n = 2^31 - 1
        int operations = 0;

        while (num != 1) {
            if ((num & 1) == 0) {
                // Even: divide by 2
                num >>= 1;
            } else {
                // Odd: check the last two bits (num % 4)
                // Special case: 3 -> 2 -> 1 (2 steps) beats 3 -> 4 -> 2 -> 1 (3 steps)
                if (num == 3 || (num & 3) == 1) {
                    num--;
                } else {
                    // (num & 3) == 3 (ends in binary ...11): adding 1 clears multiple trailing 1s
                    num++;
                }
            }
            operations++;
        }

        return operations;
    }
}