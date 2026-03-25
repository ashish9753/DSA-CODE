class Solution {
    public String removeKdigits(String num, int k) {
        Stack<Character> st = new Stack<>();
        
        int len = num.length();
        if(len==k) return "0";

        for (char ch : num.toCharArray()) {
            while (!st.isEmpty() && k > 0 && st.peek() > ch) {
                st.pop();
                k--;
            }
            st.push(ch);
        }
        // agar k abhi bhi bacha hai
        while (k > 0) {
            st.pop();
            k--;
        }

        //yaha se result make
        StringBuilder sb = new StringBuilder();
        for (char ch : st) {
            sb.append(ch);
        }
        // remove leading zeros
        while(sb.length() > 1 && sb.charAt(0)== '0') {
            sb.deleteCharAt(0);
        }

        return sb.toString();
    }
}