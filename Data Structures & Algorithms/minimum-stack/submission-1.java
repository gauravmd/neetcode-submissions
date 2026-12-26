class MinStack {

    Stack<Integer> stack;
    Stack<Integer> min;

    public MinStack() {
        stack = new Stack<>();
        min = new Stack<>();
    }
    
    public void push(int val) {
        if(min.isEmpty() || val<=min.peek()){
            min.push(val);
        }
        stack.push(val);
        // System.out.println("After add " + val);
        // System.out.println(stack);
        // System.out.println(min);
    }
    
    public void pop() {
        int val = stack.pop();
        if(val==min.peek()) min.pop();
        // System.out.println("After removing " + val);
        // System.out.println(stack);
        // System.out.println(min);
    }
    
    public int top() {
        return stack.peek();
    }
    
    public int getMin() {
        return min.peek();
    }
}
