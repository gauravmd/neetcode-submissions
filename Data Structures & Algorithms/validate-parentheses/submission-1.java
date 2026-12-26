class Solution {
    public boolean isValid(String s) {
        
        Map<Character, Character> closeMap = new HashMap<>();
        closeMap.put('}', '{');
        closeMap.put(')', '(');
        closeMap.put(']', '[');

        Set<Character> open = new HashSet<>();
        open.add('{');
        open.add('[');
        open.add('(');


        Stack<Character> stack = new Stack<>();

        for(char c: s.toCharArray()){
            if(open.contains(c)){
                stack.push(c);
            }else{
                if(stack.isEmpty() || !stack.peek().equals(closeMap.get(c))){
                    return false;
                }else{
                    stack.pop();
                }
            }
        }
        return stack.isEmpty();

    }
}
