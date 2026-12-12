class Solution {
    public boolean isValid(String s) {
        if(s.length() % 2 == 1){
            return false;
        }
        Stack<Character> st = new Stack<>();
        for(char c : s.toCharArray()){
            if(c == ')'){
                if(st.isEmpty() || st.pop() != '('){
                    return false;
                }
            } else if(c == '}'){
                if(st.isEmpty() || st.pop() != '{'){
                    return false;
                }
            } else if(c == ']'){
                if(st.isEmpty() || st.pop() != '['){
                    return false;
                }
            } else{
                st.push(c);
            }
        }
        return st.isEmpty();
        
    }
}
