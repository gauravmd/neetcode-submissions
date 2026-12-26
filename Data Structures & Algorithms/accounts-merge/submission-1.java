class Solution {
    public List<List<String>> accountsMerge(List<List<String>> accounts) {

        Map<String, Integer> parent = new HashMap<>();
        Map<Integer, Set<String>> children = new HashMap<>();

        for(int i=0; i<accounts.size(); i++){

            List<String> list = accounts.get(i);
            Integer existingParent = null;
            for(int j=1; j<list.size(); j++){
                String str = list.get(j);
                if(parent.containsKey(str)){
                    existingParent = existingParent==null ? parent.get(str) : merge(existingParent, parent.get(str), parent, children);
                }
            }

            
            if(existingParent==null){
                addChildrenToList(list, i, parent, children);
            }else{
                addChildrenToList(list, existingParent, parent, children);
            }
            
        }

        print1(parent, "Parent");
        print2(children, "Children");

        // Map<String, String> nameMap = new HashMap<>();
        // for(List<String> list: accounts){
        //     String parentStr = children.containsKey(list.get(1)) ? list.get(1) : parent.get(list.get(1));
        //     nameMap.put(parentStr, list.get(0));
        // }
        List<List<String>> out = new ArrayList<>();
        for(Integer parentInt: children.keySet()){
            if(children.get(parentInt).size()==0) continue;
            List<String> entry = new ArrayList<>();
            entry.add(accounts.get(parentInt).get(0));

            Set<String> child = children.get(parentInt);
            entry.addAll(child);
            out.add(entry);
        }

        return out;

    } 

    private void print1(Map<String, Integer> map, String name){
        System.out.println("Map name "+ name);
        for(String key: map.keySet()){
            System.out.println(key + " " + map.get(key));
        }
    }

    private void print2(Map<Integer, Set<String>> map, String name){
        System.out.println("Map name "+ name);
        for(Integer key: map.keySet()){
            String val = "";
            for(String str: map.get(key)) val += " " + str;
            System.out.println(key + " " + val);
        }
    }

    private Integer merge(Integer p1, Integer p2, Map<String, Integer> parent, Map<Integer, Set<String>> children){
        if(p1==p2) return p1;
        Set<String> c1 = children.get(p1);
        Set<String> c2 = children.get(p2);

        // if(c2==null) return p1;

        if(c1.size()>=c2.size()){
            // make p1 as parent
            for(String childStr: c2){
                parent.put(childStr, p1);
                c1.add(childStr);
            }
            children.remove(p2);
            return p1;
        }else{
            // make p2 as parent
            for(String childStr: c1){
                parent.put(childStr, p2);
                c2.add(childStr);
            }
            children.remove(p1);
            return p2;
        }
    }

    private void addChildrenToList(List<String> list, Integer parentInt, Map<String, Integer> parent, Map<Integer, Set<String>> children){
        if(!children.containsKey(parentInt)) children.put(parentInt, new TreeSet<>());
        for(int i=1; i<list.size(); i++){
            String childStr = list.get(i);
            parent.put(childStr, parentInt);
            children.get(parentInt).add(childStr);
        }
    }  



}

/*

Map<String, String> parent
Map<String, Set<String>> child

for list of String
    find parentList -> list parent
        merge list parent
    if no parent
        make 1st as parent and insert





Map<emailid, name> emailNameMap

Map<email, email> parent


parent


for a list<emailid> 

find if any email id is existing and has a parent 
- list of parents, 


*/