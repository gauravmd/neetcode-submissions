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

            int currentSum = sum;
            while(currentSum+nums[i]<=target){
                currentSum += nums[i];
                current.add(nums[i]);
            }

            while(currentSum!=sum){
                func(i+1, nums, currentSum, target, current, out);
                currentSum -= nums[i];
                current.remove(current.size()-1);
            }

            func(i+1, nums, sum, target, current, out);
        }
    }
}
