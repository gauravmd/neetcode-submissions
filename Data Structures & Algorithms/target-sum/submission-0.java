class Solution {
    public int findTargetSumWays(int[] nums, int target) {

        int n = nums.length;
        int sum = 0;
        for(int num: nums) sum+=num;

        int dpPos[][] = new int[n][sum+1];
        int dpNeg[][] = new int[n][sum+1];

        for(int arr[]: dpPos) Arrays.fill(arr, -1);
        for(int arr[]: dpNeg) Arrays.fill(arr, -1);

        return func(0, nums, 0, target, dpPos, dpNeg);
        
    }

    private int func(int i, int nums[], int sum, int target, int dpPos[][], int dpNeg[][]){
        if(i==nums.length){
            return sum==target ? 1 : 0;
        }
        
        int dp[][] = sum >= 0 ? dpPos : dpNeg;
        int sumAbs = Math.abs(sum);
        if(dp[i][sumAbs]!=-1) return dp[i][sumAbs];

        dp[i][sumAbs] = func(i+1, nums, sum+nums[i], target, dpPos, dpNeg) 
                    + func(i+1, nums, sum-nums[i], target, dpPos, dpNeg);

        return dp[i][sumAbs];
    }
}


/*

func i, sum

    if(i==lengh)
        if(sum==target) return 1 else 0;

    func(i+1, sum+nums[i])
    + func(i-1, sum-nums[i])




*/
