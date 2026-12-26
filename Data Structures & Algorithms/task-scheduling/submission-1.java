
class Task{
    int next;
    int count;
    char c;
    Task(char c, int next, int count){
        this.c = c;
        this.next = next;
        this.count = count;
    }
}

class Solution {
    public int leastInterval(char[] tasks, int n) {

        var map = new HashMap<Character, Integer>();
        for(char c: tasks){
            map.merge(c, 1, Integer::sum);
        }   

        var q = new PriorityQueue<Task>(Comparator.comparingInt((Task t) -> -t.count).thenComparingInt((Task t) -> t.next));
        var reserve = new PriorityQueue<Task>(Comparator.comparingInt(t -> t.next));
        for(char c: map.keySet()){
            q.offer(new Task(c, 1, map.get(c)));
        }

        int curr = 0;
        while(!q.isEmpty() || !reserve.isEmpty()){

            while(!reserve.isEmpty() && curr>=reserve.peek().next){
                q.offer(reserve.poll());
            }            

            if(!q.isEmpty()){
                var task = q.poll();
                //System.out.println("==" + task.c + " " + curr );
                task.count -= 1;
                if(task.count>0){
                    task.next = curr + n + 1;
                    reserve.offer(task);
                }               
            }

            curr++;


        }
        
        return curr;
        
    }
}
/*

curr - 1
X - nex4 -

task
    - name
    - next time
    - remaining




*/