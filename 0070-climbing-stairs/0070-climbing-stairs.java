class Solution {
    public int helper(int n, int[] DP){
        if(n < 0) return 0;
        if(n == 0) return 1;
        if(DP[n] != -1){
            return DP[n];
        }
        int one_step = helper(n-1, DP);
        int two_step = helper(n-2, DP);

        return DP[n] =  one_step + two_step;
    }
    public int climbStairs(int n) {
        int[] DP = new int[n+1];
        Arrays.fill(DP, -1);

        return helper(n, DP);
    }
}