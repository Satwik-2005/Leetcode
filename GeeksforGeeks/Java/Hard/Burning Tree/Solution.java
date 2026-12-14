class Solution {
    
    private int findMaxDistance(Map<Node, Node> parentMap, Node target) {
        Queue<Node> queue = new LinkedList<>();
        Set<Node> visited = new HashSet<>();
        
        queue.offer(target);
        visited.add(target);
        
        int maxi = 0;
        
        while (!queue.isEmpty()) {
            int size = queue.size();
            boolean flag = false;
            
            for (int i = 0; i < size; i++) {
                Node node = queue.poll();
                
                if (node.left != null && !visited.contains(node.left)) {
                    flag = true;
                    visited.add(node.left);
                    queue.offer(node.left);
                }
                
                if (node.right != null && !visited.contains(node.right)) {
                    flag = true;
                    visited.add(node.right);
                    queue.offer(node.right);
                }
                
                if (parentMap.get(node) != null && !visited.contains(parentMap.get(node))) {
                    flag = true;
                    visited.add(parentMap.get(node));
                    queue.offer(parentMap.get(node));
                }
            }
            
            if (flag) maxi++;
        }
        
        return maxi;
    }
    
    private Node bfsToMap(Node root, Map<Node, Node> parentMap, int target) {
        Queue<Node> queue = new LinkedList<>();
        Node res = null;
        
        queue.offer(root);
        
        while (!queue.isEmpty()) {
            Node node = queue.poll();
            
            if (node.data == target) res = node;
            
            if (node.left != null) {
                parentMap.put(node.left, node);
                queue.offer(node.left);
            }
            
            if (node.right != null) {
                parentMap.put(node.right, node);
                queue.offer(node.right);
            }
        }
        
        return res;
    }
    
    public int minTime(Node root, int target) {
        Map<Node, Node> parentMap = new HashMap<>();
        Node start = bfsToMap(root, parentMap, target);
        return findMaxDistance(parentMap, start);
    }
}
