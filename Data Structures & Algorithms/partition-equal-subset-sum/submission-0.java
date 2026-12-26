class Solution {
    public boolean canPartition(int[] nums) {

        int n = nums.length;

        int sum = 0;
        for(int num: nums) sum += num;
        if(sum%2==1) return false;

        sum /= 2;
        int dp[][] = new int[n][sum+1];
        for(int arr[]: dp) Arrays.fill(arr, -1);

        return func(0, nums, 0, sum, dp)==1;
        
    }


    private int func(int i, int nums[], int sum, int total, int dp[][]){
        if(sum==total) return 1;
        if(i==nums.length || sum>total) return 0;
        if(dp[i][sum]!= -1) return dp[i][sum];

        int include = sum+nums[i]<=total ? func(i+1, nums, sum+nums[i], total, dp) : 0;
        int exclude = func(i+1, nums, sum, total, dp);
        dp[i][sum] = Math.max(include, exclude);
        return dp[i][sum];
    }
}

/*

1 2 3 4

dp[] = sum

func(i, sum, total, boolean)


    return include || exclude



*/
