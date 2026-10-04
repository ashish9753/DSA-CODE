class Solution {
    public int helper(int n, int[] DP){

        if(n == 0 || n == 1) return n;
        if(n == 2) return 1;

        if(DP[n] != -1) return DP[n];

        return DP[n] = helper(n - 1, DP) + helper(n-2, DP) + helper(n-3, DP);

    }

    public int tribonacci(int n) {
        int[] DP = new int[n+1];
        Arrays.fill(DP, -1);

        return helper(n, DP);
    }
}