class NumMatrix {

    int rowColSum[][];
    int rowSum[][];
   // int matrix[][];

    public NumMatrix(int[][] matrix) {
       // this.matrix = matrix;
        int m = matrix.length;
        int n = matrix[0].length;
        rowColSum = new int[m][n];
        for(int i=0; i<m; i++){
            rowColSum[i][0] = matrix[i][0];
            for(int j=1; j<n; j++){
                rowColSum[i][j] = rowColSum[i][j-1] + matrix[i][j];
            }
        }

        for(int i=1; i<m; i++){
            for(int j=0; j<n; j++){
                rowColSum[i][j] += rowColSum[i-1][j];
            }
        }
    }
    
    public int sumRegion(int row1, int col1, int row2, int col2) {

       // if(row1==row2 && col1==col2) return matrix [row1][row2];
        
        if(row1>0 && col1>0)
            return rowColSum[row2][col2] - rowColSum[row1-1][col2] - rowColSum[row2][col1-1] + rowColSum[row1-1][col1-1];
        else if(row1>0)
            return rowColSum[row2][col2] - rowColSum[row1-1][col2];
        else if(col1>0)
            return rowColSum[row2][col2] - rowColSum[row2][col1-1];
        else 
            return rowColSum[row2][col2];
        
    }
}

/*
 3 0 1 4 2   3  3  4  8 10
 5 6 3 2 1.  5 11 14 16 17
 1 2 0 1 5.  1  3  3  4  9 
 4 1 0 1 7
 1 0 3 0 5

 3  0  4  8 10
 8 14 18 24 27 



*/

/**
 * Your NumMatrix object will be instantiated and called as such:
 * NumMatrix obj = new NumMatrix(matrix);
 * int param_1 = obj.sumRegion(row1,col1,row2,col2);
 */