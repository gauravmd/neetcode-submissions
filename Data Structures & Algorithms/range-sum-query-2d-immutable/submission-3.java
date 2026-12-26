class NumMatrix {

    int sumArr[][];

    public NumMatrix(int[][] matrix) {
        // this.matrix = matrix;
        int m = matrix.length;
        int n = matrix[0].length;
        sumArr = new int[m][n];


        // first row
        int sum = 0;
        for(int j=0; j<n; j++){
            sum += matrix[0][j];
            sumArr[0][j] = sum;
        }

        // rest of matrix
        for(int i=1; i<m; i++){
            sum = 0;
            for(int j=0; j<n; j++){
                sum += matrix[i][j];
                sumArr[i][j] = sum + sumArr[i-1][j];
            }
        }
    }

    
    public int sumRegion(int r1, int c1, int r2, int c2) {

       // if(row1==row2 && col1==col2) return matrix [row1][row2];

       if(r1==0 && c1==0) return sumArr[r2][c2];
       if(r1==0) return sumArr[r2][c2] - sumArr[r2][c1-1];
       if(c1==0) return sumArr[r2][c2] - sumArr[r1-1][c2]; 
       
       return sumArr[r2][c2] - sumArr[r1-1][c2] - sumArr[r2][c1-1] + sumArr[r1-1][c1-1];
        
    }
}