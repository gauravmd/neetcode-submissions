class Solution {
    public int carFleet(int target, int[] position, int[] speed) {

        Stack<Double> stack = new Stack<>();

        PriorityQueue<Integer> pq = new PriorityQueue<>((a, b) -> position[a]-position[b]);
        int n = position.length;
        for(int i=0; i<n; i++) pq.offer(i);

        while(!pq.isEmpty()){
            int i = pq.poll();
            double curr = (target - position[i]) * 1.0 / speed[i];

            while(!stack.isEmpty() && stack.peek()<=curr) stack.pop();
            stack.push(curr);
        }

        return stack.size();


        
    }
}

/*

time for prev to reach target < time for current to reach target
merge(prev, current), pos speed[]

    whil stack non empty and peek of stack. time < current time
    list.add(stack.group)
    stack.push(curr, list)

    10

     7 4 1    0
     1 2 2    1
time 3 3 4.5 10

*/
