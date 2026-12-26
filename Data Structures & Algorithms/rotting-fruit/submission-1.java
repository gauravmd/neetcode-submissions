class Solution {

    int adjs[][] = {{1,0}, {-1,0}, {0, -1}, {0, 1}};

    public int orangesRotting(int[][] grid) {
        
        int fresh = 0;
        var q = new LinkedList<int[]>();
        int m = grid.length;
        int n = grid[0].length;

        for(int i=0; i<m; i++){
            for(int j=0; j<n; j++){
                if(grid[i][j]==1) {
                    int entry[] = {i, j};
                    q.offer(entry);
                }
            }
        }

        int cycle = 0;
        while(!q.isEmpty()){
            int size = q.size();
            LinkedList<int[]> rottenq = new LinkedList<>();
            for(int i=0; i<size; i++){
                int entry[] = q.poll();
                int x = entry[0];
                int y = entry[1];
                boolean rotten = false;
                for(int adj[]: adjs){
                    int xadj = x + adj[0];
                    int yadj = y + adj[1];

                    if(xadj<0 || xadj >= m || yadj < 0 || yadj >= n) continue;
                    if(grid[xadj][yadj]==2) {
                        rotten = true;
                        break;
                    }
                }
                if(rotten){
                    rottenq.offer(entry);
                }else{
                    q.offer(entry);
                }
            }

            for(int arr[]: rottenq){
                grid[arr[0]][arr[1]] = 2;
            }


            if(size==q.size()) return -1;

            cycle++;
        }

        return cycle;


    }
}

/*

1. count total fresh

2. add all rotten to q

3. BFS
    expand pick neighbor
    if fresh fruit, fresh--
    if(fresh==0) return iteration


*/
