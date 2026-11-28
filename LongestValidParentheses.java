import java.util.Stack;

public class LongestValidParentheses {

    public static int longestValidParentheses(String s) {
        if (s == null || s.length() < 2) {
            return 0;
        }

        int maxLen = 0;
        Stack<Integer> stack = new Stack<>();
        stack.push(-1);

        for (int i = 0; i < s.length(); i++) {
            if (s.charAt(i) == '(') {
                stack.push(i);
            } else {
                stack.pop();
                if (stack.isEmpty()) {
                    stack.push(i);
                } else {
                    maxLen = Math.max(maxLen, i - stack.peek());
                }
            }
        }

        return maxLen;
    }

    public static void main(String[] args) {
        System.out.println("Example 1 (\"(()\"): " + longestValidParentheses("(()"));       // Expected: 2
        System.out.println("Example 2 (\")()())\"): " + longestValidParentheses(")()())")); // Expected: 4
        System.out.println("Example 3 (\"\"): " + longestValidParentheses(""));             // Expected: 0
    }
}