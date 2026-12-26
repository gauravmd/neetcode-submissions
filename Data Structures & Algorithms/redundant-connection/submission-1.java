class Solution {
    public int[] findRedundantConnection(int[][] edges) {
        
        int n = edges.length;

        int p[] = new int[n+1];
        int r[] = new int[n+1];

        for(int i=1; i<n+1; i++){
            p[i] = i;
            r[i] = i;
        }

        for(int edge[]: edges){
            int p1 = findParent(edge[0], p);
            int p2 = findParent(edge[1], p);
            if(p1==p2) return edge;
            else union(p1, p2, p, r);
        }

        return null;

    }

    private int findParent(int i, int p[]){
        if(i==p[i]) return i;

        int parent = findParent(p[i], p);
        p[i] = parent;
        return parent;
    }

    // private int findParent(int i, int p[]){
    //     int node = i;
    //     int parent = p[node];
    //     while(node!=parent){
    //         p[node] = p[parent];
    //         node = p[node];
    //         parent = p[node];
    //     }
    //     return node;
    // }

    private void union(int p1, int p2, int p[], int r[]){
        
        if(r[p1]>r[p2]) p[p2] = p1;
        else if (r[p1]<r[p2]) p[p1] = p2;
        else{
            r[p2] += 1;
            p[p1] = p2;
        }
    }
}

/*

parent[i]
1 - 1
2 - 2... so on
rank [i]
0 0 0 

for edge
    find p (edge1) -> p1
    find p (edge2) -> p2
    merge
    if(merge = -1) return edge






*/
