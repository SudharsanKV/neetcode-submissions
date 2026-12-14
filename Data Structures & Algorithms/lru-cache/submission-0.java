class Node{
    int key;
    int value;
    Node next;
    Node prev;
    public Node(int k, int v){
        this.key = k;
        this.value = v;
        next = null;
        prev = null;
    }
}

class LRUCache {

    int cap;
    HashMap<Integer, Node> nodeMap;
    Node dh;
    Node dt;
    public LRUCache(int capacity) {
        cap = capacity;
        nodeMap = new HashMap<>();
        dh = new Node(-1, -1);
        dt = new Node(-1, -1);
        dh.next = dt;
        dt.prev = dh;
    }

    public void addBeforeTail(Node x){
        Node secondLast = dt.prev;
        secondLast.next = x;
        x.next = dt;
        dt.prev = x;
        x.prev = secondLast;
    }

    public void removeNode(Node x){
        x.prev.next = x.next;
        x.next.prev = x.prev;
        x.prev = null;
        x.next = null;
    }

    public void removeFromHead(){
        Node first = dh.next;
        dh.next = first.next;
        first.next.prev = dh;
        first.prev = null;
        first.next = null;
    }
    
    public int get(int key) {
        if(nodeMap.containsKey(key)){
            Node rv = nodeMap.get(key);
            removeNode(rv);
            addBeforeTail(rv);
            return rv.value;
        } else{
            return -1;
        }
        
    }
    
    public void put(int key, int value) {
        if(nodeMap.containsKey(key)){
            Node x = nodeMap.get(key);
            removeNode(x);
            x.value = value;
            addBeforeTail(x);
        } else{
            if(nodeMap.size() < cap){
                Node x = new Node(key, value);
                addBeforeTail(x);
                nodeMap.put(key, x);
            } else{
                int k = dh.next.key;
                nodeMap.remove(k);
                Node x = new Node(key, value);
                removeFromHead();
                addBeforeTail(x);
                nodeMap.put(key, x);
            }
        }
        
    }
}
