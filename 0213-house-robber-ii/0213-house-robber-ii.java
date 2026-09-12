class Solution {
    public int helper(int[] nums, int idx, int n, int[] DP){
        if(idx > n) return 0;
        
        if(DP[idx] != -1) return DP[idx];
        
        int take = nums[idx] + helper(nums, idx+2, n, DP);
        int nottake = helper(nums, idx+1, n, DP);

        return DP[idx] =  Math.max(take, nottake);

    }
    public int rob(int[] nums) {
        int n = nums.length;
        
        if(n == 1) return nums[0];
        
        int[] DP = new int[n];
        int[] DP2 = new int[n];
        
        Arrays.fill(DP, -1);
        Arrays.fill(DP2, -1);

        return Math.max(helper(nums, 0, n-2, DP), helper(nums, 1, n-1, DP2));
    }
}