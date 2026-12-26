class BrowserHistory {

    Stack<String> back = new Stack<>();
    Stack<String> fwd = new Stack<>();

    public BrowserHistory(String homepage) {
        back.push(homepage);
    }
    
    public void visit(String url) {
        back.push(url);
        fwd.clear();
    }
    
    public String back(int steps) {
        while(steps>0 && back.size()>1){
            fwd.push(back.pop());
            steps--;
        }
        return back.peek();
    }
    
    public String forward(int steps) {
        while(steps>0 && !fwd.isEmpty()){
            back.push(fwd.pop());
            steps--;
        }
        return back.peek();
    }
}

/**
 * Your BrowserHistory object will be instantiated and called as such:
 * BrowserHistory obj = new BrowserHistory(homepage);
 * obj.visit(url);
 * String param_2 = obj.back(steps);
 * String param_3 = obj.forward(steps);
 */