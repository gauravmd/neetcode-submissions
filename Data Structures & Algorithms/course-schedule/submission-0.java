class Solution {
    public boolean canFinish(int numCourses, int[][] prerequisites) {

        int n = numCourses;
        int parentArr[] = new int[n];

        Map<Integer, Set<Integer>> children = new HashMap<>();

        for(int arr[]: prerequisites){
            parentArr[arr[0]]++;
            if(!children.containsKey(arr[1])) children.put(arr[1], new HashSet<>());
            children.get(arr[1]).add(arr[0]);
        }

        LinkedList<Integer> courses = new LinkedList<>();
        int completed = 0;

        for(int i=0; i<n; i++){
            if(parentArr[i]==0) courses.offer(i);
        }

        while(!courses.isEmpty()){
            int course = courses.poll();
            completed++;
            if(!children.containsKey(course)) continue;
            for(int child: children.get(course)){
                parentArr[child]--;
                if(parentArr[child]==0){
                    courses.offer(child);
                }
            }
            children.remove(course);
        }

        return completed==n;
        
    }
}
