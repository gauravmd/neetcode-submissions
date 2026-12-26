class Solution {
    public int countStudents(int[] students, int[] sandwiches) {
        int ones = 0;
        int zeroes = 0;
        for(int i: students){
            if(i==0) zeroes++;
            else ones++;
        }

        for(int i: sandwiches){
            if(i==0){
                if(zeroes==0){
                    break;
                }else{
                    zeroes--;
                }
            }else{
                if(ones==0){
                    break;
                }else{
                    ones--;
                }
            }
        }

        return ones + zeroes;
    }
}