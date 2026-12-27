class Solution {

    char arr[][] = {
        {'a', 'b', 'c'},
        {'d', 'e', 'f'},
        {'g', 'h', 'i'},
        {'j', 'k', 'l'},
        {'m', 'n', 'o'},
        {'p', 'q', 'r', 's'},
        {'t', 'u', 'v'},
        {'w', 'x', 'y', 'z'}
    };

    public List<String> letterCombinations(String digits) {
        List<String> out = new ArrayList<>();
        if(digits==null || "".equals(digits)) return out;
        dfs(0, digits, new StringBuffer(), out);
        return out;
    }

    private void dfs(int i, String digits, StringBuffer sb, List<String> out){

        if(i==digits.length()){
            out.add(sb.toString());
            return;
        }

        int index = digits.charAt(i) - '2';
        char next[] = arr[index];

        for(char c: next){
            sb.append(c);
            dfs(i+1, digits, sb, out);
            sb.deleteCharAt(sb.length()-1);
        }
    }
}

/*

char [][] 

    i

        for char digits i
            append
            func
            delete

            

*/
