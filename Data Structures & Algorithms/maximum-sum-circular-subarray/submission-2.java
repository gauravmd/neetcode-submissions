class Solution {
    public int maxSubarraySumCircular(int[] nums) {
        
        int n = nums.length;
        
        int total = 0;
        int currSum = 0;
        int max = nums[0];

        int min = nums[0];
        int minSum = 0;

        for(int num: nums){
            currSum = Math.max(currSum + num, num);
            max = Math.max(max, currSum);

            total += num;
            minSum = Math.min(minSum + num, num);
            min = Math.min(min, minSum);
        }


        return max < 0 ? max : Math.max(max, total - min);

    }
}