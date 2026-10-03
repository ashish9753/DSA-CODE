class Solution {
    public int total = 0;
    public void helper(int[] nums, int idx, int xor){
        if(idx >= nums.length){
            total += xor;
            return;
        }

        helper(nums, idx+1, xor^nums[idx]);
        helper(nums, idx+1, xor);
    }
    public int subsetXORSum(int[] nums) {

        helper(nums, 0, 0);

        return total;
    }
}