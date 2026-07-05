class Solution {
    public int coinChange(int[] coins, int amount) {
        if (amount < 0) return 0;
        int[] DP = new int[amount+1];
        
        for(int i = 1; i<= amount; i++){
            DP[i] = Integer.MAX_VALUE;
            
            for(int c: coins){
                if(c <= i && DP[i-c] != Integer.MAX_VALUE){
                    DP[i] = Math.min(DP[i], DP[i-c] + 1);
                    
                }
            }
        }
        
        if(DP[amount] == Integer.MAX_VALUE) return -1;
        return DP[amount];
    }
}