class Solution {
    public ArrayList<ArrayList<Integer>> verticalOrder(Node root) {
        ArrayList<ArrayList<Integer>> result = new ArrayList<>();

        if(root == null)
            return result;

        Map<Integer, ArrayList<Integer>> map = new TreeMap<>();
        Queue<Node> nodes = new LinkedList<>();
        Queue<Integer> columns = new LinkedList<>();

        nodes.offer(root);
        columns.offer(0);

        while(!nodes.isEmpty()) {
            Node node = nodes.poll();
            int col = columns.poll();

            map.computeIfAbsent(col, k -> new ArrayList<>()).add(node.data);

            if(node.left != null) {
                nodes.offer(node.left);
                columns.offer(col - 1);
            }

            if(node.right != null) {
                nodes.offer(node.right);
                columns.offer(col + 1);
            }
        }

        result.addAll(map.values());
        return result;
    }
}