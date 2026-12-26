class Solution {
    public List<List<Integer>> permute(int[] nums) {
        List<List<Integer>> out = new ArrayList<>();

        boolean seen[] = new boolean[nums.length];
        List<Integer> current = new LinkedList<>();
        for(int i=0; i<nums.length; i++){
            seen[i] = true;
            dfs(i, nums, seen, current, out);
            seen[i] = false;
         }
        
        return out;
    }

    private void dfs(int i, int nums[], boolean seen[], List<Integer> current, List<List<Integer>> out){
        
        current.add(nums[i]);

        if(current.size()==nums.length){
            out.add(new ArrayList<>(current));
            current.remove(current.size()-1);
            return;
        }

        for(int j=0; j<nums.length; j++){
            if(!seen[j]){
                seen[j] = true;
                dfs(j, nums, seen, current, out);
                seen[j] = false;
            }
        }

        current.remove(current.size()-1);

    }
}
