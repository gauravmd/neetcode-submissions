class Solution {
    public int[] findOrder(int numCourses, int[][] prerequisites) {
        
        int n = numCourses;
        int p[] = new int[n];
        Map<Integer, Set<Integer>> childMap = new HashMap<>();

        for(int arr[]: prerequisites){
            int parent = arr[1];
            int child = arr[0];
            if(!childMap.containsKey(parent)) childMap.put(parent, new HashSet<>());
            childMap.get(parent).add(child);
            p[child]++;
        }

        LinkedList<Integer> courses = new LinkedList<>();
        List<Integer> out = new ArrayList<>();

        for(int i=0; i<n; i++){
            if(p[i]==0) courses.add(i);
        }

        while(!courses.isEmpty()){
            int course = courses.poll();
            out.add(course);
            if(childMap.containsKey(course)){
                for(int child: childMap.get(course)){
                    p[child]--;
                    if(p[child]==0){
                        courses.offer(child);
                    }
                }
                childMap.remove(course);
            }
        }

        if(out.size()!=n) return new int[0];
        int outArr[] = new int[out.size()];
        for(int i=0; i<out.size(); i++) outArr[i] = out.get(i);
        return outArr;

    }
}


/*

parentCount

childMap

add all with no child to List

for every node
    check if exists in parent map
    if yes, then remove the child

childCount -> arr

preReq -> parent


List<>
    scan
        if val==-1 add to list
                    and set as seen



*/
