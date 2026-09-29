class Solution {
    public int[] getConcatenation(int[] nums) {
        int n = nums.length;

        int[] arr = new int[n*2];

        boolean change = false;
        int idx = 0;
        int i = 0;

        while(i<n){
            arr[idx++] = nums[i++];

            if(i == n && change == false) {
                i = 0;
                change = true;
            }
        }
        return arr;
    }
}