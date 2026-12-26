class Solution {

    int neighbors[][] = {{1, 0}, {-1, 0}, {0, 1}, {0, -1}};
    public int maxAreaOfIsland(int[][] grid) {

        int m = grid.length;
        int n = grid[0].length;
        int max = 0;

        for(int i=0; i<m; i++){
            for(int j=0; j<n; j++){
                if(grid[i][j]==1){
                    int area = findMax(i, j, grid);
                    max = Math.max(max, area);
                }
            }
        }

        return max;
        
    }

    private int findMax(int i, int j, int grid[][]){
        int m = grid.length;
        int n = grid[0].length;

        int size = 0;
        LinkedList<int[]> q = new LinkedList<>();
        int start[] = {i, j};
        q.offer(start);
        while(!q.isEmpty()){
            int arr[] = q.poll();
            int x = arr[0];
            int y = arr[1];
            if(grid[x][y]==0) continue;
            grid[x][y] = 0;
            size++;
            for(int neighbor[]: neighbors){
                int xnew = x + neighbor[0];
                int ynew = y + neighbor[1];
                if(xnew>=0 && xnew<m && ynew>=0 && ynew<n && grid[xnew][ynew]==1){
                    int next[] = {xnew, ynew};
                    q.offer(next);
                }
            }
        }
        return size;
    }
}


/*


seen

    if(grid i j is 1)

    max(){
        list<>
    }



*/
