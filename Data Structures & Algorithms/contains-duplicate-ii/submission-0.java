class Solution {
    public boolean containsNearbyDuplicate(int[] nums, int k) {
        
        var set = new HashSet<Integer>();
        int n = nums.length;

        int l = 0;
        int r = 0;

        while(r<n){

            if(r-l > k){
                set.remove(nums[l]);
                l++;
            }

            if(set.contains(nums[r])) return true;

            set.add(nums[r]);
            r++;
        }

        return false;

    }
}