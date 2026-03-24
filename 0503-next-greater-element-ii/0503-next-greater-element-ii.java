class Solution {
    public int[] nextGreaterElements(int[] nums) {
        int n = nums.length;
        Stack<Integer> st = new Stack<>();
        int[] result = new int[nums.length];
        for(int i = (n*2)-1; i>= 0; i--){
           int idx = i % n;

            while(!st.isEmpty() && st.peek() <= nums[idx]){
                st.pop();
            }
            if(st.isEmpty()){
                result[idx] = -1;
            }
            else{
                result[idx] = st.peek();
            }
            st.add(nums[idx]);
        }

        return result;
    }
}