class Solution {
    public int subarraySum(int[] nums, int k) {
        
        int out = 0;
        int n = nums.length;
        int left = 0;
        int right = 0;
        int sum = 0;
        while(right<n){
            sum += nums[right];
            if(sum==k) out++;
            int leftSum = sum;
            for(left=0; left<right; left++){
                leftSum -= nums[left];
                if(leftSum==k) out++;
            }
            right++;
        }
        return out;
    }
}

/*

left right

right - 0 to n
    sum += right
    while(left<right && sum>=k){
        sum -= left
        left++;
        if sum==k out++
        
    }

*/