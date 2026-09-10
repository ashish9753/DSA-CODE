class Solution {
    public int helper(int n, int[] DP){
        if(n == 1 || n == 2) return n;

        if(DP[n] != -1) return DP[n];

        return DP[n] = helper(n - 1, DP) + helper(n - 2, DP) ;
    }
    public int climbStairs(int n) {
        int[] DP = new int[n+1];
        
        Arrays.fill(DP, -1);
        return helper(n, DP);
    }
}