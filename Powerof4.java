class Solution {
    public boolean isPowerOfFour(int n) {
        // 1. Must be positive
        // 2. Must be a power of two (only one '1' bit in binary)
        // 3. The single '1' bit must sit at an even position (0, 2, 4, 6...)
        return n > 0 && (n & (n - 1)) == 0 && (n & 0x55555555) != 0;
    }
}