/* Binary Tree Node Structure
class Node {
    int data;
    Node left, right;

    public Node(int d) {
        data = d;
        left = right = null;
    }
}
*/

class BSTIterator {
    Stack<Node> stack = new Stack<>();
    boolean reverse = false;
    
    public BSTIterator(Node root, boolean isReverse) {
        reverse = isReverse;
        pushAll(root);
    }
    
    int next() {
        Node tempNode = stack.pop();
        
        if(reverse == false)
            pushAll(tempNode.right);
            
        else
            pushAll(tempNode.left);
            
        return tempNode.data;
    }
    
    void pushAll(Node node) {
        while(node != null) {
            stack.push(node);
            
            if(reverse == false)
                node = node.left;
                
            else
                node = node.right;
        }
    }
}

class Solution {
    boolean findTarget(Node root, int target) {
        // Write your code here
        BSTIterator left = new BSTIterator(root, false);
        BSTIterator right = new BSTIterator(root, true);
        
        int i = left.next();
        int j = right.next();
        
        while(i < j) {
            if(i + j == target)
                return true;
                
            if(i + j  <  target)
                i = left.next();
                
            else
                j = right.next();
        }
        
        return false;
    }
}