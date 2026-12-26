class Solution {
    public int numIslands(char[][] grid) {
        
        int out = 0;
        int m = grid.length;
        int n = grid[0].length;
        for(int i=0; i<m; i++){
            for(int j=0; j<n; j++){
                if(grid[i][j]=='1'){
                    out++;
                    fill(i, j, grid);
                }
            }
        }
        return out;
    }


    private void fill(int i, int j, char grid[][]){
        int m = grid.length;
        int n = grid[0].length;

        if(i<0 || i>=m || j<0 || j>=n) return;
        if(grid[i][j]=='0') return;

        grid[i][j] = '0';

        fill(i-1, j, grid);
        fill(i+1, j, grid);
        fill(i, j+1, grid);
        fill(i, j-1, grid);
    }

}
