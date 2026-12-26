class MyCalendar {

    TreeSet<Integer> set;
    Map<Integer, Integer> endMap;

    public MyCalendar() {
        set = new TreeSet<>();
        endMap = new HashMap<>();
    }
    
    public boolean book(int startTime, int endTime) {
        endTime--;
        if(set.isEmpty()){
            return insert(startTime, endTime);
        }else{
            Integer pos1 = set.floor(startTime);
            Integer pos2 = set.floor(endTime);
            if(pos1==null && pos2==null){
                return insert(startTime, endTime);
            }

            if(pos1==null) return false;

            if(pos1!=pos2) return false;

            int currEnd = endMap.get(pos1);
            if(startTime<=currEnd) return false;

            
            return insert(startTime, endTime);
        }

    }

    private boolean insert(int startTime, int endTime){
            set.add(startTime);
            endMap.put(startTime, endTime);
            return true;
        }
}

/**
 * Your MyCalendar object will be instantiated and called as such:
 * MyCalendar obj = new MyCalendar();
 * boolean param_1 = obj.book(startTime,endTime);
 */


 /*

 TreeSet

 10 20 30
 11

 startTime
 endTime


    Node{
        start
        end
        Node left
        Node right
    }

    book (s1, e1, node)







 */