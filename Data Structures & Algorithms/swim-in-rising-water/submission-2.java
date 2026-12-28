class Solution {

    private int[][] adjArr = {{1, 0}, {-1, 0}, {0, -1}, {0, 1}};
    public int swimInWater(int[][] grid) {
        
        int n = grid.length;


        boolean seen[][] = new boolean[n][n];

        var q = new PriorityQueue<int []>((a, b)-> Integer.compare(a[2], b[2]));

        q.offer(new int[]{0, 0, grid[0][0]});

        while(!q.isEmpty()){

            int minArr[] = q.poll();
            int x = minArr[0];
            int y = minArr[1];
            int t = minArr[2];

            if(x==n-1 && y==n-1) return t;

            seen[x][y] = true;

            for(int adj[]: adjArr){
                int i = x + adj[0];
                int j = y + adj[1];
                if(i<0 || j<0 || i>=n || j>=n) continue;
                if(seen[i][j]) continue;

                q.offer(new int[]{i, j, Math.max(t, grid[i][j])});
            }

        }

        return -1;


    }
}


/*



dijktra

heap [x, y, t]




max grid -> t


approach 1
binary search -> 0 (0,0) to max
    check minum that satisfies 

criteria -> it goes to (n-1, n-1)
-> 
log (max) * O(n2)

approach 2
dijkstra alpg

E log E
n2 log n2 n2 log n




*/
