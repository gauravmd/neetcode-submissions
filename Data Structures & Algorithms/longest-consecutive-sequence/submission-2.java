class Solution {
    public int longestConsecutive(int[] nums) {

        if(nums.length==0) return 0;

        Map<Integer, int[]> start = new HashMap<>();
        Map<Integer, int[]> end = new HashMap<>();
        Set<Integer> seen = new HashSet<>();

        for(int num: nums){
            if(seen.contains(num)) continue;
            if(start.containsKey(num+1) && end.containsKey(num-1)){
                mergeBoth(num, start, end);
            }else if(start.containsKey(num+1)){
                mergeNext(num, start, end);
            }else if(end.containsKey(num-1)){
                mergePrev(num, start, end);
            }else{
                int arr[] = {num, num};
                start.put(num, arr);
                end.put(num, arr);
            }

            seen.add(num);

            print(start);
            print(end);
           // System.out.println("=====" + )

        }

        int max = 1;
        for(Integer key: start.keySet()){
            int arr[] = start.get(key);
            max = Math.max(max, arr[1] - arr[0] + 1);
        }

        return max;
        
    }

    private void print(Map<Integer, int[]> start){
        for(int key: start.keySet()){
            System.out.println(key + " " + start.get(key)[0] + " " + start.get(key)[1]);
        }
    }

    private void mergeBoth(int num, Map<Integer, int[]> start, Map<Integer, int[]> end){
        // end x , (num-1).  num.  start (num+1) y ==> x, y
        int endArr[] = end.get(num-1);
        end.remove(num-1);
        int startArr[] = start.get(num+1);
        start.remove(num+1);
        int arr[] = {endArr[0], startArr[1]};
        start.put(arr[0], arr);
        end.put(arr[1], arr);
    }

    private void mergePrev(int num, Map<Integer, int[]> start, Map<Integer, int[]> end){
        // end x , (num-1).  num.  => x, num
        int endArr[] = end.get(num-1);
        end.remove(num-1);
        endArr[1] = num;
        start.put(endArr[0], endArr);
        end.put(endArr[1], endArr);
    }

    private void mergeNext(int num, Map<Integer, int[]> start, Map<Integer, int[]> end){
        // num.  start (num+1) y ==> num, y 
        int startArr[] = start.get(num+1);
        start.remove(num+1);
        startArr[0] = num;
        start.put(startArr[0], startArr);
        end.put(startArr[1], startArr);
    }
}


/*

Map<Integer, arr[]> start
Map<Integer, arr[]> end

2 20 10
5 20 10

0 3
0 3

merge(prev, num)
    oldEnd
    newEnd = num;
    arr[1] = newEnd
    end.remove(oldEnd)
    arr = map.get
    arr[1] = num;


*/
