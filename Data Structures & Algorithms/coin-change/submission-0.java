class Solution {
    public int coinChange(int[] coins, int amount) {
        if(amount==0) return 0;
        int dp[] = new int[amount+1];
        Arrays.fill(dp, amount+1);

        for(int coin: coins){
            if(coin<=amount) dp[coin] = 1;
            for(int i=coin; i<=amount; i++){
                dp[i] = Math.min(dp[i], 1+dp[i-coin]);
            }
        }

        return dp[amount]==amount+1 ? -1 : dp[amount];
    }
}

/*
   0 1 2 3 4 5
1. 0 1 2 3 4 5
5  0 0 0 0 1 
10

    Math.min(dp[i], dp[i-coin[j]])

*/
