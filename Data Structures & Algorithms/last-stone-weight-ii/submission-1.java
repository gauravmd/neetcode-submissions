class Solution {
    public int lastStoneWeightII(int[] stones) {
        int sum = 0;
        for(int stone: stones) sum += stone;

        int dp[][] = new int[stones.length][sum/2+1];
        for(int arr[]: dp) Arrays.fill(arr, -1);
        int maxClose = dfs(0, stones, 0, sum/2, dp);
        return Math.abs((sum-maxClose)-maxClose);
    }


    private int dfs(int i, int stones[], int weight, int target, int dp[][]){

        if(i==stones.length) return 0;
        if(weight==target) return 0;
        if(weight>target) return 0;

        if(dp[i][weight]!=-1) return dp[i][weight]; 

        int include = 0;
        if(weight+stones[i]<=target)
            include = stones[i] + dfs(i+1, stones, weight+stones[i], target, dp);

        int exclude = dfs(i+1, stones, weight, target, dp);
        dp[i][weight] = Math.max(include, exclude);
        return dp[i][weight];
    }
}

/*


2 4 1 5 6 3
          
2 4 6

10 8 2 1


3 2 2

40 33 31 26 21

  26 7

*/