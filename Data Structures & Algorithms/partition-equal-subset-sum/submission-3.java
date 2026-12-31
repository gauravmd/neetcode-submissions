class Solution {
    public boolean canPartition(int[] nums) {

        int sum = Arrays.stream(nums).sum();
        if(sum%2==1) return false;

        int target = sum/2;
        int n = nums.length;

        boolean prev[] = new boolean[target+1];
        prev[0] = true;
        for(int num: nums){
            boolean curr[] = new boolean[target+1];
            for(int i=num; i<=target; i++){
                curr[i] = prev[i-num];
            }

            for(int i=0; i<=target; i++){
                curr[i] = curr[i] || prev[i];
            }
            prev = curr;
        }

        return prev[target];

        
        
    }
}
