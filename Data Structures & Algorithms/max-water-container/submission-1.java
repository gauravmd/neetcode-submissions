class Solution {
    public int maxArea(int[] heights) {

        int h[] = heights;
        int n = h.length;

        int l = 0;
        int r = n-1;
        int max = 0;
        while(l<r){
            int area = (r-l) * Math.min(h[l], h[r]);
            max = Math.max(area, max);
            if(h[l]>h[r]){
                r--;
            }else{
                l++;
            }
        }
        return max;

        
    }
}
