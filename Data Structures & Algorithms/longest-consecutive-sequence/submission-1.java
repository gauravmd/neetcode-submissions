class Solution {
    public int longestConsecutive(int[] nums) {

        if(nums.length==0) return 0;

        Set<Integer> set = new HashSet<>();

        for(int num: nums) set.add(num);

        int max = 1;

        for(int num: nums){
            set.remove(num);
            int count = 1;
            int high = num+1;
            while(set.contains(high)){
                set.remove(high);
                count++;
                high++;
            }
            int low = num-1;
            while(set.contains(low)){
                set.remove(low);
                count++;
                low--;
            }
            max = Math.max(max, count);

        }

        return max;
        
    }
}


/*

Map<Integer, arr[]> start
Map<Integer, arr[]> end

2 20 10
5 20 10

0 3
0 3

merge(prev, num)
    oldEnd
    newEnd = num;
    arr[1] = newEnd
    end.remove(oldEnd)
    arr = map.get
    arr[1] = num;


*/
