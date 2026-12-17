import java.util.Stack;

class Solution {
    public static String postToInfix(String s) {
        Stack<String> stack = new Stack<>();

        for (char ch : s.toCharArray()) {
            if (Character.isLetterOrDigit(ch)) {
                stack.push(String.valueOf(ch));
            } 
            else {
                String op2 = stack.pop(); // Top element is the second/right operand
                String op1 = stack.pop(); // Second element is the first/left operand

                String combined = "(" + op1 + ch + op2 + ")";
                stack.push(combined);
            }
        }

        // The final result is the only item left in the stack
        return stack.peek();
    }
}
