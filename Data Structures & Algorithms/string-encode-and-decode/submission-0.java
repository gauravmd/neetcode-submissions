class Solution {

    char delimiter = '|';

    public String encode(List<String> strs) {
        StringBuffer sb = new StringBuffer();
        for(String str: strs){
            int len = str.length();
            sb.append("" + len);
            sb.append(delimiter);
            sb.append(str);
        }
        System.out.println(sb.toString());
        return sb.toString();

    }

    public List<String> decode(String str) {
        System.out.println(str);
        List<String> out = new ArrayList<>();
        
        int i = 0;
        while(i<str.length()){
            StringBuffer sb = new StringBuffer();
            while(str.charAt(i)!=delimiter){
                sb.append(str.charAt(i));
                i++;
            }
            i++;
            int len = Integer.parseInt(sb.toString());
            System.out.println(len);
            String sub = str.substring(i, i+len);
            System.out.println(sub);
            out.add(sub);
            i = i+len;
        }
        return out;
    }
}

/*

string -> length + delimiter + string

decode
    while(r<n){
         while(cr!=delmiter) sub.append()
         len = parse
         substtrning i, i+len+1;
         i = len+1;
    }

*/
