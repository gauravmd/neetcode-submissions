class Solution {
    public int networkDelayTime(int[][] times, int n, int k) {


        List<List<int[]>> adj = new ArrayList<>();
        for(int i=0; i<=n; i++) adj.add(new ArrayList<>());

        for(int arr[]: times){
            adj.get(arr[0]).add(new int[]{arr[1], arr[2]});
        }

        var q = new PriorityQueue<int[]>((a, b) -> Integer.compare(a[1], b[1]));

        int time[] = new int[n+1];
        Arrays.fill(time, -1);
        time[0] = 0; // not read
        
        q.offer(new int[]{k, 0});
        while(!q.isEmpty()){

            int min[] = q.poll();
            int node = min[0];
            int t = min[1];
            if(time[node]!=-1) continue; // seen

            time[node] = t;

            for(int arr[]: adj.get(node)){
                if(time[arr[0]]==-1)
                    q.offer(new int[]{arr[0], arr[1] + t});
            }

        }

        int max = 0;
        for(int t: time){
            if(t==-1) return -1;
            max = Math.max(max, t);
        }

        return max;


        
    }
}


/*

List adj[] = List {dest, cost}


time[k] = {-1 }

time[k] = 0;
heap min arr, arr[1] compared min
add all adj of k to min heap

while(heap)
poll
if seen conitue

update the time for polled
fetch the adj of polled
add time , add back to min heap




*/
