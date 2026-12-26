class Solution {
    public int jobScheduling(int[] startTime, int[] endTime, int[] profit) {

        int n = startTime.length;
        int minStart = startTime[0];
        int maxEnd = endTime[0];

        for(int start: startTime) minStart = Math.min(minStart, start);
        for(int end: endTime) maxEnd = Math.max(maxEnd, end);

        Tree root = create(minStart-1, maxEnd);

        PriorityQueue<Integer> pq = new PriorityQueue<>((a, b) -> endTime[a] - endTime[b]);
        for(int i=0; i<n; i++) pq.offer(i);

        int maxProfit = 0;
        while(!pq.isEmpty()){
            int end = endTime[pq.peek()];
            int max = 0;
            while(!pq.isEmpty() && end == endTime[pq.peek()]){
                int i = pq.poll();
                int start = startTime[i];
                int prev = getMax(minStart, start, root);
                max = Math.max(max, prev + profit[i]);
            }
            addVal(end, max, root);
            maxProfit = Math.max(maxProfit, max);
        }

        return maxProfit;

        
    }

    private int getMax(int l, int r, Tree node){
       // System.out.println("===" + l + " " + r + " " + node.l + " " + node.r);
        if(node==null) System.out.println("===" + l + " " + r);
        if(l==node.l && r==node.r) return node.max;

        int mid = node.l + (node.r-node.l)/2;
        
        if(r<=mid) {
            //System.out.println("Right===" + l + " " + r + " " + node.l + " " + node.r+ " "+ mid);
            return getMax(l, r, node.left);
        } else if(mid+1<=l) {
            //System.out.println("Left===" + l + " " + r + " " + node.l + " " + node.r+ " "+ mid);
             return getMax(l, r, node.right);
        } else {
            //System.out.println("Mix===" + l + " " + r + " " + node.l + " " + node.r+ " "+ mid);
            return Math.max(getMax(l, mid, node.left), getMax(mid+1, r, node.right));
        }
    }

    private void addVal(int i, int val, Tree node){
        if(node.l==i && node.r==i) {
            node.max = val;
        }else{
            int mid = node.l + (node.r-node.l)/2;
            if(i<=mid) addVal(i, val, node.left);
            else addVal(i, val, node.right);
            node.max = Math.max(node.left.max, node.right.max);
        }
        
    }

    private Tree create(int start, int end){
        if(start==end) return new Tree(start, end);
        else {
            Tree node = new Tree(start, end);
            int mid = start + (end-start)/2;
            node.left = create(start, mid);
            node.right = create(mid+1, end);
            node.max = Math.max(node.left.max, node.right.max);
            return node;
        }

    }
}

class Tree{
    int max;
    int l;
    int r;
    Tree left;
    Tree right;
    Tree(int l, int r){
        this.l = l;
        this.r = r;
    }
}


/*



2 3  4 5  7 
4 6 11 7 10

2 3 5  7  4  
4 6 7 10 11

2,4 -> p + p before 2 -> save as 4



sort i by end time 

profit

    until endTime -> entry profit + startTime Before profit




*/