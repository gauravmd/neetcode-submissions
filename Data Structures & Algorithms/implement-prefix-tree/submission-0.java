class PrefixTree {

    Node root;

    public PrefixTree() {
         root = new Node();
    }

    public void insert(String word) {
        Node node = root;
        for(char c: word.toCharArray()){
            int cInt = c - 'a';
            if(node.arr[cInt]==null) node.arr[cInt] = new Node();
            node = node.arr[cInt];
        }
        node.ends = true;
    }

    public boolean search(String word) {
        Node node = root;
        for(char c: word.toCharArray()){
            int cInt = c - 'a';
            if(node.arr[cInt]==null) return false;
            node = node.arr[cInt];
        }
        return node.ends;
    }

    public boolean startsWith(String prefix) {
        Node node = root;
        for(char c: prefix.toCharArray()){
            int cInt = c - 'a';
            if(node.arr[cInt]==null) return false;
            node = node.arr[cInt];
        }
        return true;
    }
}

class Node {
    Node arr[];
    boolean ends;
    Node() {
        arr = new Node[26];
        ends = false;
    }
}
