class LRUCache {

    class Node {
        int key;
        int value;
        Node prev;
        Node next;

        public Node(int key , int value , Node prev , Node next) {
            this.key = key;
            this.value = value;
            this.prev = prev;
            this.next = next;
        }

        public Node(int _key , int _value) {
            this.key = _key;
            this.value = _value;
        }
    }

    Node head = new Node(-1 , -1);
    Node tail = new Node(-1 , -1);

    int capacity;
    Map<Integer,Node> map;

    void insertNode(Node newNode) {
        Node temp = head.next;
        newNode.next = temp;
        newNode.prev = head;
        head.next = newNode;
        temp.prev = newNode;
    }
    
    void deleteNode(Node delNode) {
        Node delPrev = delNode.prev;
        Node delNext = delNode.next;
        delPrev.next = delNext;
        delNext.prev = delPrev;
    }

    public LRUCache(int capacity) {
        this.capacity = capacity;
        map = new HashMap<>();
        head.next = tail;
        tail.prev = head;
    }
    
    public int get(int key) {
        if(!map.containsKey(key))
            return -1;

        Node node = map.get(key);
        int res = node.value;

        map.remove(key);
        deleteNode(node);
        insertNode(node);
        map.put(key , head.next);

        return res;
    }
    
    public void put(int key, int value) {
        if(map.containsKey(key)) {
            Node node = map.get(key);
            map.remove(key);
            deleteNode(node);
        }

        if(map.size() == capacity) {
            map.remove(tail.prev.key);
            deleteNode(tail.prev);
        }

        insertNode(new Node(key , value));
        map.put(key , head.next);
    }
}

/**
 * Your LRUCache object will be instantiated and called as such:
 * LRUCache obj = new LRUCache(capacity);
 * int param_1 = obj.get(key);
 * obj.put(key,value);
 */