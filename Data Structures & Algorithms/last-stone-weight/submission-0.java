class Solution {
    public int lastStoneWeight(int[] stones) {
        
        var q = new PriorityQueue<Integer>((a, b) -> Integer.compare(b, a));

        for(int stone: stones){
            q.offer(stone);
        }

        while(q.size()>=2){
            int s1 = q.poll();
            int s2 = q.poll();
            if(s1!=s2) q.offer(s1-s2);
        }

        if(q.size()>0) return q.poll();
        return 0;

    }
}
