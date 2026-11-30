class Solution {
    public String removeKdigits(String num, int k) {
        Stack<Character> stack = new Stack<>();

        for (char ch : num.toCharArray()) {
            while (!stack.isEmpty() && k > 0 && stack.peek() > ch) {
                stack.pop();
                k -= 1;
            }
            stack.push(ch);
        }

        while (k > 0 && !stack.isEmpty()) {
            stack.pop();
            k -= 1;
        }

        if (stack.isEmpty())
            return "0";

        StringBuilder res = new StringBuilder();

        while (!stack.isEmpty())
            res.append(stack.pop());

        while (res.length() > 0 && res.charAt(res.length() - 1) == '0')
            res.deleteCharAt(res.length() - 1);

        if (res.length() == 0)
            return "0";

        return res.reverse().toString();
    }
}