/* Structure of binary tree node
class Node{
    int data;
    Node left;
    Node right;
    Node(int data){
        this.data = data;
        left=null;
        right=null;
    }
}
*/

class Solution {
    
    private boolean symmetricTree(Node left, Node right) {
        if(left == null  ||  right == null)
            return (left == right);
            
        if(left.data != right.data)
            return false;
            
        return (symmetricTree(left.left, right.right)  &&  
                symmetricTree(left.right, right.left));
    }
    
    public boolean isSymmetric(Node root) {
        // code here
        
        if(root == null  ||  root.left == null  &&  root.right  ==  null)
            return true;
            
        if(root.left != null  &&  root.right != null)
            return symmetricTree(root.left, root.right);
            
        return false;
    }
}