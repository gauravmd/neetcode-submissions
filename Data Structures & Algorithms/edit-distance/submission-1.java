class Solution {
    public int minDistance(String word1, String word2) {
        
        int n1 = word1.length();
        int n2 = word2.length();

        int dp[][] = new int[n1][n2];
        for(int arr[]: dp) Arrays.fill(arr, -1);
        return dfs(0, 0, word1, word2, dp);
    }


    private int dfs(int i1, int i2, String word1, String word2, int dp[][]){
        int n1 = word1.length();
        int n2 = word2.length();

        if(i1==n1 && i2==n2) return 0;
        if(i1==n1) return n2-i2;
        if(i2==n2) return n1-i1;

        if(dp[i1][i2]!=-1) return dp[i1][i2];

        if(word1.charAt(i1)==word2.charAt(i2)) 
            return dp[i1][i2] = dfs(i1+1, i2+1, word1, word2, dp);

        return dp[i1][i2] = 1 + Math.min(dfs(i1+1, i2+1, word1, word2, dp),
                                            Math.min(dfs(i1+1, i2, word1, word2, dp), dfs(i1, i2+1, word1, word2, dp))
                                            );
        
    }
}
