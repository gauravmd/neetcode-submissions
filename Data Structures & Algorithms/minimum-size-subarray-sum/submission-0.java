class Solution {
    public int minSubArrayLen(int target, int[] nums) {


        int left = 0;
        int n = nums.length;
        int right = 0;
        int sum = 0;
        int min = n+1;
        while(right<n){
            sum += nums[right];
            while(left<=right && sum>=target){
                min = Math.min(min, right-left+1);
                sum -= nums[left];
                left++;
            }
            right++;
        }
        return min==n+1 ? 0 : min;
        
    }
}