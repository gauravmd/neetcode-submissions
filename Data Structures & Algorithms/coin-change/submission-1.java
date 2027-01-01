class Solution {
    public int coinChange(int[] coins, int amount) {
        
        int dp[] = new int[amount+1];

        Arrays.fill(dp, amount+1);

        dp[0] = 0;
        for(int coin: coins){
            if(coin>amount) continue;
            dp[coin] = 1;
            for(int i=coin; i<=amount; i++){
                dp[i] = Math.min(dp[i], dp[i-coin]+1);
            }
        }

        return dp[amount]==amount+1 ? -1 : dp[amount];


    }
}

/*

dp[amount+1]

dp[curr] = min(curr, dp[curr-coin]+1)


*/
