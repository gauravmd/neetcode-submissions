class Edge{
    int d;
    double p;

    Edge(int d, double p){
        this.d = d;
        this.p = p;
    }
}

class Solution {
    public double maxProbability(int n, int[][] edges, double[] succProb, int start_node, int end_node) {

        var list = new ArrayList<List<Edge>>();
        for(int i=0; i<n; i++){
            list.add(new ArrayList<>());
        }

        for(int i=0; i<edges.length; i++){
            int s = edges[i][0];
            int d = edges[i][1];
            double p = succProb[i];

            list.get(s).add(new Edge(d, p));
            list.get(d).add(new Edge(s, p));
        }


        var q = new PriorityQueue<Edge>((a, b) -> Double.compare(b.p, a.p));

        boolean seen[] = new boolean[n];
        q.offer(new Edge(start_node, 1.0));

        int end = end_node;

        while(!q.isEmpty()){
            var edge = q.poll();
            if(edge.d==end) return edge.p;

            seen[edge.d] = true;

            for(Edge nxt: list.get(edge.d)){
                if(seen[nxt.d]) continue;

                q.offer(new Edge(nxt.d, nxt.p * edge.p));
            }
        }

        return 0;
        
        
    }
}