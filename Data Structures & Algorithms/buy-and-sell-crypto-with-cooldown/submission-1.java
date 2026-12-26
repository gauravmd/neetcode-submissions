class Solution {
    public int maxProfit(int[] prices) {
        
        int n = prices.length;
        int dp[][] = new int[n+1][n+1];
        for(int arr[]: dp) Arrays.fill(arr, -1);

        return dfs(0, -1, prices, dp);

    }


    private int dfs(int i, int buy, int p[], int dp[][]){
        int n = p.length;
        if(i>=n) return 0;
        if(dp[i+1][buy+1]!=-1) return dp[i+1][buy+1];

        if(buy==-1){
            int wBuy = dfs(i+1, i, p, dp);
            int woBuy = dfs(i+1, -1, p, dp);
            dp[i+1][buy+1] = Math.max(wBuy, woBuy);
        }else{
            if(p[i]>p[buy]){
                int wSell = p[i] - p[buy] + dfs(i+2, -1, p, dp);
                int woSell = dfs(i+1, buy, p, dp);
                dp[i+1][buy+1] = Math.max(wSell, woSell);
            }else{
                dp[i+1][buy+1] = dfs(i+1, buy, p, dp);
            }
        }
        return dp[i+1][buy+1];

    }
}
