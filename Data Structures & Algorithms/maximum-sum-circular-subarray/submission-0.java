class Solution {
    public int maxSubarraySumCircular(int[] nums) {
        
        int n = nums.length;
        int postSum[] = new int[n+1];

        // calc post sum
        int sum = 0;
        for(int i=n-1; i>=0; i--){
            sum += nums[i];
            postSum[i] = Math.max(postSum[i+1], sum);
            System.out.println(sum + " " + postSum[i]);
        }


        int max = nums[0];
        int preSum[] = postSum;
        preSum[0] = nums[0];
        sum = 0;
        int carrySum = 0;
        for(int i=0; i<n; i++){

            sum += nums[i];
            max = Math.max(max, sum + postSum[i+1]);

            carrySum = Math.max(nums[i], nums[i] + carrySum);
            max = Math.max(max, carrySum);
        }

        return max;

    }
}