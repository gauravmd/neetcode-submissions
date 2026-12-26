class Solution {
    public int countSubstrings(String s) {
        int n = s.length();
        if(s.length()==1) return 1;
        int out = 0;
        for(int i=0; i<n; i++){
            out += max(i, s);
        }
        return out;
    }

    private int max(int i, String s){
        int left = i;
        int right = i;

        int n = s.length();
        int out = 0;


        while(left>=0 && right<n && s.charAt(left)==s.charAt(right)){
            out++;
            left--; right++;
        }

        left = i;
        right = i+1;
        while(left>=0 && right<n && s.charAt(left)==s.charAt(right)){
            out++;
            left--; right++;
        }
        return out;
    }
}
