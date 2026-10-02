class Solution {
    public int calPoints(String[] operations) {
        Stack<Integer> st = new Stack<>();

        for(String s: operations){
            if(s.equals("C")){
                st.pop();
            }
            else if(s.equals("D")){
                int top =  st.peek();
                top *= 2;
                st.push(top);
            }
            else if(s.equals("+")){
                int top1 = st.pop();
                int top2 = st.peek();
                top2 += top1;

                st.push(top1);
                st.push(top2);
            }
            else{
                st.push(Integer.parseInt(s));
            }
        }
        
        int result = 0;
        while(!st.isEmpty()){
            result += st.pop();
        }

        return result;
    }
}