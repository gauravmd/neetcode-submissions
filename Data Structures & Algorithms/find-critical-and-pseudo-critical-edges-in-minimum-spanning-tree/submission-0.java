class Solution {
    public List<List<Integer>> findCriticalAndPseudoCriticalEdges(int n, int[][] edges) {

        List<Edge> list = new ArrayList<>(edges.length);
        for(int i=0; i<edges.length; i++){
            list.add(new Edge(edges[i][0], edges[i][1], edges[i][2], i));
        }

        Collections.sort(list, (a, b) -> a.w - b.w);

        List<Integer> critical = new ArrayList<>();
        List<Integer> pseudo = new ArrayList<>();

        UnionFind u = new UnionFind(n);
        int minW = 0;
        for(Edge e: list){
            if(u.union(e.n1, e.n2)){
                minW += e.w;
            }
        }
        if(u.maxRank()!=n){
            return new ArrayList<>();
        }

        for(Edge outer: list){

            u = new UnionFind(n);
            int w = 0;
            for(Edge e: list){
                if(outer.i!=e.i && u.union(e.n1, e.n2)){
                    w += e.w;
                }
            }
            if(u.maxRank()<n || w>minW){
                critical.add(outer.i);
                continue;
            }

            u = new UnionFind(n);
            u.union(outer.n1, outer.n2);
            w = outer.w;
            for(Edge e: list){
                if(outer.i!=e.i && u.union(e.n1, e.n2)){
                    w += e.w;
                }
            }
            if(u.maxRank()==n && w==minW){
                pseudo.add(outer.i);
            }

        }

        List<List<Integer>> out = new ArrayList<>();
        out.add(critical);
        out.add(pseudo);

        return out;

        
    }
}

class UnionFind{
    int p[];
    int r[];

    UnionFind(int n){
        this.p = new int[n];
        this.r = new int[n];
        for(int i=0; i<n; i++){
            p[i] = i;
            r[i] = 1;
        }
    }

    private int find(int i){
        while(i!=p[i]){
            p[i] = p[p[i]];
            i = p[i];
        }
        return p[i];
    }

    public boolean union(int i1, int i2){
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

    public int maxRank(){
        int max = r[0];
        for(int rank: r) max = Math.max(max, rank);
        return max;
    }

}

class Edge{
    int n1;
    int n2;
    int w;
    int i;
    Edge(int n1, int n2, int w, int i){
        this.n1 = n1;
        this.n2 = n2;
        this.w = w;
        this.i = i;
    }
}

/*

creates edges array to sort and preserve the index

use union find to calculate weight of MST

iterate every edge and exlcude it for MST calc
    -> if it forms a tree and weight of that tree is more, add to crtical

    -> if it is not a critical edge force to form a MST tree
            if w > min weight, add to pseudo 

*/