class Solution {
    public int findNumbers(int[] nums) {
        int count = 0;
        int n = nums.length;

        for(int i = 0; i<n; i++){
            String temp = "" + nums[i];

            int size = temp.length();

            if(size % 2 == 0) count++;
        }

        return count;
    }
}