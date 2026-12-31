class LRUCache {
    private List<Node> cache;
    private Map<Integer, Node> map;
    private Node head;
    private Node tail;
    private int cap;

    public LRUCache(int capacity) {
        cache = new LinkedList<>();
        map = new HashMap<>();
        head = new Node(null, null, -1, -1);
        tail = new Node(null, null, -1, -1);
        head.next = tail;
        tail.pre = head;
        cap = capacity;
    }
    
    public int get(int key) {
        if (map.containsKey(key)) {
            Node cur = map.get(key);
            remove(cur);
            addToHead(cur);
            return cur.value;
        }
        return -1;
    }
    
    public void put(int key, int value) {
        if (map.containsKey(key)) {
            Node cur = map.get(key);
            remove(cur);
            addToHead(cur);
            map.put(key, cur);
            cur.value = value;
        } else {
            Node newNode = new Node(null, null, key, value);
            addToHead(newNode);
            map.put(key, newNode);
        }
        if (map.size() > cap) {
            Node tailPre = tail.pre;
            Node tailPrePre = tailPre.pre;
            tailPrePre.next = tail;
            tail.pre = tailPrePre;
            map.remove(tailPre.key);
        }
    }

    private void remove(Node cur) {
        Node curPre = cur.pre;
        Node curNext = cur.next;
        curPre.next = curNext;
        curNext.pre = curPre;
    }

    private void addToHead(Node cur) {
        Node headNext = head.next;
        cur.pre = head;
        cur.next = headNext;
        head.next = cur;
        headNext.pre = cur;
    }

    public class Node {
        public Node pre;
        public Node next;
        public int key;
        public int value;

        public Node(Node pre, Node next, int key, int value) {
            this.pre = pre;
            this.next = next;
            this.key = key;
            this.value = value;
        }
    }
}
