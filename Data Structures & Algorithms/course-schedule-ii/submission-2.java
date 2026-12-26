class Solution {
    public int[] findOrder(int numCourses, int[][] prerequisites) {
        
        int n = numCourses;

        List<List<Integer>> list = new ArrayList<>();
        for(int i=0; i<n; i++) list.add(new ArrayList<>());

        for(int arr[]: prerequisites){
            int course = arr[0];
            int prereq = arr[1];
            list.get(course).add(prereq);
        }

        boolean seen[] = new boolean[n];
        boolean added[] = new boolean[n];
        List<Integer> order = new ArrayList<>();
        for(int i=0; i<n; i++){
            if(hasLoop(i, list, seen, added, order)) return new int[0];
        }

        int out[] = new int[order.size()];
        for(int i=0; i<out.length; i++) out[i] = order.get(i);

        return out;
         

    }

    private boolean hasLoop(int i, List<List<Integer>> list, boolean seen[], boolean added[], List<Integer> order){
        seen[i] = true;


        for(int pre: list.get(i)){
            if(added[pre]) continue;
            if(seen[pre] || hasLoop(pre, list, seen, added, order)) return true;        
        }

        if(!added[i]){
            order.add(i);
            added[i] = true;
        }

        seen[i] = false;
        return false;
    }
}


/*

0 -> 1, 4
1 -> 2, 4
2 -> 3


List<> list
index -> course
list.get(i) -> prereq course for this course

start with any i

    for all children of i
        call function
            if(hasloop) return false;

    if no child add to list


*/
