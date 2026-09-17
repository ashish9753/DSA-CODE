class Solution {
    public int minFallingPathSum(int[][] matrix) {
        int n = matrix.length;
        int m = matrix[0].length;

        int[][] DP = new int[n][m];

        for(int i = 0; i<m; i++){
            DP[0][i] = matrix[0][i];
        }

        for(int i = 1; i<n; i++){
            for(int j = 0; j<m; j++){
                int lefttop = j > 0 ? DP[i-1][j-1]: Integer.MAX_VALUE;
                int righttop = j < m-1 ? DP[i-1][j+1]: Integer.MAX_VALUE;

                DP[i][j] = Math.min(DP[i-1][j] , Math.min(lefttop, righttop)) + matrix[i][j];
            }
        }

        int min = Integer.MAX_VALUE;

        for(int i = 0; i<m; i++){
            min = Math.min(min, DP[n-1][i]);
        }

        return min;
    }
}