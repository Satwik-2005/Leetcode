/**
 * Definition for a binary tree node.
 * public class TreeNode {
 *     int val;
 *     TreeNode left;
 *     TreeNode right;
 *     TreeNode() {}
 *     TreeNode(int val) { this.val = val; }
 *     TreeNode(int val, TreeNode left, TreeNode right) {
 *         this.val = val;
 *         this.left = left;
 *         this.right = right;
 *     }
 * }
 */
class Solution {

    static TreeNode first;
    static TreeNode last;
    static TreeNode prev;
    static TreeNode middle;

    static void swap(TreeNode root , TreeNode first , TreeNode last) {
        int t = first.val;
        first.val = last.val;
        last.val = t;
    }

    static void inorder(TreeNode root) {
        if(root == null)
            return;

        inorder(root.left);

        if(prev != null  &&  (root.val < prev.val)) {
            if(first == null) {
                first = prev;
                middle = root;
            }

            else
                last = root;
        }

        prev = root;
        inorder(root.right);
    }

    public void recoverTree(TreeNode root) {
        first = null;
        middle = null;
        last = null;
        prev = new TreeNode(Integer.MIN_VALUE);

        inorder(root);

        if(first != null  &&  last != null)
            swap(root , first , last);
        else if(first != null  &&  middle != null)
            swap(root , first , middle);
    }
}