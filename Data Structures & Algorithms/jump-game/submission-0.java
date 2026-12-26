class Solution {
    public boolean canJump(int[] nums) {

        int n = nums.length;

        int prev = 0;
        for(int i=0; i<n-1 && prev>=0; i++){
            prev = Math.max(prev, nums[i]);
            prev--;
        }
        return prev>=0;
        
    }
}
