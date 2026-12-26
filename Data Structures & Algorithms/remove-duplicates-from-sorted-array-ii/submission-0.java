class Solution {
    public int removeDuplicates(int[] nums) {
        int n = nums.length;
        
        int l = 0;
        int r = 1;
        int count=1;
        while(r<n){
            if(nums[r]==nums[r-1]) count++;
            else count=1;
            if(count<=2){
                l++;
                nums[l] = nums[r];
            }
            r++;
        }

        return l+1;
    }
}