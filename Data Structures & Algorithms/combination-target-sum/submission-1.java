class Solution {
    public List<List<Integer>> combinationSum(int[] nums, int target) {

        Arrays.sort(nums);
        List<Integer> current = new LinkedList<>();
        List<List<Integer>> out = new ArrayList<>();

        func(0, nums, 0, target, current, out);
        return out;
        
    }

    private void func(int i, int nums[], int sum, int target, List<Integer> current, List<List<Integer>> out){
        if(sum > target) return ;
        else if(sum == target){
            List<Integer> entry = new ArrayList<>(current);
            out.add(entry);
        }else if(i>=nums.length) return ;
        else{

            for(int j=i; j<nums.length; j++){
                current.add(nums[j]);
                func(j, nums, sum+nums[j], target, current, out);
                current.remove(current.size()-1);
            }

        }
    }
}
