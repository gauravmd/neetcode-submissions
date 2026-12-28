class Solution {

    private int dist(int x1, int y1, int x2, int y2){
        return Math.abs(x1-x2) + Math.abs(y1-y2);
    }

    private int dist(int p1[], int p2[]){
        return dist(p1[0], p1[1], p2[0], p2[1]);
    }

    public int minCostConnectPoints(int[][] points) {
        
        int n = points.length;

        var q = new PriorityQueue<int []>(
            (a, b) -> Integer.compare(dist(points[a[0]], points[a[1]]), dist(points[b[0]], points[b[1]]))
            );

        boolean seen[] = new boolean[n];

        q.offer(new int[]{0, 0});

        int cost = 0;

        while(!q.isEmpty()){

            int edge[] = q.poll();
            int s = edge[0];
            int d = edge[1];

            if(seen[d]) continue;

            seen[d] = true;
            cost += dist(points[s], points[d]);
            
            for(int i=0; i<n; i++){
                if(seen[i] || d==i) continue;
                
                q.offer(new int[]{d, i});

            }

        }

        return cost;


    }
}


/*

Dik
<x, y, 0>

poll min

point chekc against other points not seen and add to list

mst






*/