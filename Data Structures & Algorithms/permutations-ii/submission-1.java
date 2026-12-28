class Solution {
    public List<List<Integer>> permuteUnique(int[] nums) {

        Arrays.sort(nums);
        
        List<Integer> current = new LinkedList<>();
        List<List<Integer>> out = new ArrayList<>();
        boolean seen[] = new boolean[nums.length];
        
        dfs(nums, seen, current, out);

        return out;


    }

    private void dfs(int nums[], boolean seen[], List<Integer> current, List<List<Integer>> out){

        if(current.size()==nums.length){
            out.add(new ArrayList<>(current));
            return;
        }

        int n = nums.length;

        for(int i=0; i<nums.length; i++){
            if(seen[i]) continue;
            // if(i-1>=0 && nums[i-1]==nums[i] && !seen[i-1]) continue;
            
            seen[i] = true;
            current.add(nums[i]);
            dfs(nums, seen, current, out);
            current.remove(current.size()-1);
            seen[i] = false;
            
            while(i+1<n && nums[i]==nums[i+1]) i++;
        }

    }


}

/*

1 1 2
1 2 1
2 1 1

1 1 1 2 2 
2 1 1 1 2
2 2 1 1 1

1 1 2 2 1
2 1 1 2 1
2 2 1 1 1


2 1 1
2 1 1



sort

1 1 2
1 2 1
2 1 1


1 1 2
1 1 2
2 1 1

1 2 2 3

1
2
3



*/