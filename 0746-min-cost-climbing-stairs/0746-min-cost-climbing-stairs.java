class Solution {
    public int helper(int[] cost, int idx, int[] DP){
        if(idx >= cost.length) return 0;

        if(DP[idx] != -1) return DP[idx];

        int one = helper(cost, idx+1, DP);
        int two = helper(cost, idx+2, DP);

        return DP[idx] = cost[idx] + Math.min(one, two);

    }
    public int minCostClimbingStairs(int[] cost) {
        int[] DP = new int[cost.length];

        Arrays.fill(DP, -1);
        
        return Math.min(helper(cost, 0, DP), helper(cost, 1, DP));
    }
}