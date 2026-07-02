class Solution {
    public Integer[][][] DP;
    public int helper(int[] prices, int i, boolean isBuyday, int limit){
        if(i == prices.length || limit == 0) return 0;
        int buyState = isBuyday ? 1 : 0;

        if(DP[i][buyState][limit] != null){
            return DP[i][buyState][limit];
        }
        if(isBuyday){
            int buy = -prices[i] + helper(prices, i+1, false, limit);
            int skip = helper(prices, i+1, true, limit);
            return DP[i][buyState][limit]  = Math.max(buy, skip);
        }
        else{
            int sell = prices[i] + helper(prices, i+1, true, limit-1);
            int skip = helper(prices, i+1, false, limit);
            return DP[i][buyState][limit] = Math.max(sell, skip);
        }
    }
    public int maxProfit(int[] prices) {
        int n = prices.length;
        DP = new Integer[n][2][3];
        return helper(prices, 0, true, 2);
    }
}