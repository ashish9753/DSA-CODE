class Solution {
    public String makeGood(String s) {
        Stack<Character> st = new Stack<>();

        for(char c: s.toCharArray()){

            boolean lower = Character.isLowerCase(c);

            if(lower){
                if(!st.isEmpty() && Character.isUpperCase(st.peek()) && Character.toLowerCase(st.peek()) == c){
                    st.pop();
                }
                else{
                    st.push(c);
                }
            }

            else{
                if(!st.isEmpty() && Character.isLowerCase(st.peek()) && Character.toUpperCase(st.peek()) == c){
                    st.pop();
                }
                else{
                    st.push(c);
                }
            }
        }

        if(st.isEmpty()) return "";

        StringBuilder sb = new StringBuilder();

        while(!st.isEmpty()){
            sb.append(st.pop());
        }

        return sb.reverse().toString();
    }
}