class Solution {
    public List<List<Integer>> subsetsWithDup(int[] nums) {
        Arrays.sort(nums);
        List<List<Integer>> out = new ArrayList<>();
        List<Integer> current = new LinkedList<>();
        func(0, nums, current, out);
        return out;
    }


    private void func(int i, int nums[], List<Integer> current, List<List<Integer>> out){
        if(i==nums.length){
            List<Integer> entry = new ArrayList<>(current);
            out.add(entry);
        }else{
            current.add(nums[i]);
            func(i+1, nums, current, out);
            current.remove(current.size()-1);

            while(i+1<nums.length && nums[i+1]==nums[i]) i++;
            func(i+1, nums, current, out);
        }
    }


}
