class Solution {

    int arrs[][] = {{1, 0}, {-1, 0}, {0, 1}, {0, -1}};
    Map<Integer, Integer> map = new HashMap<>();
    public int maxAreaOfIsland(int[][] grid) {

        int m = grid.length;
        int n = grid[0].length;
        int max = 0;

        for(int i=0; i<m; i++){
            for(int j=0; j<n; j++){
                if(grid[i][j]==1){
                    fill(i, j, grid, i*n + j);
                }
            }
        }

        for(int key: map.keySet()){
            max = Math.max(max, map.get(key));
        }

        return max;
        
    }

    private void fill(int i, int j, int grid[][], int id){
        int m = grid.length;
        int n = grid[0].length;

        if(i<0 || i>=m || j<0 || j>=n) return;
        if(grid[i][j]==0) return;

        map.put(id, map.getOrDefault(id, 0) + 1);
        grid[i][j]=0;
        for(int arr[]: arrs){
            fill(i+arr[0], j+arr[1], grid, id);
        }
    }
}


/*


seen

    if(grid i j is 1)

    max(){
        list<>
    }



*/
