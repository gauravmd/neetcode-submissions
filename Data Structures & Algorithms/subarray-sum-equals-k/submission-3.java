class Solution {
    public int subarraySum(int[] nums, int k) {

        var map = new HashMap<Integer, Integer>();
        map.merge(0, 1, Integer::sum);

        int sum  = 0;
        int out = 0;
        for(int num: nums){
            sum += num;
            int target = sum-k;
            out += map.getOrDefault(target, 0);
            map.merge(sum, 1, Integer::sum);
        }
        return out;
        
    }
}