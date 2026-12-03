class Solution {
    public int findTheWinner(int n, int k) {
        int winner = 0; // 0-indexed position for n = 1
        
        for (int i = 2; i <= n; i++) {
            winner = (winner + k) % i;
        }
        
        return winner + 1; // Convert back to 1-indexed
    }
}