class Solution {

    private int leftHeight(Node root) {
        int count = 0;
        
        while(root.left != null) {
            count += 1;
            root = root.left;
        }
        
        return count;
    }
    
    private int rightHeight(Node root) {
        int count = 0;
        
        while(root.right != null) {
            count += 1;
            root = root.right;
        }
        
        return count;
    }

    public int countNodes(Node root) {
        // code here
        if(root == null)
            return 0;
            
            
        int left = leftHeight(root);
        int right = rightHeight(root);
        
        if(left == right)
            return ((2 << left) - 1);
            
        return (countNodes(root.left) + countNodes(root.right) + 1);
    }
}