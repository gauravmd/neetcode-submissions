class LRUCache {

    Map<Integer, Node> map;
    Node head;
    Node tail;
    int capacity;

    public LRUCache(int capacity) {
        map = new HashMap<>();
        this.capacity = capacity;
        head = new Node(-1, -1);
        tail = new Node(-1, -1);
        tail.next = head;
        head.prev = tail;
    }

    private void insert(Node node){
        Node prev = head.prev;
        head.prev = node;
        node.prev = prev;
        node.next = head;
        prev.next = node;
    }

    private void delete(Node node){
        Node prev = node.prev;
        Node next = node.next;
        prev.next = next;
        next.prev = prev;
    }
    
    public int get(int key) {
        if(map.containsKey(key)) {
            Node node = map.get(key);
            delete(node);
            insert(node);
            return node.val;
        }
        else return -1;
    }
    
    public void put(int key, int value) {
        Node node;
        if(map.containsKey(key)){
            node = map.get(key);
            delete(node);
            node.val = value;
        }else{
            node = new Node(key, value);
            map.put(key, node);
        }
        insert(node);

        if(map.size()>capacity){
            System.out.println("== " + map.size());
            Node last = tail.next;
            System.out.println("== " + last.key + " " + last.val);
            map.remove(last.key);
            delete(last);
        }
    }
}

class Node{
    int key;
    int val;
    Node prev;
    Node next;
    Node(int key, int val){
        this.key = key;
        this.val = val;
    }
}

/*

Map<int, Node>

Node {
    prev
    next
}

head, tail
remove()
    p = node.prev
    n = node.next
    p.next = n;
    n.prev = p;

insert(){
    p = head.prev;
    head.prev = node;
    node.prev = p;
    node.next = head;
    p.next = node;
}






*/
