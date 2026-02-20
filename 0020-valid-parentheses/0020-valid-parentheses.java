class Solution {
    public boolean isValid(String s) {
        Stack<Character> st = new Stack<>();
        for(int i = 0; i < s.length(); i++) {
            char currentChar = s.charAt(i);
            
            if(currentChar == '(' || currentChar == '{' || currentChar == '[') {
                st.push(currentChar);
            }
            
            else if (currentChar == ')' || currentChar == '}' || currentChar == ']') {
                if(st.isEmpty()) {
                    return false;  
                }
                
                if ((currentChar == ')' && st.peek() == '(') ||
                    (currentChar == '}' && st.peek() == '{') ||
                    (currentChar == ']' && st.peek() == '[')) {
                    st.pop(); 
                } 
                else {
                    return false;
                }
            }
        }
        return st.isEmpty();
    }
}