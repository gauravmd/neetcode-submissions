// Definition for a pair.
// class Pair {
//     public int key;
//     public String value;
//
//     public Pair(int key, String value) {
//         this.key = key;
//         this.value = value;
//     }
// }
class Solution {
    public List<Pair> mergeSort(List<Pair> pairs) {
        if(pairs.size()<2) return pairs;
        return mergeSort(pairs, 0, pairs.size()-1);

    }


    private List<Pair> mergeSort(List<Pair> pairs, int l, int r){
        if(l==r) return pairs;

        int m = (l+r)/2;

        mergeSort(pairs, l, m);
        mergeSort(pairs, m+1, r);

        List<Pair> left = new ArrayList<>();
        for(int i=l; i<=m; i++){
            left.add(pairs.get(i));
        }

        List<Pair> right = new ArrayList<>();
        for(int i=m+1; i<=r; i++){
            right.add(pairs.get(i));
        }

        int i=0;
        int j=0;
        int k=l;
        while(i<left.size() && j<right.size()){
            if(left.get(i).key > right.get(j).key){
                pairs.set(k, right.get(j));
                j++; k++;
            }else{
                pairs.set(k, left.get(i));
                i++; k++;
            }
        }
        while(i<left.size()){
            pairs.set(k, left.get(i));
            i++; k++;
        }
        while(j<right.size()){
            pairs.set(k, right.get(j));
                j++; k++;
        }
        return pairs;
    }
}


/*

l, r
m
merge(l, m)
merge(m+1, r)

leftArr
rightArr
merge on big arr
return 





*/

