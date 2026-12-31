class Solution {
    private final int[] rows = new int[9];
    private final int[] cols = new int[9];
    private final int[] boxes = new int[9];

    public void solveSudoku(char[][] board) {
        for (int r = 0; r < 9; r++) {
            for (int c = 0; c < 9; c++) {
                char ch = board[r][c];
                if (ch != '.') {
                    int bit = 1 << (ch - '1');
                    int b = (r / 3) * 3 + (c / 3);
                    rows[r] |= bit;
                    cols[c] |= bit;
                    boxes[b] |= bit;
                }
            }
        }
        backtrack(board, 0, 0);
    }

    private boolean backtrack(char[][] board, int r, int c) {
        if (r == 9) {
            return true;
        }
        if (c == 9) {
            return backtrack(board, r + 1, 0);
        }
        if (board[r][c] != '.') {
            return backtrack(board, r, c + 1);
        }

        int b = (r / 3) * 3 + (c / 3);
        int used = rows[r] | cols[c] | boxes[b];

        for (int d = 0; d < 9; d++) {
            int bit = 1 << d;
            if ((used & bit) != 0) {
                continue;
            }

            board[r][c] = (char) ('1' + d);
            rows[r] |= bit;
            cols[c] |= bit;
            boxes[b] |= bit;

            if (backtrack(board, r, c + 1)) {
                return true;
            }

            // Undo state on backtrack
            board[r][c] = '.';
            rows[r] ^= bit;
            cols[c] ^= bit;
            boxes[b] ^= bit;
        }

        return false;
    }
}