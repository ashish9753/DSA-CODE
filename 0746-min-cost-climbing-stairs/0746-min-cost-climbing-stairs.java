class Solution {
    public int helper(int[] cost, int idx, int[] DP){

        if(idx == cost.length-1 || idx == cost.length-2) return cost[idx];
        if(DP[idx] != -1) return DP[idx];

        return DP[idx] = (cost[idx] + Math.min(helper(cost, idx+1, DP), helper(cost, idx+2, DP)));
    }
    public int minCostClimbingStairs(int[] cost) {
        int n = cost.length;

        int[] DP = new int[n];
        Arrays.fill(DP, -1);

        return Math.min(helper(cost, 0, DP), helper(cost, 1, DP));
    }
}