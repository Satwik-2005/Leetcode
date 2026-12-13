class Solution {

    private void dfs(TreeNode root, StringBuilder path, List<String> result) {
        if(root == null)
            return;

        int length = path.length();

        path.append(root.val);

        if(root.left == null && root.right == null) {
            result.add(path.toString());
        }
        else {
            path.append("->");
            dfs(root.left, path, result);
            dfs(root.right, path, result);
        }

        path.setLength(length);
    }

    public List<String> binaryTreePaths(TreeNode root) {
        List<String> result = new ArrayList<>();
        dfs(root, new StringBuilder(), result);
        return result;
    }
}