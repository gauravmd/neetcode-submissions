class Solution {
    public int maxTurbulenceSize(int[] arr) {


        int n = arr.length;
        int l = 0;
        int r = 0;

        int max = 1;
        int prev = 0;
        while(r+1<n){
            int curr = arr[r]==arr[r+1] ? 0 : (arr[r] < arr[r+1] ? -1 : 1);

            if(curr==0){
                l = r + 1;
            }else{
                if(prev==0){
                    max = Math.max(max, r+1-l+1);
                }else if(prev+curr==0){
                    max = Math.max(max, r+1-l+1);
                }else{
                    l = r;
                }
            }
            prev = curr;

            r++;
        }

        return max;

        
    }
}