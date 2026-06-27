class Solution {
    public int minFallingPathSum(int[][] matrix) {
        int n = matrix.length;
        int m = matrix[0].length;
        int[][] DP = new int[2][m+2];

        for(int i = 0; i<2; i++){
            DP[i][0] =  Integer.MAX_VALUE;
            DP[i][m+1] =  Integer.MAX_VALUE;
        }
        for(int i = 0; i<m; i++){
            DP[0][i+1] = matrix[0][i];
        }

        for(int i = 1; i<n; i++){
            for(int j = 0; j<m; j++){
                DP[1][j+1] = matrix[i][j] + Math.min(DP[0][j], Math.min(DP[0][j+1], DP[0][j+2]));
            }
            for(int k = 0; k<m+2; k++){
                DP[0][k] = DP[1][k];
            }
        } 

        int minresult = Integer.MAX_VALUE;
        for(int i = 0; i<m+2; i++){
            if(DP[0][i] < minresult){
                minresult = DP[0][i];
            }
        }
        return minresult;
    }
}