class Solution {
    public boolean isHappy(int n) {

        Set<Integer> seen = new HashSet<>();
        int num = n;
        while(!seen.contains(num)){
            int sum = sumSquares(num);
            if(sum==1) return true;
            seen.add(num);
            num = sum;
        }

        return false;

        
    }
    /*
    19 - 1 + 81 - 82 - 64 + 4 - 68 - 36 + 64 - 

    */

    private int sumSquares(int num){
        int sum = 0;
        int n = num;
        while(num>0){
            int digit = num%10;
            sum += digit*digit;
            num = num/10;
        }
       // System.out.println(" " + n + " " + sum);
        return sum;
    }
}
