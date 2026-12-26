class Node{
    char c;
    Map<Character, Node> map;
    boolean ends;
    public Node(char c){ 
        this.c = c;
        this.map = new HashMap<>();
        this.ends = false;
    }
}

class PrefixTree {

    Node root;

    public PrefixTree() {
         root = new Node('0');
    }

    public void insert(String word) {

        Node curr = root;
        for(char c: word.toCharArray()){
            curr.map.computeIfAbsent(c, k -> new Node(k));
            curr = curr.map.get(c);
        }

        curr.ends = true;
    }

    public boolean search(String word) {

        Node curr = root;
        for(char c: word.toCharArray()){
            if(!curr.map.containsKey(c)) return false;
            curr = curr.map.get(c);
        }

        return curr.ends;

    }

    public boolean startsWith(String prefix) {
        Node curr = root;
        for(char c: prefix.toCharArray()){
            if(!curr.map.containsKey(c)) return false;
            curr = curr.map.get(c);
        }
        return true;
    }
}
