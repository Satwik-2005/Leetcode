/* Structure of Binary Tree Node
class Node {
    public int data;
    public Node left;
    public Node right;

    public Node(int val) {
        data = val;
        left = null;
        right = null;
    }
};
*/

class Solution {

    private Node findTarget(Node root, int target) {
        if(root == null)
            return null;

        if(root.data == target)
            return root;

        Node left = findTarget(root.left, target);

        if(left != null)
            return left;

        return findTarget(root.right, target);
    }

    private void markParents(Node root, Map<Node, Node> parent) {
        Queue<Node> queue = new LinkedList<>();
        queue.offer(root);

        while(!queue.isEmpty()) {
            Node current = queue.poll();

            if(current.left != null) {
                parent.put(current.left, current);
                queue.offer(current.left);
            }

            if(current.right != null) {
                parent.put(current.right, current);
                queue.offer(current.right);
            }
        }
    }

    public ArrayList<Integer> kDistanceNodes(Node root, int target, int k) {
        Map<Node, Node> parent = new HashMap<>();
        markParents(root, parent);

        Node start = findTarget(root, target);

        ArrayList<Integer> list = new ArrayList<>();

        if(start == null)
            return list;

        Set<Node> visited = new HashSet<>();
        Queue<Node> queue = new LinkedList<>();

        queue.offer(start);
        visited.add(start);

        int level = 0;

        while(!queue.isEmpty()) {
            if(level == k)
                break;

            int size = queue.size();
            level++;

            for(int i = 0; i < size; i++) {
                Node current = queue.poll();

                if(current.left != null && visited.add(current.left))
                    queue.offer(current.left);

                if(current.right != null && visited.add(current.right))
                    queue.offer(current.right);

                Node p = parent.get(current);

                if(p != null && visited.add(p))
                    queue.offer(p);
            }
        }

        while(!queue.isEmpty())
            list.add(queue.poll().data);

        Collections.sort(list);

        return list;
    }
}