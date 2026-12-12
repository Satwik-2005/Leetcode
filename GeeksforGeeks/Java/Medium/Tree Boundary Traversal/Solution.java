/* Structure of a Binary Tree node
class Node {
    int data;
    Node left, right;

    Node(int val) {
        data = val;
        left = right = null;
    }
} */

class Solution {
    
    private void addLeaves(Node root, ArrayList<Integer> list) {
        Node curr = root;
        
        if(isLeaf(curr) == true)
            list.add(curr.data);
            
        if(curr.left != null)
            addLeaves(curr.left, list);
            
        if(root.right != null)
            addLeaves(curr.right, list);
        
    }
    
    private void addRightBoundary(Node root, ArrayList<Integer> list) {
        ArrayList<Integer> al = new ArrayList<>();
        Node curr = root.right;
        
        while(curr != null) {
            if(isLeaf(curr) == false)
                al.add(curr.data);
                
            if(curr.right != null)
                curr = curr.right;
                
            else
                curr = curr.left;
        }
        
        for(int i=al.size()-1;i>=0;i--)
            list.add(al.get(i));
    }
    
    private void addLeftBoundary(Node root, ArrayList<Integer> list) {
        Node curr = root.left;
        
        while(curr != null) {
            if(isLeaf(curr) == false)
                list.add(curr.data);
                
            if(curr.left != null)
                curr = curr.left;
                
            else
                curr = curr.right;
        }
    }
    
    private boolean isLeaf(Node node) {
        return (node != null  &&  node.left == null  &&  node.right == null);
    }
    
    public ArrayList<Integer> boundaryTraversal(Node root) {
        // code here
        ArrayList<Integer> list = new ArrayList<>();
        
        if(root == null)
            return list;
            
        if(isLeaf(root) == false)
            list.add(root.data);
            
        addLeftBoundary(root, list);
        addLeaves(root, list);
        addRightBoundary(root, list);
        
        return list;
    }
}