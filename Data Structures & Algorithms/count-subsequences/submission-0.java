class Solution {
    public int numDistinct(String s, String t) {
        
        int n1 = s.length();
        int n2 = t.length();
        int dp[][] = new int[n1][n2];
        for(int arr[]: dp) Arrays.fill(arr, -1);

        int out = 0;
        for(int i=0; i<n1; i++){
            out += recurse(i, 0, s, t, dp);
        }

        for(int arr[]: dp){
            String str = " ";
            for(int num: arr) str += " " + num;
            System.out.println(str);
        }

        return out;

    }

    private int recurse(int i1, int i2, String s1, String s2, int dp[][]){
        int n1 = s1.length();
        int n2 = s2.length();
        if(i2==n2) return 1;
        if(i1==n1) return 0;
        if(i2==n2-1 && s1.charAt(i1)==s2.charAt(i2)) return 1;
        if(dp[i1][i2]!=-1) return dp[i1][i2];
        
        
        int out = 0;
        if(s1.charAt(i1)==s2.charAt(i2)){
            // if(i2==n2-1){
            //     out = 1;
            // }

            for(int j=i1+1; j<=n1; j++){
                out += recurse(j, i2+1, s1, s2, dp);
            }
        }else{
          //  out = recurse(s1+1, t1, s, t, dp);
        }

        return dp[i1][i2] = out;
    

    }
}

/*
  x y
x 
x
y 0 
x 1 0
y 0 1


 c a a t

 c = c, match(a t, a a t)


  c a a t t a t t
c 1 1 1 1 1 1 1 1
a 0 1 2 2 2 3 3 3 
t 0 0 0 2 3 3 4 5
t 0 0 0 0 2

for every char tChar in t

if(prev i > 0) && match set as prev
for 




c a a t

c a t

c = c => match aat with at out+1





*/