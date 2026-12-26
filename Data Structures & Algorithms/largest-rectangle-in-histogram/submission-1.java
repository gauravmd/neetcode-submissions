class Solution {
    public int largestRectangleArea(int[] heights) {


        Stack<Pair<Integer, Integer>> stack = new Stack<>();
        int h[] = heights;
        int n = h.length;
        int max = 0;
        for(int i=0; i<n; i++){
            max = Math.max(max, h[i]);
            int start = i;
            while(!stack.isEmpty() && stack.peek().getKey()>h[i]){
                int prevIndex = stack.peek().getValue();
                int prevHeight = stack.peek().getKey();
                max = Math.max(max, prevHeight * (i - prevIndex));
                start = prevIndex;
                stack.pop();
            }
            stack.push(new Pair<>(h[i], start));
        }

        while(!stack.isEmpty()){
            int prevIndex = stack.peek().getValue();
            int height = stack.peek().getKey();
            max = Math.max(max, height * (n-1 - prevIndex + 1));
            stack.pop();
        }

        return max;
        
    }
}

/*

max 6

2 1 5 6 2 3
0 1 2 3 4 5 

1 2   
0 2 

7 1 7 2 2 4
0 1 2 3 4 5

pop stack until height >=
 
1 2 4
0 2 5

*/
