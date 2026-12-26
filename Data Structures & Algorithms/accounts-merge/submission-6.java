class Solution {

    Map<Integer, Set<String>> map = new HashMap<Integer, Set<String>>();
    Map<String, Integer> emailMap = new HashMap<String, Integer>();

    public List<List<String>> accountsMerge(List<List<String>> accounts) {

        int n = accounts.size();

        for(int i=0; i<n; i++){

            var emails = accounts.get(i);

            var q = new LinkedList<Integer>();
            for(int j=1; j<emails.size(); j++){
                String email = emails.get(j);
                if(emailMap.containsKey(email)){
                    q.add(emailMap.get(email));
                }
            }

            int group = -1;

            if(q.isEmpty()){
                group = i;
                map.computeIfAbsent(group, k -> new HashSet<String>());
            }else{
                while(q.size()>1){
                    q.add(merge(q.poll(), q.poll()));
                }
                group = q.poll();
            }

            for(int j=1; j<emails.size(); j++){
                String email = emails.get(j);
                emailMap.put(email, group);
                map.get(group).add(email);
            }
        }

        List<List<String>> out = new ArrayList<>();
        for(int key: map.keySet()){
            var list = new ArrayList<String>();
            list.add(accounts.get(key).get(0));
            map.get(key).stream().sorted().forEach(email -> list.add(email));
            out.add(list);
        }
        return out;
        
    }

    private int merge(int g1, int g2){
        if(g1 == g2) return g1;
        if(!map.containsKey(g1)) return g2;
        if(!map.containsKey(g2)) return g1;

        if(map.get(g1).size() < map.get(g2).size()) return merge(g2, g1);

        var emails2 = map.get(g2);
        map.remove(g2);

        for(String email2: emails2){
            emailMap.put(email2, g1);
            map.get(g1).add(email2);
        }

        return g1;

    }
}