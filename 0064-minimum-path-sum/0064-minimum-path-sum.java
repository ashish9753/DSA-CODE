class Solution {
    public int minPathSum(int[][] grid) {
        int n = grid.length;
        int m = grid[0].length;
        int[][] DP = new int[n][m];
        DP[0][0] = grid[0][0];
        for(int i = 0; i<1; i++){
            for(int j = 1; j<m; j++){
                DP[i][j] = grid[i][j] + DP[i][j-1];
            }
        }
        for(int i = 1; i<n; i++){
            for(int j = 0; j<1; j++){
                DP[i][j] = grid[i][j] + DP[i-1][j];
            }
        }

        for(int i = 1; i<n; i++){
            for(int j = 1; j<m; j++){
                int min = Math.min(DP[i-1][j], DP[i][j-1]);
                DP[i][j] = grid[i][j] + min;
            }
        }
        return DP[n-1][m-1];
    }
}