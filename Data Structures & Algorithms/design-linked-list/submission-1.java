class Node{
    Node prev;
    Node next;
    int val;
    Node (int val){
        this.val = val;
    }
}

class MyLinkedList {

    Node head;
    Node tail;
    int size;

    public MyLinkedList() {
        head = new Node(-1);
        tail = new Node(-1);
        head.next = tail;
        tail.prev = head;

        size = 0;
    }

    private void print(){
        System.out.println("size " + size);
        Node node = head;
        while(node!=null){
            System.out.print(node.val + " ");
            node = node.next;
        }
        System.out.println();
    }

    private Node getNode(int index){
        Node node = head.next;
        for(int i=0; i<index; i++){
            node = node.next;
        }
        return node;
    }
    
    public int get(int index) {
        if(size==0) return -1;
        if(index>=size) return -1;
        return getNode(index-1).next.val;
    }


    private void add(Node prev, Node node){
        Node next = prev.next;

        prev.next = node;
        node.next = next;

        node.prev = prev;
        next.prev = node;
    }

    
    public void addAtHead(int val) {
        size++;

        Node node = new Node(val);
        add(head, node);

       // print();

    }
    
    public void addAtTail(int val) {
        size++;
        Node prev = tail.prev;
        Node node = new Node(val);
        add(prev, node);

       // print();
    }
    
    public void addAtIndex(int index, int val) {
        if(index<0 || index > size) return;

        if(index==size){
            addAtTail(val);
            return;
        }

        size++;
        Node node = new Node(val);
        Node prev = getNode(index-1);
        add(prev, node);

       // print();
    }
    
    public void deleteAtIndex(int index) {
        if(index<0 || index >= size) return;
        size--;
        Node prev = getNode(index-1);

        Node node = prev.next;

        Node next = node.next;

        prev.next = next;
        next.prev = prev;

      //  print();
    }
}

/**
 * Your MyLinkedList object will be instantiated and called as such:
 * MyLinkedList obj = new MyLinkedList();
 * int param_1 = obj.get(index);
 * obj.addAtHead(val);
 * obj.addAtTail(val);
 * obj.addAtIndex(index,val);
 * obj.deleteAtIndex(index);
 */