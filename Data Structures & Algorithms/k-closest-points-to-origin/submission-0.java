class Solution {
    public int[][] kClosest(int[][] points, int k) {
        
        var q = new PriorityQueue<int[]>((a, b) -> Long.compare(dist(b), dist(a)));

        for(int arr[]: points){
            q.offer(arr);
            if(q.size()>k) q.poll();
        }

        int out[][] = new int[q.size()][2];
        int i=0;
        while(!q.isEmpty()){
            out[i] = q.poll();
            i++;
        }

        return out;

    }


    private long dist(int arr[]){
        return 1l * arr[0] * arr[0] + 1l * arr[1] * arr[1];
    }
}


/*





*/
