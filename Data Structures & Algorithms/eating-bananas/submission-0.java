class Solution {
    public int minEatingSpeed(int[] piles, int h) {
        
        int pMax = piles[0];
        for(int pile: piles) pMax = Math.max(pMax, pile);

        int l = 1; 
        int r = pMax;

        while(l<=r){
            int mid = l + (r-l)/2;
            if(satisfy(mid, piles, h)){
                r = mid - 1;
            }else{
                l = mid + 1;
            }
        }

        return l;

    }

    private boolean satisfy(int rate, int piles[], int h){
        
        int req = 0;
        for(int pile: piles){
            int i = pile/rate + (pile%rate==0 ? 0 : 1);
            req += i;
            //System.out.println("num " + pile + " " + rate + " " + i);
        }
       // System.out.println("rate " + rate + " " + req + " "  +(req<=h));
        return req <= h;
    }
}

/*

4 10 23 25

1 to max

mid 

satisfy(piles, h, rate){
    req += p
}

l - 1, r - n-1
    if mid - satisfy
        r = mid-1
    else
        l = mid+1


*/
