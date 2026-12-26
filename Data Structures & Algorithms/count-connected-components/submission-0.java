class Solution {
    public int countComponents(int n, int[][] edges) {

        int p[] = new int[n];
        int r[] = new int[n];

        for(int i=0; i<n; i++) p[i] = i;

        for(int edge[]: edges){
            int x = edge[0];
            int y = edge[1];

            int p1 = find(x, p);
            int p2 = find(y, p);

            union(p1, p2, p, r);
        }

        Set<Integer> unique = new HashSet<>();
        for(int i=0; i<n; i++) unique.add(find(i, p));

        return unique.size();

    }

    private int find(int num, int p[]){
        if(num!=p[num]){
            p[num] = find(p[num], p);
        }
        return p[num];
    }

    private void union(int p1, int p2, int p[], int r[]){
        p1 = find(p1, p);
        p2 = find(p2, p);
        if(r[p1]>=r[p2]){
            p[p2] = p1;
            r[p1] += 1;
        }else{
            p[p1] = p2;
            r[p2] += 1;
        }
    }
}


/*

Union find

int p[]
int r[]

for edge x, y
    p1 = find(x)
    p2 = find(y)
    union(p1, p2)

set
for 0 - n-1
    set.add(find(i))




*/
