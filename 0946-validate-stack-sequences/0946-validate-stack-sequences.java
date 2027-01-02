class Solution {
    public boolean validateStackSequences(int[] pushed, int[] popped) {

        Stack<Integer> st = new Stack<>();

        int n = popped.length;
        int m = pushed.length;

        int i = 0, j = 0;

        while(i < m){

            st.push(pushed[i]);
            i++;

            while(!st.isEmpty() && j < n && popped[j] == st.peek()){
                st.pop();
                j++;
            }
        }


        return j==n;
    }
}