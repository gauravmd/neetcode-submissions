class Solution {
    public int networkDelayTime(int[][] times, int n, int k) {
        

        int timeArr[] = new int[n+1];

        Map<Integer, Map<Integer, Integer>> graph = new HashMap<>();

        for(int time[]: times){
            int source = time[0];
            int dest = time[1];
            int t = time[2];
            if(!graph.containsKey(source)) graph.put(source, new HashMap<>());
            graph.get(source).put(dest, t);
        }

        Arrays.fill(timeArr, -1);
        PriorityQueue<Pair<Integer, Integer>> pq = new PriorityQueue<>((a, b)-> a.getValue() - b.getValue());

        pq.offer(new Pair<>(k, 0));

        while(!pq.isEmpty()){
            Pair<Integer, Integer> p = pq.poll();
            int node = p.getKey();
            int weight = p.getValue();
            if(timeArr[node]!=-1) continue;
            timeArr[node] = weight;

            if(!graph.containsKey(node)) continue;
            
            for(Map.Entry<Integer, Integer> nextEntry: graph.get(node).entrySet()){
                int nextNode = nextEntry.getKey();
                int nextWeight = weight + nextEntry.getValue();
                if(timeArr[nextNode]==-1){
                    pq.offer(new Pair<>(nextNode, nextWeight));
                }
            }
        }

        int max = timeArr[0];
        for(int i=1; i<n+1; i++){
            if(timeArr[i]==-1) return -1;
            max = Math.max(max, timeArr[i]);
        }

        return max;


    }
}
