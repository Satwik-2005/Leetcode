class Solution {
    ArrayList<Integer> zigZagTraversal(Node root) {
        ArrayList<Integer> list = new ArrayList<>();

        if(root == null)
            return list;

        Queue<Node> queue = new LinkedList<>();
        queue.offer(root);

        boolean leftToRight = true;

        while(!queue.isEmpty()) {
            int size = queue.size();
            int[] level = new int[size];

            for(int i = 0; i < size; i++) {
                Node current = queue.poll();

                int index = leftToRight ? i : size - 1 - i;
                level[index] = current.data;

                if(current.left != null)
                    queue.offer(current.left);

                if(current.right != null)
                    queue.offer(current.right);
            }

            for(int value : level)
                list.add(value);

            leftToRight = !leftToRight;
        }

        return list;
    }
}