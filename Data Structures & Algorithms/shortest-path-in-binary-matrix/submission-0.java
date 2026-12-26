class Solution {

    private static int arrs[][] = {{-1, 0}, {1, 0}, {0, 1}, {0, -1}, {-1, -1}, {-1, 1}, {1, -1}, {1, 1}};

    public int shortestPathBinaryMatrix(int[][] grid) {
        
        int m = grid.length;
        int n = grid[0].length;

        if(grid[0][0]==1 || grid[m-1][n-1]==1) return -1;
        if(m==1 && n==1) return 1;
        
        LinkedList<int []> q = new LinkedList<>();

        int first[] = {0,0};
        grid[0][0]=-1;
        q.offer(first);

        int count = 1;

        while(!q.isEmpty()){
            int size = q.size();
            for(int i=0; i<size; i++){

                int num[] = q.pollFirst();
                int x = num[0];
                int y = num[1];

                for(int arr[]: arrs){
                    int xnew = x + arr[0];
                    int ynew = y + arr[1];
                    if(xnew < 0 || xnew >= m || ynew < 0 || ynew >= n ) continue;
                    if(xnew==m-1 && ynew==n-1) return count+1;
                    if(grid[xnew][ynew]!=0) continue;
                    
                    grid[xnew][ynew] = -1;
                    int newarr[] = {xnew, ynew};
                    q.offerLast(newarr);
                }

            }
            count++;
        }

        return -1;

    }
}