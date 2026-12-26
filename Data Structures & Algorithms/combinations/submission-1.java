class Solution {
    public List<List<Integer>> combine(int n, int k) {
        List<Integer> current = new LinkedList<>();
        List<List<Integer>> out = new ArrayList<>();
        func(1, n, k, current, out);
        return out;
    }

    private void func(int i, int n, int k, List<Integer> current, List<List<Integer>> out){
        if(current.size()==k){
            List<Integer> entry = new ArrayList<>(current);
            out.add(entry);
        }else if(i>n){
            return ;
        }else{
            for(int j=i; j<=n; j++){
                current.add(j);
                func(j+1, n, k, current, out);
                current.remove(current.size()-1);
            }
        }
    }
}