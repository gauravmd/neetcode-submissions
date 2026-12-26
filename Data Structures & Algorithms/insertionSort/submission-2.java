// Definition for a pair
// class Pair {
//     int key;
//     String value;
//
//     Pair(int key, String value) {
//         this.key = key;
//         this.value = value;
//     }
// }
public class Solution {
    public List<List<Pair>> insertionSort(List<Pair> pairs) {


        List<List<Pair>> out = new ArrayList<>();

        if(pairs.size()==0) return out;

        out.add(new ArrayList<>(pairs));
        int n = pairs.size();
        for(int i=1; i<n; i++){
            int j = i;
            while(j-1>=0 && pairs.get(j-1).key > pairs.get(j).key){
                Pair temp = pairs.get(j-1);
                pairs.set(j-1, pairs.get(j));
                pairs.set(j, temp);
                j--;
            }

            out.add(new ArrayList<>(pairs));

        }
        return out;

    }
}

/*

i -> 1 to n-1

j = i
while prev exists prev[j-1] > curr
    swap prev and curr
    j--



*/
