class Solution {
     //this is memoization and for tabulation go on GFG. 

    public int helper(int[] nums, int i, int n, int[] DP){
        if(i > n) return 0;
        if(DP[i] != -1) return DP[i];

        int steal = nums[i] + helper(nums, i+2, n, DP);
        int skip = helper(nums, i +1, n, DP);
        return DP[i] = Math.max(steal, skip);
    }
    public int rob(int[] nums) {
        int n = nums.length;
        if (n == 1) return nums[0];

        // case 1 -> include first house, exclude last
        int[] dp1 = new int[n];
        Arrays.fill(dp1, -1);
        int takeZeroHouse = helper(nums, 0, n - 2, dp1);

        // case 2 -> exclude first house, include last possible
        int[] dp2 = new int[n];
        Arrays.fill(dp2, -1);
        int takeFirstHouse = helper(nums, 1, n - 1, dp2);


        return Math.max(takeZeroHouse, takeFirstHouse);
    }
}