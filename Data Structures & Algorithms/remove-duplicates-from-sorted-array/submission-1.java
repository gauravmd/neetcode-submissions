class Solution {
    public int removeDuplicates(int[] nums) {
        

        int n = nums.length;
        int l = 1;
        int r = 1;
        while(r<n){
            if(nums[r-1]!=nums[r]){
                nums[l] = nums[r];
                l++;
            }
            r++;
        }

        return l;

    }
}