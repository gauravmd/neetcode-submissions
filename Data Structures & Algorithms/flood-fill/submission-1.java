class Solution {
    public int[][] floodFill(int[][] image, int sr, int sc, int color) {

        int m = image.length;
        int n = image[0].length;
        if(image[sr][sc]==color) return image;
        boolean seen[][] = new boolean[m][n];
        dfs(sr, sc, image, seen, image[sr][sc], color);
        return image;
    }

    private void dfs(int i, int j, int image[][], boolean seen[][], int prev, int color){

        int m = image.length;
        int n = image[0].length;

        if(i<0 || i>=m || j<0 || j>=n) return ;
        if(seen[i][j]) return;
        if(image[i][j]!=prev) return;

        seen[i][j] = true;
        image[i][j] = color;

        dfs(i+1, j, image, seen, prev, color);
        dfs(i-1, j, image, seen, prev, color);
        dfs(i, j+1, image, seen, prev, color);
        dfs(i, j-1, image, seen, prev, color);
    }
}


/*

dfs(i, j, image[][], seen[][])

    // edge case
    out of bound
    or seen

    // main case
    mark seen

    fill color

    traverse to neighbors


*/