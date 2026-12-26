class Solution {
    public String longestPalindrome(String s) {
        int n = s.length();
        int l = 0; 
        int r = 0;
        int max = 1;
        for(int i=0; i<n; i++){
            int len = max(i, s);
            if(len>max){
                max = len;
            
                if(len%2==1){
                    l = i-len/2; 
                }else{
                    l = i-len/2+1;
                }
                r = l+len-1;
            }
        }
        return s.substring(l, r+1);

        
    }

    private int max(int i, String s){
        int left = i;
        int right = i;

        int n = s.length();
        int maxLen = 1;


        while(left>=0 && right<n && s.charAt(left)==s.charAt(right)){
            maxLen = Math.max(maxLen, right-left+1);
            left--; right++;
        }

        left = i;
        right = i+1;
        while(left>=0 && right<n && s.charAt(left)==s.charAt(right)){
            maxLen = Math.max(maxLen, right-left+1);
            left--; right++;
        }
        return maxLen;
    }
}
