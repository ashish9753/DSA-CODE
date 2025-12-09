class Solution {
    public String reverseWords(String s) {
        s = s+" ";
        Stack<String> st = new Stack<>();
        StringBuilder sb = new StringBuilder();
        for(int i=0; i<s.length(); i++){
            if(s.charAt(i)==' '){
                sb.append(' ');
                st.push(sb.toString());
                sb.setLength(0);
            }
            else{
                sb.append(s.charAt(i));
            }
        }
        sb.setLength(0);
        while(!st.isEmpty()){
            if(st.peek().equals(" ")){
                st.pop();
            }
            else{
                sb.append(st.pop());
            }
            
        }
        return sb.toString().trim();
    }
}