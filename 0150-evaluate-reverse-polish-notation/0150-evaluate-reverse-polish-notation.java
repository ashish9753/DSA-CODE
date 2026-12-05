class Solution {
    public int evalRPN(String[] tokens) {
        Stack<Integer> st = new Stack<>();

        int n = tokens.length;

        for(int i = 0; i<n; i++){

            if(!tokens[i].equals("+") && !tokens[i].equals("-") && !tokens[i].equals("*") && !tokens[i].equals("/")){
                int num = Integer.parseInt(tokens[i]);
                
                st.push(num);
            }

            else{
                if(tokens[i].equals("+")){
                    int top1 = st.pop();
                    int top2 = st.pop();
                    st.push(top1 + top2);
                }

                else if(tokens[i].equals("-")){
                    int top1 = st.pop();
                    int top2 = st.pop();
                    st.push(top2 - top1);
                }

                else if(tokens[i].equals("*")){
                    int top1 = st.pop();
                    int top2 = st.pop();
                    st.push(top1 * top2);
                }

                else{
                    int top1 = st.pop();
                    int top2 = st.pop();
                    st.push(top2 / top1);
                }
            }
            
        }

        return st.peek();
    }
}