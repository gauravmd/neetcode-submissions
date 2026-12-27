class Solution {
    public List<List<Integer>> combinationSum(int[] nums, int target) {

        Arrays.sort(nums);
        
        List<List<Integer>> out = new ArrayList<>();
        List<Integer> temp = new ArrayList<>();

        dfs(0, 0, target, nums, temp, out);
        return out;
    }

    private void dfs(int i, int sum, int target, int nums[], List<Integer> curr, List<List<Integer>> out){

        int n = nums.length;

        if(sum>target) return;

        if(sum==target){
            out.add(new ArrayList<>(curr));
            return;
        }

        if(i>=n) return;

        int len = curr.size();

        while(sum+nums[i]<=target){
            sum += nums[i];
            curr.add(nums[i]);
            dfs(i+1, sum, target, nums, curr, out);
        }

        while(curr.size()>len){
            sum -= nums[i];
            curr.remove(curr.size()-1);
        }

        dfs(i+1, sum, target, nums, curr, out);

    }
}


/*


dfs 

currSum > target retunr
if eq out.add


int num = i;
len = 0
while(currSum<target){
    add (i)
    currSum += i
    dfs i+1
}
while(curr.length>len){
    currSum += num;
    curr remove
}







*/
