class Solution {
    public int findMaxForm(String[] strs, int m, int n) {

        var map = map(strs);

        int prev[][] = new int[m+1][n+1];

        for(String str: strs){
            int arr[] = get(str);
            int ones = arr[1];
            int zeroes = arr[0];

            int curr[][] = new int[m+1][n+1];
            for(int i=0; i<=m; i++){
                for(int j=0; j<=n; j++){
                    curr[i][j] = prev[i][j];
                    if(i-zeroes>=0 && j-ones>=0)
                        curr[i][j] = Math.max(prev[i][j], prev[i-zeroes][j-ones] + 1);
                }
                    

            }
            prev = curr;
        }

        return prev[m][n];
    }

    private Map<String, int[]> map(String strs[]){
        var map = new HashMap<String, int[]>();
        for(String str: strs){
            int ones = 0;
            int zeroes = 0;
            for(char c: str.toCharArray()){
                if(c=='0') zeroes++;
                else ones++;
            }
            map.put(str, new int[]{zeroes, ones});
        }
        return map;
    }

    private int[] get(String str){

        int ones = 0;
        int zeroes = 0;
        for(char c: str.toCharArray()){
            if(c=='0') zeroes++;
            else ones++;
        }
        return new int[]{zeroes, ones};
    }
}

/*

Map<String, int[]> arr[0] -> 0s arr[1] - ones

prev[m+1][n+1]
curr = max(prev[m+1][n+1], prev[m])


*/