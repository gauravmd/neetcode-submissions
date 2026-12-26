class Solution {
    public int change(int amount, int[] coins) {
        
        int dp[] = new int[amount+1];

        dp[0] = 1;
        for(int coin: coins){
            for(int i=coin; i<=amount; i++){
                dp[i] += dp[i-coin];
            }
        }

        return dp[amount];
    }
}

/*

0 1 2 3 4 5
  1 1 1 1 1
  1 2 2 2 2
  1 2 3

dp[0] = 0;

    dp[] += dp[i-coin]



*/
