class Solution {
    public int helper(int[] cost, int idx, int[] DP){
        if(idx <= 1) return cost[idx];
        if(DP[idx] != -1) return DP[idx];
        return DP[idx] =  cost[idx] + Math.min(helper(cost, idx-1, DP), helper(cost, idx-2, DP));
    }
    public int minCostClimbingStairs(int[] cost) {
        int n = cost.length;
        int[] DP = new int[cost.length+1];
        Arrays.fill(DP, -1);
        return Math.min(helper(cost, n-1, DP), helper(cost, n-2, DP));
    }
}