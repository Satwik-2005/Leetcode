class Solution {
    public boolean isSumProperty(Node root) {
        if(root == null)
            return true;

        if(root.left == null && root.right == null)
            return true;                      // a leaf always passes

        int child = 0;

        if(root.left != null)
            child += root.left.data;

        if(root.right != null)
            child += root.right.data;

        if(root.data != child)
            return false;

        return isSumProperty(root.left) && isSumProperty(root.right);
    }
}