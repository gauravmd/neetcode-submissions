class Solution {
    public double maxProbability(int n, int[][] edges, double[] succProb, int start_node, int end_node) {
        

        Map<Integer, Map<Integer, Double>> graph = new HashMap<>();

        for(int i=0; i<edges.length; i++){
            int edge[] = edges[i];
            double p = succProb[i];
            if(!graph.containsKey(edge[0])) graph.put(edge[0], new HashMap<>());
            if(!graph.containsKey(edge[1])) graph.put(edge[1], new HashMap<>());
            graph.get(edge[0]).put(edge[1], p);
            graph.get(edge[1]).put(edge[0], p);
        }

        double p[] = new double[n];
        Arrays.fill(p, -1);

        PriorityQueue<Pair<Integer, Double>> pq = new PriorityQueue<>((a, b) -> Double.compare(b.getValue(), a.getValue()));

        pq.offer(new Pair<>(start_node, 1.0));

        while(!pq.isEmpty()){
            Pair<Integer, Double> pair = pq.poll();
            int node = pair.getKey();
            double prob = pair.getValue();
            if(node==end_node) return prob;
            if(p[node]!=-1) continue;

            p[node] = prob;
            if(!graph.containsKey(node)) continue;

            for(Map.Entry<Integer, Double> entry: graph.get(node).entrySet()){
                int nextNode = entry.getKey();
                double nextProb = entry.getValue() * prob;
                if(p[nextNode]!=-1) continue;

                pq.offer(new Pair<>(nextNode, nextProb));
            }
        }

        return p[end_node]==-1 ? 0 : p[end_node];

    }
}