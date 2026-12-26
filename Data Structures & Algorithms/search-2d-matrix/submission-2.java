class Solution {
    public boolean searchMatrix(int[][] matrix, int target) {
        
        int m = matrix.length;
        int n = matrix[0].length;

        if(target<matrix[0][0] || target>matrix[m-1][n-1]) return false;


        
        // find the col
        int l = 0; 
        int r = asInt(m-1, n-1, m, n);
        while(l<=r){
            int mid = l + (r-l)/2;
            int midVal = getVal(mid, m, n, matrix);
            if(midVal==target) return true;
            else if(target < midVal) r = mid - 1;
            else l = mid + 1; 
        }

        return false;
    }

    private int asInt(int i, int j, int m, int n){
        return i*n + j;
    }

    private int getVal(int num, int m, int n, int arr[][]){
        int j = num%n;
        int i = num/n;
        return arr[i][j];
    }




}

/*

i, j => i*m + j;

get(i, j) = i*m + j;
get(num){
    j = num%m;
    i = num/m;
}


*/
