class Solution {
    public int maxSubArray(int[] nums) {

        int n = nums.length;

        int l = 0; int r = 0;

        int max = nums[0]; 
        int sum = 0;
        while(r<n){
            sum += nums[r];
            max = Math.max(max, sum);

            if(sum<=0){
                sum = 0;
                r++;
                l = r;
            }else{
                r++;
            }
        }
        return max;
        
    }
}
