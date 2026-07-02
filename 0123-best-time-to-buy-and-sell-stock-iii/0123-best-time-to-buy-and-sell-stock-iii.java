// class Solution {
//     public Integer[][][] DP;
//     public int helper(int[] prices, int i, boolean isBuyday, int limit){
//         if(i == prices.length || limit == 0) return 0;
//         int buyState = isBuyday ? 1 : 0;

//         if(DP[i][buyState][limit] != null){
//             return DP[i][buyState][limit];
//         }
//         if(isBuyday){
//             int buy = -prices[i] + helper(prices, i+1, false, limit);
//             int skip = helper(prices, i+1, true, limit);
//             return DP[i][buyState][limit]  = Math.max(buy, skip);
//         }
//         else{
//             int sell = prices[i] + helper(prices, i+1, true, limit-1);
//             int skip = helper(prices, i+1, false, limit);
//             return DP[i][buyState][limit] = Math.max(sell, skip);
//         }
//     }
//     public int maxProfit(int[] prices) {
//         int n = prices.length;
//         DP = new Integer[n][2][3];
//         return helper(prices, 0, true, 2);
//     }
// }



//tabulation


class Solution {
    public int maxProfit(int[] prices) {
        int n = prices.length;

        int[][][] dp = new int[n + 1][2][3];

        for (int i = n - 1; i >= 0; i--) {
            for (int limit = 1; limit <= 2; limit++) {

                // Buy State
                dp[i][1][limit] = Math.max(
                        -prices[i] + dp[i + 1][0][limit],
                        dp[i + 1][1][limit]);

                // Sell State
                dp[i][0][limit] = Math.max(
                        prices[i] + dp[i + 1][1][limit - 1],
                        dp[i + 1][0][limit]);
            }
        }

        return dp[0][1][2];
    }
}