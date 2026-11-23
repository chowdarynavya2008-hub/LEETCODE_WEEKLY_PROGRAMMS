class Solution {
    public int kthGrammar(int n, int k) {
        // Base case: Row 1 always contains a single '0'
        if (n == 1) {
            return 0;
        }

        // Halfway length of the current row (2^(n - 2))
        int mid = 1 << (n - 2);

        if (k <= mid) {
            // First half is identical to the previous row
            return kthGrammar(n - 1, k);
        } else {
            // Second half is the flipped version of the previous row
            return 1 - kthGrammar(n - 1, k - mid);
        }
    }
}