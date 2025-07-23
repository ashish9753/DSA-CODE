class Solution {
    public int maxProfit(int[] prices) {
        int ans = 0;
        int minprice = (int)1e9;
        for(int p: prices){
            if(p < minprice){
                minprice = p;
            }
            else{
                ans = Math.max(ans, p-minprice);
            }
        }
        return ans;
    }
}