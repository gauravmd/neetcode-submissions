class Solution {

    Node root;
    Set<String> out;
    int neighbors[][] = {{-1, 0}, {1, 0}, {0, -1}, {0, 1}};

    // add word to trie
    private void addWord(String word){
        Node node = root;
        for(char c: word.toCharArray()){
            int cInt = c - 'a';
            if(node.arr[cInt]==null) node.arr[cInt] = new Node();
            node = node.arr[cInt];
        }
        node.ends = true;
    }

    

    public List<String> findWords(char[][] board, String[] words) {
        // build trie and insets words
        this.root = new Node();
        for(String word: words) addWord(word);

        // search and add words
        out = new HashSet<>();
        int m = board.length;
        int n = board[0].length;
        StringBuffer sb = new StringBuffer();
        boolean seen[][] = new boolean[m][n];
        for(int i=0; i<m; i++){
            for(int j=0; j<n; j++){
                seen[i][j] = true;
                int cInt = board[i][j] - 'a';
                if(root.arr[cInt]!=null){
                    dfs(i, j, board, sb, seen, root.arr[cInt]);
                }
                seen[i][j] = false;
            }
        }

        return new ArrayList<>(out);

    }

    

    private void dfs(int i, int j, char board[][], StringBuffer sb, boolean seen[][], Node node){
        int m = board.length;
        int n = board[0].length;
        char c = board[i][j];
        sb.append(c);
        if(node.ends) out.add(sb.toString());

        for(int arr[]: neighbors){
            int x = i + arr[0];
            int y = j + arr[1];
            if(x>=0 && x<m && y>=0 && y<n && !seen[x][y]){
                seen[x][y]=true;
                int cInt = board[x][y] - 'a';
                if(node.arr[cInt]!=null){
                    dfs(x, y, board, sb, seen, node.arr[cInt]);
                }
                seen[x][y] = false;
            }
        }

        sb.deleteCharAt(sb.length()-1);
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

o a b n
o t a e
a h k r
a f l v


build a trie

dfs()

for i, j
    dfs(i, j){
        sb.add
        if ends, 
            out.add(sb.build)
        seen i, j = true;
        for all neighbors
            if !seen i, j 
                dfs(i, j)
        
        seen i, j = false
        sb.remove
    }


*/
