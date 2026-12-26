class Solution {
    public boolean canFinish(int numCourses, int[][] prerequisites) {

        if(prerequisites.length<2) return true;

        int n = numCourses;
        List<List<Integer>> list = new ArrayList<>();
        for(int i=0; i<n; i++) list.add(new ArrayList<>());
        for(int arr[]: prerequisites){
            int course = arr[0];
            int prereq = arr[1];
            list.get(prereq).add(course);
        }
        boolean seen[] = new boolean[n];
        for(int i=0; i<n; i++){
            if(hasLoop(i, list, seen)) return false;
        }

        return true;
    }

    private boolean hasLoop(int i, List<List<Integer>> list, boolean seen[]){
        seen[i] = true;
        for(int child: list.get(i)){
            if(seen[child]) return true;
            else {
                if(hasLoop(child, list, seen)) return true;
            }
        }
        seen[i] = false;

        return false;
    }
}

/*

0 -> 1
1 -> 0

Topo Sort

List<> courses = 
child are added to list of index

dfs(i)
    -> for all children if not visited
                        -> dfs -> 
    should not be a cycle
    add to path
    if(path) false
seen[]

dfs(i)
    seen[i] = true
    for (all child)
        if(seen[child]==true) retrun false;
        dfs(child)

*/
