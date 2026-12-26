class TimeMap {

    Map<String, Pair<List<Integer>, List<String>>> map;

    public TimeMap() {
        map = new HashMap<>();

        //test();
    }
    
    public void set(String key, String value, int timestamp) {
        if(!map.containsKey(key)){
            map.put(key, new Pair<>(new ArrayList<>(), new ArrayList<>()));
        }

        List<Integer> tsList = map.get(key).getKey();
        List<String> valueList = map.get(key).getValue();

        tsList.add(timestamp);
        valueList.add(value);
    }
    
    public String get(String key, int timestamp) {

        if(!map.containsKey(key)) return "";
        
        List<Integer> tsList = map.get(key).getKey();
        List<String> valueList = map.get(key).getValue();

        int i = binary(tsList, timestamp);
        
        

        return i<0 ? "" : valueList.get(i);

    }

    private void test(){
        List<Integer> list = Arrays.asList(1,3,5,6,7,9);
        System.out.println(binary(list, 1));
        System.out.println(binary(list, 9));
        System.out.println(binary(list, 0));
        System.out.println(binary(list, 10));
        System.out.println(binary(list, 4));
        System.out.println(binary(list, 8));
    }

    private int binary(List<Integer> list, int val){
        int l = 0;
        int r = list.size()-1;

        while(l<=r){
            int mid = l + (r-l)/2;
            int midVal = list.get(mid);
            if(midVal==val) return mid;
            else if(midVal>val){
                r = mid-1;
            }else{
                l = mid+1;
            }
        }

        return l-1;
    }
}

/*

2

1 3 5 7 9


map key, Pair<List, List>

*/
