class Solution {
    public int maxArea(int[] heights) {
        int n = heights.length;
        int left = 0;
        int right = n-1;
        int max = 0;
        while(left<right){
            int area = Math.min(heights[left], heights[right]) * (right-left);
            max = Math.max(area, max);
            if(heights[left]<heights[right]) left++;
            else right--;
        }
        return max;
    }
}

/*
 1 7 2 5 4 7 3 6
 0.1 2 3 4 5 6 7           

 0,7 -> 7
 1,7 -> 36



*/
