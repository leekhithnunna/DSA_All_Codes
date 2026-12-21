import java.util.Stack;

public class BalancedParentheses {

    public static boolean isBalanced(String expression) {
        Stack<Character> stack = new Stack<>();

        for (char c : expression.toCharArray()) {
            if (c == '(' || c == '[' || c == '{') {
                stack.push(c);
            } else if (c == ')' && !stack.isEmpty() && stack.peek() == '(') {
                stack.pop();
            } else if (c == ']' && !stack.isEmpty() && stack.peek() == '[') {
                stack.pop();
            } else if (c == '}' && !stack.isEmpty() && stack.peek() == '{') {
                stack.pop();
            } else {
                return false; // Unmatched closing bracket or mismatch
            }
        }

        return stack.isEmpty(); // Stack should be empty for balanced parentheses
    }

    public static void main(String[] args) {
        String expression1 = "{()}[]";
        String expression2 = "{([)]}";

        System.out.println("Is balanced: " + isBalanced(expression1));
        System.out.println("Is balanced: " + isBalanced(expression2));
    }
}
