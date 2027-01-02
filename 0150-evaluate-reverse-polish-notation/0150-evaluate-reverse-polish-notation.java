class Solution {
    public int evalRPN(String[] tokens) {
        Stack<Integer> st = new Stack<>();

        for(int i = 0; i<tokens.length; i++){
            
            if(tokens[i].equals("+")){
                int b = st.pop();
                int a = st.pop();

                st.push(a + b);
            }

            else if(tokens[i].equals("-")){
                int b = st.pop();
                int a = st.pop();

                st.push(a - b);
            }

            else if(tokens[i].equals("*")){
                int b = st.pop();
                int a = st.pop();

                st.push(a * b);
            }

            else if(tokens[i].equals("/")){
                int b = st.pop();
                int a = st.pop();

                st.push(a / b);
            }

            else{
                int a = Integer.parseInt(tokens[i]);
                st.push(a);
            }
        }

        return st.pop();
    }
}