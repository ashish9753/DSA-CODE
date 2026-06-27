class Solution {
    public int minFallingPathSum(int[][] matrix) {
        int n = matrix.length;
        int m = matrix[0].length;
        int[][] DP = new int[n][m+2];
        for(int i = 0; i<n; i++){
            DP[i][0] =  Integer.MAX_VALUE;
            DP[i][m+1] =  Integer.MAX_VALUE;
        }
        for(int i = 0; i<m; i++){
            DP[0][i+1] = matrix[0][i];
        }

        for(int i = 1; i<n; i++){
            for(int j = 0; j<m; j++){
                DP[i][j+1] = matrix[i][j] + Math.min(DP[i-1][j], Math.min(DP[i-1][j+1], DP[i-1][j+2]));
            }
        } 

        int minresult = Integer.MAX_VALUE;
        for(int i = 0; i<m+2; i++){
            if(DP[n-1][i] < minresult){
                minresult = DP[n-1][i];
            }
        }
        return minresult;
    }
}