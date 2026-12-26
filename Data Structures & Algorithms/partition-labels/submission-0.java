class Solution {
    public List<Integer> partitionLabels(String s) {

        int end[] = new int[26];
        char cArr[] = s.toCharArray();
        for(int i=0; i<cArr.length; i++){
            end[cArr[i]-'a'] = i;
        }

        int l = 0; int r = 0;
        int curr = 0;
        List<Integer> list = new ArrayList<>();
        while(curr<cArr.length){
            int cInt = cArr[curr]-'a';
            r = Math.max(r, end[cInt]);
            if(curr==r){
                list.add(r-l+1);
                l = curr+1;
            }
            curr++;
        }
        return list;
        
    }
}

/*

arr - start,end of each index
start, end
    if(curr==end) out.add(substring){
        start = end + 1;
    }
    end = max (end, end[curr])
    i



*/
