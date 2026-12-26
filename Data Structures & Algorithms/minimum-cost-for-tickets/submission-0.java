class Solution {
    public int mincostTickets(int[] days, int[] costs) {
        
        int dp[] = new int[366];

        boolean travel[] = new boolean[366];
        for(int day: days) travel[day] = true;

        for(int i=1; i<366; i++){
            dp[i] = dp[i-1];
            if(travel[i]) dp[i] += costs[0];
            dp[i] = Math.min(dp[i], costs[1] + (i-7>=0 ? dp[i-7] : 0));
            dp[i] = Math.min(dp[i], costs[2] + (i-30>=0 ? dp[i-30] : 0));
        }

        // for(int i=1; i<366; i++) dp[i] = travel[i] ? dp[i-1] + costs[0] : dp[i-1];
        // for(int i=1; i<366; i++) dp[i] = Math.min(dp[i], i-7>=0 ? dp[i-7]+costs[1] : costs[1]);
        // for(int i=1; i<366; i++) dp[i] = Math.min(dp[i], i-30>=0 ? dp[i-30]+costs[2]: costs[2]);

        return dp[365];
    }
}

/*
1 4 6 7 8  20
2 4 6 8 10 12
2 4 6 7 9  12



*/