class MinHeap {

    List<Integer> list;

    public MinHeap() {
        list = new ArrayList<>();
        list.add(0);
    }

    public void push(int val) {

        list.add(val);
        int i = list.size()-1;
        int parent = i/2;
        while(parent>0 && list.get(parent) > list.get(i)){
            swap(parent, i, list);
            i = parent;
            parent = i/2;
        }
    }

    private void percolate(int i){

        int n = list.size();
        int left = 2*i;
        int right = 2*i+1;
        while((left < n && list.get(left) < list.get(i)) || (right<n && list.get(right) < list.get(i))){
            if(right<n && list.get(right)<list.get(left)){
                swap(right, i, list);
                i = right;
                right = 2*i+1;
                left = 2*i;
            }else{
                swap(left, i, list);
                i = left;
                left = 2*i;
                right = 2*i+1;
            }
        }

    }

    public Integer pop() {
        if(list.size()<=1) return -1;
        int root = list.get(1);

        if(list.size()==2){
            list.remove(1);
            return root;
        }

        list.set(1, list.get(list.size()-1));
        list.remove(list.size()-1);        
        percolate(1);

        return root;

    }

    private void swap(int i, int j, List<Integer> list){
        int temp = list.get(i);
        list.set(i, list.get(j));
        list.set(j, temp);
    }

    public Integer top() {
        return list.size() >= 2 ? list.get(1) : -1;
    }

    public void heapify(List<Integer> nums) {

        if(nums.size()==0) return ;

        int root = nums.get(0);
        nums.add(root);

        int n = nums.size();

        list = nums;

        for(int i=n-1; i>=1; i--){
            percolate(i);
        }

    }
}
