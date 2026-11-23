import java.util.ArrayDeque;
import java.util.Deque;

class Solution {
    public boolean parseBoolExpr(String expression) {
        Deque<Character> stack = new ArrayDeque<>();

        for (char ch : expression.toCharArray()) {
            if (ch == ',' || ch == '(') {
                // Commas and opening parentheses aren't needed on the stack
                continue;
            }

            if (ch == ')') {
                boolean hasTrue = false;
                boolean hasFalse = false;

                // Pop all boolean values belonging to the current sub-expression
                while (stack.peek() == 't' || stack.peek() == 'f') {
                    char val = stack.pop();
                    if (val == 't') hasTrue = true;
                    if (val == 'f') hasFalse = true;
                }

                // Pop the operator (!, &, or |) immediately preceding those values
                char op = stack.pop();

                if (op == '!') {
                    stack.push(hasTrue ? 'f' : 't');
                } else if (op == '&') {
                    stack.push(hasFalse ? 'f' : 't');
                } else if (op == '|') {
                    stack.push(hasTrue ? 't' : 'f');
                }
            } else {
                // Push operators ('!', '&', '|') and literals ('t', 'f')
                stack.push(ch);
            }
        }

        return stack.peek() == 't';
    }
}