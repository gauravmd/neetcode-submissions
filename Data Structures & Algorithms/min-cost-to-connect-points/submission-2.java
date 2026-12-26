class Solution {

    public int minCostConnectPoints(int[][] points) {
        
        int n = points.length;

        UnionFind u = new UnionFind(n);

        PriorityQueue<Edge> pq = new PriorityQueue<>((a, b) -> dist(a, points) - dist(b, points));

        for(int i=0; i<n-1; i++){
            for(int j=i+1; j<n; j++){
                pq.offer(new Edge(i, j));
            }
        }

        // List<Edge> min = new ArrayList<>();
        int len = 0;
        while(!pq.isEmpty()){
            Edge e = pq.poll();
            if(u.merge(e.p1, e.p2)){
                len += dist(e, points);
            }
        }

        // int len = 0;
        // for(Edge e: min){
        //     len += dist(e, points);
        // }

        return len;

    }

    private int dist(Edge e, int points[][]){
        int p1[] = points[e.p1];
        int p2[] = points[e.p2];
        return Math.abs(p1[0]-p2[0]) + Math.abs(p1[1]-p2[1]);
    }
}

class UnionFind{
    int p[];
    int r[];
    UnionFind(int n){
        p = new int[n];
        r = new int[n];
        for(int i=0; i<n; i++) p[i] = i;
        Arrays.fill(r, 1);
    }

    // 0 0 2 3 
    // 0 1 2 3
    // 1 2 1 1

    // 0,1  2,3  1,2

    private int find(int i){
        while(p[i]!=i){
            p[i] = p[p[i]];
            i = p[i];
        }
        return p[i];
    }

    public boolean merge(int i1, int i2){
        int p1 = find(i1);
        int p2 = find(i2);
        if(p1==p2) return false;

        if(r[p1]>=r[p2]){
            p[p2] = p1;
            r[p1] += r[p2];
        }else{
            p[p1] = p2;
            r[p2] += r[p1];
        }
        return true;
    }
}


/*

add all edges to PQ
lowest edge
    if(merge){

    }

parent[]
rank[]

merge(i, j){
    par1 = 
    par2
    if par1!=par2
    rank1 > rank2
        pare[p1] = p2;
}

find(p){
    while p[i] != i
        p[i] = p[p[i]]
    return p[i];
}

*/

class Edge{
    int p1;
    int p2;
    Edge(int p1, int p2){
        this.p1 = p1;
        this.p2 = p2;
    }
}



// class Point{
//     int x;
//     int y;
//     int i;
//     Point(int x, int y, int i){
//         this.x = x;
//         this.y = y;
//         this.i = i;
//     }
// }

/*

PointArr[] = 

see[] = arr

take 1st point and add all the other points as edges

0,0   1,1  1,0   -1,1

T.          T


0,1 -> 2
0,3 -> 2





0,2 -> 1





*/
