class Solution {

    private int[][] adjArr = {{1, 0}, {-1, 0}, {0, -1}, {0, 1}};


    public int swimInWater(int[][] grid) {

        int max = grid[0][0];
        for(int arr[]: grid)
            max = Math.max(max, Arrays.stream(arr).max().getAsInt());

        int l = grid[0][0];

        int r = max;

        int min = max;

        while(l<=r){
            int mid = l + (r-l)/2;
            boolean isValid = valid(grid, mid);
            if(isValid){
                min = mid;
                r = mid - 1;
            }else{
                l = mid+1;
            }
        }

        return min;
        
    }

    private boolean valid(int grid[][], int t){

        int n = grid.length;

        if(grid[0][0]>t) return false;

        var q = new LinkedList<int []>();

        q.offer(new int[]{0,0});

        boolean seen[][] = new boolean[n][n];
        seen[0][0] = true;

        while(!q.isEmpty()){
            int arr[] = q.poll();
            int x = arr[0];
            int y = arr[1];
            if(x==n-1 && y==n-1 ) return true;

            for(int adj[]: adjArr){
                int i = x + adj[0];
                int j = y + adj[1];
                if(i<0 || j<0 || i>=n || j>=n) continue;
                if(seen[i][j] || grid[i][j]>t) continue;

                seen[i][j] = true;
                q.offer(new int[]{i, j});
            }

        }

        return false;

    }
}
