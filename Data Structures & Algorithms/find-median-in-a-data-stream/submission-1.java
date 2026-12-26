class MedianFinder {

    PriorityQueue<Integer> first;
    PriorityQueue<Integer> second;

    public MedianFinder() {
        first = new PriorityQueue<>(Comparator.reverseOrder());
        second = new PriorityQueue<>();
    }
    
    public void addNum(int num) {
        first.offer(num);
        second.offer(first.poll());
        if(first.size() < second.size()){
            first.offer(second.poll());
        }
    }
    
    public double findMedian() {
        if(first.size()==second.size()) return (1.0 * first.peek() + second.peek())/2;
        else return first.peek();
    }
}

/*

pq first - should have the smallest first half - top should be the largest
second - should have the largest 2nd half - top should be the smalles

evry new element 
should be added to first, then to second and then back to first
if first - second > 1 add to second




*/
