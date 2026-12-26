class WordDictionary {

    Node root;

    public WordDictionary() {
        root = new Node();
    }

    public void addWord(String word) {
        Node node = root;
        for(char c: word.toCharArray()){
            int cInt = c - 'a';
            if(node.arr[cInt]==null) node.arr[cInt] = new Node();
            node = node.arr[cInt];
        }
        node.ends = true;
    }

    public boolean search(String word) {
        return search(0, word, root);
    }

    private boolean search(int i, String word, Node node){
        if(i>=word.length()) return false;
        if(node==null) return false;
        if(word.charAt(i)=='.'){
            if(i==word.length()-1){
                for(Node child: node.arr){
                    if(child!=null && child.ends) return true;
                }
                return false;
            }else{
                for(Node child: node.arr){
                    if(child!=null && search(i+1, word, child)) return true;
                }
                return false;
            }
            
        }else{
            int cInt = word.charAt(i) - 'a';
            if(node.arr[cInt]==null) return false;
            else if(i==word.length()-1){
                return node.arr[cInt].ends;
            }else{
                return search(i+1, word, node.arr[cInt]);
            }
        }

    }
}

class Node{
    Node arr[];
    boolean ends;
    Node(){
        this.arr = new Node[26];
        this.ends = false;
    }
}


/*

    func(i, word)
        if c == .
            for(validNode){
                if(func(i+1, word)) true;
            }
        else 


*/
