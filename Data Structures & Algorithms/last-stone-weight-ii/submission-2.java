class Solution {
    public int lastStoneWeightII(int[] stones) {


        int sum = Arrays.stream(stones).sum();
        int target = sum/2;
        boolean prev[] = new boolean[target+1];
        prev[0] = true;
        for(int stone: stones){
            boolean curr[] = new boolean[target+1];
            for(int i=0; i<target+1; i++){
                curr[i] = prev[i] || ((i-stone >= 0) ? prev[i-stone] : false);
            }
            prev = curr;
        }
        
        for(int i=target; i>=0; i--){
            if(prev[i]){
                return sum - 2*i;
            }
        }

        return 0;
        
    }
}