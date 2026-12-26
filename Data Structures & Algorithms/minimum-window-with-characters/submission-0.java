class Solution {
    public String minWindow(String s, String t) {
        
        // edges cases
        if(s.length()<t.length()) return "";

        int tArr[] = new int[52];
        int sArr[] = new int[52];
        for(char c: t.toCharArray()) tArr[val(c)]++;

        int n = s.length();
        int left = 0; int right = 0;
        int minLeft = -1; int minRight = -1;
        while(right<n){
            int cInt = val(s.charAt(right));
            sArr[cInt]++;

            while(left<=right && isMatch(sArr, tArr)){
                if(minLeft==-1){
                    minLeft = left;
                    minRight = right;
                }else if((right-left)<(minRight-minLeft)){
                    minLeft = left;
                    minRight = right;
                }

                int cLeft = val(s.charAt(left));
                sArr[cLeft]--;
                left++;
            }
            right++;

        }
        
        if(minLeft==-1) return "";
        else return s.substring(minLeft, minRight+1);

    }

    private boolean isMatch(int sArr[], int tArr[]){
        for(int i=0; i<tArr.length; i++){
            if(tArr[i]>sArr[i]) return false;
        }
        return true;
    }

    private int val(char c){
        if(c>='a' && c<='z') return c-'a';
        else return 26+(c-'A');
    }
}


/*

left, right

    increment right until the match satisfies
    keep on increasing left unitl match satisfies

    minLeft minRight
    if

    match (sArr, tArr)
    for every tArr => sArr




t -> arr[] , char<>count


*/
