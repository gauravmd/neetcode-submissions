class Solution {
    public int lengthOfLIS(int[] nums) {
        
        int n = nums.length;

        List<Integer> list = new ArrayList<>();
        list.add(nums[0]);

        int out = 1;

        for(int i=1; i<n; i++){
            int pos = Collections.binarySearch(list, nums[i]);

            if(pos<0){

                pos = Math.abs(pos)-1;
                if(pos==list.size()) list.add(nums[i]);
                else{
                    list.set(pos, nums[i]);
                }
            }

            out = Math.max(out, list.size());

        }

        return out;


    }
}

/*


1 2 3 4


list

Collections.binarySearch()


if(pos<size) replace the element

int pos = Math.abs(val) - 1;
if(pos==size) add
else replace the element


*/
