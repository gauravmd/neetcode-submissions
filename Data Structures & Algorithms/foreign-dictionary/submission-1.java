class Solution {
    public String foreignDictionary(String[] words) {
      
        boolean unique[] = new boolean[26];
        List<Set<Integer>> list = new ArrayList<>();
        for(int i=0; i<26; i++) list.add(new HashSet<>());

        for(String word: words) {
            for(char c: word.toCharArray()){
                unique[c-'a'] = true;
            }
        }

        for(int i=0; i<words.length-1; i++){

            int pair[] = compare(words[i],words[i+1]);

            if(pair==null) continue;
            if(pair[0]==-1) return "";
        
            list.get(pair[1]).add(pair[0]);
        }

        List<Integer> out = new ArrayList<>();

        boolean seen[] = new boolean[26];
        boolean path[] = new boolean[26];
        for(int i=0; i<26; i++){
            if(unique[i]){
                boolean cycle = dfs(i, list, out, seen, path);
                if(cycle) return "";
            }
        }

        StringBuffer sb = new StringBuffer();
        for(int i: out){
            sb.append((char)('a' + i));
        }

        return sb.toString();



    } 

    private boolean dfs(int i, List<Set<Integer>> list, List<Integer> out, boolean seen[], boolean path[]){
        // in path - cycle
        if(path[i]) return true;

        if(seen[i]) return false;

        seen[i] = true;
        path[i] = true;
        for(int j: list.get(i)){
            boolean hasCycle = dfs(j, list, out, seen, path);
            if(hasCycle) return true;
        }

        out.add(i);
        path[i] = false;

        return false;
    }

    private int[] compare(String s1, String s2){
        int len = Math.min(s1.length(), s2.length());

        for(int i=0; i<len; i++){
            if(s1.charAt(i)!=s2.charAt(i)){
                return new int[]{(s1.charAt(i)-'a'), (s2.charAt(i)-'a')};
            }
        }

        // no diff found;
        if(s1.length()>s2.length()) return new int[]{-1, -1};

        return null;
    }
}


/*

uf

p[]

r[]

union







*/