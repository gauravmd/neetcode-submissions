class Solution {
    public boolean isInterleave(String s1, String s2, String s3) {
        
        int n1 = s1.length();
        int n2 = s2.length();
        int n3 = s3.length();

        if(n1+n2!=n3) return false;
        if(n1==0 && n2==0) return true;

        int dp[][] = new int[n1+1][n2+1];
        for(int arr[]: dp) Arrays.fill(arr, -1);
        return match(0, 0, s1, s2, s3, dp)==1;
    }


    private int match(int i1, int i2, String s1, String s2, String s3, int dp[][]){

        int n1 = s1.length();
        int n2 = s2.length();
        int n3 = s3.length();
        int i3 = i1+i2;

        //edge cases
        if(i3==n3) return 1;
        if(i1==n1 && i2==n2) return 0;
        

        if(dp[i1][i2]!=-1) return dp[i1][i2];
        
        if(i1<n1 && s1.charAt(i1)==s3.charAt(i3) && i2<n2 && s2.charAt(i2)==s3.charAt(i3))
            return dp[i1][i2] = Math.max(match(i1+1, i2, s1, s2, s3, dp), match(i1, i2+1, s1, s2, s3, dp));
        if(i1<n1 && s1.charAt(i1)==s3.charAt(i3)) return dp[i1][i2] = match(i1+1, i2, s1, s2, s3, dp);
        if(i2<n2 && s2.charAt(i2)==s3.charAt(i3)) return dp[i1][i2] = match(i1, i2+1, s1, s2, s3, dp);

        return dp[i1][i2] = 0;


    }
}
