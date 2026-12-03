import java.util.*;

class Solution {
    public List<List<String>> solveNQueens(int n) {
        List<List<String>> solutions = new ArrayList<>();
        char[][] board = new char[n][n];
        for (int r = 0; r < n; r++) {
            Arrays.fill(board[r], '.');
        }

        Set<Integer> cols = new HashSet<>();
        Set<Integer> mainDiags = new HashSet<>(); // r - c
        Set<Integer> antiDiags = new HashSet<>(); // r + c

        backtrack(0, n, board, cols, mainDiags, antiDiags, solutions);
        return solutions;
    }

    private void backtrack(
            int row,
            int n,
            char[][] board,
            Set<Integer> cols,
            Set<Integer> mainDiags,
            Set<Integer> antiDiags,
            List<List<String>> solutions) {
        if (row == n) {
            solutions.add(formatBoard(board));
            return;
        }

        for (int col = 0; col < n; col++) {
            int mainDiag = row - col;
            int antiDiag = row + col;

            if (cols.contains(col) || mainDiags.contains(mainDiag) || antiDiags.contains(antiDiag)) {
                continue;
            }

            board[row][col] = 'Q';
            cols.add(col);
            mainDiags.add(mainDiag);
            antiDiags.add(antiDiag);

            backtrack(row + 1, n, board, cols, mainDiags, antiDiags, solutions);

            board[row][col] = '.';
            cols.remove(col);
            mainDiags.remove(mainDiag);
            antiDiags.remove(antiDiag);
        }
    }

    private List<String> formatBoard(char[][] board) {
        List<String> formatted = new ArrayList<>(board.length);
        for (char[] row : board) {
            formatted.add(new String(row));
        }
        return formatted;
    }
}