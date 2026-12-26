class Solution {
    public List<List<Integer>> permute(int[] nums) {
        List<List<Integer>> out = new ArrayList<>();

        boolean seen[] = new boolean[nums.length];
        List<Integer> current = new LinkedList<>();
        dfs(nums, seen, current, out);
        
        return out;
    }

    private void dfs(int nums[], boolean seen[], List<Integer> current, List<List<Integer>> out){
        
        if(current.size()==nums.length){
            out.add(new ArrayList<>(current));
            return;
        }
        
        for(int j=0; j<nums.length; j++){
            if(!seen[j]){
                seen[j] = true;
                current.add(nums[j]);
                dfs(nums, seen, current, out);
                seen[j] = false;
                current.remove(current.size()-1);
            }
        }

    }
}
