class Solution {
    public boolean checkInclusion(String s1, String s2) {

        if(s1.length()>s2.length()) return false;
        if(s1.length()==0 && s2.length()==0) return true;

        int arr1[] = new int[26];
        int arr2[] = new int[26];


        for(char c: s1.toCharArray()) arr1[c-'a']++;

        for(int i=0; i<s1.length(); i++){
            arr2[s2.charAt(i)-'a']++;
        }
        int diff = 0;
        for(int i=0; i<26; i++) if(arr1[i]!=arr2[i]) diff++;
        if(diff==0) return true;
        for(int i=s1.length(); i<s2.length(); i++){

            int in = s2.charAt(i) - 'a';
            int out = s2.charAt(i-s1.length()) - 'a';

            if(in==out) continue;

            arr2[in]++; arr2[out]--;
            if(arr1[in]==arr2[in]) diff--; 
            else if(arr1[in]+1==arr2[in]) diff++;
            
            if(arr1[out]==arr2[out]) diff--; 
            else if(arr2[out]==arr1[out]-1) diff++;

            //System.out.println(" incom " + in + " out " + out + " diff " + diff);

         //   print(arr1);
          //  print(arr2);

            if(diff==0) return true;
        }

        return false;
        
    }

    private void print(int arr[]){
        String s = " ";
        for(int num: arr) s += " " + num;
        System.out.println(s);
    }
}

/*

incomingC ++
if does not match diff++

outgoing--
if outgoing match diff--

diff = 

a b c d
1 1

d a b c
1 1 1

diff - 1

*/
