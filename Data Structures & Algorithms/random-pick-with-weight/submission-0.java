class Solution {

    int arr[];
    int n=0;
    Random r;
    
    public Solution(int[] w) {

        r = new Random();
        for(int weight: w) n += weight;

        arr = new int[n];

        int j = 0;
        for(int i=0; i<w.length; i++){
            int len = w[i];
            for(int k=0; k<len; k++){
                arr[j++] = i;
            }
        }
        
    }

    public int pickIndex() {
        return arr[r.nextInt(n)];
    }
}

/*

sum of weights
arr[] = sum
Random


*/

/**
 * Your Solution object will be instantiated and called as such:
 * Solution obj = new Solution(w);
 * int param_1 = obj.pickIndex();
 */