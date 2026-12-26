class Solution {
    public int[] maxSlidingWindow(int[] nums, int k) {

        int n = nums.length;
        PriorityQueue<Integer> pq = new PriorityQueue<>((a, b) -> nums[b] - nums[a]);

        for(int i=0; i<k; i++){
            pq.offer(i);
        }
        
        int out[] = new int[n-k+1];
        
        for(int i=k; i<n; i++){
            out[i-k] = nums[pq.peek()];
            while(!pq.isEmpty() && pq.peek() <= i-k) pq.poll();

            while(!pq.isEmpty() && nums[pq.peek()]<=nums[i]) pq.poll();

            pq.offer(i);
        }

        out[n-k] = nums[pq.peek()];

         return out;


        
    }
}
/*

1,0
2,1
1,2
0,3



*/
