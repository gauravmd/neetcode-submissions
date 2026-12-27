class Solution {
    public List<List<Integer>> combine(int n, int k) {
        List<List<Integer>> out = new ArrayList<>();
        List<Integer> curr = new LinkedList<>();

        dfs(1, k, n, curr, out);
        return out;
    }


    private void dfs(int start, int k, int n, List<Integer> curr, List<List<Integer>> out){
        if(curr.size()==k){
            out.add(new ArrayList<>(curr));
            return;
        }

        if(curr.size()>k || start>n) return;

        for(int j=start; j<=n; j++){
            curr.add(j);
            dfs(j+1, k, n, curr, out);
            curr.remove(curr.size()-1);
        }
    }
}