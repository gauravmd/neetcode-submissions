class Solution {
    public int findTargetSumWays(int[] nums, int target) {
        
        int sum = Arrays.stream(nums).sum();
        if (sum < Math.abs(target) || (sum + target) % 2 != 0) return 0;
        int s1 = (sum + target) / 2;
        int n = s1 + 1;
        int prev[] = new int[n];
        prev[0] = 1;
        for(int num: nums){
            int curr [] = new int[n];
            for(int i=0; i<n; i++){
                curr[i] += prev[i];
                if(i-num>=0) curr[i] += prev[i-num];
            }
            prev = curr;
        }

        return prev[s1];
    }
}


/*

target



*/