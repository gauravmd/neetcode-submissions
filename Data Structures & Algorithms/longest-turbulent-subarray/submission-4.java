class Solution {
    public int maxTurbulenceSize(int[] arr) {
        if(arr.length==0) return 0;
        if(arr.length==1) return 1;
        int max = 1;
        int start = 0;
        Boolean prevIncrease = null;
        for(int i=1; i<arr.length; i++){
            if(prevIncrease==null){
                if(arr[i-1]<arr[i]) {
                    prevIncrease = true;
                    start = i-1;
                }else if(arr[i-1]>arr[i]) {
                    prevIncrease = false;
                    start = i-1;
                }
            }else{
                if(prevIncrease && arr[i-1]<=arr[i]){
                    prevIncrease = null;
                    i--;
                }else if(!prevIncrease && arr[i-1]>=arr[i]){
                    prevIncrease = null;
                    i--;
                }else{
                    prevIncrease = !prevIncrease;
                    max = Math.max(max, i-start+1); 
                }
            }
            if(prevIncrease!=null){
                max = Math.max(max, i-start+1);
            }
        }

        return max;


    }
}

/*

 start is 2 steps away 
    if increasing max
    or if decreasing max
    else if prev < i or prev > i, start = i-1
    else start=i
 if start is 



for right -> 1 to n-1
if shouldIncrease && i-1 < i
    max = max(right-left)
    shouldIncrease false
else if(i-1) < i
    shouldIn



*/