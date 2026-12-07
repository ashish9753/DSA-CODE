class Solution {
    public int minCostClimbingStairs(int[] cost) {
        int n = cost.length;

        if(n == 1) return cost[0];

        int[] DP = new int[n];

        DP[0] = cost[0];
        DP[1] = cost[1];

        for(int i = 2; i<n; i++){
            int last =  DP[i-1];
            int secLast = DP[i-2];

            DP[i] = cost[i] + (Math.min(last, secLast));
        }

        return Math.min(DP[n-1], DP[n-2]);
    }
}


// class Solution {
//     public int helper(int[] cost, int idx, int[] DP){

//         if(idx == cost.length-1 || idx == cost.length-2) return cost[idx];
//         if(DP[idx] != -1) return DP[idx];

//         return DP[idx] = (cost[idx] + Math.min(helper(cost, idx+1, DP), helper(cost, idx+2, DP)));
//     }
//     public int minCostClimbingStairs(int[] cost) {
//         int n = cost.length;

//         int[] DP = new int[n];
//         Arrays.fill(DP, -1);

//         return Math.min(helper(cost, 0, DP), helper(cost, 1, DP));
//     }
// }