class Solution {
    public int findMaximizedCapital(int k, int w, int[] profits, int[] capital) {

        int n = profits.length;

        PriorityQueue<Integer> pq = new PriorityQueue<>((i, j) -> Integer.compare(capital[i], capital[j]));
        for(int i=0; i<n; i++) pq.offer(i);
        int current = w;

        int max = 0;
        PriorityQueue<Integer> kHeap = new PriorityQueue<>((a, b) -> b-a);

        for(int i=0; i<k; i++){
            while(!pq.isEmpty() && capital[pq.peek()] <= current){
                int j = pq.poll();
                kHeap.offer(profits[j]);
            }
            if(kHeap.isEmpty()) break;
            current += kHeap.poll();
        }

        return current;

        
    }
}

/*

1 5 3 2 3
2 3 3 4 4 

while(){
    if(peek <= current){
        maxLevel
        kHeap = 

    }else{
        kheap sum
        
        current += maxLevel
    }
}



2 + 1 + 5 + 

3, 11, 


1 2 3 4
0 1 1 3

2 heaps
1 pq -> indexes sort on basis on capital

    iterate the first heap for all elements >= current
        check max;
    add these profit to K heap keeping k size
        profit += Math.max()
    at the end 


    k=1 -> max of all k projects 
    (capital + max of first iteration) + top k-1
    (capital + max of first 2 iterations) + top k-2

    for(i<k)

        while(pq.nonEmpty and peek is undercaptial)
            maxAtlevel = max(pq.val);
            kheap.offer

        
        max = Max(max, maxAtLevel + )


    



*/