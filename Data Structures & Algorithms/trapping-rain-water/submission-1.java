class Solution {
    public int trap(int[] height) {
        
        int h[] = height;
        int n = h.length;

        int wallR[] = new int[n];
        wallR[n-1] = h[n-1];
        for(int i=n-2; i>=0; i--){
            wallR[i] = Math.max(h[i], wallR[i+1]);
        }

        int out = 0;

        int wallL = h[0];
        for(int i=1; i<n-1; i++){

            int water = Math.min(wallL, wallR[i+1]) - h[i];
            out += Math.max(0, water);

            wallL = Math.max(h[i], wallL);

        }

        return out;


    }
}
