class Solution {

    int neighbors[][] = {{-1, 0}, {1, 0}, {0, 1}, {0, -1}};

    public int swimInWater(int[][] grid) {

        int n = grid.length;
        int water[][] = new int[n][n];
        for(int arr[]: water) Arrays.fill(arr, -1);

        PriorityQueue<Pair<int[], Integer>> pq = new PriorityQueue<>((a, b) -> a.getValue()-b.getValue());

        int start[] = {0, 0};
        pq.offer(new Pair<>(start, grid[start[0]][start[1]]));
       
        while(!pq.isEmpty()){
            Pair<int[], Integer> pair = pq.poll();
            int i = pair.getKey()[0];
            int j = pair.getKey()[1];
            int w = pair.getValue();
            if(i==n-1 && j==n-1) return w;
            if(water[i][j]!=-1) continue;

            water[i][j] = w;
            for(int neighbor[]: neighbors){
                int inew = i+neighbor[0];
                int jnew = j+neighbor[1];
                if(inew<0 || jnew<0 || inew>=n || jnew >=n || water[inew][jnew]!=-1) continue;

                int wnew = Math.max(w, grid[inew][jnew]);
                int arr[] = {inew, jnew};
                pq.offer(new Pair<>(arr, wnew));
            }

        }

        return water[n-1][n-1];
        
    }
}
