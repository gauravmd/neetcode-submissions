class Solution {
    public int lengthOfLongestSubstring(String s) {

        if(s==null || "".equals(s)) return 0;

        Map<Character, Integer> map = new HashMap<>();
        int start = 0;
        int max = 1;
        for(int i=0; i<s.length(); i++){
            char c = s.charAt(i);
            if(map.containsKey(c)){
                start = Math.max(start, map.get(c) + 1);
            }
            max = Math.max(max, i-start+1);
            map.put(c, i);
        }
        return max; 
        
    }
}

/*

init l, r

go r from 0 to n-1
    for every char increment arr[]
    if arr[c] > 1 dup
    while left<right && dup > 1
        c = left
        arr[left]--
        left++
        if(arr[left]==1) dup--

r -> 0 to n-1

    prev Pos of char > l
    l = prevPos + 1
    max = r-l+1

*/
