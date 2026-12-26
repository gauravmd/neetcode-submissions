class Solution {
    public int rob(int[] nums) {
        int n = nums.length;
        if(n==0) return 0;
        if(n==1) return nums[0];
        
        int rob0 = nums[0];
        int rob1 = Math.max(rob0, nums[1]);
        for(int i=2; i<n; i++){
            int rob2 = Math.max(rob1, nums[i] + rob0);
            rob0 = rob1;
            rob1 = rob2;
        }

        return rob1;
    }
}
