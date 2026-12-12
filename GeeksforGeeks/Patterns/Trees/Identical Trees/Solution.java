/*
class Node{
    int data;
    Node left, right;
    Node(int d){
        data=d;
        left=right=null;
    }
}
*/

class Solution {
    public boolean isIdentical(Node r1, Node r2) {
        // code here
        if(r1 == null  ||  r2 == null)
            return (r1 == r2);
        
        return ((r1.data == r2.data)  
        &&  isIdentical(r1.left, r2.left)  
        &&  isIdentical(r1.right, r2.right));
    }
}