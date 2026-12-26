class Solution {
    public int characterReplacement(String s, int k) {
        
        int n = s.length();
        char arr[] = s.toCharArray();

        int left = 0;
        int right = 0;
        int count[] = new int[26];
        int total = 0;
        int max = 0;
        while(right<n){
            int cInt = arr[right]-'A';
            count[cInt]++;
            total++;
            int maxCount = max(count);
            int others = total - maxCount;
            while(others > k){
                cInt = arr[left]-'A';
                count[cInt]--;
                total--;
                left++;
                maxCount = max(count);
                others = total - maxCount;
            }
            max = Math.max(max, right-left+1);
            right++;
        }
        return max;

    }

    private int max(int arr[]){
        int max = arr[0];
        for(int num: arr) max = Math.max(max, num);
        return max;
    }
}

/*

arr[] = int[26]

top
others = total - top[] 
while(others()<k){

}

rgiht -> 0 to n-1
    arr[right]++;
    total++;
    maxCount = getMax(arr)
    others = total - maxcount;
    while(others>k){
        arr[left]--;
        total --;
        maxCount = getMax(arr)
        others = total - maxcount;
        left++;
    }
    

getOther(){
    maxCharCount = 
    others = total - maxCharcount
    reeturn others < k
}    

*/
