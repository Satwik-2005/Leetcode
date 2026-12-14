/* Structure of a Tree Node
class Node {
    int data;
    Node left, right;

    Node(int val) {
        data = val;
        left = right = null;
    }
} */
class Solution {

    private static Node build(
        int[] preorder, int preStart, int preEnd,
        int[] inorder, int inStart, int inEnd,
        Map<Integer, Integer> map
    ) {
        if(preStart > preEnd || inStart > inEnd)
            return null;

        Node root = new Node(preorder[preStart]);

        int inRoot = map.get(root.data);
        int nums = inRoot - inStart;          // nodes in the left subtree

        root.left = build(preorder, preStart + 1, preStart + nums,
                          inorder, inStart, inRoot - 1, map);

        root.right = build(preorder, preStart + nums + 1, preEnd,
                           inorder, inRoot + 1, inEnd, map);

        return root;
    }

    public static Node buildTree(int inorder[], int preorder[]) {
        int n = inorder.length;
        Map<Integer, Integer> map = new HashMap<>();

        for(int i = 0; i < n; i++)
            map.put(inorder[i], i);

        return build(preorder, 0, n - 1, inorder, 0, n - 1, map);
    }
}