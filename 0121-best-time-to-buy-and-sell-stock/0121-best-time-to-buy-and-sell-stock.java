class Solution {
    public int maxProfit(int[] prices) {
        int result = 0;
        int min = Integer.MAX_VALUE;
        for(int i=0; i<prices.length; i++){
            if(prices[i] < min){
                min = prices[i];
            }
            else{
                int ans = prices[i]-min;
                result = Math.max(ans, result);
            }
        }
        return result;
    }
}