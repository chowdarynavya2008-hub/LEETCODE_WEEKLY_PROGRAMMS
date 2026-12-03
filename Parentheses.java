import java.util.ArrayList;
import java.util.List;

class Solution {
    public List<String> generateParenthesis(int n) {
        List<String> result = new ArrayList<>();
        backtrack(n, 0, 0, new StringBuilder(), result);
        return result;
    }

    private void backtrack(int n, int open, int close, StringBuilder current, List<String> result) {
        // Each pair adds 2 characters, so a complete valid string has length 2 * n
        if (current.length() == n * 2) {
            result.add(current.toString());
            return;
        }

        // Branch 1: We can place '(' as long as we haven't used all n opening brackets
        if (open < n) {
            current.append('(');
            backtrack(n, open + 1, close, current, result);
            current.deleteCharAt(current.length() - 1);
        }

        // Branch 2: We can place ')' only if it won't leave more ')' than '('
        if (close < open) {
            current.append(')');
            backtrack(n, open, close + 1, current, result);
            current.deleteCharAt(current.length() - 1);
        }
    }
}