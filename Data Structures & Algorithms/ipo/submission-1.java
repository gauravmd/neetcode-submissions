class Solution {
    public int findMaximizedCapital(int k, int w, int[] profits, int[] capital) {
        
        int n = profits.length;

        var q = new PriorityQueue<Integer>(Comparator.comparingInt((Integer i) -> profits[i]).reversed());

        var reserve = new PriorityQueue<Integer>(Comparator.comparingInt(i -> capital[i]));

        for(int i=0; i<n; i++){
            reserve.offer(i);
        }

        int out = 0;
        int curr = w;
        for(int j=0; j<k; j++){

            while(!reserve.isEmpty() && curr >= capital[reserve.peek()]){
                q.offer(reserve.poll());
            }

            if(q.isEmpty()) break;

            int i = q.poll();
            curr += profits[i];
        }

        return curr;




    }
}

/*

actual -> profit - capital
add all projects to q
- until peek < current, reserve
for(k times){
    remove the top i with weight above curr into other heap (other ehap should be sorted by weight)
    add the element back

}




*/