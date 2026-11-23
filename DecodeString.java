import java.util.ArrayDeque;
import java.util.Deque;

class Solution {
    public String decodeString(String s) {
        Deque<Integer> countStack = new ArrayDeque<>();
        Deque<StringBuilder> stringStack = new ArrayDeque<>();
        
        StringBuilder currentString = new StringBuilder();
        int k = 0;

        for (char ch : s.toCharArray()) {
            if (Character.isDigit(ch)) {
                // Build multi-digit numbers (e.g., "12[a]")
                k = k * 10 + (ch - '0');
            } else if (ch == '[') {
                // Save the current repeat count and accumulated string
                countStack.push(k);
                stringStack.push(currentString);
                
                // Reset for the new inner substring
                currentString = new StringBuilder();
                k = 0;
            } else if (ch == ']') {
                // Pop the previous string and append currentString repeatTimes
                StringBuilder decoded = stringStack.pop();
                int repeatTimes = countStack.pop();
                
                for (int i = 0; i < repeatTimes; i++) {
                    decoded.append(currentString);
                }
                currentString = decoded;
            } else {
                // Regular lowercase letter
                currentString.append(ch);
            }
        }

        return currentString.toString();
    }
}