class Solution {
    public int helper(int[] nums, int idx, int[] DP) {
        if(idx >= nums.length) return 0;
        if(DP[idx] != -1) return DP[idx];
        int take = nums[idx] + helper(nums, idx+2, DP);
        int nottake = helper(nums, idx+1, DP);
        return DP[idx] = Math.max(take, nottake);
    }
    public int rob(int[] nums) {
        int[] DP = new int[nums.length];
        Arrays.fill(DP, -1);
        return helper(nums, 0, DP);
    }
}