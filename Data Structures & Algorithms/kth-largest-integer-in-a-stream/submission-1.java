class KthLargest {

    Heap heap;
    public KthLargest(int k, int[] nums) {
        heap = new Heap(k);
        for(int num: nums) heap.add(num);
    }
    
    public int add(int val) {
        heap.add(val);
        return heap.peek();
    }
}

class Heap{
    List<Integer> list;
    int k;
    Heap(int k){
        list = new ArrayList<>(k+1);
        list.add(0);
        this.k = k;
    }

    private void add(int num){
        list.add(num);

        int i = list.size()-1;
        while((i/2) > 0 && list.get(i/2) > list.get(i)){
            swap(i/2, i, list);
            i = i/2;
        }

        if(list.size()>k+1){
            poll();
        }

        System.out.println("Added " + num);
        System.out.println(list);
    }

    private int peek(){
        return list.get(1);
    }

    private int poll(){
        int head = list.get(1);
        int last = list.get(list.size()-1);

        list.remove(list.size()-1);

        list.set(1, last);
        int i=1;
        int left = i*2;
        int right = i*2 + 1;
        while(left < list.size()){
            if(right<list.size() && list.get(right)<list.get(left) && list.get(right)<list.get(i)){
                swap(i, right, list);
                i = right;
            }else if(list.get(left) < list.get(i)){
                swap(i, left, list);
                i = left;
            }else{
                break;
            }
            right = i*2+1;
            left = i*2;
        }

        return head;
    }

    private void swap(int i, int j, List<Integer> list){
        int temp = list.get(i);
        list.set(i, list.get(j));
        list.set(j, temp);
    }


}

/*



*/
