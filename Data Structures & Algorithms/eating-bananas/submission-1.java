class Solution {
    public int minEatingSpeed(int[] piles, int h) {
        
        int max = piles[0];
        for(int num: piles) max = Integer.max(max, num);

        int l = 1; int r = max;
        int k = 0;
        while(l<=r){
            int m = l + (r-l)/2;
            boolean matches = match(piles, h, m);
            if(matches){
                k = m;
                r = m-1;
            }else{
                l = m+1;
            }
        }

        return k;

    }


    private boolean match(int arr[], int h, int k){

        for(int count: arr){
            h -= (count/k);
            if(count%k != 0) h--;
            if(h<0) return false;
        }

        return h>=0;

    }
}
