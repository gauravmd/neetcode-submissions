class Node{
    char c;
    Map<Character, Node> map;
    boolean ends;
    Node(char c){
        this.c = c;
        this.map = new HashMap<>();
        this.ends = false;
    }
}

class WordDictionary {

    private Node root;


    public WordDictionary() {
        root = new Node('0');
    }

    public void addWord(String word) {

        Node curr = root;
        for(char c: word.toCharArray()){
            curr.map.computeIfAbsent(c, k -> new Node(c));
            curr = curr.map.get(c);
        }
        curr.ends = true;

    }

    private boolean search(String word, int i, Node node){
        
        int n = word.length();
        if(i>n) return false;
        if(i==n) return node.ends;

        char c = word.charAt(i);
        if(c!='.' && !node.map.containsKey(c)) return false;

        if(c=='.'){
            boolean result = false;
            for(char key: node.map.keySet()){
                if(search(word, i+1, node.map.get(key))){
                    return true;
                }
            }
            return false;
        }

        return search(word, i+1, node.map.get(c));
        
    }

    public boolean search(String word) {

        return search(word, 0, root);

    }
}
