class Solution {
    //this is memoization and for tabulation go on GFG. 

    public int helper(int[] nums, int i, int n, int[] DP){
        if(i >= n) return 0;
        if(DP[i] != -1) return DP[i];

        int steal = nums[i] + helper(nums, i+2, n, DP);
        int skip = helper(nums, i +1, n, DP);
        return DP[i] = Math.max(steal, skip);
    }
    public int rob(int[] nums) {
        int[] DP = new int[nums.length];
        Arrays.fill(DP, -1);
        return helper(nums, 0, nums.length, DP);
    }
}