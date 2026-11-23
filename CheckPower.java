class Solution {
    public boolean checkPowersOfThree(int n) {
        while (n > 0) {
            // If any digit in base-3 representation is 2, we would need to reuse a power of 3
            if (n % 3 == 2) {
                return false;
            }
            n /= 3;
        }
        return true;
    }
}