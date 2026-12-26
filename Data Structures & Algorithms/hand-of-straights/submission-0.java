class Solution {
    public boolean isNStraightHand(int[] hand, int groupSize) {
        

        int count[] = new int[1001];
        int g = groupSize;

        for(int i: hand) count[i]++;

        LinkedList<Integer> list = new LinkedList<>();
        for(int i=0; i<1001; i++){
            while(!list.isEmpty() && list.peek()<= (i-g)) list.pollFirst();
            if(count[i]<list.size()) return false;
            while(count[i]>list.size()){
                list.offerLast(i);
            }
        }

        return true;



    }
}
