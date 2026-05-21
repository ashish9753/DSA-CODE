class Solution {
    public int helper(int m, int n, int[][] DP){
        if(m == 0 && n == 0) return 1;
        if(m < 0 || n < 0) return 0;
        if(DP[m][n] != -1) return DP[m][n];
        return DP[m][n] = (helper(m -1, n, DP) + helper(m, n-1, DP));
    }
    public int uniquePaths(int m, int n) {
        int[][] DP = new int[m][n];
        
        for (int[] row : DP) {
            Arrays.fill(row, -1);
        }

        return helper(m-1 , n-1, DP);
    }
}