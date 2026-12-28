class UnionFind{

    int p[];
    int r[];

    UnionFind(int n){
        p = new int[n];
        r = new int[n];

        for(int i=0; i<n; i++){
            p[i] = i;
        }
    }

    public int parent(int i){
        if(p[i] != i){
            p[i] = parent(p[i]);
        }

        return p[i];
    }

    public boolean union(int i, int j){

        int p1 = parent(i);
        int p2 = parent(j);
        if(p1==p2) return false;

        if(r[p1]>=r[p2]){
            r[p1]++;
            p[p2] = p1;
        }else{
            r[p2]++;
            p[p1] = p2;
        }

        return true;

    }


}



class Solution {
    // using Kruskals Algo
    public int minCostConnectPoints(int[][] points) {

        int cost = 0;
        int n = points.length;

        var u = new UnionFind(n);

        var q = new PriorityQueue<int[]>(
            (a, b) -> Integer.compare(a[2], b[2])
        );

        var list = new ArrayList<int []>();

        for(int i=0; i<n-1; i++){
            for(int j=i+1; j<n; j++){
                list.add(new int[]{i, j, dist(i, j, points)});
            }
        }

        Collections.sort(list, (a, b)-> Integer.compare(a[2], b[2]));

        int count = 0;
        for(int i=0; i<list.size() && count<n-1; i++){
            int edge[] = list.get(i);
            if(u.union(edge[0], edge[1])){
                cost += dist(edge[0], edge[1], points);
                count++;
            }
        }

        return cost;
        


    }

    private int dist(int i, int j, int arr[][]){
        int p1[] = arr[i];
        int p2[] = arr[j];
        return Math.abs(p1[0]-p2[0]) + Math.abs(p1[1]-p2[1]);
    }

}


/*

add all edges
pick min

union find - same parent ? 
- yes , skip
- no, add , proceed



*/