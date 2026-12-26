class Solution {
    public int climbStairs(int n) {
        
        int one = 1;
        int two = 1;

        for(int i=2; i<=n; i++){
            int curr = one + two;
            two = one;
            one = curr;
        }

        return one;

    }
}

/*

0 - 1
1 - 1


*/
