class Solution {

    private int mst(int n, int edges[][], int excl, int incl, List<List<int[]>> list){
        var q = new PriorityQueue<int []>((a, b)-> Integer.compare(a[1], b[1]));

        int cost = 0;
        boolean seen[] = new boolean[n];
        int count = 0;

        if(incl != -1){
            int u = edges[incl][0];
            int v = edges[incl][1];
            cost += edges[incl][2];
            seen[u] = true;
            seen[v] = true;
            count += 2;
            for(int arr[]: list.get(u)){
                if(arr[2] == incl || (excl != -1 && arr[2] == excl)) continue;
                if(!seen[arr[0]]) q.offer(arr);
            }
            for(int arr[]: list.get(v)){
                if(arr[2] == incl || (excl != -1 && arr[2] == excl)) continue;
                if(!seen[arr[0]]) q.offer(arr);
            }
        } else {
            q.offer(new int[]{0, 0, -1});
        }

        while(!q.isEmpty()){
            int edge[] = q.poll(); 
            int d = edge[0];
            if(seen[d]) continue;

            cost += edge[1];
            seen[d] = true;

            for(int arr[]: list.get(d)){
                if(excl!=-1 && arr[2]==excl) continue;

                int d2 = arr[0];
                if(seen[d2]) continue;
                q.offer(arr);
            }
        }

        for(int i=0; i<n; i++){
            if(!seen[i]) return -1;
        }

        return cost;
    }

    public List<List<Integer>> findCriticalAndPseudoCriticalEdges(int n, int[][] edges) {
        List<Integer> pseudo = new ArrayList<>();
        List<Integer> critical = new ArrayList<>();
        List<List<Integer>> out = new ArrayList<>();
        out.add(critical);
        out.add(pseudo);

        List<List<int[]>> list =  new ArrayList<>();
        for(int i=0; i<n; i++) list.add(new ArrayList<>());

        for(int i=0; i<edges.length; i++){
            int edge[] = edges[i];
            int s = edge[0];
            int d = edge[1];
            list.get(s).add(new int[]{d, edge[2], i});
            list.get(d).add(new int[]{s, edge[2], i});
        }

        int min = mst(n, edges, -1, -1, list);

        for(int i=0; i<edges.length; i++){
            int costWithout = mst(n, edges, i, -1, list);
            if(costWithout == -1 || costWithout > min){
                critical.add(i);
            } else {
                int costWith = mst(n, edges, -1, i, list);
                if(costWith == min){
                    pseudo.add(i);
                }
            }
        }

        return out;
    }
}