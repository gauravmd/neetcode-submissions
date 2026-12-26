class Solution {
    public boolean canFinish(int numCourses, int[][] prerequisites) {
        

        int n = numCourses;

        int pre[] = new int[n];
        List<List<Integer>> post = new ArrayList<>();

        for(int i=0; i<n; i++){
            post.add(new ArrayList<>());
        }

        for(int prereq[]: prerequisites){
            int take = prereq[1];
            int course = prereq[0];
            pre[course]++;
            post.get(take).add(course);
        }

        LinkedList<Integer> q = new LinkedList<>();
        for(int i=0; i<n; i++){
            if(pre[i]==0) q.add(i);
        }

        while(!q.isEmpty()){
            int size = q.size();
            for(int i=0; i<size; i++){
                int course = q.poll();
                for(int next: post.get(course)){
                    pre[next]--;
                    if(pre[next]==0) q.offer(next);
                }
            }
        }

        for(int count: pre){
            if(count>0) return false;
        }

        return true;


    }
}
