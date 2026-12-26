class Solution {
    public boolean searchMatrix(int[][] matrix, int target) {
      

        int n = matrix.length;

        int l = 0;
        int r = n-1;
        int match = -1;
        while(l<=r){
            int mid = l + (r-l)/2;
            if(target>=matrix[mid][0]){
                match = mid;
                l = mid+1;
            }else{
                r = mid-1;
            }
        }
        System.out.println(match);

        if(match==-1) return false;

        return searchArr(matrix[match], target);


    }


    private boolean searchArr(int arr[], int target){
        int n = arr.length;

        int l = 0;
        int r = n-1;

        int match=-1;
        while(l<=r){
            int mid = l + (r-l)/2;
            if(target>=arr[mid]){
                match=mid;
                l = mid+1;
            }else{
                r = mid-1;
            }
        }

        if(match==-1) return false;
        if(arr[match]==target) return true;
        return false;
    }




}

/*


find the floor row,

search that row to find the floow col for that row

*/
