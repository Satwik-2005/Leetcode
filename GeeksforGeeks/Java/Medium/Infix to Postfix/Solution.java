class Solution {
    
    private static int priority(char ch) {
        if(ch == '^')
            return 3;
            
        if(ch == '*'  ||  ch == '/')
            return 2;
            
        if(ch == '+'  ||  ch == '-')
            return 1;
            
        return -1;
    }
    
    public static String infixToPostfix(String s) {
        // code here
        StringBuilder sb = new StringBuilder();
        Stack<Character> stack = new Stack<>();
        
        for(char ch : s.toCharArray()) {
            if(
                (ch >= 'A'  &&  ch <= 'Z')  ||
                (ch >= 'a'  &&  ch <= 'z')  || 
                (ch >= '0'  &&  ch <= '9')
            )
                sb.append(ch);
                
            else if(ch == '(')
                stack.push(ch);
                
            else if(ch == ')') {
                while(!stack.isEmpty()  &&  stack.peek() != '(')
                    sb.append(stack.pop());
                    
                if(!stack.isEmpty()) stack.pop();
            }
            
            else {
                while (!stack.isEmpty() && stack.peek() != '(' && 
                          (priority(ch) < priority(stack.peek()) || 
                          (priority(ch) == priority(stack.peek()) && ch != '^'))
                    )
                    sb.append(stack.pop());
                    
                stack.push(ch);
            }
        }
        
        while(!stack.isEmpty())
            sb.append(stack.pop());
            
        return sb.toString();
    }
}