class Solution {
    public int findMin(int[] nums) {
        return dfs(0, nums.length-1, nums);
    }

    private int dfs(int l, int r, int nums[]){
        if(l==r || nums[l]<nums[r]) return nums[l];

        int mid = l + (r-l)/2;
        if(nums[mid]<nums[l]) return dfs(l, mid, nums);
        else return dfs(mid+1, r, nums);
    }
}

/*

l, r
if l<r || l==r return l
if mid < l return (l, mid)
else return return (mid+1, r)



*/
