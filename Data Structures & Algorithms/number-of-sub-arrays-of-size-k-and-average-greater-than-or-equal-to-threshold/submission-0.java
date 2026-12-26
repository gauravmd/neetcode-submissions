class Solution {
    public int numOfSubarrays(int[] arr, int k, int threshold) {
        

        int n = arr.length;
        int l =0;
        int r = 0;
        long sum = 0;
        int out = 0;
        for(; r<n; r++){

            sum += arr[r];
            if(r-l+1>k){
                sum -= arr[l];
                l++;
            }

            if(r-l+1==k && sum/k>=threshold) out++;

        }

        return out;


    }
}