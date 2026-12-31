class Solution {
    private static final int[][] DIRS = {{1, 0}, {-1, 0}, {0, 1}, {0, -1}};

    public boolean exist(char[][] board, String word) {
        int m = board.length;
        int n = board[0].length;

        // Pruning: check character counts before starting DFS
        int[] freq = new int[128];
        for (int r = 0; r < m; r++) {
            for (int c = 0; c < n; c++) {
                freq[board[r][c]]++;
            }
        }
        for (int i = 0; i < word.length(); i++) {
            if (--freq[word.charAt(i)] < 0) {
                return false;
            }
        }

        // Pruning: reverse word if the tail is rarer than the head
        if (freq[word.charAt(word.length() - 1)] < freq[word.charAt(0)]) {
            word = new StringBuilder(word).reverse().toString();
        }

        for (int r = 0; r < m; r++) {
            for (int c = 0; c < n; c++) {
                if (board[r][c] == word.charAt(0) && dfs(board, word, r, c, 0)) {
                    return true;
                }
            }
        }
        return false;
    }

    private boolean dfs(char[][] board, String word, int r, int c, int idx) {
        if (idx == word.length() - 1) {
            return true;
        }

        char saved = board[r][c];
        board[r][c] = '#'; // Mark visited without extra boolean grid

        for (int[] d : DIRS) {
            int nr = r + d[0];
            int nc = c + d[1];
            if (nr >= 0 && nr < board.length && nc >= 0 && nc < board[0].length
                    && board[nr][nc] == word.charAt(idx + 1)) {
                if (dfs(board, word, nr, nc, idx + 1)) {
                    board[r][c] = saved;
                    return true;
                }
            }
        }

        board[r][c] = saved; // Restore on backtrack
        return false;
    }
}