class Solution {
    public int longestConsecutive(int[] nums) {

        var seen = new HashSet<Integer>();

        var set = Arrays.stream(nums).boxed().collect(Collectors.toSet());

        int out = 0;

        for(int num: set){
            if(seen.contains(num)) continue;

            int len = 1;
            int i = num;
            while(set.contains(i-1)){
                seen.add(i-1);
                len++;
                i--;
            }

            i = num;
            while(set.contains(i+1)){
                seen.add(i+1);
                len++;
                i++;
            }

            out = Math.max(out, len);

        }

        return out;

        
    }
}


/*

add all of them in set

iterate the elements in set

for any element check the incr and decre and count and put them in seen

in the main set skip if element is seen


*/