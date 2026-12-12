/*
Definition for Node
class Node {
    int data;
    Node left, right;

    Node(int val) {
        this.data = val;
        this.left = null;
        this.right = null;
    }
}
*/

class Solution {
    
    private void treeRightView(Node root , int level , Map<Integer,Integer> mp) {
        if(root == null)
            return;

        mp.computeIfAbsent(level , k -> root.data);

        treeRightView(root.right , level + 1 , mp);
        treeRightView(root.left , level + 1 , mp);
    }    

    public ArrayList<Integer> rightView(Node root) {
        // code here
        ArrayList<Integer> list = new ArrayList<>();
        Map<Integer,Integer> map = new HashMap<>();

        treeRightView(root , 0 , map);
        for(int i=0;i<map.size();i++)
            list.add(map.get(i));

        return list;
    }
}