class Solution {
    public boolean canPartition(int[] nums) {

        int n = nums.length;

        int sum = 0;
        for(int num: nums) sum += num;
        if(sum%2==1) return false;

        sum /= 2;
        boolean dp[][] = new boolean[n][sum+1];

        // memoization
        if(nums[0]<=sum) dp[0][nums[0]] = true;
        for(int i=0; i<n; i++) dp[i][0] = true;
        
        
        for(int i=1; i<n; i++){
            for(int j=1; j<=sum; j++){
                dp[i][j] = dp[i-1][j]; // exclude
                if(j-nums[i]>=0)
                    dp[i][j] = dp[i][j] || dp[i-1][j-nums[i]]; // include
            }
        }

        return dp[n-1][sum];
    }
}

/*
 0 1 2 3 4 5 6
2    T   T
3      T.  T  
4.       

1 2 3 4

dp[] = sum

func(i, sum, total, boolean)


    return include || exclude



*/
