class Solution {

    int times = 0;

    public int wordsTyping(String[] sentence, int rows, int cols) {
        
        int i = 0;

        int index = 0;
        String word = sentence[index];
        while(i<rows){
            int j = 0;

            while(j+word.length()<=cols){
                j += word.length();
                j++; 
                index++;
                index = next(index, sentence);
                word = sentence[index];
            }

            i++;
        }

        return times;



    }

    private int next(int i, String arr[]){
        if(i>=arr.length){
            times++;
            i=0;
        }
        return i;
    }
}