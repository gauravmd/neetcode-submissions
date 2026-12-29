class Solution {
    public List<Boolean> checkIfPrerequisite(int numCourses, int[][] prerequisites, int[][] queries) {
        
        int n = numCourses;
        List<Set<Integer>> list = new ArrayList<>();
        for(int i=0; i<n; i++) list.add(new HashSet<>());

        for(int arr[]: prerequisites){
            int course = arr[1];
            int prereq = arr[0];
            list.get(course).add(prereq);
        }

        boolean seen[] = new boolean[n];
        for(int i=0; i<n; i++){
            dfs(i, list, seen);
        }

        List<Boolean> out = new ArrayList<>(queries.length);
        for(int q[]: queries){
            int course = q[1];
            int prereq = q[0];
            out.add(list.get(course).contains(prereq));
        }

        return out;
    }

    private void dfs(int i, List<Set<Integer>> list, boolean seen[] ){
        if(seen[i]) return;

        Set<Integer> child = new HashSet<>();
        for(int course: list.get(i)){
            if(!seen[course]) dfs(course, list, seen);
            child.addAll(list.get(course));
        }
        list.get(i).addAll(child);
        seen[i] = true;
    }
}

/*

List<Set<>> 
index - course
set - set of all prereq

dfs i

    pick all prereq of i
        if(!seen[i]) dfs i
        
        add all sub set of i   
    seen[i] = true



*/