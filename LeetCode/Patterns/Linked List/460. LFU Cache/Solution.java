class LFUCache {

    class ListNode {
        int key, value, cnt;
        ListNode prev, next;

        ListNode(int key, int value) {
            this.key = key;
            this.value = value;
            this.cnt = 1;
        }
    }

    class DLL {
        int size;
        ListNode head, tail;

        DLL() {
            head = new ListNode(0, 0);
            tail = new ListNode(0, 0);
            head.next = tail;
            tail.prev = head;
            size = 0;
        }

        void addFront(ListNode node) {
            node.next = head.next;
            node.prev = head;
            head.next.prev = node;
            head.next = node;
            size++;
        }

        void removeNode(ListNode node) {
            node.prev.next = node.next;
            node.next.prev = node.prev;
            size--;
        }

        ListNode removeLast() {
            if (size > 0) {
                ListNode node = tail.prev;
                removeNode(node);
                return node;
            }
            return null;
        }
    }

    Map<Integer, ListNode> keyNode;
    Map<Integer, DLL> freqListMap;
    int maxSize, curSize, minFreq;

    public LFUCache(int capacity) {
        maxSize = capacity;
        curSize = 0;
        minFreq = 0;
        keyNode = new HashMap<>();
        freqListMap = new HashMap<>();
    }

    private void updateFreq(ListNode node) {
        int freq = node.cnt;
        DLL list = freqListMap.get(freq);
        list.removeNode(node);

        if (freq == minFreq && list.size == 0)
            minFreq++;

        node.cnt++;
        freqListMap
            .computeIfAbsent(node.cnt, k -> new DLL())
            .addFront(node);
    }

    public int get(int key) {
        if (!keyNode.containsKey(key))
            return -1;

        ListNode node = keyNode.get(key);
        updateFreq(node);
        return node.value;
    }

    public void put(int key, int value) {
        if (maxSize == 0) return;

        if (keyNode.containsKey(key)) {
            ListNode node = keyNode.get(key);
            node.value = value;
            updateFreq(node);
            return;
        }

        if (curSize == maxSize) {
            DLL list = freqListMap.get(minFreq);
            ListNode evict = list.removeLast();
            keyNode.remove(evict.key);
            curSize--;
        }

        ListNode newNode = new ListNode(key, value);
        minFreq = 1;

        freqListMap
            .computeIfAbsent(1, k -> new DLL())
            .addFront(newNode);

        keyNode.put(key, newNode);
        curSize++;
    }
}
