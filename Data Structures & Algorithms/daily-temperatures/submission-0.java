class Solution {
    public int[] dailyTemperatures(int[] temperatures) {

        int[] t = temperatures;
        int res[] = new int[t.length];
        Stack<Integer> stack = new Stack<>();
        for(int i=0; i<t.length; i++){
            while(!stack.isEmpty() && t[stack.peek()]<t[i]){
                int prev = stack.pop();
                res[prev] = i-prev;
            }

            stack.push(i);
        }

        while(!stack.isEmpty()){
            res[stack.pop()] = 0;
        }
        
        return res;
    }
}
