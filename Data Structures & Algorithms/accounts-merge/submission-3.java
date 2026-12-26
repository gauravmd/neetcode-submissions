class Solution {
    // Using Union Find
    public List<List<String>> accountsMerge(List<List<String>> accounts) {
        int n = accounts.size();

        int p[] = new int[n];
        int r[] = new int[n];
        Map<String, Integer> emailIndexMap = new HashMap<>();
 
        for(int i=0; i<n; i++){
            p[i] = i; r[i] = 0;
        }

        for(int i=0; i<n; i++){
            List<String> emailList = accounts.get(i);

            for(int j=1; j<emailList.size(); j++){
                String email = emailList.get(j);
                if(emailIndexMap.containsKey(email)){
                    merge(i, emailIndexMap.get(email), p, r); // TODO
                }else{
                    emailIndexMap.put(email, i);
                }
            }
        }

        Map<Integer, Set<String>> map = new HashMap<>();
        for(Map.Entry<String, Integer> entry: emailIndexMap.entrySet()){
            int parent = find(entry.getValue(), p);
            if(!map.containsKey(parent)) map.put(parent, new TreeSet<>());
            map.get(parent).add(entry.getKey());
        }

        List<List<String>> out = new ArrayList<>();
        for(Map.Entry<Integer, Set<String>> entry: map.entrySet()){
            List<String> list = new ArrayList<>();
            list.add(accounts.get(entry.getKey()).get(0));
            list.addAll(entry.getValue());
            out.add(list);
        }

        return out;

    }

    private void merge(int p1, int p2, int p[], int r[]){
        p1 = find(p1, p);
        p2 = find(p2, p);

        if(r[p1]>=r[p2]){
            p[p2] = p1;
            r[p1] += 1;
        }else{
            p[p1] = p2;
            r[p2] += 1;
        }
    }

    private int find(int num, int p[]){
        int i = num;
        while(i!=p[i]){
            p[i] = p[p[i]];
            i = p[i];
        }
        return i;
    }
}


/*

evry line is a group
parent[i] = i;
rank[i] = i

assign email -> id in map

for every email if it already exists union(parents)



1 -> Set<String>

String - 1

new group
    find all exist

    merge(group1, group2){
        which has bigger size

        all chlideren in map map to group 1
        all all children to group 1
        delete group 2
    }



*/