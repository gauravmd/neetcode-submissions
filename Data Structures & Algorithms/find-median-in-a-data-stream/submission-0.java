class MedianFinder {

    PriorityQueue<Integer> first = new PriorityQueue<>((a, b) -> Integer.compare(b, a));
    PriorityQueue<Integer> second = new PriorityQueue<>((a, b) -> Integer.compare(a, b));

    public MedianFinder() {
        
    }
    
    public void addNum(int num) {
        first.offer(num);
        second.offer(first.poll());
        if(second.size()>first.size()){
            first.offer(second.poll());
        }
    }
    
    public double findMedian() {
        if(first.size()>second.size()) return first.peek();
        else return (first.peek() + second.peek())/2.0;
    }
}
