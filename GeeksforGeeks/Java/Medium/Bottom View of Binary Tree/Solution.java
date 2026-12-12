/*

Definition for Node
class Node {
    int data;
    Node left;
    Node right;

    Node(int val) {
        data = val;
        left = right = null;
    }
}

*/

class Pair {
    Node node;
    int hd;
    
    public Pair(Node node, int hd) {
        this.node = node;
        this.hd = hd;
    }
}

class Solution {
    public ArrayList<Integer> bottomView(Node root) {
        // code here
        Map<Integer, Integer> map = new TreeMap<>();
        ArrayList<Integer> list = new ArrayList<>();
        Queue<Pair> queue = new LinkedList<>();
        
        if(root == null)
            return list;
            
        queue.offer(new Pair(root, 0));
        
        while(!queue.isEmpty()) {
            Pair it = queue.poll();
            
            Node node = it.node;
            int hd = it.hd;
            
            map.put(hd, node.data);
            
            if(node.left != null)
                queue.offer(new Pair(node.left, hd - 1));
                
            if(node.right != null)
                queue.offer(new Pair(node.right, hd + 1));
        }
        
        for(Map.Entry<Integer, Integer> mp : map.entrySet())
            list.add(mp.getValue());
            
            
        return list;
    }
}