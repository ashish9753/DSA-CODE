class Solution {
    public String resultingString(String s) {
        Stack<Character> st = new Stack<>();

        for(char c: s.toCharArray()){
            if(st.isEmpty()){
                st.push(c);
            }
            else{
                int last = st.peek() - 'a';
                int curr = c - 'a';

                int diff = Math.abs(last - curr);


                if(diff == 1 || diff == 25){
                    st.pop();
                }
                else{
                    st.push(c);
                }
            }
        }

        StringBuilder sb = new StringBuilder();

        while(!st.isEmpty()){
            sb.append(st.pop());
        }

        return sb.reverse().toString();
    }
}