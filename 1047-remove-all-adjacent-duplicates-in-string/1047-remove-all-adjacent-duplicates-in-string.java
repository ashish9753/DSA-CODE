class Solution {
    public String removeDuplicates(String s) {
        Stack<Character> st = new Stack<>();
        for(char i : s.toCharArray()){
            if(!st.empty() && st.peek() == i){
                st.pop();
            }
            else{
                st.add(i);
            }
        }
        StringBuilder sb = new StringBuilder();
        for(char i : st){
            sb.append(i);
        }
        return sb.toString();
    }
}