class Node{
    boolean ends;
    Node arr[];
    Node(){
        this.ends = false;
        this.arr = new Node[26];
    }
}

class Solution {

    private int adjs[][] = {{1,0}, {-1,0}, {0,-1}, {0,1}};

    public List<String> findWords(char[][] board, String[] words) {

        Node root = new Node();
        for(String word: words) add(word, root);

        Set<String> out = new HashSet<String>();
        int m = board.length;
        int n = board[0].length;
        StringBuilder sb = new StringBuilder();
        for(int i=0; i<m; i++){
            for(int j=0; j<n; j++){
                dfs(i, j, board, root, sb, out);
            }
        }

        
        return new ArrayList<>(out);
    }

    private void dfs(int i, int j, char board[][], Node node, StringBuilder sb, Set<String> out){

        int m = board.length;
        int n = board[0].length;

        // validations
        if(i<0 || i>=m || j<0 || j>=n) return ;

        char c = board[i][j];
        if(c=='.') return ;

        int cInt = c - 'a';
        if(node.arr[cInt]==null) return ;

        sb.append(c);

        if(node.arr[cInt].ends){
            out.add(sb.toString());
            node.arr[cInt].ends = false;
        }

        board[i][j] = '.';

        for(int adj[]: adjs){
            dfs(i+adj[0], j+adj[1], board, node.arr[cInt], sb, out);
        }

        board[i][j] = c;
        sb.deleteCharAt(sb.length()-1);

    }

    private void add(String word, Node root){

        Node curr = root;
        for(char c: word.toCharArray()){
            int cInt = c -'a';
            if(curr.arr[cInt]==null) curr.arr[cInt] = new Node();
            curr = curr.arr[cInt];
        }
        curr.ends = true;

    }


}

/*

Use list of words to form a trie
have search and add function
Node {
    ends
    Node arr[];
}

Do DFS

dfs
 // valdiations
    - valid and not seen

   if it is valid with tree

        if ends add to output

    continue to neighbor

        backtrack



*/
