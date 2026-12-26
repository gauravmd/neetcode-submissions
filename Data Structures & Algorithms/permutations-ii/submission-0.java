class Solution {
    public List<List<Integer>> permuteUnique(int[] nums) {

        Arrays.sort(nums);
        
        List<Integer> current = new LinkedList<>();
        List<List<Integer>> out = new ArrayList<>();
        boolean seen[] = new boolean[nums.length];
        for(int i=0; i<nums.length; i++){
            System.out.println("==" + nums[i]);
            seen[i] = true;
            dfs(i, nums, seen, current, out);
            seen[i] = false;
            while(i+1<nums.length && nums[i+1]==nums[i]) i++;
        }

        return out;


    }

    private void dfs(int i, int nums[], boolean seen[], List<Integer> current, List<List<Integer>> out){

        System.out.println("==" + i + "==" + nums[i]);

        current.add(nums[i]);
        if(current.size()==nums.length){
            out.add(new ArrayList<>(current));
            current.remove(current.size()-1);
            return ;
        }
        for(int j=0; j<nums.length; j++){
            if(!seen[j]){
                seen[j] = true;
                dfs(j, nums, seen, current, out);
                seen[j] = false;
                while(j+1<nums.length && nums[j+1]==nums[j]) j++;
            }
            
        }
        current.remove(current.size()-1);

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